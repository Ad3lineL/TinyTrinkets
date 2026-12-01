package com.addyberry.tinytrinkets.common.block;

import net.minecraft.util.StringRepresentable;

public enum PetalType implements StringRepresentable {
    NONE("none"),
    SUN("sun"),
    MOON("moon");

    private final String name;

    private PetalType(String name) {
        this.name = name;
    }

    @Override
    public String toString() {
        return this.getSerializedName();
    }

    @Override
    public String getSerializedName() {
        return this.name;
    }
}
