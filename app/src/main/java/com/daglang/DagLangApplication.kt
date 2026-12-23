
package com.daglang

import android.app.Application
import com.daglang.core.data.android.seeder.LearningItemSeeder
import dagger.hilt.android.HiltAndroidApp
import javax.inject.Inject
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.launch

@HiltAndroidApp
class DagLangApplication : Application() {

    @Inject
    lateinit var learningItemSeeder: LearningItemSeeder

    private val applicationScope =
        CoroutineScope(SupervisorJob() + Dispatchers.IO)

    override fun onCreate() {
        super.onCreate()

        applicationScope.launch {
            learningItemSeeder.seedIfEmpty()
        }
    }
}