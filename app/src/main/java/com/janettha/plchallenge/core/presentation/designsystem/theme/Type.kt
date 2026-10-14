package com.janettha.plchallenge.core.presentation.designsystem.theme

import androidx.compose.material3.Typography
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.googlefonts.Font
import androidx.compose.ui.text.googlefonts.GoogleFont
import androidx.compose.ui.unit.sp
import com.janettha.plchallenge.R

// Set of Material typography styles to start with
/*val provider = GoogleFont.Provider(
    providerAuthority = "com.google.android.gms.fonts",
    providerPackage = "com.google.android.gms",
    certificates = R.array.com_google_android_gms_fonts_certs
)

val DMSansFontFamily = FontFamily(
    Font(googleFont = GoogleFont("DM Sans"), fontProvider = provider, weight = FontWeight.Normal),
    Font(googleFont = GoogleFont("DM Sans"), fontProvider = provider, weight = FontWeight.Medium),
    Font(googleFont = GoogleFont("DM Sans"), fontProvider = provider, weight = FontWeight.Bold)
)*/

/*val fontFamily = FontFamily(
    Font(googleFont = GoogleFont("DM Sans"), fontProvider = provider)
)*/

/*val Inter = FontFamily(
    androidx.compose.ui.text.font.Font(
        resId = R.font.inter_regular,
        weight = FontWeight.Normal
    ),
    androidx.compose.ui.text.font.Font(
        resId = R.font.inter_semibold,
        weight = FontWeight.SemiBold
    ),
    androidx.compose.ui.text.font.Font(
        resId = R.font.inter_medium,
        weight = FontWeight.Medium
    ),
)*/

val DMSansFontFamily = FontFamily(
    Font(R.font.dm_sans_regular, FontWeight.Normal),
    Font(R.font.dm_sans_bold, FontWeight.Bold),
    Font(R.font.dm_sans_semi_bold, FontWeight.SemiBold),
    Font(R.font.dm_sans_medium, FontWeight.Medium)
)

val Typography = Typography(
    labelSmall = TextStyle(
        fontFamily = DMSansFontFamily,
        fontWeight = FontWeight.Normal,
        fontSize = 12.sp,
        lineHeight = 130.sp,
        letterSpacing = 0.sp,
        color = onSurfaceVariant
    ),
    headlineMedium = TextStyle(
        fontFamily = DMSansFontFamily,
        fontWeight = FontWeight.SemiBold,
        fontSize = 16.sp,
        lineHeight = 130.sp,
        letterSpacing = 0.sp,
        color = onSurface
    ),
    titleLarge = TextStyle(
        fontFamily = DMSansFontFamily,
        fontWeight = FontWeight.SemiBold,
        fontSize = 22.sp,
        lineHeight = 120.sp,
        letterSpacing = 0.sp,
        color = onSurface,
    ),
    bodySmall = TextStyle(
        fontFamily = DMSansFontFamily,
        fontWeight = FontWeight.Normal,
        fontSize = 14.sp,
        lineHeight = 140.sp,
        letterSpacing = 0.sp,
        color = onSurfaceVariant,
    ),
)