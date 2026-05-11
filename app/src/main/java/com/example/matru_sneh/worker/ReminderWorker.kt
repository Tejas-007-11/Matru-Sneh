package com.example.matru_sneh.worker

import android.content.Context
import androidx.work.CoroutineWorker
import androidx.work.WorkerParameters

class ReminderWorker(context: Context, params: WorkerParameters) : CoroutineWorker(context, params) {
    override suspend fun doWork(): Result {
        // In a real app, this would trigger a system notification
        // For this MVP, we just return success
        return Result.success()
    }
}