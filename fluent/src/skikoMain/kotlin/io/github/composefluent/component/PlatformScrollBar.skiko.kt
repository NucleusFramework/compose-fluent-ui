package io.github.composefluent.component

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.*
import androidx.compose.foundation.background
import androidx.compose.foundation.gestures.Orientation
import androidx.compose.foundation.gestures.rememberScrollableState
import androidx.compose.foundation.gestures.scrollable
import androidx.compose.foundation.hoverable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsDraggedAsState
import androidx.compose.foundation.interaction.collectIsFocusedAsState
import androidx.compose.foundation.interaction.collectIsHoveredAsState
import androidx.compose.foundation.interaction.collectIsPressedAsState
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.layout.wrapContentWidth
import androidx.compose.foundation.lazy.LazyListState
import androidx.compose.foundation.lazy.grid.LazyGridState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.text.TextFieldScrollState
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Rect
import androidx.compose.ui.geometry.RoundRect
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Outline
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.unit.Density
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import androidx.compose.ui.util.lerp
import io.github.composefluent.animation.FluentDuration
import io.github.composefluent.animation.FluentEasing
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

actual typealias ScrollbarAdapter = androidx.compose.foundation.v2.ScrollbarAdapter

@Composable
internal actual fun PlatformScrollBar(
    isVertical: Boolean,
    adapter: ScrollbarAdapter,
    modifier: Modifier,
    reverseLayout: Boolean,
    colors: ScrollbarColors
) {
    val interactionSource = remember {
        MutableInteractionSource()
    }
    val containerInteraction = remember {
        MutableInteractionSource()
    }
    val hovered by containerInteraction.collectIsHoveredAsState()
    var delayedHovered by remember(containerInteraction) {
        mutableStateOf(false)
    }
    LaunchedEffect(hovered) {
        delay(ScrollbarDefaults.hoverDurationMillis.toLong())
        delayedHovered = hovered
    }
    val pressed by interactionSource.collectIsPressedAsState()
    val focused by interactionSource.collectIsFocusedAsState()
    val dragged by interactionSource.collectIsDraggedAsState()
    val isThicknessHighLight by remember {
        derivedStateOf {
            (delayedHovered || pressed || focused || dragged) && adapter.contentSize > adapter.viewportSize
        }
    }

    val animationFraction = animateFloatAsState(
        targetValue = if (isThicknessHighLight) 1f else 0f,
        animationSpec = tween(FluentDuration.ShortDuration, easing = FluentEasing.FastInvokeEasing),
        label = "scrollbar-thickness"
    )

    val thumbShape = remember(isVertical, animationFraction) {
        ScrollbarThumbShape(isVertical, animationFraction)
    }
    val style = remember(thumbShape, pressed, dragged, focused, colors) {
        ScrollbarStyle(
            thickness = ScrollbarDefaults.thicknessHighlight,
            unhoverColor = colors.contentColor,
            hoverColor = if (pressed || dragged || focused) {
                colors.contentColorPressed
            } else {
                colors.contentColorHovered
            },
            hoverDurationMillis = FluentDuration.ShortDuration,
            shape = thumbShape,
            minimalHeight = 16.dp
        )
    }

    val scrollScope = rememberCoroutineScope()
    val scrollbarScrollState = rememberScrollableState {
        scrollScope.launch {
            adapter.scrollTo(adapter.scrollOffset - it)
        }
        it
    }
    val trackColor = colors.backgroundColor
    // Draw track alpha in draw phase so hover animation does not rebuild ScrollbarStyle.
    val trackModifier = Modifier.drawBehind {
        drawRoundRect(
            color = trackColor.copy(alpha = animationFraction.value),
            cornerRadius = CornerRadius(size.minDimension / 2f)
        )
    }
    if (isVertical) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier.hoverable(containerInteraction)
                .width(12.dp)
                .then(trackModifier)
                .scrollable(
                    state = scrollbarScrollState,
                    orientation = Orientation.Vertical,
                    reverseDirection = reverseLayout
                )
        ) {
            Spacer(Modifier.height(2.dp))
            ScrollbarIndicator(
                adapter = adapter,
                isVertical = true,
                visible = isThicknessHighLight,
                forward = true
            )
            // TODO: Use Acrylic as scrollbar's track 
            VerticalScrollbar(
                adapter = adapter,
                modifier = modifier.width(ScrollbarDefaults.thicknessHighlight)
                    .wrapContentWidth(Alignment.End)
                    .weight(1f),
                style = style,
                reverseLayout = reverseLayout,
                interactionSource = interactionSource
            )
            ScrollbarIndicator(
                adapter = adapter,
                isVertical = true,
                visible = isThicknessHighLight
            )
            Spacer(Modifier.height(2.dp))
        }
    } else {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.hoverable(containerInteraction)
                .height(12.dp)
                .then(trackModifier)
                .scrollable(
                    state = scrollbarScrollState,
                    orientation = Orientation.Horizontal,
                    reverseDirection = reverseLayout
                )
        ) {
            Spacer(Modifier.width(2.dp))
            ScrollbarIndicator(
                adapter = adapter,
                isVertical = false,
                visible = isThicknessHighLight,
                forward = true
            )
            HorizontalScrollbar(
                adapter = adapter,
                modifier = modifier.height(ScrollbarDefaults.thicknessHighlight)
                    .wrapContentHeight(Alignment.Bottom)
                    .weight(1f),
                style = style,
                reverseLayout = reverseLayout,
                interactionSource = interactionSource
            )
            ScrollbarIndicator(
                adapter = adapter,
                isVertical = false,
                visible = isThicknessHighLight
            )
            Spacer(Modifier.width(2.dp))
        }
    }
}

// Foundation observes snapshot reads in a background shape and invalidates only its drawing.
private class ScrollbarThumbShape(
    private val isVertical: Boolean,
    private val animationFraction: State<Float>
) : Shape {
    override fun createOutline(size: Size, layoutDirection: LayoutDirection, density: Density): Outline {
        val fullThickness = if (isVertical) size.width else size.height
        val idleThickness = with(density) { ScrollbarDefaults.thickness.toPx() }
        val thickness = lerp(idleThickness.coerceAtMost(fullThickness), fullThickness, animationFraction.value)
        val inset = (fullThickness - thickness) / 2f
        val bounds = if (isVertical) {
            Rect(inset, 0f, size.width - inset, size.height)
        } else {
            Rect(0f, inset, size.width, size.height - inset)
        }

        return Outline.Rounded(RoundRect(bounds, CornerRadius(bounds.minDimension / 2f)))
    }
}

@Composable
actual fun rememberScrollbarAdapter(
    state: ScrollState
): ScrollbarAdapter {
    return androidx.compose.foundation.rememberScrollbarAdapter(state)
}

//TODO move to CommonMain
@OptIn(ExperimentalFoundationApi::class)
@Composable
fun rememberScrollbarAdapter(
    state: TextFieldScrollState
): ScrollbarAdapter {
    return androidx.compose.foundation.rememberScrollbarAdapter(state)
}

@Composable
actual fun rememberScrollbarAdapter(
    state: LazyListState
): ScrollbarAdapter {
    return androidx.compose.foundation.rememberScrollbarAdapter(state)
}

@Composable
actual fun rememberScrollbarAdapter(
    state: LazyGridState
): ScrollbarAdapter {
    return androidx.compose.foundation.rememberScrollbarAdapter(state)
}