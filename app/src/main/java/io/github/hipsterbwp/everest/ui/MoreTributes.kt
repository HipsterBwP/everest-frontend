package io.github.hipsterbwp.everest.ui

import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size as GeoSize
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.drawscope.rotate
import androidx.compose.ui.graphics.graphicsLayer
import io.github.hipsterbwp.everest.ui.theme.Palette
import io.github.hipsterbwp.everest.ui.theme.Size
import io.github.hipsterbwp.everest.ui.theme.Space
import io.github.hipsterbwp.everest.ui.theme.Type
import io.github.hipsterbwp.everest.ui.theme.u
import kotlin.math.PI
import kotlin.math.abs
import kotlin.math.cos
import kotlin.math.sin

/*
 * Start-up tributes for the consoles Tributes.kt doesn't cover, plus a general one for anything else.
 * Each is an Everest-branded nod to the console's own start-up, never a copy of its logo. [p] runs 0→1.
 */

private fun phase(p: Float, from: Float, to: Float) = ((p - from) / (to - from)).coerceIn(0f, 1f)

/** Nintendo Switch 2: two controllers glide in and snap on magnetically, their light strips flare, the name appears. */
@Composable
internal fun Switch2Tribute(p: Float) {
    val blue = Color(0xFF2FD3FF)
    val red = Color(0xFFFF4B5C)
    val snap = FastOutSlowInEasing.transform(phase(p, 0f, 0.4f))
    val flare = phase(p, 0.38f, 0.5f) * (1f - phase(p, 0.5f, 0.75f))
    Box(Modifier.fillMaxSize().background(Color(0xFF0C0D10)), contentAlignment = Alignment.Center) {
        Canvas(Modifier.size(Size.TRIBUTE_MARK.u * 3, Size.TRIBUTE_MARK.u * 1.3f)) {
            val screenW = size.width * 0.56f
            val h = size.height * 0.8f
            val top = (size.height - h) / 2
            val left = (size.width - screenW) / 2
            val pad = size.width * 0.13f
            val gap = size.width * 0.35f * (1f - snap)
            // The screen in the middle.
            drawRoundRect(Color(0xFF1C1E24), Offset(left, top), GeoSize(screenW, h), CornerRadius(14f))
            // Controllers, dark with a coloured strip on the inner edge that lights up when they snap on.
            drawRoundRect(Color(0xFF24262C), Offset(left - pad - gap, top), GeoSize(pad, h), CornerRadius(pad / 2))
            drawRoundRect(Color(0xFF24262C), Offset(left + screenW + gap, top), GeoSize(pad, h), CornerRadius(pad / 2))
            val strip = 5f
            drawRect(blue.copy(alpha = 0.35f + 0.65f * flare), Offset(left - gap - strip, top + h * 0.1f), GeoSize(strip, h * 0.8f))
            drawRect(red.copy(alpha = 0.35f + 0.65f * flare), Offset(left + screenW + gap, top + h * 0.1f), GeoSize(strip, h * 0.8f))
            if (flare > 0f) {
                drawCircle(blue.copy(alpha = 0.3f * flare), h * 0.5f, Offset(left, size.height / 2))
                drawCircle(red.copy(alpha = 0.3f * flare), h * 0.5f, Offset(left + screenW, size.height / 2))
            }
        }
        Column(horizontalAlignment = Alignment.CenterHorizontally, modifier = Modifier.alpha(phase(p, 0.55f, 0.72f))) {
            Txt("EVEREST", Type.hero, Palette.white)
            Spacer(Modifier.height(Space.SM.u))
            Txt("2", Type.screenTitle, blue, glow = blue)
        }
    }
}

