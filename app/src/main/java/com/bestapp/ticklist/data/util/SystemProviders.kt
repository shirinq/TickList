package com.bestapp.ticklist.data.util

import com.bestapp.ticklist.domain.util.IdGenerator
import com.bestapp.ticklist.domain.util.TimeProvider
import java.util.UUID

class SystemTimeProvider : TimeProvider {
    override fun nowMillis(): Long = System.currentTimeMillis()
}

class UuidGenerator : IdGenerator {
    override fun newId(): String = UUID.randomUUID().toString()
}