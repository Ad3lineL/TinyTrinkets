package com.addyberry.tinytrinkets.common.block;

import net.minecraft.util.StringRepresentable;

public enum GeodeShape implements StringRepresentable {
    FULL("full"),
    UP("up"),
    DOWN("down"),
    NORTH("north"),
    SOUTH("south"),
    EAST("east"),
    WEST("west");

    private final String name;

    private GeodeShape(String name) {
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
