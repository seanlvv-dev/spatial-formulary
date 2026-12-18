package com.seanlvv.spatialformulary.platform

import android.app.Application
import com.pico.spatial.ui.foundation.dsl.launch
import com.seanlvv.spatialformulary.mainApp

class SpatialApplication : Application() {
    override fun onCreate() {
        super.onCreate()
        launch(::mainApp)
    }
}
