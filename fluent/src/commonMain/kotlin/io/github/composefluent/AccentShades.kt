package io.github.composefluent

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.toArgb
import kotlin.math.abs
import kotlin.math.floor
import kotlin.math.pow

/**
 * Named Fluent accents, for example `Color.Fluent.Sand`.
 *
 * Each color is derived from the same native preset entry used by [generateShades];
 * no separate RGB table is maintained. Names are stable local identifiers, not
 * localized Windows Settings labels. Import `io.github.composefluent.Fluent` at call sites.
 */
val Color.Companion.Fluent: FluentAccentColors
    get() = FluentAccentColors

/**
 * The 48 named base colors from the native preset table.
 *
 * Pass these ordinary opaque Compose colors to [generateShades] for their stored
 * palettes. Properties read the preset bases rather than repeating RGB literals,
 * so named colors and palette lookup stay aligned.
 */
object FluentAccentColors {
    val Gold = FluentAccentShades.Gold.base
    val CoralRed = FluentAccentShades.CoralRed.base
    val Blue = FluentAccentShades.Blue.base
    val CyanBlue = FluentAccentShades.CyanBlue.base
    val Taupe = FluentAccentShades.Taupe.base
    val Gray = FluentAccentShades.Gray.base
    val Orange = FluentAccentShades.Orange.base
    val Red = FluentAccentShades.Red.base
    val NavyBlue = FluentAccentShades.NavyBlue.base
    val SteelTeal = FluentAccentShades.SteelTeal.base
    val DarkTaupe = FluentAccentShades.DarkTaupe.base
    val Charcoal = FluentAccentShades.Charcoal.base
    val Tangerine = FluentAccentShades.Tangerine.base
    val Rose = FluentAccentShades.Rose.base
    val Lavender = FluentAccentShades.Lavender.base
    val Cyan = FluentAccentShades.Cyan.base
    val BlueGray = FluentAccentShades.BlueGray.base
    val SlateTeal = FluentAccentShades.SlateTeal.base
    val BurntOrange = FluentAccentShades.BurntOrange.base
    val Crimson = FluentAccentShades.Crimson.base
    val Iris = FluentAccentShades.Iris.base
    val Teal = FluentAccentShades.Teal.base
    val SlateBlue = FluentAccentShades.SlateBlue.base
    val Slate = FluentAccentShades.Slate.base
    val Rust = FluentAccentShades.Rust.base
    val Magenta = FluentAccentShades.Magenta.base
    val Violet = FluentAccentShades.Violet.base
    val Mint = FluentAccentShades.Mint.base
    val Sage = FluentAccentShades.Sage.base
    val SageGreen = FluentAccentShades.SageGreen.base
    val Coral = FluentAccentShades.Coral.base
    val Raspberry = FluentAccentShades.Raspberry.base
    val Purple = FluentAccentShades.Purple.base
    val DarkTeal = FluentAccentShades.DarkTeal.base
    val DarkSage = FluentAccentShades.DarkSage.base
    val GrayGreen = FluentAccentShades.GrayGreen.base
    val DarkRed = FluentAccentShades.DarkRed.base
    val Orchid = FluentAccentShades.Orchid.base
    val LightPurple = FluentAccentShades.LightPurple.base
    val Emerald = FluentAccentShades.Emerald.base
    val LeafGreen = FluentAccentShades.LeafGreen.base
    val OliveGold = FluentAccentShades.OliveGold.base
    val Salmon = FluentAccentShades.Salmon.base
    val Plum = FluentAccentShades.Plum.base
    val DeepPurple = FluentAccentShades.DeepPurple.base
    val Green = FluentAccentShades.Green.base
    val ForestGreen = FluentAccentShades.ForestGreen.base
    val Sand = FluentAccentShades.Sand.base
}


/**
 * The 48 ready-to-use Shades values from the native Windows preset table.
 * Each value is constructed once and shared by the RGB lookup and Color.Fluent.
 * Fields retain the native colors by shade name; the unused eighth slot is omitted.
 */
