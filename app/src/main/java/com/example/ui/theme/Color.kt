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
        titleAr = "أزرق محيطي",
        titleEn = "Ocean Blue",
        badgeEmoji = "🔵",
        previewPrimary = Color(0xFF38BDF8),
        previewSecondary = Color(0xFF6366F1)
    ),
    EMERALD_FINTECH(
        id = "emerald_fintech",
        titleAr = "أخضر زمردي",
        titleEn = "Emerald Green",
        badgeEmoji = "🟢",
        previewPrimary = Color(0xFF34D399),
        previewSecondary = Color(0xFF38BDF8)
    ),
    CRIMSON_EXECUTIVE(
        id = "crimson_executive",
        titleAr = "أحمر ياقوتي",
        titleEn = "Crimson Red",
        badgeEmoji = "🔴",
        previewPrimary = Color(0xFFF43F5E),
        previewSecondary = Color(0xFFFB923C)
    ),
    ROYAL_AMETHYST(
        id = "royal_amethyst",
        titleAr = "بنفسجي ملكي",
        titleEn = "Royal Purple",
        badgeEmoji = "🟣",
        previewPrimary = Color(0xFFA78BFA),
        previewSecondary = Color(0xFF22D3EE)
    ),
    CHAMPAGNE_NAVY(
        id = "champagne_navy",
        titleAr = "الليلي الذهبي الفاخر",
        titleEn = "Midnight & Gold",
        badgeEmoji = "🟡",
        previewPrimary = Color(0xFFE5B95C),
        previewSecondary = Color(0xFF10B981)
    )
}

var currentAppThemePreset by mutableStateOf(AppColorThemePreset.CHAMPAGNE_NAVY)
var isLightThemeMode by mutableStateOf(true)

val PrimaryTextColor: Color
    get() = if (isLightThemeMode) Color(0xFF0F172A) else Color(0xFFFFFFFF)

val GoldMetallicLight = Color(0xFFF6DC93)
val GoldMetallicDark = Color(0xFFD9A543)
val GoldBadgeDarkText = Color(0xFF0A0E17)

// High-Contrast Luxury Dark Card & Inner Control Surfaces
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

// High-Contrast Midnight & Gold (#07090F / #141822) by default
var Slate950 by mutableStateOf(Color(0xFF07090F))
var Slate900 by mutableStateOf(Color(0xFF141822))
var Slate800 by mutableStateOf(Color(0xFF222838))
var Slate700 by mutableStateOf(Color(0xFF333D54))
var Slate400 by mutableStateOf(Color(0xFFD1D9E6))
var Slate300 by mutableStateOf(Color(0xFFF1F5F9))
var Slate100 by mutableStateOf(Color(0xFFFFFFFF))

val BankingHairline: Color
    get() = if (isLightThemeMode) Color(0xFFCBD5E1) else Color(0xFFF0C96D).copy(alpha = 0.30f)

val BankingCardHighlight: Color
    get() = if (isLightThemeMode) Color(0xFFB88224).copy(alpha = 0.35f) else Color(0xFFF0C96D).copy(alpha = 0.40f)

// Primary Brand Accents (Mapped to Luxury Metallic Gold #F0C96D / #FAE3A2 by default)
var Gold600 by mutableStateOf(Color(0xFFD9A543))
var Gold500 by mutableStateOf(Color(0xFFE8BE60))
var Gold400 by mutableStateOf(Color(0xFFF0C96D))
var Gold300 by mutableStateOf(Color(0xFFFAE3A2))
var Gold950 by mutableStateOf(Color(0xFF231B0C))

// Secondary Luminous Aqua-Cyan tokens (Data Quotas, Day 1 Group, Analytics)
var Cyan600 by mutableStateOf(Color(0xFF0D9488))
var Cyan500 by mutableStateOf(Color(0xFF06B6D4))
var Cyan400 by mutableStateOf(Color(0xFF22D3EE))
var Cyan300 by mutableStateOf(Color(0xFF67E8F9))
var Cyan950 by mutableStateOf(Color(0xFF082B3A))

// Crisp Mint-Emerald tokens (Paid status #10B981, Positive Cash Flow)
var Emerald600 by mutableStateOf(Color(0xFF059669))
var Emerald500 by mutableStateOf(Color(0xFF10B981))
var Emerald400 by mutableStateOf(Color(0xFF34D399))
var Emerald300 by mutableStateOf(Color(0xFF6EE7B7))
var Emerald950 by mutableStateOf(Color(0xFF05291B))

// Royal Electric Indigo-Violet tokens (Router Lines, Secondary Badges, Day 16 Group)
var Indigo600 by mutableStateOf(Color(0xFF4F46E5))
var Indigo500 by mutableStateOf(Color(0xFF6366F1))
var Indigo400 by mutableStateOf(Color(0xFF818CF8))
var Indigo300 by mutableStateOf(Color(0xFFA5B4FC))
var Indigo950 by mutableStateOf(Color(0xFF1A1940))

// Warm Champagne-Amber tokens (Postponed, Extra Packages, Expiring Soon Highlights)
var Amber500 by mutableStateOf(Color(0xFFF59E0B))
var Amber400 by mutableStateOf(Color(0xFFFACC15))
var Amber300 by mutableStateOf(Color(0xFFFEF08A))

// Crimson Red tokens (Unpaid / Overdue alerts #EF4444)
var Rose600 by mutableStateOf(Color(0xFFDC2626))
var Rose500 by mutableStateOf(Color(0xFFEF4444))
var Rose400 by mutableStateOf(Color(0xFFFB7185))
var Rose300 by mutableStateOf(Color(0xFFFDA4AF))
var Rose950 by mutableStateOf(Color(0xFF2E0D12))

