package net.redstonebean.howmake

import net.redstonebean.howmake.config.HowmakeClientConfig
import me.shedaniel.autoconfig.AutoConfig
import net.minecraft.client.gui.screens.Screen

object HowmakeClient {
    fun init() {
        HowmakeClientConfig.init()
    }

    fun getConfigScreen(parent: Screen): Screen {
        return AutoConfig.getConfigScreen(HowmakeClientConfig.GlobalConfig::class.java, parent).get()
    }
}
