package net.redstonebean.howmake.forge

import dev.architectury.platform.forge.EventBuses
import net.redstonebean.howmake.Howmake
import net.redstonebean.howmake.forge.datagen.ForgeHowmakeDatagen
import net.minecraftforge.fml.common.Mod
import thedarkcolour.kotlinforforge.forge.MOD_BUS

@Mod(Howmake.MODID)
class ForgeHowmake {
    init {
        MOD_BUS.apply {
            EventBuses.registerModEventBus(Howmake.MODID, this)
            addListener(ForgeHowmakeClient::init)
            addListener(ForgeHowmakeDatagen::init)
            addListener(ForgeHowmakeServer::init)
        }
        Howmake.init()
    }
}
