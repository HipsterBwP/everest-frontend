package io.github.hipsterbwp.everest.ui

import android.content.Context
import android.media.AudioAttributes
import android.media.SoundPool
import android.os.SystemClock
import io.github.hipsterbwp.everest.R

enum class UiSound { Move, Select, Back, Tab, Launch, Error, Achievement, Secret, Challenger, OneUp, BootGb, BootPs, BootGc, BootDc,
    BootGba, BootGbc, BootMd, BootThreeDs, BootN64, BootNds, BootNes, BootSwitch, BootPs2, BootPsp, BootSnes, BootWii,
    Insert, Disc, Blow, BootXbox,
    BootSwitch2, BootPs3, BootX360, BootWiiU, BootVita, BootSaturn, BootSega8, BootSegaCd, BootNeoGeo, BootAtari, BootVb, BootPce, BootFds, BootGeneric }

/** Short 8-bit navigation sounds (synthesized by tools/music/sfx.py). Toggle and volume live in config. */
class UiSounds(context: Context) {
    private val pool = SoundPool.Builder()
        .setMaxStreams(4)
        .setAudioAttributes(
            AudioAttributes.Builder()
                .setUsage(AudioAttributes.USAGE_GAME)
                .setContentType(AudioAttributes.CONTENT_TYPE_SONIFICATION)
                .build(),
        )
        .build()

    private val ids = mapOf(
        UiSound.Move to pool.load(context, R.raw.ui_move, 1),
        UiSound.Select to pool.load(context, R.raw.ui_select, 1),
        UiSound.Back to pool.load(context, R.raw.ui_back, 1),
        UiSound.Tab to pool.load(context, R.raw.ui_tab, 1),
        UiSound.Launch to pool.load(context, R.raw.ui_launch, 1),
        UiSound.Error to pool.load(context, R.raw.ui_error, 1),
        UiSound.Achievement to pool.load(context, R.raw.ui_achievement, 1),
        UiSound.Secret to pool.load(context, R.raw.ui_secret, 1),
        UiSound.Challenger to pool.load(context, R.raw.ui_challenger, 1),
        UiSound.OneUp to pool.load(context, R.raw.ui_1up, 1),
        UiSound.BootGb to pool.load(context, R.raw.ui_boot_gb, 1),
        UiSound.BootPs to pool.load(context, R.raw.ui_boot_ps, 1),
        UiSound.BootGc to pool.load(context, R.raw.ui_boot_gc, 1),
        UiSound.BootDc to pool.load(context, R.raw.ui_boot_dc, 1),
        UiSound.BootGba to pool.load(context, R.raw.ui_boot_gba, 1),
        UiSound.BootGbc to pool.load(context, R.raw.ui_boot_gbc, 1),
        UiSound.BootMd to pool.load(context, R.raw.ui_boot_md, 1),
        UiSound.BootThreeDs to pool.load(context, R.raw.ui_boot_3ds, 1),
        UiSound.BootN64 to pool.load(context, R.raw.ui_boot_n64, 1),
        UiSound.BootNds to pool.load(context, R.raw.ui_boot_nds, 1),
        UiSound.BootNes to pool.load(context, R.raw.ui_boot_nes, 1),
        UiSound.BootSwitch to pool.load(context, R.raw.ui_boot_switch, 1),
        UiSound.BootPs2 to pool.load(context, R.raw.ui_boot_ps2, 1),
        UiSound.BootPsp to pool.load(context, R.raw.ui_boot_psp, 1),
        UiSound.BootSnes to pool.load(context, R.raw.ui_boot_snes, 1),
        UiSound.BootWii to pool.load(context, R.raw.ui_boot_wii, 1),
        UiSound.Insert to pool.load(context, R.raw.ui_insert, 1),
        UiSound.Disc to pool.load(context, R.raw.ui_disc, 1),
        UiSound.Blow to pool.load(context, R.raw.ui_blow, 1),
        UiSound.BootXbox to pool.load(context, R.raw.ui_boot_xbox, 1),
        UiSound.BootSwitch2 to pool.load(context, R.raw.ui_boot_switch2, 1),
        UiSound.BootPs3 to pool.load(context, R.raw.ui_boot_ps3, 1),
        UiSound.BootX360 to pool.load(context, R.raw.ui_boot_x360, 1),
        UiSound.BootWiiU to pool.load(context, R.raw.ui_boot_wiiu, 1),
        UiSound.BootVita to pool.load(context, R.raw.ui_boot_vita, 1),
        UiSound.BootSaturn to pool.load(context, R.raw.ui_boot_saturn, 1),
        UiSound.BootSega8 to pool.load(context, R.raw.ui_boot_sega8, 1),
        UiSound.BootSegaCd to pool.load(context, R.raw.ui_boot_segacd, 1),
        UiSound.BootNeoGeo to pool.load(context, R.raw.ui_boot_neogeo, 1),
        UiSound.BootAtari to pool.load(context, R.raw.ui_boot_atari, 1),
        UiSound.BootVb to pool.load(context, R.raw.ui_boot_vb, 1),
        UiSound.BootPce to pool.load(context, R.raw.ui_boot_pce, 1),
        UiSound.BootFds to pool.load(context, R.raw.ui_boot_fds, 1),
        UiSound.BootGeneric to pool.load(context, R.raw.ui_boot_generic, 1),
    )

    private var lastMoveAt = 0L
    private var lastSelectStream = 0
    private var lastSelectAt = 0L

    fun play(sound: UiSound, volume: Float) {
        val now = SystemClock.uptimeMillis()
        // Held directions repeat fast; keep the ticks from turning into a buzz.
        if (sound == UiSound.Move) {
            if (now - lastMoveAt < MOVE_GAP_MS) return
            lastMoveAt = now
        }
        // A launch or error replaces the click of the button press that caused it.
        if ((sound == UiSound.Launch || sound == UiSound.Error) && now - lastSelectAt < REPLACE_WINDOW_MS) {
            pool.stop(lastSelectStream)
        }
        val stream = pool.play(ids.getValue(sound), volume, volume, 1, 0, 1f)
        if (sound == UiSound.Select) {
            lastSelectStream = stream
            lastSelectAt = now
        }
    }

    fun release() = pool.release()

    companion object {
        private const val MOVE_GAP_MS = 45L
        private const val REPLACE_WINDOW_MS = 150L

        fun forButton(button: Pad): UiSound? = when (button) {
            Pad.Up, Pad.Down, Pad.Left, Pad.Right -> UiSound.Move
            Pad.A, Pad.X, Pad.Y, Pad.Start -> UiSound.Select
            Pad.B -> UiSound.Back
            Pad.L1, Pad.R1, Pad.L2, Pad.R2 -> UiSound.Tab
            Pad.Select -> null
        }

        /** Config volume level (1–3) to SoundPool volume. */
        fun volume(level: Int): Float = when (level) {
            1 -> 0.3f
            3 -> 1f
            else -> 0.6f
        }
    }
}
