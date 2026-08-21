package com.addyberry.tinytrinkets.common.blockstateproperties;

import net.minecraft.util.StringRepresentable;

public enum GeodeShape implements StringRepresentable {
    FULL("full"),
    UP("UP"),
    DOWN("DOWN"),
    NORTH("NORTH"),
    SOUTH("SOUTH"),
    EAST("EAST"),
    WEST("WEST");

    private final String name;

    GeodeShape(String name) {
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
