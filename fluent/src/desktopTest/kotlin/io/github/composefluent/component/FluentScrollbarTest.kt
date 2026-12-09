package io.github.composefluent.component

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableDoubleStateOf
import androidx.compose.runtime.setValue
import androidx.compose.ui.ExperimentalComposeUiApi
import androidx.compose.ui.ImageComposeScene
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.toComposeImageBitmap
import androidx.compose.ui.graphics.toPixelMap
import androidx.compose.ui.input.pointer.PointerButton
import androidx.compose.ui.input.pointer.PointerButtons
import androidx.compose.ui.input.pointer.PointerEventType
import androidx.compose.ui.layout.layout
import io.github.composefluent.FluentTheme
import io.github.composefluent.darkColors
import kotlinx.coroutines.delay
import kotlinx.coroutines.runBlocking
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertTrue
import kotlin.time.Duration
import kotlin.time.Duration.Companion.milliseconds
import kotlin.time.TimeSource

/** Exercises both orientations through the public Scrollbar in an offscreen scene. */
@OptIn(ExperimentalComposeUiApi::class)
class FluentScrollbarTest {
    @Test
    fun verticalHoverAndDrag() = checkScrollbar(true)

    @Test
    fun horizontalHoverAndDrag() = checkScrollbar(false)

    private fun checkScrollbar(vertical: Boolean) = runBlocking {
        val adapter = object : ScrollbarAdapter {
            override var scrollOffset by mutableDoubleStateOf(0.0)
            override val contentSize = 1000.0
            override val viewportSize = 200.0
            override suspend fun scrollTo(scrollOffset: Double) {
                this.scrollOffset = scrollOffset.coerceIn(0.0, contentSize - viewportSize)
            }
        }
        var thumbMeasurements = 0
        val observeThumbLayout = Modifier.layout { measurable, constraints ->
            thumbMeasurements++
            val thumb = measurable.measure(constraints)
            layout(thumb.width, thumb.height) { thumb.place(0, 0) }
        }
        val scene = ImageComposeScene(if (vertical) 80 else 240, if (vertical) 240 else 80,
            coroutineContext = coroutineContext) {
            FluentTheme(colors = darkColors()) {
                Box(Modifier.fillMaxSize().background(Color.Black)) {
                    Scrollbar(
                        vertical,
                        adapter,
                        modifier = observeThumbLayout,
                        colors = ScrollbarColors(Color.White, Color.White, Color.White, Color.White, Color.Red)
                    )
                }
            }
        }
        suspend fun frames(duration: Duration) {
            val start = TimeSource.Monotonic.markNow()
            do {
                scene.render(System.nanoTime()).close()
                delay(16.milliseconds)
            } while (start.elapsedNow() < duration)
        }
        fun sample(): Pair<Int, Boolean> = scene.render(System.nanoTime()).use { image ->
            val pixels = image.toComposeImageBitmap().toPixelMap()
            fun pixel(across: Int, along: Int) =
                if (vertical) pixels[across, along] else pixels[along, across]
            val thumbWidth = (20..215).maxOf { along ->
                (0..11).count { across ->
                    val color = pixel(across, along)
                    color.red > 0.95f && color.green > 0.95f && color.blue > 0.95f
                }
            }
            val arrows = (2..15).any { along ->
                (1..10).any { across ->
                    // The red track has no green; arrow glyphs do.
                    pixel(across, along).green > 0.05f
                }
            }
            thumbWidth to arrows
        }
        fun pointer(kind: PointerEventType, across: Float, along: Float, pressed: Boolean = false) {
            scene.sendPointerEvent(kind,
                if (vertical) Offset(across, along) else Offset(along, across),
                buttons = PointerButtons(isPrimaryPressed = pressed),
                button = if (kind == PointerEventType.Press || kind == PointerEventType.Release)
                    PointerButton.Primary else null)
        }
        try {
            frames(100.milliseconds)
            assertEquals(2 to false, sample(), "Idle thumb and arrows")
            val idleMeasurements = thumbMeasurements
            assertTrue(idleMeasurements > 0, "The thumb layout is observed")
            pointer(PointerEventType.Move, 7f, 40f)
            frames(150.milliseconds)
            assertEquals(2 to false, sample(), "Hover must wait for the original 500 ms delay")
            frames(700.milliseconds)
            assertEquals(6 to true, sample(), "Expanded thumb and arrows")
            assertEquals(idleMeasurements, thumbMeasurements, "Hover expansion must not measure the thumb again")
            adapter.scrollTo(300.0)
            frames(50.milliseconds)
            scene.sendPointerEvent(PointerEventType.Scroll,
                if (vertical) Offset(7f, 40f) else Offset(40f, 7f),
                scrollDelta = if (vertical) Offset(0f, 2f) else Offset(2f, 0f))
            frames(300.milliseconds)
            assertTrue(adapter.scrollOffset != 300.0, "Wheel over the track must execute the scroll coroutine")
            adapter.scrollTo(0.0)
            frames(50.milliseconds)
            pointer(PointerEventType.Press, 7f, 40f, pressed = true)
            pointer(PointerEventType.Move, 40f, 90f, pressed = true)
            frames(700.milliseconds)
            assertTrue(adapter.scrollOffset > 0, "Dragging must still scroll")
            assertEquals(6, sample().first, "Dragging outside the track keeps the thumb expanded")
            pointer(PointerEventType.Release, 40f, 90f)
            frames(700.milliseconds)
            assertEquals(2 to false, sample(), "Idle appearance is restored after release")
        } finally {
            scene.close()
        }
    }
}
