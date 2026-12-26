package com.draco.purr.utils

import android.annotation.SuppressLint
import android.graphics.Point
import android.os.Build
import android.view.Display
import com.draco.purr.models.IWindowManager
import com.draco.purr.models.WindowManagerGlobal
import org.lsposed.hiddenapibypass.HiddenApiBypass

@SuppressLint("PrivateApi")
class WM {
    companion object {
        const val USER_ID = -3
    }

    /**
     * IWindowManager instance
     */
    private val iWindowManager: Any

    init {
        /* Unblock private APIs for this process (takes effect immediately) */
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.P)
            HiddenApiBypass.addHiddenApiExemptions("Landroid/view/")

        /* Resolve window manager */
        iWindowManager = Class.forName(WindowManagerGlobal.className)
            .getMethod(WindowManagerGlobal.getWindowManagerService)
            .invoke(null)!!
    }

    /**
     * Set display resolution
     */
    fun setResolution(x: Int, y: Int) {
        Class.forName(IWindowManager.className)
            .getMethod(
                IWindowManager.setForcedDisplaySize,
                Int::class.javaPrimitiveType,
                Int::class.javaPrimitiveType,
                Int::class.javaPrimitiveType
            )
            .invoke(
                iWindowManager,
                Display.DEFAULT_DISPLAY,
                x,
                y
            )
    }

    /**
     * Return real display size
     */
    fun getRealResolution(): Point {
        val point = Point()
        Class.forName(IWindowManager.className)
            .getMethod(
                IWindowManager.getInitialDisplaySize,
                Int::class.javaPrimitiveType,
                Point::class.javaObjectType
            )
            .invoke(
                iWindowManager,
                Display.DEFAULT_DISPLAY,
                point
            )

        return point
    }

    /**
     * Clear display resolution
     */
    fun clearResolution() {
        Class.forName(IWindowManager.className)
            .getMethod(
                IWindowManager.clearForcedDisplaySize,
                Int::class.javaPrimitiveType
            )
            .invoke(
                iWindowManager,
                Display.DEFAULT_DISPLAY
            )
    }

    /**
     * Set display density
     */
    fun setDisplayDensity(density: Int) {
        if (Build.VERSION.SDK_INT <= Build.VERSION_CODES.N_MR1)
            Class.forName(IWindowManager.className)
                .getMethod(
                    IWindowManager.setForcedDisplayDensity,
                    Int::class.javaPrimitiveType,
                    Int::class.javaPrimitiveType
                )
                .invoke(
                    iWindowManager,
                    Display.DEFAULT_DISPLAY,
                    density
                )
        else
            Class.forName(IWindowManager.className)
                .getMethod(
                    IWindowManager.setForcedDisplayDensityForUser,
                    Int::class.javaPrimitiveType,
                    Int::class.javaPrimitiveType,
                    Int::class.javaPrimitiveType
                )
                .invoke(
                    iWindowManager,
                    Display.DEFAULT_DISPLAY,
                    density,
                    USER_ID
                )
    }

    /**
     * Clear display density
     */
    fun clearDisplayDensity() {
        if (Build.VERSION.SDK_INT <= Build.VERSION_CODES.N_MR1)
            Class.forName(IWindowManager.className)
                .getMethod(
                    IWindowManager.clearForcedDisplayDensity,
                    Int::class.javaPrimitiveType
                )
                .invoke(
                    iWindowManager,
                    Display.DEFAULT_DISPLAY
                )
        else
            Class.forName(IWindowManager.className)
                .getMethod(
                    IWindowManager.clearForcedDisplayDensityForUser,
                    Int::class.javaPrimitiveType,
                    Int::class.javaPrimitiveType
                )
                .invoke(
                    iWindowManager,
                    Display.DEFAULT_DISPLAY,
                    USER_ID
                )
    }

    /**
     * Return real display size
     */
    fun getRealDensity(): Int {
        return Class.forName(IWindowManager.className)
            .getMethod(
                IWindowManager.getInitialDisplayDensity,
                Int::class.javaPrimitiveType
            )
            .invoke(
                iWindowManager,
                Display.DEFAULT_DISPLAY
            ) as Int
    }
}