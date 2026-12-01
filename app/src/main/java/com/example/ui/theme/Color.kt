package com.example.ui.theme

import android.content.Context
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.compose.ui.graphics.Color

enum class AppColorThemePreset(
    val id: String,
    val titleAr: String,
    val titleEn: String,
    val badgeEmoji: String,
    val previewPrimary: Color,
    val previewSecondary: Color
) {
    OCEAN_SAPPHIRE(
        id = "ocean_sapphire",
        titleAr = "أزرق إنديجو",
        titleEn = "Indigo Blue",
        badgeEmoji = "",
        previewPrimary = Color(0xFF3B5BDB),
        previewSecondary = Color(0xFF4C6EF5)
    ),
    EMERALD_FINTECH(
        id = "emerald_fintech",
        titleAr = "أخضر زمردي",
        titleEn = "Emerald Green",
        badgeEmoji = "",
        previewPrimary = Color(0xFF059669),
        previewSecondary = Color(0xFF10B981)
    ),
    CRIMSON_EXECUTIVE(
        id = "crimson_executive",
        titleAr = "أحمر ياقوتي",
        titleEn = "Crimson Red",
        badgeEmoji = "",
        previewPrimary = Color(0xFFDC2626),
        previewSecondary = Color(0xFFEF4444)
    ),
    ROYAL_AMETHYST(
        id = "royal_amethyst",
        titleAr = "بنفسجي ملكي",
        titleEn = "Royal Purple",
        badgeEmoji = "",
        previewPrimary = Color(0xFF7C3AED),
        previewSecondary = Color(0xFF8B5CF6)
    ),
    CHAMPAGNE_NAVY(
        id = "champagne_navy",
        titleAr = "الذهبي الفاخر",
        titleEn = "Luxury Gold",
        badgeEmoji = "",
        previewPrimary = Color(0xFFD99B1E),
        previewSecondary = Color(0xFFB88224)
    )
}

var currentAppThemePreset by mutableStateOf(AppColorThemePreset.OCEAN_SAPPHIRE)
var isLightThemeMode by mutableStateOf(true)

val PrimaryTextColor: Color
    get() = if (isLightThemeMode) Color(0xFF0F172A) else Color(0xFFFFFFFF)

var PrimaryAccent by mutableStateOf(Color(0xFF3B5BDB))
var PrimaryAccentDark by mutableStateOf(Color(0xFF2B4ACB))
var PrimaryAccentSoft by mutableStateOf(Color(0xFFEEF2FF))

val GoldMetallicLight = Color(0xFFF6DC93)
val GoldMetallicDark = Color(0xFFD9A543)
val GoldBadgeDarkText = Color(0xFF0A0E17)

// Clean Light Card & Elevated Control Surfaces (adaptive for Dark Mode)
val DarkCardSurface: Color
    get() = if (isLightThemeMode) Slate900 else Color(0xFF1A1D26)
val DarkElevatedControl: Color
    get() = if (isLightThemeMode) Slate800 else Color(0xFF252A36)
val StatusDotGreen: Color
    get() = if (isLightThemeMode) Color(0xFF059669) else Color(0xFF10B981)
val StatusDotRed: Color
    get() = if (isLightThemeMode) Color(0xFFDC2626) else Color(0xFFF43F5E)
val StatusDotYellow: Color
    get() = if (isLightThemeMode) Color(0xFFD97706) else Color(0xFFFACC15)

// Clean Light Canvas (#F4F6FB / #FFFFFF) by default
var Slate950 by mutableStateOf(Color(0xFFF4F6FB))
var Slate900 by mutableStateOf(Color(0xFFFFFFFF))
var Slate800 by mutableStateOf(Color(0xFFEAEEF6))
var Slate700 by mutableStateOf(Color(0xFFE2E8F0))
var Slate400 by mutableStateOf(Color(0xFF64748B))
var Slate300 by mutableStateOf(Color(0xFF334155))
var Slate100 by mutableStateOf(Color(0xFF0F172A))

