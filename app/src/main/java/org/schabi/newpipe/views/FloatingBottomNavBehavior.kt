package org.schabi.newpipe.views

import android.content.Context
import android.util.AttributeSet
import android.view.View
import android.view.ViewGroup
import androidx.coordinatorlayout.widget.CoordinatorLayout
import androidx.core.view.ViewCompat

/**
 * Slides the floating bottom navigation bar out of view on downward scroll
 * and back into view on upward scroll.
 */
class FloatingBottomNavBehavior @JvmOverloads constructor(
    context: Context? = null,
    attrs: AttributeSet? = null
) : CoordinatorLayout.Behavior<View>(context, attrs) {

    private var isHidden = false

    override fun onStartNestedScroll(
        coordinatorLayout: CoordinatorLayout,
        child: View,
        directTargetChild: View,
        target: View,
        axes: Int,
        type: Int
    ): Boolean {
        return axes == ViewCompat.SCROLL_AXIS_VERTICAL
    }

    override fun onNestedScroll(
        coordinatorLayout: CoordinatorLayout,
        child: View,
        target: View,
        dxConsumed: Int,
        dyConsumed: Int,
        dxUnconsumed: Int,
        dyUnconsumed: Int,
        type: Int,
        consumed: IntArray
    ) {
        if (child.visibility != View.VISIBLE) {
            return
        }
        if (dyConsumed > SCROLL_THRESHOLD && !isHidden) {
            isHidden = true
            val lp = child.layoutParams as? ViewGroup.MarginLayoutParams
            val bottomMargin = lp?.bottomMargin ?: 0
            child.animate()
                .translationY((child.height + bottomMargin).toFloat())
                .setDuration(ANIM_DURATION_MS)
                .start()
        } else if (dyConsumed < -SCROLL_THRESHOLD && isHidden) {
            isHidden = false
            child.animate()
                .translationY(0f)
                .setDuration(ANIM_DURATION_MS)
                .start()
        }
    }

    companion object {
        private const val SCROLL_THRESHOLD = 4
        private const val ANIM_DURATION_MS = 180L
    }
}
