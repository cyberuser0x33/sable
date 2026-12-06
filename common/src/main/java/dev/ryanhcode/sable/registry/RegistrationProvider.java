package dev.ryanhcode.sable.registry;

import net.fabricmc.fabric.api.event.registry.FabricRegistryBuilder;
import net.minecraft.core.Registry;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;

import java.util.function.Supplier;

/**
 * Replacement for Veil's RegistrationProvider: creates a custom (Fabric) registry and registers entries into it.
 */
public final class RegistrationProvider<T> {

    private final Registry<T> registry;

    private RegistrationProvider(final Registry<T> registry) {
        this.registry = registry;
    }

    public static <T> RegistrationProvider<T> get(final ResourceKey<? extends Registry<T>> key, final String modId) {
        return new RegistrationProvider<>(FabricRegistryBuilder.createSimple(key).buildAndRegister());
    }

    public Registry<T> asVanillaRegistry() {
        return this.registry;
    }

    public RegistryObject<T> register(final Identifier id, final Supplier<? extends T> supplier) {
        final T value = supplier.get();
        final var holder = Registry.registerForHolder(this.registry, id, value);
        return new RegistryObject<>(id, holder);
    }
}