val BankingHairline: Color
    get() = if (isLightThemeMode) Color(0xFFE2E8F0) else Color(0xFF2E364A)

val BankingCardHighlight: Color
    get() = if (isLightThemeMode) PrimaryAccent.copy(alpha = 0.25f) else PrimaryAccent.copy(alpha = 0.45f)

// Primary Brand Accents (Mapped cleanly to Indigo #3B5BDB in Light Mode)
var Gold600 by mutableStateOf(Color(0xFF2B4ACB))
var Gold500 by mutableStateOf(Color(0xFF3B5BDB))
var Gold400 by mutableStateOf(Color(0xFF3B5BDB))
var Gold300 by mutableStateOf(Color(0xFF2B4ACB))
var Gold950 by mutableStateOf(Color(0xFFEEF2FF))

// Secondary Sky-Blue tokens
var Cyan600 by mutableStateOf(Color(0xFF0284C7))
var Cyan500 by mutableStateOf(Color(0xFF0EA5E9))
var Cyan400 by mutableStateOf(Color(0xFF0284C7))
var Cyan300 by mutableStateOf(Color(0xFF0369A1))
var Cyan950 by mutableStateOf(Color(0xFFE0F2FE))

// Crisp Mint-Emerald tokens (Paid status, Collected Cash Flow)
var Emerald600 by mutableStateOf(Color(0xFF059669))
var Emerald500 by mutableStateOf(Color(0xFF10B981))
var Emerald400 by mutableStateOf(Color(0xFF059669))
var Emerald300 by mutableStateOf(Color(0xFF047857))
var Emerald950 by mutableStateOf(Color(0xFFECFDF5))

// Primary Indigo tokens
var Indigo600 by mutableStateOf(Color(0xFF3B5BDB))
var Indigo500 by mutableStateOf(Color(0xFF4C6EF5))
var Indigo400 by mutableStateOf(Color(0xFF3B5BDB))
var Indigo300 by mutableStateOf(Color(0xFF2B4ACB))
var Indigo950 by mutableStateOf(Color(0xFFEEF2FF))

// Warm Amber tokens (Renewal Alerts, Costs)
var Amber500 by mutableStateOf(Color(0xFFD97706))
var Amber400 by mutableStateOf(Color(0xFFB45309))
var Amber300 by mutableStateOf(Color(0xFF92400E))

// Crimson Red tokens (Unpaid / Overdue alerts)
var Rose600 by mutableStateOf(Color(0xFFDC2626))
var Rose500 by mutableStateOf(Color(0xFFEF4444))
var Rose400 by mutableStateOf(Color(0xFFDC2626))
var Rose300 by mutableStateOf(Color(0xFFB91C1C))
var Rose950 by mutableStateOf(Color(0xFFFEF2F2))

var Teal400 by mutableStateOf(Color(0xFF0D9488))
var Teal300 by mutableStateOf(Color(0xFF0F766E))
var Blue400 by mutableStateOf(Color(0xFF3B5BDB))