private object FluentAccentShades {
    val Gold = Shades(
        base = Color(0xFFFFB900),
        light1 = Color(0xFFFFC20D),
        light2 = Color(0xFFFFD52A),
        light3 = Color(0xFFFFE845),
        dark1 = Color(0xFFE19D00),
        dark2 = Color(0xFF9B5D00),
        dark3 = Color(0xFF5C2100),
    )
    val CoralRed = Shades(
        base = Color(0xFFE74856),
        light1 = Color(0xFFEB5C68),
        light2 = Color(0xFFF38A91),
        light3 = Color(0xFFFBB4B7),
        dark1 = Color(0xFFE32938),
        dark2 = Color(0xFFA6161E),
        dark3 = Color(0xFF650D0F),
    )
    val Blue = Shades(
        base = Color(0xFF0078D4),
        light1 = Color(0xFF0091F8),
        light2 = Color(0xFF4CC2FF),
        light3 = Color(0xFF99EBFF),
        dark1 = Color(0xFF0067C0),
        dark2 = Color(0xFF003E92),
        dark3 = Color(0xFF001A68),
    )
    val CyanBlue = Shades(
        base = Color(0xFF0099BC),
        light1 = Color(0xFF00B8DF),
        light2 = Color(0xFF30E5FF),
        light3 = Color(0xFF7AF7FF),
        dark1 = Color(0xFF0085A6),
        dark2 = Color(0xFF005573),
        dark3 = Color(0xFF002A45),
    )
    val Taupe = Shades(
        base = Color(0xFF7A7574),
        light1 = Color(0xFF8E8988),
        light2 = Color(0xFFBDB9B8),
        light3 = Color(0xFFE7E5E4),
        dark1 = Color(0xFF696363),
        dark2 = Color(0xFF403B3A),
        dark3 = Color(0xFF1B1515),
    )
    val Gray = Shades(
        base = Color(0xFF767676),
        light1 = Color(0xFF8B8B8B),
        light2 = Color(0xFFBBBBBA),
        light3 = Color(0xFFE6E6E6),
        dark1 = Color(0xFF646464),
        dark2 = Color(0xFF3B3B3B),
        dark3 = Color(0xFF151515),
    )
    val Orange = Shades(
        base = Color(0xFFFF8C00),
        light1 = Color(0xFFFF9910),
        light2 = Color(0xFFFFB634),
        light3 = Color(0xFFFFD155),
        dark1 = Color(0xFFE37700),
        dark2 = Color(0xFFA14600),
        dark3 = Color(0xFF651900),
    )
    val Red = Shades(
        base = Color(0xFFE81123),
        light1 = Color(0xFFEF2733),
        light2 = Color(0xFFF46762),
        light3 = Color(0xFFFB9D8B),
        dark1 = Color(0xFFD20E1E),
        dark2 = Color(0xFF9E0912),
        dark3 = Color(0xFF6F0306),
    )
    val NavyBlue = Shades(
        base = Color(0xFF0063B1),
        light1 = Color(0xFF007FDC),
        light2 = Color(0xFF40BDFF),
        light3 = Color(0xFF9CEBFF),
        dark1 = Color(0xFF0055A1),
        dark2 = Color(0xFF00337C),
        dark3 = Color(0xFF00145A),
    )
    val SteelTeal = Shades(
        base = Color(0xFF2D7D9A),
        light1 = Color(0xFF3598B7),
        light2 = Color(0xFF6FC4D5),
        light3 = Color(0xFFA7E8ED),
        dark1 = Color(0xFF266C88),
        dark2 = Color(0xFF17455F),
        dark3 = Color(0xFF08213A),
    )
    val DarkTaupe = Shades(
        base = Color(0xFF5D5A58),
        light1 = Color(0xFF767370),
        light2 = Color(0xFFAEACAA),
        light3 = Color(0xFFE2E1DE),
        dark1 = Color(0xFF504D4B),
        dark2 = Color(0xFF302D2C),
        dark3 = Color(0xFF141010),
    )
    val Charcoal = Shades(
        base = Color(0xFF4C4A48),
        light1 = Color(0xFF686562),
        light2 = Color(0xFFA6A5A1),
        light3 = Color(0xFFDFDEDC),
        dark1 = Color(0xFF413F3D),
        dark2 = Color(0xFF272524),
        dark3 = Color(0xFF100D0D),
    )
    val Tangerine = Shades(
        base = Color(0xFFF7630C),
        light1 = Color(0xFFF8741D),
        light2 = Color(0xFFFB9A44),
        light3 = Color(0xFFFEBD68),
        dark1 = Color(0xFFE05307),
        dark2 = Color(0xFFA13105),
        dark3 = Color(0xFF691202),
    )
    val Rose = Shades(
        base = Color(0xFFEA005E),
        light1 = Color(0xFFFF0A6F),
        light2 = Color(0xFFFF529F),
        light3 = Color(0xFFFF95CA),
        dark1 = Color(0xFFD30050),
        dark2 = Color(0xFF9E002F),
        dark3 = Color(0xFF6D0011),
    )
    val Lavender = Shades(
        base = Color(0xFF8E8CD8),
        light1 = Color(0xFF9F9CDE),
        light2 = Color(0xFFC5C1EC),
        light3 = Color(0xFFE8E3F8),
        dark1 = Color(0xFF6D6BCD),
        dark2 = Color(0xFF36349B),
        dark3 = Color(0xFF1A1956),
    )
    val Cyan = Shades(
        base = Color(0xFF00B7C3),
        light1 = Color(0xFF00D5E1),
        light2 = Color(0xFF29F7FF),
        light3 = Color(0xFF69FCFF),
        dark1 = Color(0xFF009FAA),
        dark2 = Color(0xFF006770),
        dark3 = Color(0xFF00343B),
    )
    val BlueGray = Shades(
        base = Color(0xFF68768A),
        light1 = Color(0xFF7C8A9C),
        light2 = Color(0xFFADBBC5),
        light3 = Color(0xFFD9E6EA),
        dark1 = Color(0xFF586579),
        dark2 = Color(0xFF343C51),
        dark3 = Color(0xFF13172D),
    )
    val SlateTeal = Shades(
        base = Color(0xFF69797E),
        light1 = Color(0xFF7C8E92),
        light2 = Color(0xFFADBCBF),
        light3 = Color(0xFFD8E7E8),
        dark1 = Color(0xFF59676D),
        dark2 = Color(0xFF353F45),
        dark3 = Color(0xFF131920),
    )
    val BurntOrange = Shades(
        base = Color(0xFFCA5010),
        light1 = Color(0xFFE46012),
        light2 = Color(0xFFF09346),
        light3 = Color(0xFFF5C07C),
        dark1 = Color(0xFFB6440E),
        dark2 = Color(0xFF872808),
        dark3 = Color(0xFF5C0E03),
    )
    val Crimson = Shades(
        base = Color(0xFFC30052),
        light1 = Color(0xFFEA0065),
        light2 = Color(0xFFFF459D),
        light3 = Color(0xFFFF97D1),
        dark1 = Color(0xFFB10046),
        dark2 = Color(0xFF860029),
        dark3 = Color(0xFF5F000F),
    )
    val Iris = Shades(
        base = Color(0xFF6B69D6),
        light1 = Color(0xFF817DDC),
        light2 = Color(0xFFB5ADEB),
        light3 = Color(0xFFE4D8F8),
        dark1 = Color(0xFF4F4DCE),
        dark2 = Color(0xFF2C2B9E),
        dark3 = Color(0xFF13136A),
    )
    val Teal = Shades(
        base = Color(0xFF038387),
        light1 = Color(0xFF04ADB2),
        light2 = Color(0xFF21F6FA),
        light3 = Color(0xFF7CFBFC),
        dark1 = Color(0xFF037276),
        dark2 = Color(0xFF024B4E),
        dark3 = Color(0xFF01282A),
    )
    val SlateBlue = Shades(
        base = Color(0xFF515C6B),
        light1 = Color(0xFF657486),
        light2 = Color(0xFFA0AEB7),
        light3 = Color(0xFFD7E2E4),
        dark1 = Color(0xFF454E5E),
        dark2 = Color(0xFF292F40),
        dark3 = Color(0xFF0F1224),
    )
    val Slate = Shades(
        base = Color(0xFF4A5459),
        light1 = Color(0xFF616F75),
        light2 = Color(0xFF9EABAE),
        light3 = Color(0xFFD6E0E1),
        dark1 = Color(0xFF3F484D),
        dark2 = Color(0xFF252B32),
        dark3 = Color(0xFF0D1118),
    )
    val Rust = Shades(
        base = Color(0xFFDA3B01),
        light1 = Color(0xFFF44801),
        light2 = Color(0xFFFE7E34),
        light3 = Color(0xFFFEB16C),
        dark1 = Color(0xFFC53201),
        dark2 = Color(0xFF931E01),
        dark3 = Color(0xFF660B00),
    )
    val Magenta = Shades(
        base = Color(0xFFE3008C),
        light1 = Color(0xFFFF04A4),
        light2 = Color(0xFFFF4FCB),
        light3 = Color(0xFFFF94EE),
        dark1 = Color(0xFFCD007B),
        dark2 = Color(0xFF990053),
        dark3 = Color(0xFF69002E),
    )
    val Violet = Shades(
        base = Color(0xFF8764B8),
        light1 = Color(0xFF9979C3),
        light2 = Color(0xFFC3A8DC),
        light3 = Color(0xFFE9D4F2),
        dark1 = Color(0xFF744FAC),
        dark2 = Color(0xFF4B3279),
        dark3 = Color(0xFF241251),
    )
    val Mint = Shades(
        base = Color(0xFF00B294),
        light1 = Color(0xFF00D3B1),
        light2 = Color(0xFF21FFE0),
        light3 = Color(0xFF67FFEE),
        dark1 = Color(0xFF009B7E),
        dark2 = Color(0xFF00664A),
        dark3 = Color(0xFF00361B),
    )
    val Sage = Shades(
        base = Color(0xFF567C73),
        light1 = Color(0xFF66948A),
        light2 = Color(0xFF9ABEB8),
        light3 = Color(0xFFC5E7E4),
        dark1 = Color(0xFF496B62),
        dark2 = Color(0xFF2B443A),
        dark3 = Color(0xFF0F2015),
    )
    val SageGreen = Shades(
        base = Color(0xFF647C64),
        light1 = Color(0xFF779177),
        light2 = Color(0xFFA8BEA7),
        light3 = Color(0xFFD3E7D2),
        dark1 = Color(0xFF556B55),
        dark2 = Color(0xFF324332),
        dark3 = Color(0xFF121E12),
    )
    val Coral = Shades(
        base = Color(0xFFEF6950),
        light1 = Color(0xFFF1795F),
        light2 = Color(0xFFF7A083),
        light3 = Color(0xFFFCC2A3),
        dark1 = Color(0xFFEC492D),
        dark2 = Color(0xFFB12210),
        dark3 = Color(0xFF670E09),
    )
    val Raspberry = Shades(
        base = Color(0xFFBF0077),
        light1 = Color(0xFFE60094),
        light2 = Color(0xFFFF43C8),
        light3 = Color(0xFFFF97EE),
        dark1 = Color(0xFFAD0069),
        dark2 = Color(0xFF830048),
        dark3 = Color(0xFF5C0029),
    )
    val Purple = Shades(
        base = Color(0xFF744DA9),
        light1 = Color(0xFF8963B8),
        light2 = Color(0xFFBA9CD4),
        light3 = Color(0xFFE6CEF0),
        dark1 = Color(0xFF654199),
        dark2 = Color(0xFF402775),
        dark3 = Color(0xFF1F0E54),
    )
    val DarkTeal = Shades(
        base = Color(0xFF018574),
        light1 = Color(0xFF01B09C),
        light2 = Color(0xFF1AFDE9),
        light3 = Color(0xFF77FEF7),
        dark1 = Color(0xFF017463),
        dark2 = Color(0xFF014E3A),
        dark3 = Color(0xFF002A15),
    )
    val DarkSage = Shades(
        base = Color(0xFF486860),
        light1 = Color(0xFF5B837A),
        light2 = Color(0xFF94B5AF),
        light3 = Color(0xFFC7E4E1),
        dark1 = Color(0xFF3D5A52),
        dark2 = Color(0xFF243930),
        dark3 = Color(0xFF0D1B11),
    )
    val GrayGreen = Shades(
        base = Color(0xFF525E54),
        light1 = Color(0xFF69786B),
        light2 = Color(0xFFA3AFA5),
        light3 = Color(0xFFD7E2D9),
        dark1 = Color(0xFF465147),
        dark2 = Color(0xFF29312A),
        dark3 = Color(0xFF0F150F),
    )
    val DarkRed = Shades(
        base = Color(0xFFD13438),
        light1 = Color(0xFFD84B4C),
        light2 = Color(0xFFE8807A),
        light3 = Color(0xFFF7B1A5),
        dark1 = Color(0xFFBE2B2E),
        dark2 = Color(0xFF8D1A1C),
        dark3 = Color(0xFF61090A),
    )
    val Orchid = Shades(
        base = Color(0xFFC239B3),
        light1 = Color(0xFFCB4FBF),
        light2 = Color(0xFFE183D9),
        light3 = Color(0xFFF4B2F1),
        dark1 = Color(0xFFAE30A0),
        dark2 = Color(0xFF7F1D75),
        dark3 = Color(0xFF540A4D),
    )
    val LightPurple = Shades(
        base = Color(0xFFB146C2),
        light1 = Color(0xFFBD5BCB),
        light2 = Color(0xFFD88DE1),
        light3 = Color(0xFFF1BBF4),
        dark1 = Color(0xFF9E3AB0),
        dark2 = Color(0xFF6F2382),
        dark3 = Color(0xFF460D5A),
    )
    val Emerald = Shades(
        base = Color(0xFF00CC6A),
        light1 = Color(0xFF00E775),
        light2 = Color(0xFF26FF8E),
        light3 = Color(0xFF5FFFA5),
        dark1 = Color(0xFF00B25A),
        dark2 = Color(0xFF007635),
        dark3 = Color(0xFF003F13),
    )
    val LeafGreen = Shades(
        base = Color(0xFF498205),
        light1 = Color(0xFF61A907),
        light2 = Color(0xFF99F618),
        light3 = Color(0xFFC1F96C),
        dark1 = Color(0xFF3E7204),
        dark2 = Color(0xFF254B03),
        dark3 = Color(0xFF0D2801),
    )
    val OliveGold = Shades(
        base = Color(0xFF847545),
        light1 = Color(0xFF9D8D52),
        light2 = Color(0xFFC2B986),
        light3 = Color(0xFFE9E5B0),
        dark1 = Color(0xFF74633B),
        dark2 = Color(0xFF4E3B23),
        dark3 = Color(0xFF2B150C),
    )
    val Salmon = Shades(
        base = Color(0xFFFF4343),
        light1 = Color(0xFFFF5653),
        light2 = Color(0xFFFF8279),
        light3 = Color(0xFFFFAB9B),
        dark1 = Color(0xFFFF1F1F),
        dark2 = Color(0xFFC90000),
        dark3 = Color(0xFF7C0000),
    )
    val Plum = Shades(
        base = Color(0xFF9A0089),
        light1 = Color(0xFFC800B3),
        light2 = Color(0xFFFF35EE),
        light3 = Color(0xFFFF97FA),
        dark1 = Color(0xFF8C007C),
        dark2 = Color(0xFF6B005E),
        dark3 = Color(0xFF4C0042),
    )
    val DeepPurple = Shades(
        base = Color(0xFF881798),
        light1 = Color(0xFFAB1DBE),
        light2 = Color(0xFFD95BE6),
        light3 = Color(0xFFEFACF2),
        dark1 = Color(0xFF7B148B),
        dark2 = Color(0xFF5B0C6D),
        dark3 = Color(0xFF3F0451),
    )
    val Green = Shades(
        base = Color(0xFF10893E),
        light1 = Color(0xFF14AE4C),
        light2 = Color(0xFF3AE872),
        light3 = Color(0xFF89F1A5),
        dark1 = Color(0xFF0E7835),
        dark2 = Color(0xFF08521F),
        dark3 = Color(0xFF032E0B),
    )
    val ForestGreen = Shades(
        base = Color(0xFF107C10),
        light1 = Color(0xFF19A115),
        light2 = Color(0xFF45E532),
        light3 = Color(0xFF95EF81),
        dark1 = Color(0xFF0E6D0E),
        dark2 = Color(0xFF084B08),
        dark3 = Color(0xFF032B03),
    )
    val Sand = Shades(
        base = Color(0xFF7E735F),
        light1 = Color(0xFF948971),
        light2 = Color(0xFFBFB8A3),
        light3 = Color(0xFFE8E5CE),
        dark1 = Color(0xFF6D6251),
        dark2 = Color(0xFF473A30),
        dark3 = Color(0xFF241511),
    )

