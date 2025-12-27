package net.redstonebean.howmake.forge

import net.redstonebean.howmake.Howmake
import net.minecraftforge.fml.event.lifecycle.FMLDedicatedServerSetupEvent

object ForgeHowmakeServer {
    @Suppress("UNUSED_PARAMETER")
    fun init(event: FMLDedicatedServerSetupEvent) {
        Howmake.initServer()
    }
}