var Teal400 by mutableStateOf(Color(0xFF2DD4BF))
var Teal300 by mutableStateOf(Color(0xFF5EEAD4))
var Blue400 by mutableStateOf(Color(0xFF60A5FA))

fun applyAppColorThemePreset(
    preset: AppColorThemePreset,
    context: Context? = null,
    lightMode: Boolean = isLightThemeMode
) {
    currentAppThemePreset = preset
    isLightThemeMode = lightMode
    if (lightMode) {
        // Clean Light Mode ("النهاري النظيف")
        Slate950 = Color(0xFFF6F8FB)
        Slate900 = Color(0xFFFFFFFF)
        Slate800 = Color(0xFFF1F5F9)
        Slate700 = Color(0xFFCBD5E1)
        Slate400 = Color(0xFF334155)
        Slate300 = Color(0xFF0F172A)
        Slate100 = Color(0xFF0F172A)

        Gold600 = Color(0xFF9A6B16)
        Gold500 = Color(0xFFB88224)
        Gold400 = Color(0xFFB88224)
        Gold300 = Color(0xFF8C6214)
        Gold950 = Color(0xFFFEF7E6)

        Cyan600 = Color(0xFF0D9488)
        Cyan500 = Color(0xFF0891B2)
        Cyan400 = Color(0xFF0284C7)
        Cyan300 = Color(0xFF0369A1)
        Cyan950 = Color(0xFFE0F2FE)

        Emerald600 = Color(0xFF059669)
        Emerald500 = Color(0xFF10B981)
        Emerald400 = Color(0xFF059669)
        Emerald300 = Color(0xFF047857)
        Emerald950 = Color(0xFFD1FAE5)

        Rose600 = Color(0xFFDC2626)
        Rose500 = Color(0xFFEF4444)
        Rose400 = Color(0xFFDC2626)
        Rose300 = Color(0xFFB91C1C)
        Rose950 = Color(0xFFFEE2E2)
    } else {
        Slate100 = Color(0xFFFFFFFF)
        Emerald600 = Color(0xFF059669)
        Emerald500 = Color(0xFF10B981)
        Emerald400 = Color(0xFF34D399)
        Emerald300 = Color(0xFF6EE7B7)
        Emerald950 = Color(0xFF05291B)

        Rose600 = Color(0xFFDC2626)
        Rose500 = Color(0xFFEF4444)
        Rose400 = Color(0xFFFB7185)
        Rose300 = Color(0xFFFDA4AF)
        Rose950 = Color(0xFF2E0D12)

        when (preset) {
            AppColorThemePreset.CHAMPAGNE_NAVY -> {
                Slate950 = Color(0xFF07090F)
                Slate900 = Color(0xFF141822)
                Slate800 = Color(0xFF222838)
                Slate700 = Color(0xFF333D54)
                Slate400 = Color(0xFFD1D9E6)
                Slate300 = Color(0xFFF1F5F9)

                Gold600 = Color(0xFFD9A543)
                Gold500 = Color(0xFFE8BE60)
                Gold400 = Color(0xFFF0C96D)
                Gold300 = Color(0xFFFAE3A2)
                Gold950 = Color(0xFF231B0C)

                Cyan600 = Color(0xFF0D9488)
                Cyan500 = Color(0xFF10B981)
                Cyan400 = Color(0xFFF0C96D)
                Cyan300 = Color(0xFFFAE3A2)
                Cyan950 = Color(0xFF1C180E)

                Indigo600 = Color(0xFF4F46E5)
                Indigo500 = Color(0xFF6366F1)
                Indigo400 = Color(0xFF818CF8)
                Indigo300 = Color(0xFFA5B4FC)
                Indigo950 = Color(0xFF1A1940)
            }
            AppColorThemePreset.OCEAN_SAPPHIRE -> {
                Slate950 = Color(0xFF060A13)
                Slate900 = Color(0xFF11192C)
                Slate800 = Color(0xFF1C2740)
                Slate700 = Color(0xFF314161)
                Slate400 = Color(0xFFCBD5E1)
                Slate300 = Color(0xFFF1F5F9)

                Gold600 = Color(0xFF0284C7)
                Gold500 = Color(0xFF0EA5E9)
                Gold400 = Color(0xFF38BDF8)
                Gold300 = Color(0xFF7DD3FC)
                Gold950 = Color(0xFF08253B)

                Cyan600 = Color(0xFF0D9488)
                Cyan500 = Color(0xFF06B6D4)
                Cyan400 = Color(0xFF22D3EE)
                Cyan300 = Color(0xFF67E8F9)
                Cyan950 = Color(0xFF082B3A)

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
                Slate950 = Color(0xFF070612)
                Slate900 = Color(0xFF14112B)
                Slate800 = Color(0xFF221E44)
                Slate700 = Color(0xFF3A346B)
                Slate400 = Color(0xFFCCC8EB)
                Slate300 = Color(0xFFF1EFFD)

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
    val savedId = prefs.getString("v2_selected_theme_preset", AppColorThemePreset.CHAMPAGNE_NAVY.id)
    val savedLightMode = prefs.getBoolean("is_light_mode", false)
    val preset = AppColorThemePreset.entries.find { it.id == savedId }
        ?: AppColorThemePreset.CHAMPAGNE_NAVY
    applyAppColorThemePreset(preset, null, savedLightMode)
}