    private val byRgb = listOf(
        Gold, CoralRed, Blue, CyanBlue, Taupe, Gray,
        Orange, Red, NavyBlue, SteelTeal, DarkTaupe, Charcoal,
        Tangerine, Rose, Lavender, Cyan, BlueGray, SlateTeal,
        BurntOrange, Crimson, Iris, Teal, SlateBlue, Slate,
        Rust, Magenta, Violet, Mint, Sage, SageGreen,
        Coral, Raspberry, Purple, DarkTeal, DarkSage, GrayGreen,
        DarkRed, Orchid, LightPurple, Emerald, LeafGreen, OliveGold,
        Salmon, Plum, DeepPurple, Green, ForestGreen, Sand,
    ).associateBy { it.base.toArgb() and 0xFFFFFF }

    /** Returns the stored Shades instance for an exact RGB match, ignoring alpha. */
    fun fromRgb(rgb: Int): Shades? = byRgb[rgb and 0xFFFFFF]

}

//region Color Math

/**
 * Implementation and native data behind the small file-level API above.
 *
 * Provenance: Windows 11 build 26300, uxtheme.dll SHA-256
 * E5087142F87989C7430D82A65616817A2515A79FA582549BA48A1DD6AC1B7200.
 * Formulas, constants and operation order were verified against native Windows
 * generation through a C# interop probe, with preset data checked separately.
 * Validation covered 36,376 input records: 30,000 seeded random RGB values plus
 * RGB/HSL slices, grayscale, near-neutral inputs and preset/reference checks.
 * The Kotlin port matched 36,374 manual-mode palettes exactly; the other two each
 * differed in a single 8-bit channel by one unit. Regression tests retain all 48
 * presets and 273 native samples through the file-level API.
 *
 * Keep native rounded matrices, Float/Double choices and intermediate byte conversion:
 * replacing them with more precise color transforms changes the resulting palette.
 */
