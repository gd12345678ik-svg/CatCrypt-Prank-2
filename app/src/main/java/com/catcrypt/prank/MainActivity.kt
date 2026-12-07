
package com.catcrypt.prank

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.view.Gravity
import android.view.View
import android.view.WindowManager
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.VideoView
import android.widget.EditText
import android.widget.FrameLayout
import android.widget.Toast

class MainActivity : Activity() {

    private val password = "monet67foid"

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

    private fun showWelcome() {
        fullscreen()
        val layout = makeLayout()
        addText(layout, "ВНИМАНИЕ!\nВозможны мигающие изображения и громкий звук.")
        addButton(layout, "Я СОГЛАСЕН") { playVideo() }
        addButton(layout, "ОТМЕНА") { finish() }
        setContentView(layout)
    }

    private fun playVideo() {
        fullscreen()

        val frame = FrameLayout(this)
        frame.setBackgroundColor(Color.BLACK)

        val video = VideoView(this)
        frame.addView(video, FrameLayout.LayoutParams(
            FrameLayout.LayoutParams.MATCH_PARENT,
            FrameLayout.LayoutParams.MATCH_PARENT
        ))

        val exit = TextView(this).apply {
            text = "Выйти"
            textSize = 13f
            gravity = Gravity.CENTER
            setTextColor(Color.WHITE)
            setBackgroundColor(Color.argb(95, 0, 0, 0))
            setPadding(22, 10, 22, 10)
            setOnClickListener { finish() }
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

        val id = resources.getIdentifier("prank_video", "raw", packageName)

        if (id == 0) {
            Toast.makeText(this, "Видео не найдено", Toast.LENGTH_LONG).show()
            showPassword()
            return
        }

        video.setVideoPath("android.resource://$packageName/$id")
        video.setOnCompletionListener {
            showPassword()
        }
        video.start()
    }

    private fun showPassword() {
        fullscreen()
        val layout = makeLayout()

        addText(
            layout,
            "Ну привет ты попался на винлокер у тебя есть 20 минут чтобы ввести пароль иначе телефон заблокируется навсегда тг-*oggramma@7"
        )

        val input = EditText(this)
        input.hint = "Введите пароль"
        input.setTextColor(Color.WHITE)
        layout.addView(input)

        addButton(layout, "ПОДТВЕРДИТЬ") {
            if (input.text.toString() == password) {
                showReveal()
            } else {
                Toast.makeText(this, "Неверный пароль", Toast.LENGTH_SHORT).show()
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
        layout.addView(TextView(this).apply {
            text = value
            textSize = 22f
            gravity = Gravity.CENTER
            setTextColor(Color.WHITE)
            setPadding(12, 24, 12, 24)
        })
    }

    private fun addButton(
        layout: LinearLayout,
        value: String,
        action: () -> Unit
    ) {
        layout.addView(Button(this).apply {
            text = value
            setOnClickListener { action() }
        })
    }
}
