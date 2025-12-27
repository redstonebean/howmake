package net.redstonebean.howmake.fabric

import net.redstonebean.howmake.Howmake
import net.fabricmc.api.DedicatedServerModInitializer

object FabricHowmakeServer : DedicatedServerModInitializer {
    override fun onInitializeServer() {
        Howmake.initServer()
    }
}
