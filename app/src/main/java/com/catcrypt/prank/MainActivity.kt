
private fun playVideo() {
    fullscreen()

    val frame = FrameLayout(this)
    frame.setBackgroundColor(Color.BLACK)

    val video = VideoView(this)
    frame.addView(
        video,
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
        setBackgroundColor(Color.argb(65, 0, 0, 0))
        setPadding(18, 8, 18, 8)
        setOnClickListener { finish() }
    }

    val exitParams = FrameLayout.LayoutParams(
        FrameLayout.LayoutParams.WRAP_CONTENT,
        FrameLayout.LayoutParams.WRAP_CONTENT,
        Gravity.BOTTOM or Gravity.CENTER_HORIZONTAL
    ).apply {
        bottomMargin = 20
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
    video.setOnPreparedListener {
        video.start()
    }
    video.setOnCompletionListener {
        showPassword()
    }
}
