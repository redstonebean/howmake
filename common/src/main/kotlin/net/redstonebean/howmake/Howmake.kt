package net.redstonebean.howmake

import net.minecraft.resources.ResourceLocation
import org.apache.logging.log4j.LogManager
import org.apache.logging.log4j.Logger
import net.redstonebean.howmake.config.HowmakeServerConfig
import net.redstonebean.howmake.networking.HowmakeNetworking
import net.redstonebean.howmake.registry.HowmakeActions

object Howmake {
    const val MODID = "howmake"

    @JvmField
    val LOGGER: Logger = LogManager.getLogger(MODID)

    @JvmStatic
    fun id(path: String) = ResourceLocation(MODID, path)

    fun init() {
        HowmakeServerConfig.init()
        initRegistries(
            HowmakeActions,
        )
        HowmakeNetworking.init()
    }

    fun initServer() {
        HowmakeServerConfig.initServer()
    }
}
