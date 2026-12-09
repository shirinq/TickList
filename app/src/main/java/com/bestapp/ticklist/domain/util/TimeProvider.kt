package com.bestapp.ticklist.domain.util

fun interface TimeProvider {
    fun nowMillis(): Long
}