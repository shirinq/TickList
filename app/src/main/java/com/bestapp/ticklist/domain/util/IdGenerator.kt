package com.bestapp.ticklist.domain.util

fun interface IdGenerator {
    fun newId(): String
}