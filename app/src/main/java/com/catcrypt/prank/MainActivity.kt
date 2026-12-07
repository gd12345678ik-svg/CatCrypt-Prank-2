
package com.catcrypt.prank

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.graphics.Matrix
import android.graphics.SurfaceTexture
import android.graphics.drawable.GradientDrawable
import android.media.MediaPlayer
import android.net.Uri
import android.view.Gravity
import android.view.Surface
import android.view.TextureView
import android.view.View
import android.view.WindowManager
import android.widget.Button
import android.widget.EditText
import android.widget.FrameLayout
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Toast
import kotlin.math.max

class MainActivity : Activity() {

    private val password = "monet67foid"
    private var player: MediaPlayer? = null
    private var videoSurface: Surface? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        window.addFlags(WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON)
        showWelcome()
    }

    private fun fullscreen() {
        window.decorView.systemUiVisibility = (
            View.SYSTEM_UI_FLAG_FULLSCREEN
                or View.SYSTEM_UI_FLAG_HIDE_NAVIGATION
                or View.SYSTEM_UI_FLAG_IMMERSIVE_STICKY
                or View.SYSTEM_UI_FLAG_LAYOUT_FULLSCREEN
                or View.SYSTEM_UI_FLAG_LAYOUT_HIDE_NAVIGATION
                or View.SYSTEM_UI_FLAG_LAYOUT_STABLE
            )
    }

    override fun onWindowFocusChanged(hasFocus: Boolean) {
        super.onWindowFocusChanged(hasFocus)
        if (hasFocus) fullscreen()
    }

    private fun showWelcome() {
        fullscreen()
        val layout = makeLayout()

        addText(
            layout,
            "ВНИМАНИЕ!\nВозможны мигающие изображения и громкий звук."
        )

        addButton(layout, "Я СОГЛАСЕН") { playVideo() }
        addButton(layout, "ОТМЕНА") { finish() }

        setContentView(layout)
    }

    private fun playVideo() {
        fullscreen()

        val id = resources.getIdentifier(
            "prank_video", "raw", packageName
        )

        if (id == 0) {
            Toast.makeText(this, "Видео не найдено", Toast.LENGTH_LONG).show()
            showPassword()
            return
        }

        val frame = FrameLayout(this).apply {
            setBackgroundColor(Color.BLACK)
            clipChildren = true
            clipToPadding = true
        }

        val texture = TextureView(this)

        frame.addView(
            texture,
            FrameLayout.LayoutParams(
                FrameLayout.LayoutParams.MATCH_PARENT,
                FrameLayout.LayoutParams.MATCH_PARENT
            )
        )

        val exit = TextView(this).apply {
            text = "Выйти"
            textSize = 12f
            gravity = Gravity.CENTER
            setTextColor(Color.WHITE)
            alpha = 0.65f
            setPadding(18, 8, 18, 8)
            background = GradientDrawable().apply {
                setColor(Color.argb(90, 0, 0, 0))
                cornerRadius = 20f
            }
            setOnClickListener {
                releasePlayer()
                finish()
            }
        }

        val exitParams = FrameLayout.LayoutParams(
            FrameLayout.LayoutParams.WRAP_CONTENT,
            FrameLayout.LayoutParams.WRAP_CONTENT,
            Gravity.BOTTOM or Gravity.CENTER_HORIZONTAL
        ).apply {
            bottomMargin = 24
        }

        frame.addView(exit, exitParams)
        setContentView(frame)

        texture.surfaceTextureListener =
            object : TextureView.SurfaceTextureListener {

                override fun onSurfaceTextureAvailable(
                    surfaceTexture: SurfaceTexture,
                    width: Int,
                    height: Int
                ) {
                    val surface = Surface(surfaceTexture)
                    videoSurface = surface

                    val mp = MediaPlayer()
                    player = mp

                    try {
                        mp.setDataSource(
                            this@MainActivity,
                            Uri.parse("android.resource://$packageName/$id")
                        )
                        mp.setSurface(surface)

                        mp.setOnPreparedListener { media ->
                            val videoWidth = media.videoWidth.toFloat()
                            val videoHeight = media.videoHeight.toFloat()

                            if (videoWidth > 0 && videoHeight > 0) {
                                val scale = max(
                                    width.toFloat() / videoWidth,
                                    height.toFloat() / videoHeight
                                )

                                val matrix = Matrix()
                                matrix.setScale(
                                    scale,
                                    scale,
                                    width / 2f,
                                    height / 2f
                                )
                                texture.setTransform(matrix)
                            }

                            media.start()
                        }

                        mp.setOnCompletionListener {
                            releasePlayer()
                            showPassword()
                        }

                        mp.setOnErrorListener { _, _, _ ->
                            releasePlayer()
                            Toast.makeText(
                                this@MainActivity,
                                "Ошибка воспроизведения видео",
                                Toast.LENGTH_LONG
                            ).show()
                            showPassword()
                            true
                        }

                        mp.prepareAsync()

                    } catch (e: Exception) {
                        releasePlayer()
                        Toast.makeText(
                            this@MainActivity,
                            "Не удалось открыть видео",
                            Toast.LENGTH_LONG
                        ).show()
                        showPassword()
                    }
                }

                override fun onSurfaceTextureSizeChanged(
                    surface: SurfaceTexture,
                    width: Int,
                    height: Int
                ) {}

                override fun onSurfaceTextureDestroyed(
                    surface: SurfaceTexture
                ): Boolean {
                    releasePlayer()
                    return true
                }

                override fun onSurfaceTextureUpdated(
                    surface: SurfaceTexture
                ) {}
            }
    }

    private fun releasePlayer() {
        try {
            player?.release()
        } catch (_: Exception) {}

        player = null

        try {
            videoSurface?.release()
        } catch (_: Exception) {}

        videoSurface = null
    }

    private fun showPassword() {
        fullscreen()
        val layout = makeLayout()

        addText(
            layout,
            "Ну привет ты попался на винлокер у тебя есть 20 минут чтобы ввести пароль иначе телефон заблокируется навсегда тг-*oggramma@7"
        )

        val input = EditText(this).apply {
            hint = "Введите пароль"
            setTextColor(Color.WHITE)
            setHintTextColor(Color.LTGRAY)
        }

        layout.addView(input)

        addButton(layout, "ПОДТВЕРДИТЬ") {
            if (input.text.toString() == password) {
                showReveal()
            } else {
                Toast.makeText(
                    this,
                    "Неверный пароль",
                    Toast.LENGTH_SHORT
                ).show()
            }
        }

        addButton(layout, "Выйти") { finish() }

        setContentView(layout)
    }

    private fun showReveal() {
        fullscreen()
        val layout = makeLayout()

        addText(
            layout,
            "Вы попались на WinLocker!\nПросим извинения\n\nЭто розыгрыш. Телефон не заблокирован."
        )

        addText(layout, "Telegram: @ogramma27377")
        addButton(layout, "Выйти") { finish() }

        setContentView(layout)
    }

    private fun makeLayout(): LinearLayout {
        return LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER
            setPadding(24, 24, 24, 24)
            setBackgroundColor(Color.rgb(15, 15, 15))
        }
    }

    private fun addText(layout: LinearLayout, value: String) {
        layout.addView(
            TextView(this).apply {
                text = value
                textSize = 20f
                gravity = Gravity.CENTER
                setTextColor(Color.WHITE)
                setPadding(12, 24, 12, 24)
            }
        )
    }

    private fun addButton(
        layout: LinearLayout,
        value: String,
        action: () -> Unit
    ) {
        layout.addView(
            Button(this).apply {
                text = value
                setOnClickListener { action() }
            }
        )
    }

    override fun onDestroy() {
        releasePlayer()
        super.onDestroy()
    }
}
