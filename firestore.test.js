const {
  initializeTestEnvironment,
  assertFails,
  assertSucceeds,
} = require("@firebase/rules-unit-testing");
const { test, before, after, beforeEach } = require("node:test");
const fs = require("node:fs");

let testEnv;
const PROJECT_ID = process.env.GCP_PROJECT || "demo-no-project";
const ALICE_UID = "alice_123";
const BOB_UID = "bob_456";

const [emulatorHost, emulatorPortStr] = (process.env.FIRESTORE_EMULATOR_HOST || "127.0.0.1:8085").split(":");
const emulatorPort = parseInt(emulatorPortStr, 10);

const validNow = () => new Date(Date.now() - 1000);

before(async () => {
  const rules = fs.readFileSync("./firestore.rules", "utf8");
  testEnv = await initializeTestEnvironment({
    projectId: PROJECT_ID,
    firestore: {
      rules,
      host: emulatorHost,
      port: emulatorPort,
    },
  });
});

after(async () => {
  if (testEnv) {
    await testEnv.cleanup();
  }
});

beforeEach(async () => {
  if (testEnv) {
    await testEnv.clearFirestore();
  }
});

test("Unauthenticated user: cannot read or write any collection", async () => {
  const unauthDb = testEnv.unauthenticatedContext().firestore();
  await assertFails(unauthDb.collection("users").doc(ALICE_UID).get());
  await assertFails(unauthDb.collection("lines").get());
  await assertFails(unauthDb.collection("subscribers").get());
  await assertFails(unauthDb.collection("package_groups").get());
});

test("UserProfile: owner can create and update their own profile, non-owner denied", async () => {
  const aliceDb = testEnv.authenticatedContext(ALICE_UID).firestore();
  const bobDb = testEnv.authenticatedContext(BOB_UID).firestore();

  const ts = validNow();
  await assertSucceeds(
    aliceDb.collection("users").doc(ALICE_UID).set({
      userId: ALICE_UID,
      email: "alice@example.com",
      displayName: "أليس",
      phone: "01558812534",
      cashNumber: "01558812534",
      cashOwnerName: "فودافون كاش",
      msgTemplate: "رسالة تذكير",
      currentMonth: "شهر 11/26",
      createdAt: ts,
      updatedAt: ts,
    })
  );

  // Non-owner cannot read or update Alice's profile
  await assertFails(bobDb.collection("users").doc(ALICE_UID).get());
  await assertFails(
    bobDb.collection("users").doc(ALICE_UID).update({
      phone: "01000000000",
      updatedAt: validNow(),
    })
  );

  // Owner can update allowed fields
  await assertSucceeds(
    aliceDb.collection("users").doc(ALICE_UID).update({
      phone: "01012345678",
      updatedAt: validNow(),
    })
  );

  // Shadow field injection fails
  await assertFails(
    aliceDb.collection("users").doc(ALICE_UID).update({
      isAdmin: true,
      updatedAt: validNow(),
    })
  );
});

test("CloudRouterLine & CloudSubscriber: owner CRUD and query alignment", async () => {
  const aliceDb = testEnv.authenticatedContext(ALICE_UID).firestore();
  const bobDb = testEnv.authenticatedContext(BOB_UID).firestore();

  const ts = validNow();
  const lineDocId = `${ALICE_UID}_l1`;
  await assertSucceeds(
    aliceDb.collection("lines").doc(lineDocId).set({
      userId: ALICE_UID,
      lineKey: "l1",
      name: "خط 01288092253",
      quota: 165,
      cost: 1860,
      renewalDay: 1,
      packageGroupId: "pg_gaming",
      createdAt: ts,
      updatedAt: ts,
    })
  );

  const subDocId = `${ALICE_UID}_s1`;
  await assertSucceeds(
    aliceDb.collection("subscribers").doc(subDocId).set({
      userId: ALICE_UID,
      subscriberKey: "s1",
      lineId: "l1",
      name: "حويت",
      phone: "01507995262",
      quota: 20,
      price: 280,
      paid: true,
      renewalDay: 1,
      notes: "",
      reminderEnabled: false,
      labelColor: "none",
      createdAt: ts,
      updatedAt: ts,
    })
  );

  // Query with userId filter succeeds
  await assertSucceeds(
    aliceDb.collection("lines").where("userId", "==", ALICE_UID).get()
  );
  await assertSucceeds(
    aliceDb.collection("subscribers").where("userId", "==", ALICE_UID).get()
  );

  // Query without userId filter fails when another user's doc exists
  await testEnv.withSecurityRulesDisabled(async (context) => {
    await context.firestore().collection("subscribers").doc(`${BOB_UID}_s1`).set({
      userId: BOB_UID,
      subscriberKey: "s1",
      lineId: "l1",
      name: "مشترك بوب",
      phone: "01000000000",
      quota: 20,
      price: 200,
      paid: false,
      renewalDay: 1,
      notes: "",
      reminderEnabled: false,
      labelColor: "none",
      createdAt: validNow(),
      updatedAt: validNow(),
    });
  });

  await assertFails(aliceDb.collection("subscribers").get());
  await assertFails(bobDb.collection("subscribers").doc(subDocId).get());
});
