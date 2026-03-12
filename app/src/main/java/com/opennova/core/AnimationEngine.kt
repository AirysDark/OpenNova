package com.opennova.core

enum class DesktopAnimation {
    NONE,
    FADE,
    ZOOM,
    CUBE,
    STACK
}

object AnimationEngine {
    var currentAnimation: DesktopAnimation = DesktopAnimation.NONE
}
