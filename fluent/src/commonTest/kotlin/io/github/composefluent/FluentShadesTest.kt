package io.github.composefluent

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.toArgb
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertSame

internal class FluentShadesTest {
    @Test
    fun colorAndNamedPresetUseTheSameFluentAdapter() {
        val presets = listOf(
            0xFFB900 to Color.Fluent.Gold,
            0xE74856 to Color.Fluent.CoralRed,
            0x0078D4 to Color.Fluent.Blue,
            0x0099BC to Color.Fluent.CyanBlue,
            0x7A7574 to Color.Fluent.Taupe,
            0x767676 to Color.Fluent.Gray,
            0xFF8C00 to Color.Fluent.Orange,
            0xE81123 to Color.Fluent.Red,
            0x0063B1 to Color.Fluent.NavyBlue,
            0x2D7D9A to Color.Fluent.SteelTeal,
            0x5D5A58 to Color.Fluent.DarkTaupe,
            0x4C4A48 to Color.Fluent.Charcoal,
            0xF7630C to Color.Fluent.Tangerine,
            0xEA005E to Color.Fluent.Rose,
            0x8E8CD8 to Color.Fluent.Lavender,
            0x00B7C3 to Color.Fluent.Cyan,
            0x68768A to Color.Fluent.BlueGray,
            0x69797E to Color.Fluent.SlateTeal,
            0xCA5010 to Color.Fluent.BurntOrange,
            0xC30052 to Color.Fluent.Crimson,
            0x6B69D6 to Color.Fluent.Iris,
            0x038387 to Color.Fluent.Teal,
            0x515C6B to Color.Fluent.SlateBlue,
            0x4A5459 to Color.Fluent.Slate,
            0xDA3B01 to Color.Fluent.Rust,
            0xE3008C to Color.Fluent.Magenta,
            0x8764B8 to Color.Fluent.Violet,
            0x00B294 to Color.Fluent.Mint,
            0x567C73 to Color.Fluent.Sage,
            0x647C64 to Color.Fluent.SageGreen,
            0xEF6950 to Color.Fluent.Coral,
            0xBF0077 to Color.Fluent.Raspberry,
            0x744DA9 to Color.Fluent.Purple,
            0x018574 to Color.Fluent.DarkTeal,
            0x486860 to Color.Fluent.DarkSage,
            0x525E54 to Color.Fluent.GrayGreen,
            0xD13438 to Color.Fluent.DarkRed,
            0xC239B3 to Color.Fluent.Orchid,
            0xB146C2 to Color.Fluent.LightPurple,
            0x00CC6A to Color.Fluent.Emerald,
            0x498205 to Color.Fluent.LeafGreen,
            0x847545 to Color.Fluent.OliveGold,
            0xFF4343 to Color.Fluent.Salmon,
            0x9A0089 to Color.Fluent.Plum,
            0x881798 to Color.Fluent.DeepPurple,
            0x10893E to Color.Fluent.Green,
            0x107C10 to Color.Fluent.ForestGreen,
            0x7E735F to Color.Fluent.Sand,
        )
        assertEquals(48, presets.size)
        for ((rgb, namedColor) in presets) {
            assertEquals(rgb or 0xFF000000.toInt(), namedColor.toArgb())
            val named = generateShades(namedColor)
            val actual = generateShades(Color(rgb or 0xFF000000.toInt()))
            assertSame(actual, named)
            assertSame(actual, generateShades(Color(rgb or 0x80000000.toInt())))
        }
    }

    @Test
    fun unspecifiedAccentUsesTheDefaultBluePreset() {
        assertSame(generateShades(Color.Fluent.Blue), generateShades(Color.Unspecified))
    }

    @Test
    fun customColorUsesTheNativeFormulaAndProducesOpaqueShades() {
        val actual = generateShades(Color(0x40227E96))
        assertEquals(0xFF237E96.toInt(), actual.base.toArgb())
        assertEquals(0xFF062337.toInt(), actual.dark3.toArgb())
        assertEquals(0xFF70D1DE.toInt(), actual.light2.toArgb())
    }
}
