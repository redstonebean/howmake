@file:JvmName("HowmakeAbstractionsImpl")

package net.redstonebean.howmake.fabric

import net.redstonebean.howmake.registry.HowmakeRegistrar
import net.minecraft.core.Registry

fun <T : Any> initRegistry(registrar: HowmakeRegistrar<T>) {
    val registry = registrar.registry
    registrar.init { id, value -> Registry.register(registry, id, value) }
}
