package com.example.datakewarganegaraan

import java.util.concurrent.Executors

object AppExecutor {
    private val diskIO = Executors.newSingleThreadExecutor()

    fun runOnDiskIO(task: () -> Unit) {
        diskIO.execute(task)
    }
}