package net.redstonebean.howmake.fabric

import net.redstonebean.howmake.HowmakeClient
import net.fabricmc.api.ClientModInitializer

object FabricHowmakeClient : ClientModInitializer {
    override fun onInitializeClient() {
        HowmakeClient.init()
    }
}