internal object AccentShadeGenerator {
    /**
     * Manual-mode dispatch order: exact preset first, then HSL fallback or Lab.
     * The HSL thresholds use 32-bit floats and strict comparisons: a color at
     * L=0.25 or 0.75 stays on the Lab path when S is at least 0.15.
     * Masking alpha also makes transparent inputs match the same opaque preset.
     */
    fun generate(accent: Color): Shades {
        if (accent == Color.Unspecified) return FluentAccentShades.Blue

        val color = accent.toArgb() and 0xFFFFFF
        FluentAccentShades.fromRgb(color)?.let { return it }
        val input = Rgb(color)
        val hsl = input.toFloatHsl()
        return if (hsl.l < 0.25f || 1.0 - hsl.l < 0.25 || hsl.s < 0.15f) {
            legacyPalette(hsl)
        } else {
            labPalette(input)
        }
    }

    /** Unpacks an encoded RGB value as an opaque Compose color. */
    private fun rgbColor(rgb: Int): Color = Color(rgb or 0xFF000000.toInt())

    /** Encoded sRGB byte channels, not linear-light components. */
    private data class Rgb(val r: Int, val g: Int, val b: Int) {
        constructor(rgb: Int) : this(rgb shr 16 and 255, rgb shr 8 and 255, rgb and 255)