/** PlayStation 3: a slow light wave washes across a deep gradient while the name fades in. */
@Composable
internal fun Ps3Tribute(p: Float) {
    val fade = phase(p, 0f, 0.25f)
    Box(Modifier.fillMaxSize().background(Palette.black), contentAlignment = Alignment.Center) {
        Canvas(Modifier.fillMaxSize().alpha(fade)) {
            drawRect(Brush.verticalGradient(listOf(Color(0xFF0B1E4A), Color(0xFF3A1460), Color(0xFF0B0B18))))
            for (k in 0 until 5) {
                val path = Path()
                for (i in 0..80) {
                    val x = size.width * i / 80
                    val phaseShift = p * 3.5f + k * 0.45f
                    val y = size.height * (0.5f + 0.02f * k) +
                        sin(i / 80f * 2.4f * PI.toFloat() + phaseShift) * size.height * (0.08f + 0.012f * k)
                    if (i == 0) path.moveTo(x, y) else path.lineTo(x, y)
                }
                drawPath(path, Palette.white.copy(alpha = 0.18f + 0.05f * (4 - k)), style = Stroke(width = 1.5f + k))
            }
        }
        Column(horizontalAlignment = Alignment.CenterHorizontally, modifier = Modifier.alpha(phase(p, 0.3f, 0.55f))) {
            Txt("EVEREST", Type.hero, Palette.white, glow = Color(0xFF6E8BFF))
            Spacer(Modifier.height(Space.SM.u))
            Txt("COMPUTER ENTERTAINMENT", Type.hint, Color(0xFFC9D2FF))
        }
    }
}

/** Xbox 360: a bright white room, a green core with a ring of light swinging around it. */
@Composable
internal fun Xbox360Tribute(p: Float) {
    val green = Color(0xFF6BD62E)
    val grow = FastOutSlowInEasing.transform(phase(p, 0f, 0.45f))
    Box(Modifier.fillMaxSize().background(Brush.radialGradient(listOf(Palette.white, Color(0xFFD8DCE0)))), contentAlignment = Alignment.Center) {
        Canvas(Modifier.size(Size.TRIBUTE_MARK.u * 1.6f).offset(y = -Size.TRIBUTE_MARK.u * 0.4f)) {
            val c = center
            val r = size.minDimension * 0.28f * grow
            // Light rays behind the core.
            for (i in 0 until 12) {
                rotate(i * 30f + p * 40f, c) {
                    drawRect(green.copy(alpha = 0.08f * grow), Offset(c.x - 4f, c.y - size.minDimension / 2), GeoSize(8f, size.minDimension / 2))
                }
            }
            drawCircle(Brush.radialGradient(listOf(Color(0xFFE9FFD0), green, Color(0xFF107C10)), c, r.coerceAtLeast(1f)), r, c)
            // The ring: an ellipse turning around the core.
            rotate(-25f, c) {
                val ringW = size.minDimension * 0.8f * grow
                val ringH = ringW * (0.25f + 0.2f * abs(sin(p * 4f)))
                drawOval(Color(0xFFB9BEC4), Offset(c.x - ringW / 2, c.y - ringH / 2), GeoSize(ringW, ringH), style = Stroke(width = 6f))
            }
        }
        Column(horizontalAlignment = Alignment.CenterHorizontally, modifier = Modifier.offset(y = Size.TRIBUTE_MARK.u * 0.75f).alpha(phase(p, 0.5f, 0.7f))) {
            Row(verticalAlignment = Alignment.Bottom) {
                Txt("EVEREST", Type.screenTitle, Color(0xFF5A5F66))
                Spacer(Modifier.width(Space.MD.u))
                Txt("360", Type.screenTitle, green)
            }
        }
    }
}

/** Wii U: a white screen, the name in soft grey, and a blue bubble that pops in beside it. */
@Composable
internal fun WiiUTribute(p: Float) {
    val blue = Color(0xFF00A7E1)
    val pop = phase(p, 0.35f, 0.5f)
    val bounce = if (pop < 1f) pop * 1.15f else 1f + 0.08f * sin(phase(p, 0.5f, 0.7f) * PI.toFloat())
    Box(Modifier.fillMaxSize().background(Palette.white), contentAlignment = Alignment.Center) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Txt("everest", Type.hero, Color(0xFF8C8C8C), Modifier.alpha(phase(p, 0.05f, 0.3f)))
            Spacer(Modifier.width(Space.LG.u))
            Box(
                Modifier.size(Size.TRIBUTE_MARK.u * 0.55f).graphicsLayer { scaleX = bounce; scaleY = bounce }
                    .background(blue, androidx.compose.foundation.shape.CircleShape),
                contentAlignment = Alignment.Center,
            ) {
                Txt("U", Type.screenTitle, Palette.white)
            }
        }
    }
}