fun applyAppColorThemePreset(
    preset: AppColorThemePreset,
    context: Context? = null,
    lightMode: Boolean = isLightThemeMode
) {
    currentAppThemePreset = preset
    isLightThemeMode = lightMode
    if (lightMode) {
        // Clean Modern Fintech Light Mode
        Slate950 = Color(0xFFF4F6FB)
        Slate900 = Color(0xFFFFFFFF)
        Slate800 = Color(0xFFEAEEF6)
        Slate700 = Color(0xFFE2E8F0)
        Slate400 = Color(0xFF64748B)
        Slate300 = Color(0xFF334155)
        Slate100 = Color(0xFF0F172A)

        when (preset) {
            AppColorThemePreset.OCEAN_SAPPHIRE -> {
                PrimaryAccent = Color(0xFF3B5BDB)
                PrimaryAccentDark = Color(0xFF2B4ACB)
                PrimaryAccentSoft = Color(0xFFEEF2FF)
            }
            AppColorThemePreset.EMERALD_FINTECH -> {
                PrimaryAccent = Color(0xFF059669)
                PrimaryAccentDark = Color(0xFF047857)
                PrimaryAccentSoft = Color(0xFFECFDF5)
            }
            AppColorThemePreset.CRIMSON_EXECUTIVE -> {
                PrimaryAccent = Color(0xFFDC2626)
                PrimaryAccentDark = Color(0xFFB91C1C)
                PrimaryAccentSoft = Color(0xFFFEF2F2)
            }
            AppColorThemePreset.ROYAL_AMETHYST -> {
                PrimaryAccent = Color(0xFF7C3AED)
                PrimaryAccentDark = Color(0xFF6D28D9)
                PrimaryAccentSoft = Color(0xFFF5F3FF)
            }
            AppColorThemePreset.CHAMPAGNE_NAVY -> {
                PrimaryAccent = Color(0xFFD99B1E)
                PrimaryAccentDark = Color(0xFFB88224)
                PrimaryAccentSoft = Color(0xFFFEF7E6)
            }
        }

        Gold600 = PrimaryAccentDark
        Gold500 = PrimaryAccent
        Gold400 = PrimaryAccent
        Gold300 = PrimaryAccentDark
        Gold950 = PrimaryAccentSoft

        Indigo600 = PrimaryAccent
        Indigo500 = PrimaryAccent
        Indigo400 = PrimaryAccent
        Indigo300 = PrimaryAccentDark
        Indigo950 = PrimaryAccentSoft

        Cyan600 = Color(0xFF0284C7)
        Cyan500 = Color(0xFF0EA5E9)
        Cyan400 = Color(0xFF0284C7)
        Cyan300 = Color(0xFF0369A1)
        Cyan950 = Color(0xFFE0F2FE)

        Emerald600 = Color(0xFF059669)
        Emerald500 = Color(0xFF10B981)
        Emerald400 = Color(0xFF059669)
        Emerald300 = Color(0xFF047857)
        Emerald950 = Color(0xFFECFDF5)

        Amber500 = Color(0xFFD97706)
        Amber400 = Color(0xFFB45309)
        Amber300 = Color(0xFF92400E)

        Rose600 = Color(0xFFDC2626)
        Rose500 = Color(0xFFEF4444)
        Rose400 = Color(0xFFDC2626)
        Rose300 = Color(0xFFB91C1C)
        Rose950 = Color(0xFFFEF2F2)

        Teal400 = Color(0xFF0D9488)
        Teal300 = Color(0xFF0F766E)
        Blue400 = PrimaryAccent
    } else {
        Slate100 = Color(0xFFFFFFFF)
        Emerald600 = Color(0xFF059669)
        Emerald500 = Color(0xFF10B981)
        Emerald400 = Color(0xFF34D399)
        Emerald300 = Color(0xFF6EE7B7)
        Emerald950 = Color(0xFF05291B)

        Amber500 = Color(0xFFF59E0B)
        Amber400 = Color(0xFFFACC15)
        Amber300 = Color(0xFFFEF08A)

        Rose600 = Color(0xFFDC2626)
        Rose500 = Color(0xFFEF4444)
        Rose400 = Color(0xFFFB7185)
        Rose300 = Color(0xFFFDA4AF)
        Rose950 = Color(0xFF2E0D12)

        Teal400 = Color(0xFF2DD4BF)
        Teal300 = Color(0xFF5EEAD4)
        Blue400 = Color(0xFF60A5FA)

        when (preset) {
            AppColorThemePreset.OCEAN_SAPPHIRE -> {
                Slate950 = Color(0xFF0B1020)
                Slate900 = Color(0xFF141B2D)
                Slate800 = Color(0xFF1E2942)
                Slate700 = Color(0xFF314161)
                Slate400 = Color(0xFFCBD5E1)
                Slate300 = Color(0xFFF1F5F9)

                PrimaryAccent = Color(0xFF4C6EF5)
                PrimaryAccentDark = Color(0xFF3B5BDB)
                PrimaryAccentSoft = Color(0xFF19254A)

                Gold600 = Color(0xFF3B5BDB)
                Gold500 = Color(0xFF4C6EF5)
                Gold400 = Color(0xFF748FFC)
                Gold300 = Color(0xFFBAC8FF)
                Gold950 = Color(0xFF19254A)

                Cyan600 = Color(0xFF0D9488)
                Cyan500 = Color(0xFF06B6D4)
                Cyan400 = Color(0xFF22D3EE)
                Cyan300 = Color(0xFF67E8F9)
                Cyan950 = Color(0xFF082B3A)

                Indigo600 = Color(0xFF3B5BDB)
                Indigo500 = Color(0xFF4C6EF5)
                Indigo400 = Color(0xFF748FFC)
                Indigo300 = Color(0xFFBAC8FF)
                Indigo950 = Color(0xFF1A1940)
            }
            AppColorThemePreset.CHAMPAGNE_NAVY -> {
                Slate950 = Color(0xFF0B0F17)
                Slate900 = Color(0xFF141822)
                Slate800 = Color(0xFF222838)
                Slate700 = Color(0xFF333D54)
                Slate400 = Color(0xFFD1D9E6)
                Slate300 = Color(0xFFF1F5F9)

                PrimaryAccent = Color(0xFFE5B95C)
                PrimaryAccentDark = Color(0xFFD9A543)
                PrimaryAccentSoft = Color(0xFF231B0C)

                Gold600 = Color(0xFFD9A543)
                Gold500 = Color(0xFFE8BE60)
                Gold400 = Color(0xFFF0C96D)
                Gold300 = Color(0xFFFAE3A2)
                Gold950 = Color(0xFF231B0C)

                Cyan600 = Color(0xFF0D9488)
                Cyan500 = Color(0xFF10B981)
                Cyan400 = Color(0xFF34D399)
                Cyan300 = Color(0xFF6EE7B7)
                Cyan950 = Color(0xFF1C180E)

                Indigo600 = Color(0xFF4F46E5)
                Indigo500 = Color(0xFF6366F1)
                Indigo400 = Color(0xFF818CF8)
                Indigo300 = Color(0xFFA5B4FC)
                Indigo950 = Color(0xFF1A1940)
            }
            AppColorThemePreset.CRIMSON_EXECUTIVE -> {
                Slate950 = Color(0xFF11070A)
                Slate900 = Color(0xFF211016)
                Slate800 = Color(0xFF321822)
                Slate700 = Color(0xFF4E2937)
                Slate400 = Color(0xFFE2CBD3)
                Slate300 = Color(0xFFFCEEF2)

                PrimaryAccent = Color(0xFFEF4444)
                PrimaryAccentDark = Color(0xFFDC2626)
                PrimaryAccentSoft = Color(0xFF380D14)

                Gold600 = Color(0xFFDC2626)
                Gold500 = Color(0xFFEF4444)
                Gold400 = Color(0xFFFB7185)
                Gold300 = Color(0xFFFDA4AF)
                Gold950 = Color(0xFF380D14)

                Cyan600 = Color(0xFFE11D48)
                Cyan500 = Color(0xFFF43F5E)
                Cyan400 = Color(0xFFFB7185)
                Cyan300 = Color(0xFFFDA4AF)
                Cyan950 = Color(0xFF350916)

                Indigo600 = Color(0xFFEA580C)
                Indigo500 = Color(0xFFF97316)
                Indigo400 = Color(0xFFFB923C)
                Indigo300 = Color(0xFFFDBA74)
                Indigo950 = Color(0xFF361607)
            }
            AppColorThemePreset.ROYAL_AMETHYST -> {
                Slate950 = Color(0xFF0A0817)
                Slate900 = Color(0xFF14112B)
                Slate800 = Color(0xFF221E44)
                Slate700 = Color(0xFF3A346B)
                Slate400 = Color(0xFFCCC8EB)
                Slate300 = Color(0xFFF1EFFD)

                PrimaryAccent = Color(0xFF8B5CF6)
                PrimaryAccentDark = Color(0xFF7C3AED)
                PrimaryAccentSoft = Color(0xFF1F103F)

                Gold600 = Color(0xFF7C3AED)
                Gold500 = Color(0xFF8B5CF6)
                Gold400 = Color(0xFFA78BFA)
                Gold300 = Color(0xFFDDD6FE)
                Gold950 = Color(0xFF1F103F)

                Cyan600 = Color(0xFF0284C7)
                Cyan500 = Color(0xFF0EA5E9)
                Cyan400 = Color(0xFF38BDF8)
                Cyan300 = Color(0xFF7DD3FC)
                Cyan950 = Color(0xFF082438)

                Indigo600 = Color(0xFF9333EA)
                Indigo500 = Color(0xFFA855F7)
                Indigo400 = Color(0xFFC084FC)
                Indigo300 = Color(0xFFE9D5FF)
                Indigo950 = Color(0xFF251042)
            }
            AppColorThemePreset.EMERALD_FINTECH -> {
                Slate950 = Color(0xFF040D0B)
                Slate900 = Color(0xFF0D201B)
                Slate800 = Color(0xFF16342C)
                Slate700 = Color(0xFF275247)
                Slate400 = Color(0xFFC4DFD8)
                Slate300 = Color(0xFFEAF9F4)

                PrimaryAccent = Color(0xFF10B981)
                PrimaryAccentDark = Color(0xFF059669)
                PrimaryAccentSoft = Color(0xFF05271D)

                Gold600 = Color(0xFF059669)
                Gold500 = Color(0xFF10B981)
                Gold400 = Color(0xFF34D399)
                Gold300 = Color(0xFFA7F3D0)
                Gold950 = Color(0xFF05271D)

                Cyan600 = Color(0xFF0284C7)
                Cyan500 = Color(0xFF0EA5E9)
                Cyan400 = Color(0xFF38BDF8)
                Cyan300 = Color(0xFF7DD3FC)
                Cyan950 = Color(0xFF072436)

                Indigo600 = Color(0xFF2563EB)
                Indigo500 = Color(0xFF3B82F6)
                Indigo400 = Color(0xFF60A5FA)
                Indigo300 = Color(0xFF93C5FD)
                Indigo950 = Color(0xFF102042)
            }
        }
    }
    context?.getSharedPreferences("we_gold_ui_theme_prefs", Context.MODE_PRIVATE)
        ?.edit()
        ?.putString("v2_selected_theme_preset", preset.id)
        ?.putBoolean("is_light_mode", lightMode)
        ?.apply()
}

fun toggleLightDarkThemeMode(context: Context) {
    val nextLightMode = !isLightThemeMode
    applyAppColorThemePreset(currentAppThemePreset, context, nextLightMode)
}

fun loadSavedAppColorThemePreset(context: Context) {
    val prefs = context.getSharedPreferences("we_gold_ui_theme_prefs", Context.MODE_PRIVATE)
    val savedId = prefs.getString("v2_selected_theme_preset", AppColorThemePreset.OCEAN_SAPPHIRE.id)
    val savedLightMode = prefs.getBoolean("is_light_mode", true)
    val preset = AppColorThemePreset.entries.find { it.id == savedId }
        ?: AppColorThemePreset.OCEAN_SAPPHIRE
    applyAppColorThemePreset(preset, null, savedLightMode)
}