        val color: Color get() = rgbColor((r shl 16) or (g shl 8) or b)

        /**
         * Decode sRGB gamma, multiply by Windows' rounded RGB-to-XYZ matrix, then
         * convert XYZ to CIELAB against D65 (Xn=95.047, Yn=100, Zn=108.883).
         * L* is perceptual lightness; it is distinct from both XYZ Y and HSL lightness.
         */
        fun toLab(): Lab {
            fun linear(channel: Int): Double {
                val v = channel / 255.0
                return if (v > 0.04045) ((v + 0.055) / 1.055).pow(2.4) else v / 12.92
            }
            fun labComponent(v: Double): Double =
                if (v > 0.008856) v.pow(1.0 / 3.0) else 7.787 * v + 16.0 / 116.0

            val r = linear(r)
            val g = linear(g)
            val b = linear(b)
            val x = labComponent((0.4124 * r + 0.3576 * g + 0.1805 * b) / 0.95047)
            val y = labComponent(0.2126 * r + 0.7152 * g + 0.0722 * b)
            val z = labComponent((0.0193 * r + 0.1192 * g + 0.9505 * b) / 1.08883)
            return Lab(116 * y - 16, 500 * (x - y), 200 * (y - z))
        }

        /** Double-precision HSL for the saturation floor after RGB mixing; H is in turns. */
        fun toHsl(): Hsl {
            val r = r / 255.0
            val g = g / 255.0
            val b = b / 255.0
            val hi = maxOf(r, g, b)
            val lo = minOf(r, g, b)
            val l = (lo + hi) * 0.5
            if (hi == lo) return Hsl(0.0, 0.0, l)
            val delta = hi - lo
            val s = delta / if (l > 0.5) (2 - hi - lo) else (lo + hi)
            val h = when (hi) {
                r -> ((g - b) / delta + if (b > g) 6 else 0) / 6
                g -> ((b - r) / delta + 2) / 6
                else -> ((r - g) / delta + 4) / 6
            }
            return Hsl(h, s, l)
        }

