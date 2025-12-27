package net.redstonebean.howmake.fabric

import net.redstonebean.howmake.Howmake
import net.fabricmc.api.ModInitializer

object FabricHowmake : ModInitializer {
    override fun onInitialize() {
        Howmake.init()
    }
}
