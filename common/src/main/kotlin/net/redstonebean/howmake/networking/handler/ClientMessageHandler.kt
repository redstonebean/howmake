package net.redstonebean.howmake.networking.handler

import dev.architectury.networking.NetworkManager.PacketContext
import net.redstonebean.howmake.config.HowmakeServerConfig
import net.redstonebean.howmake.networking.msg.*

fun HowmakeMessageS2C.applyOnClient(ctx: PacketContext) = ctx.queue {
    when (this) {
        is MsgSyncConfigS2C -> {
            HowmakeServerConfig.onSyncConfig(serverConfig)
        }

        // add more client-side message handlers here
    }
}
