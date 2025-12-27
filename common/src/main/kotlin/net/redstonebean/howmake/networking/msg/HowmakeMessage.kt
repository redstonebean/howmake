package net.redstonebean.howmake.networking.msg

import dev.architectury.networking.NetworkChannel
import dev.architectury.networking.NetworkManager.PacketContext
import net.redstonebean.howmake.Howmake
import net.redstonebean.howmake.networking.HowmakeNetworking
import net.redstonebean.howmake.networking.handler.applyOnClient
import net.redstonebean.howmake.networking.handler.applyOnServer
import net.fabricmc.api.EnvType
import net.minecraft.network.FriendlyByteBuf
import net.minecraft.server.level.ServerPlayer
import java.util.function.Supplier

sealed interface HowmakeMessage

sealed interface HowmakeMessageC2S : HowmakeMessage {
    fun sendToServer() {
        HowmakeNetworking.CHANNEL.sendToServer(this)
    }
}

sealed interface HowmakeMessageS2C : HowmakeMessage {
    fun sendToPlayer(player: ServerPlayer) {
        HowmakeNetworking.CHANNEL.sendToPlayer(player, this)
    }

    fun sendToPlayers(players: Iterable<ServerPlayer>) {
        HowmakeNetworking.CHANNEL.sendToPlayers(players, this)
    }
}

sealed interface HowmakeMessageCompanion<T : HowmakeMessage> {
    val type: Class<T>

    fun decode(buf: FriendlyByteBuf): T

    fun T.encode(buf: FriendlyByteBuf)

    fun apply(msg: T, supplier: Supplier<PacketContext>) {
        val ctx = supplier.get()
        when (ctx.env) {
            EnvType.SERVER, null -> {
                Howmake.LOGGER.debug("Server received packet from {}: {}", ctx.player.name.string, this)
                when (msg) {
                    is HowmakeMessageC2S -> msg.applyOnServer(ctx)
                    else -> Howmake.LOGGER.warn("Message not handled on server: {}", msg::class)
                }
            }
            EnvType.CLIENT -> {
                Howmake.LOGGER.debug("Client received packet: {}", this)
                when (msg) {
                    is HowmakeMessageS2C -> msg.applyOnClient(ctx)
                    else -> Howmake.LOGGER.warn("Message not handled on client: {}", msg::class)
                }
            }
        }
    }

    fun register(channel: NetworkChannel) {
        channel.register(type, { msg, buf -> msg.encode(buf) }, ::decode, ::apply)
    }
}