/** PlayStation Vita: bubbles drift up a pale blue screen and the name settles in the middle. */
@Composable
internal fun VitaTribute(p: Float) {
    Box(Modifier.fillMaxSize().background(Brush.verticalGradient(listOf(Color(0xFFEAF6FF), Color(0xFF9FD4FF)))), contentAlignment = Alignment.Center) {
        Canvas(Modifier.fillMaxSize()) {
            for (i in 0 until 26) {
                val spread = (i * 0.618034f) % 1f
                val y = size.height * (1.1f - ((spread + p * (0.6f + spread * 0.6f)) % 1.2f))
                val x = size.width * ((i * 0.381966f) % 1f) + sin(p * 6f + i) * 10f
                val r = 6f + spread * 26f
                drawCircle(Palette.white.copy(alpha = 0.55f), r, Offset(x, y), style = Stroke(width = 2f))
                drawCircle(Palette.white.copy(alpha = 0.18f), r, Offset(x, y))
            }
        }
        Txt("EVEREST", Type.hero, Color(0xFF2A6FD6), Modifier.alpha(phase(p, 0.2f, 0.45f)))
    }
}

/** Sega Saturn: specks of light orbit in the dark and gather into a ringed planet, then the name. */
@Composable
internal fun SaturnTribute(p: Float) {
    val blue = Color(0xFF4A7BFF)
    val gather = FastOutSlowInEasing.transform(phase(p, 0f, 0.55f))
    Box(Modifier.fillMaxSize().background(Color(0xFF02030E)), contentAlignment = Alignment.Center) {
        Canvas(Modifier.fillMaxSize()) {
            val c = Offset(size.width / 2, size.height * 0.42f)
            val r = size.minDimension * 0.12f
            for (i in 0 until 40) {
                val a = i * 2 * PI.toFloat() / 40 + p * 6f
                val dist = r * (1.6f + 3f * (1f - gather)) * (0.8f + 0.4f * ((i * 0.618f) % 1f))
                drawCircle(Color(0xFFBFD0FF).copy(alpha = 1f - gather * 0.7f), 2.5f, c + Offset(cos(a) * dist, sin(a) * dist * 0.35f))
            }
            if (gather > 0.4f) {
                val a = phase(gather, 0.4f, 1f)
                drawCircle(Brush.radialGradient(listOf(Color(0xFF9DB6FF), blue, Color(0xFF14246E)), c - Offset(r * 0.3f, r * 0.3f), r * 1.4f), r * a, c)
                drawOval(Color(0xFFBFD0FF).copy(alpha = a), Offset(c.x - r * 2f, c.y - r * 0.45f), GeoSize(r * 4f, r * 0.9f), style = Stroke(width = 4f))
            }
        }
        Txt("EVEREST", Type.hero, Palette.white, Modifier.offset(y = Size.TRIBUTE_MARK.u * 0.7f).alpha(phase(p, 0.55f, 0.75f)), glow = blue)
    }
}

/** Master System / Game Gear: a bold blue name slides in and a shine runs across it. */
@Composable
internal fun Sega8Tribute(p: Float, light: Boolean) {
    val blue = Color(0xFF1748E6)
    val slide = FastOutSlowInEasing.transform(phase(p, 0f, 0.35f))
    Box(Modifier.fillMaxSize().background(if (light) Palette.white else Palette.black), contentAlignment = Alignment.Center) {
        Box(Modifier.offset(x = (Size.INSERT_DROP * (1f - slide)).u)) {
            Txt("EVEREST", Type.hero, blue, glow = if (light) null else Color(0xFF6E8BFF))
            Canvas(Modifier.matchParentSize()) {
                val x = size.width * (phase(p, 0.4f, 0.7f) * 1.6f - 0.3f)
                drawRect(
                    Brush.horizontalGradient(listOf(Color.Transparent, Palette.white.copy(alpha = 0.85f), Color.Transparent), startX = x - 40f, endX = x + 40f),
                )
            }
        }
    }
}

