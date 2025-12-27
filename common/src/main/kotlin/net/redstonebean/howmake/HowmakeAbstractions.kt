@file:JvmName("HowmakeAbstractions")

package net.redstonebean.howmake

import dev.architectury.injectables.annotations.ExpectPlatform
import net.redstonebean.howmake.registry.HowmakeRegistrar

fun initRegistries(vararg registries: HowmakeRegistrar<*>) {
    for (registry in registries) {
        initRegistry(registry)
    }
}

@ExpectPlatform
fun <T : Any> initRegistry(registrar: HowmakeRegistrar<T>) {
    throw AssertionError()
}