        /**
         * Native float32 HSL conversion used for dispatch and the legacy branch.
         * Keep this separate from [toHsl]: rounding near S=0.15 can select another branch.
         */
        fun toFloatHsl(): FloatHsl {
            val r = r / 255f
            val g = g / 255f
            val b = b / 255f
            val hi = maxOf(r, g, b)
            val lo = minOf(r, g, b)
            val total = hi + lo
            val l = total * 0.5f
            val delta = hi - lo
            if (abs(delta) < FLOAT_EPSILON) return FloatHsl(0f, 0f, l)
            val s = delta / if (l <= 0.5f) total else (2f - total)
            val rr = ((hi - r) * (1f / 6f)) / delta
            val gg = ((hi - g) * (1f / 6f)) / delta
            val bb = ((hi - b) * (1f / 6f)) / delta
            var h = when {
                abs(r - hi) < FLOAT_EPSILON -> bb - gg
                abs(g - hi) < FLOAT_EPSILON -> (rr + 1f / 3f) - bb
                else -> (gg + 2f / 3f) - rr
            }
            if (h < 0f) h += 1f
            if (h > 1f) h -= 1f
            return FloatHsl(h, s, l)
        }
    }

    private data class Lab(val l: Double, val a: Double, val b: Double) {
        /** Inverse Lab/XYZ/sRGB transform; clip gamut and round channels to nearest byte. */
        fun toRgb(): Rgb {
            fun xyz(v: Double): Double =
                if (v > 6.0 / 29.0) v.pow(3.0) else (v - 16.0 / 116.0) / 7.787
            fun channel(v: Double): Int {
                val encoded = if (v > 0.0031308) 1.055 * v.pow(1.0 / 2.4) - 0.055 else 12.92 * v
                return roundedChannel(255 * encoded.coerceIn(0.0, 1.0))
            }
            val fy = (l + 16) / 116
            val x = xyz(fy + a / 500) * 0.95047
            val y = xyz(fy)
            val z = xyz(fy - b / 200) * 1.08883
            return Rgb(
                channel(3.2406 * x - 1.5372 * y - 0.4986 * z),
                channel(-0.9689 * x + 1.8758 * y + 0.0415 * z),
                channel(0.0557 * x - 0.204 * y + 1.057 * z),
            )
        }
    }