/** Sega CD / 32X: a spinning two-tone disc swirl, then the name with its add-on badge. */
@Composable
internal fun SegaCdTribute(p: Float, badge: String) {
    val spin = p * 720f
    Box(Modifier.fillMaxSize().background(Palette.black), contentAlignment = Alignment.Center) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Canvas(Modifier.size(Size.TRIBUTE_MARK.u).graphicsLayer { val s = phase(p, 0f, 0.3f); scaleX = s; scaleY = s }) {
                rotate(spin, center) {
                    drawArc(Color(0xFF1748E6), 0f, 180f, true)
                    drawArc(Color(0xFFE5395B), 180f, 180f, true)
                }
                drawCircle(Palette.black, size.minDimension * 0.12f)
                drawCircle(Palette.white.copy(alpha = 0.25f), size.minDimension / 2, style = Stroke(width = 3f))
            }
            Spacer(Modifier.height(Space.SECTION.u))
            Row(Modifier.alpha(phase(p, 0.45f, 0.65f)), verticalAlignment = Alignment.Bottom) {
                Txt("EVEREST", Type.screenTitle, Palette.white)
                Spacer(Modifier.width(Space.MD.u))
                Txt(badge, Type.screenTitle, Color(0xFFE5395B))
            }
        }
    }
}

/** Neo Geo / arcade: giant spec text punches in (at Everest's height), then the name. */
@Composable
internal fun NeoGeoTribute(p: Float) {
    val gold = Color(0xFFFFC93C)
    Box(Modifier.fillMaxSize().background(Palette.black), contentAlignment = Alignment.Center) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            listOf("MAX", "8849", "MEGA").forEachIndexed { i, word ->
                val hit = phase(p, i * 0.12f, i * 0.12f + 0.1f)
                val s = 2.4f - 1.4f * hit
                Txt(word, Type.hero, Palette.white, Modifier.alpha(hit).graphicsLayer { scaleX = s; scaleY = s }, glow = gold)
            }
            Spacer(Modifier.height(Space.MD.u))
            Txt("PRO-CLIMB SPEC", Type.screenTitle, gold, Modifier.alpha(phase(p, 0.45f, 0.55f)))
            Spacer(Modifier.height(Space.LG.u))
            Txt("EVEREST", Type.screenTitle, Color(0xFFE5395B), Modifier.alpha(phase(p, 0.65f, 0.8f)))
        }
    }
}

/** Atari: rainbow bars sweep down like an old cartridge's screen, then a chunky name. */
@Composable
internal fun AtariTribute(p: Float) {
    val bars = listOf(0xFFE5395B, 0xFFFF8A1F, 0xFFFFD84A, 0xFF5DC21E, 0xFF2D7FF9, 0xFF9B4DFF).map { Color(it) }
    Box(Modifier.fillMaxSize().background(Color(0xFF14100C)), contentAlignment = Alignment.Center) {
        Canvas(Modifier.fillMaxSize()) {
            val sweep = phase(p, 0f, 0.5f)
            val barH = size.height / 16
            for (i in 0 until 16) {
                if (i.toFloat() / 16 > sweep) break
                drawRect(bars[i % bars.size].copy(alpha = 0.55f), Offset(0f, i * barH), GeoSize(size.width, barH * 0.8f))
            }
        }
        Txt("EVEREST", Type.hero, Palette.white, Modifier.alpha(phase(p, 0.45f, 0.6f)), glow = Color(0xFFFF8A1F))
    }
}

/** Virtual Boy: red on black, the name doubled for each eye until the two images line up. */
@Composable
internal fun VirtualBoyTribute(p: Float) {
    val red = Color(0xFFFF1E1E)
    val align = FastOutSlowInEasing.transform(phase(p, 0.1f, 0.6f))
    Box(Modifier.fillMaxSize().background(Palette.black), contentAlignment = Alignment.Center) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Box {
                Txt("EVEREST", Type.hero, red.copy(alpha = 0.5f), Modifier.offset(x = (-24f * (1f - align)).u))
                Txt("EVEREST", Type.hero, red.copy(alpha = 0.5f), Modifier.offset(x = (24f * (1f - align)).u))
                Txt("EVEREST", Type.hero, red, Modifier.alpha(phase(p, 0.6f, 0.7f)))
            }
            Spacer(Modifier.height(Space.LG.u))
            Txt("ADJUST THE FOCUS UNTIL THE IMAGES MEET", Type.hint, red.copy(alpha = 0.7f), Modifier.alpha(1f - phase(p, 0.6f, 0.7f)))
        }
    }
}

