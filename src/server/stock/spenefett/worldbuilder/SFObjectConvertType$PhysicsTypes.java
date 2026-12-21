// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.worldbuilder;

public enum SFObjectConvertType$PhysicsTypes {
    PHY_STATIC("static", 1),
    PHY_LIQUID("liquid", 2),
    PHY_WATERFALL("waterfall", 4),
    PHY_RIVER("river", 8),
    PHY_TOMBSTONE("tombstone", 16),
    PHY_LADDER("ladder", 32),
    PHY_CHARACTER("character", 64),
    PHY_MOUNT("mount", 128),
    PHY_TANK("tank", 512),
    PHY_SMALLBOAT("smallboat", 256),
    PHY_LARGEBOAT("largeboat", 1024),
    PHY_ELEVATOR("elevator", 2048),
    PHY_SPAWNABLE("spawnablestructure", 4096),
    PHY_WILDLIFE("wildlife", 8192),
    PHY_REPULSIVE("repulsive", 16384),
    PHY_MEDIUMBOAT("mediumboat", 32768),
    PHY_TARGETABLENONCOLLIDER("targetablenoncollider", 65536),
    PHY_SEAMONSTER("seamonster", 131072),
    PHY_BIPEDMONSTER("bipedmonster", 262144),
    PHY_QUADPEDMONSTER("quadpedmonster", 524288),
    PHY_FLYINGMONSTER("flyingmonster", 0x100000);

    private String Ri;
    private int Value;

    /*
     * WARNING - void declaration
     */
    private SFObjectConvertType$PhysicsTypes() {
        void var4_2;
        void var3_1;
        this.Ri = var3_1;
        this.Value = var4_2;
    }

    public String getXMLType() {
        return this.Ri;
    }

    public int getValue() {
        return this.Value;
    }
}