    /** H is in turns; S and L are normalized. Conversion rounds to nearest byte. */
    private data class Hsl(val h: Double, val s: Double, val l: Double) {
        fun toRgb(): Rgb {
            var hue = h % 1
            if (hue < 0) hue += 1
            val hueSector = hue * 6
            val sector = floor(hueSector).toInt()
            val q = if (l > 0.5) (l + s) - l * s else (s + 1) * l
            if (q <= 0) return Rgb(0, 0, 0)
            val p = 2 * l - q
            val delta = ((q - p) / q) * q * (hueSector - sector)
            val down = q - delta
            val up = delta + p
            fun rgb(r: Double, g: Double, b: Double) =
                Rgb(roundedChannel(255 * r), roundedChannel(255 * g), roundedChannel(255 * b))
            return when (sector) {
                0 -> rgb(q, up, p)
                1 -> rgb(down, q, p)
                2 -> rgb(p, q, up)
                3 -> rgb(p, down, q)
                4 -> rgb(up, p, q)
                else -> rgb(q, p, down)
            }
        }
    }

    /** Native nearest-byte rounding for nonnegative channels, clamped to [0,255]. */
    private fun roundedChannel(v: Double): Int = (v + 0.5).toInt().coerceIn(0, 255)

    /**
     * Main native branch. Keep the input Lab a and b coordinates and request three lightness levels:
     * B=Lab(clamp(L*,49,50),a*,b*), K=Lab(0,a*,b*), W=Lab(100,a*,b*).
     * K/W are clipped chromatic endpoints, not literal black/white for colored inputs.
     *
     * Mix encoded sRGB bytes, not linear RGB or Lab:
     * D3/D2/D1 = mix(B,K,0.82/0.50/0.22),
     * L1/L2/L3 = mix(B,W,0.16/0.58/0.82).
     * Round the mixture to bytes, preserve its HSL hue/lightness and set
     * S=max(Smixture,Sbase). Gamut clipping and this saturation floor produce the
     * apparent hue/temperature shifts; no extra warm/cool hue adjustment is applied.
     * Output RGB clipping means the measured L* of B need not remain within [49,50].
     */
    private fun labPalette(input: Rgb): Shades {
        val lab = input.toLab()
        val base = lab.copy(l = lab.l.coerceIn(49.0, 50.0)).toRgb()
        val black = lab.copy(l = 0.0).toRgb()
        val white = lab.copy(l = 100.0).toRgb()
        val saturation = base.toHsl().s

        fun mix(endpoint: Rgb, amount: Double, baseAmount: Double): Color {
            // Windows quantizes/clips RGB before restoring the saturation floor in HSL.
            val mixed = Rgb(
                roundedChannel(endpoint.r * amount + base.r * baseAmount),
                roundedChannel(endpoint.g * amount + base.g * baseAmount),
                roundedChannel(endpoint.b * amount + base.b * baseAmount),
            ).toHsl()
            return mixed.copy(s = maxOf(mixed.s, saturation)).toRgb().color
        }

        return Shades(
            base = base.color,
            light1 = mix(white, 0.16, 0.84),
            light2 = mix(white, 0.58, 1.0 - 0.58),
            light3 = mix(white, 0.82, 1.0 - 0.82),
            dark1 = mix(black, 1.0 - 0.78, 0.78),
            dark2 = mix(black, 0.5, 0.5),
            dark3 = mix(black, 1.0 - 0.18, 0.18),
        )
    }

