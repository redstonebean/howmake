package net.redstonebean.howmake.fabric

import com.terraformersmc.modmenu.api.ConfigScreenFactory
import com.terraformersmc.modmenu.api.ModMenuApi
import net.redstonebean.howmake.HowmakeClient

object FabricHowmakeModMenu : ModMenuApi {
    override fun getModConfigScreenFactory() = ConfigScreenFactory(HowmakeClient::getConfigScreen)
}