/** PC Engine / TurboGrafx-16: orange stripes wipe across and leave the name behind. */
@Composable
internal fun PcEngineTribute(p: Float) {
    val orange = Color(0xFFFF6A1F)
    Box(Modifier.fillMaxSize().background(Palette.black), contentAlignment = Alignment.Center) {
        Canvas(Modifier.fillMaxSize()) {
            val wipe = phase(p, 0f, 0.45f)
            for (i in 0 until 6) {
                val y = size.height * (0.32f + i * 0.06f)
                val w = size.width * (wipe * 1.3f - i * 0.05f).coerceIn(0f, 1f)
                drawRect(orange.copy(alpha = 0.25f + 0.12f * i), Offset(0f, y), GeoSize(w, size.height * 0.025f))
            }
        }
        Txt("EVEREST", Type.hero, Palette.white, Modifier.alpha(phase(p, 0.45f, 0.6f)), glow = orange)
    }
}

/** Famicom Disk System: a disk slides in, then the letters hop into place one after another. */
@Composable
internal fun FdsTribute(p: Float) {
    val yellow = Color(0xFFFFD84A)
    val slide = FastOutSlowInEasing.transform(phase(p, 0f, 0.3f))
    Box(Modifier.fillMaxSize().background(Color(0xFF1B1035)), contentAlignment = Alignment.Center) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Canvas(Modifier.size(Size.TRIBUTE_MARK.u * 0.7f).offset(x = (-Size.INSERT_DROP * (1f - slide)).u)) {
                drawRoundRect(yellow, cornerRadius = CornerRadius(8f))
                drawRect(Color(0xFF2A2A30), Offset(size.width * 0.3f, 0f), GeoSize(size.width * 0.4f, size.height * 0.35f))
                drawCircle(Color(0xFF2A2A30), size.minDimension * 0.12f, Offset(size.width / 2, size.height * 0.65f))
            }
            Spacer(Modifier.height(Space.SECTION.u))
            Row {
                "EVEREST".forEachIndexed { i, ch ->
                    val start = 0.35f + i * 0.06f
                    val hop = phase(p, start, start + 0.12f)
                    val y = -abs(sin(hop * PI.toFloat())) * 18f
                    Txt(ch.toString(), Type.hero, Palette.white, Modifier.alpha(if (p >= start) 1f else 0f).offset(y = y.u))
                }
            }
        }
    }
}

/**
 * Every other console: an old TV switching on (a bright line opening into a picture), the console's
 * name in its own neon, and EVEREST under it.
 */
@Composable
internal fun GenericTribute(p: Float, name: String, neon: Color) {
    val open = FastOutSlowInEasing.transform(phase(p, 0.05f, 0.35f))
    Box(Modifier.fillMaxSize().background(Palette.black), contentAlignment = Alignment.Center) {
        Canvas(Modifier.fillMaxSize()) {
            val h = size.height * 0.004f + size.height * 0.6f * open
            val line = phase(p, 0f, 0.08f)
            drawRect(neon.copy(alpha = 0.15f + 0.2f * (1f - open)), Offset(size.width * (0.5f - 0.5f * line), (size.height - h) / 2), GeoSize(size.width * line, h))
            drawRect(Palette.white.copy(alpha = 0.8f * (1f - open)), Offset(0f, size.height / 2 - 2f), GeoSize(size.width * line, 4f))
        }
        Column(horizontalAlignment = Alignment.CenterHorizontally, modifier = Modifier.alpha(phase(p, 0.3f, 0.5f))) {
            Txt(name.uppercase(), Type.screenTitle, neon, glow = neon)
            Spacer(Modifier.height(Space.LG.u))
            Txt("EVEREST", Type.hero, Palette.white)
        }
    }
}
