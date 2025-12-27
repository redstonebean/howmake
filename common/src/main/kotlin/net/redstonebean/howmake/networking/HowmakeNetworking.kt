package net.redstonebean.howmake.networking

import dev.architectury.networking.NetworkChannel
import net.redstonebean.howmake.Howmake
import net.redstonebean.howmake.networking.msg.HowmakeMessageCompanion

object HowmakeNetworking {
    val CHANNEL: NetworkChannel = NetworkChannel.create(Howmake.id("networking_channel"))

    fun init() {
        for (subclass in HowmakeMessageCompanion::class.sealedSubclasses) {
            subclass.objectInstance?.register(CHANNEL)
        }
    }
}
