package dev.ryanhcode.sable.registry;

import net.minecraft.core.Holder;
import net.minecraft.resources.Identifier;

import java.util.function.Supplier;

/**
 * Replacement for Veil's RegistryObject. Registration is eager, so the value is always present.
 */
public final class RegistryObject<T> implements Supplier<T> {

    private final Identifier id;
    private final Holder<T> holder;

    RegistryObject(final Identifier id, final Holder<T> holder) {
        this.id = id;
        this.holder = holder;
    }

    @Override
    public T get() {
        return this.holder.value();
    }

    public Identifier getId() {
        return this.id;
    }

    public Holder<T> asHolder() {
        return this.holder;
    }
}