    /** Native float32 tolerance for neutral RGB/HSL values; preserve branch boundaries. */
    private const val FLOAT_EPSILON = 2.384185791015625e-7f

    /** Native legacy HSL arithmetic: float32 intermediates and truncation to bytes. */
    private data class FloatHsl(val h: Float, val s: Float, val l: Float) {
        fun toRgb(): Rgb {
            if (abs(s) < FLOAT_EPSILON) {
                val gray = (l * 255f).toInt()
                return Rgb(gray, gray, gray)
            }
            val q = if (l <= 0.5f) (s + 1f) * l else (s + l) - s * l
            val p = (l + l) - q
            fun channel(value: Float): Int {
                var t = value
                if (t < 0f) t += 1f
                if (t > 1f) t -= 1f
                val v = when {
                    t < 1f / 6f -> (((q - p) * t) * 6f) + p
                    t < 0.5f -> q
                    t < 2f / 3f -> (((q - p) * (2f / 3f - t)) * 6f) + p
                    else -> p
                }
                // This older Windows branch truncates instead of rounding to nearest.
                return (v * 255f).toInt() and 255
            }
            return Rgb(channel(h + 1f / 3f), channel(h), channel(h - 1f / 3f))
        }
    }

    /**
     * Native Windows HSL branch for low saturation or extreme HSL lightness.
     * Selected for HSL S<0.15 or L outside [0.25,0.75]. Preserve input H/S and use
     * Lc=clamp(L,0.25,0.75), A=4*abs(0.5-Lc), Lshade=Lc+A*d, where
     * d=-0.17,-0.10,-0.05,0,0.05,0.10,0.17 for D3 through L3.
     * Near L=0.5 the steps intentionally shrink; adding a minimum span would diverge
     * from the native output. This branch truncates bytes instead of rounding them.
     */
    private fun legacyPalette(input: FloatHsl): Shades {
        val l = input.l.coerceIn(0.25f, 0.75f)
        val amplitude = abs(0.5f - l) * 4f
        fun shade(offset: Float): Color = input.copy(l = (l + offset * amplitude).coerceIn(0f, 1f)).toRgb().color
        return Shades(
            base = shade(0f),
            light1 = shade(0.05f),
            light2 = shade(0.10f),
            light3 = shade(0.17f),
            dark1 = shade(-0.05f),
            dark2 = shade(-0.10f),
            dark3 = shade(-0.17f),
        )
    }
}

//endregion
