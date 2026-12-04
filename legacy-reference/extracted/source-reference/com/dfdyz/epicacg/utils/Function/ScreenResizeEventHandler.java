/*
 * Decompiled with CFR 0.152.
 */
package com.dfdyz.epicacg.utils.Function;

import java.util.Objects;

@FunctionalInterface
public interface ScreenResizeEventHandler {
    public void consume(float var1, float var2);

    default public ScreenResizeEventHandler andThen(ScreenResizeEventHandler after) {
        Objects.requireNonNull(after);
        return (w, h) -> {
            this.consume(w, h);
            after.consume(w, h);
        };
    }
}

