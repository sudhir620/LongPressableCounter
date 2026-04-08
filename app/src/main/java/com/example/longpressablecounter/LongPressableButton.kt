package com.example.longpressablecounter

import android.content.Context
import android.util.AttributeSet
import android.view.MotionEvent
import android.view.View
import androidx.appcompat.widget.AppCompatButton
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.isActive
import kotlinx.coroutines.launch

class LongPressableButton @JvmOverloads constructor(
    context: Context,
    attrs: AttributeSet? = null
) : AppCompatButton(context, attrs), View.OnTouchListener {
    private var job: Job? = null
    private var invokeAction: (() -> Unit)? = null

    init {
        setOnTouchListener(this)
    }

    fun setInvokeAction(action: () -> Unit) {
        invokeAction = action
    }

    private fun startLongPress() {
        val pressStartTime = System.currentTimeMillis()
        job = CoroutineScope(Dispatchers.Main).launch {
            delay(500)
            while (isActive) {
                invokeAction?.invoke()
                val elapsed = System.currentTimeMillis() - pressStartTime
                val delayTime = (200 - elapsed * 0.05).coerceAtLeast(20.0).toLong()
                delay(delayTime)
            }
        }
    }

    private fun stopLongPress() {
        job?.cancel()
        job = null
    }

    override fun onDetachedFromWindow() {
        super.onDetachedFromWindow()
        stopLongPress()
    }

    override fun onTouch(p0: View?, event: MotionEvent?): Boolean {
        when (event?.action) {
            MotionEvent.ACTION_DOWN -> startLongPress()
            MotionEvent.ACTION_UP, MotionEvent.ACTION_CANCEL -> stopLongPress()
        }
        return false
    }
}