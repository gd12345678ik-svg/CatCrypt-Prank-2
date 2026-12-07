package com.catcrypt.prank

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.view.Gravity
import android.view.View
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.VideoView
import android.widget.EditText
import android.widget.Toast

class MainActivity : Activity() {
    private val password = "monet67foid"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        showWelcome()
    }

    private fun showWelcome() {
        val layout = makeLayout()
        addText(layout, "ВНИМАНИЕ!\nВозможны мигающие изображения и громкий звук.")
        addButton(layout, "Я СОГЛАСЕН") { playVideo() }
        addButton(layout, "ОТМЕНА") { finish() }
        show(layout)
    }

    private fun playVideo() {
        val layout = makeLayout()
        val video = VideoView(this)
        layout.addView(video, LinearLayout.LayoutParams(-1, 0, 1f))
        addButton(layout, "Выйти") { finish() }
        show(layout)

        val id = resources.getIdentifier("prank_video", "raw", packageName)
        if (id == 0) {
            Toast.makeText(this, "Видео ещё не добавлено", Toast.LENGTH_LONG).show()
            showPassword()
            return
        }

        video.setVideoPath("android.resource://$packageName/$id")
        video.setOnCompletionListener { showPassword() }
        video.start()
    }

    private fun showPassword() {
        val layout = makeLayout()
        addText(layout, "Ну привет ты попался на винлокер у тебя есть 20 минут чтобы ввести пароль иначе телефон заблокируется навсегда тг-*oggramma@7")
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
        show(layout)
    }

    private fun showReveal() {
        val layout = makeLayout()
        addText(layout, "Вы попались на WinLocker!\nПросим извинения\n\nЭто розыгрыш. Телефон не заблокирован.")
        addButton(layout, "Выйти") { finish() }
        show(layout)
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

    private fun addButton(layout: LinearLayout, value: String, action: () -> Unit) {
        layout.addView(Button(this).apply {
            text = value
            setOnClickListener { action() }
        })
    }

    private fun show(layout: LinearLayout) {
        setContentView(layout)
    }
}
