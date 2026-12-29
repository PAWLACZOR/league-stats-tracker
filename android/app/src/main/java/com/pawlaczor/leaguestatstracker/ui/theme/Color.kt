package com.pawlaczor.leaguestatstracker.ui.theme

import androidx.compose.ui.graphics.Color

val HextechNavyDark = Color(0xFF091428)
val HextechNavySurface = Color(0xFF101F36)
val HextechNavySurfaceVariant = Color(0xFF182C4A)
val HextechOutline = Color(0xFF2B4368)

val HextechGold = Color(0xFFC8AA6E)
val HextechGoldBright = Color(0xFFF0E6D2)
val HextechGoldDark = Color(0xFF785A28)
val HextechCyan = Color(0xFF0AC8B9)

val WinGreen = Color(0xFF2FD187)
val LossRed = Color(0xFFE85D68)

val LightBackground = Color(0xFFF5F7FA)
val LightSurface = Color(0xFFFFFFFF)
val LightSurfaceVariant = Color(0xFFE8EEF5)
val LightOnSurface = Color(0xFF0E1A2B)
val LightOnSurfaceVariant = Color(0xFF4A5D78)
val LightPrimary = Color(0xFF8C6B28)
val LightSecondary = Color(0xFF007F76)

fun tierAccentColor(tier: String): Color = when (tier.uppercase()) {
    "IRON" -> Color(0xFF6B6561)
    "BRONZE" -> Color(0xFFA97142)
    "SILVER" -> Color(0xFF9FB0BC)
    "GOLD" -> Color(0xFFD9A84E)
    "PLATINUM" -> Color(0xFF39A79B)
    "EMERALD" -> Color(0xFF28B978)
    "DIAMOND" -> Color(0xFF5D8BF4)
    "MASTER" -> Color(0xFFB55CE6)
    "GRANDMASTER" -> Color(0xFFE24B5A)
    "CHALLENGER" -> Color(0xFFF4C553)
    else -> HextechGold
}
