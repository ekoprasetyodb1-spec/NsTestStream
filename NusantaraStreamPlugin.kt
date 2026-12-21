package com.nusantarastream

import android.content.Context
import com.lagradost.cloudstream3.plugins.CloudstreamPlugin
import com.lagradost.cloudstream3.plugins.Plugin

@CloudstreamPlugin
class NusantaraStreamPlugin : Plugin() {
    override fun load(context: Context) {
        registerMainAPI(NusantaraStreamProvider())
    }
}
