package org.schabi.newpipe.views

import android.content.Context
import android.util.AttributeSet
import android.view.MotionEvent
import androidx.viewpager.widget.ViewPager

/**
 * ViewPager with touch-swiping disabled by default so horizontal swipes
 * can be handled by the parent activity's bottom navigation bar.
 */
class NonSwipeableViewPager @JvmOverloads constructor(
    context: Context,
    attrs: AttributeSet? = null
) : ViewPager(context, attrs) {

    var isSwipeEnabled: Boolean = true

    override fun canScrollHorizontally(direction: Int): Boolean {
        return isSwipeEnabled && super.canScrollHorizontally(direction)
    }

    override fun onInterceptTouchEvent(ev: MotionEvent?): Boolean {
        return isSwipeEnabled && super.onInterceptTouchEvent(ev)
    }

    override fun onTouchEvent(ev: MotionEvent?): Boolean {
        return isSwipeEnabled && super.onTouchEvent(ev)
    }
}
