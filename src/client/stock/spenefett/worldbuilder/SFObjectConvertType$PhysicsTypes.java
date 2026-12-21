// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.worldbuilder;

public final class SFObjectConvertType$PhysicsTypes
extends Enum {
    public static final /* enum */ SFObjectConvertType$PhysicsTypes PHY_STATIC = new SFObjectConvertType$PhysicsTypes("PHY_STATIC", 0, "static", 1);
    public static final /* enum */ SFObjectConvertType$PhysicsTypes PHY_LIQUID = new SFObjectConvertType$PhysicsTypes("PHY_LIQUID", 1, "liquid", 2);
    public static final /* enum */ SFObjectConvertType$PhysicsTypes PHY_WATERFALL = new SFObjectConvertType$PhysicsTypes("PHY_WATERFALL", 2, "waterfall", 4);
    public static final /* enum */ SFObjectConvertType$PhysicsTypes PHY_RIVER = new SFObjectConvertType$PhysicsTypes("PHY_RIVER", 3, "river", 8);
    public static final /* enum */ SFObjectConvertType$PhysicsTypes PHY_TOMBSTONE = new SFObjectConvertType$PhysicsTypes("PHY_TOMBSTONE", 4, "tombstone", 16);
    public static final /* enum */ SFObjectConvertType$PhysicsTypes PHY_LADDER = new SFObjectConvertType$PhysicsTypes("PHY_LADDER", 5, "ladder", 32);
    public static final /* enum */ SFObjectConvertType$PhysicsTypes PHY_CHARACTER = new SFObjectConvertType$PhysicsTypes("PHY_CHARACTER", 6, "character", 64);
    public static final /* enum */ SFObjectConvertType$PhysicsTypes PHY_MOUNT = new SFObjectConvertType$PhysicsTypes("PHY_MOUNT", 7, "mount", 128);
    public static final /* enum */ SFObjectConvertType$PhysicsTypes PHY_TANK = new SFObjectConvertType$PhysicsTypes("PHY_TANK", 8, "tank", 512);
    public static final /* enum */ SFObjectConvertType$PhysicsTypes PHY_SMALLBOAT = new SFObjectConvertType$PhysicsTypes("PHY_SMALLBOAT", 9, "smallboat", 256);
    public static final /* enum */ SFObjectConvertType$PhysicsTypes PHY_LARGEBOAT = new SFObjectConvertType$PhysicsTypes("PHY_LARGEBOAT", 10, "largeboat", 1024);
    public static final /* enum */ SFObjectConvertType$PhysicsTypes PHY_ELEVATOR = new SFObjectConvertType$PhysicsTypes("PHY_ELEVATOR", 11, "elevator", 2048);
    public static final /* enum */ SFObjectConvertType$PhysicsTypes PHY_SPAWNABLE = new SFObjectConvertType$PhysicsTypes("PHY_SPAWNABLE", 12, "spawnablestructure", 4096);
    public static final /* enum */ SFObjectConvertType$PhysicsTypes PHY_WILDLIFE = new SFObjectConvertType$PhysicsTypes("PHY_WILDLIFE", 13, "wildlife", 8192);
    public static final /* enum */ SFObjectConvertType$PhysicsTypes PHY_REPULSIVE = new SFObjectConvertType$PhysicsTypes("PHY_REPULSIVE", 14, "repulsive", 16384);
    public static final /* enum */ SFObjectConvertType$PhysicsTypes PHY_MEDIUMBOAT = new SFObjectConvertType$PhysicsTypes("PHY_MEDIUMBOAT", 15, "mediumboat", 32768);
    public static final /* enum */ SFObjectConvertType$PhysicsTypes PHY_TARGETABLENONCOLLIDER = new SFObjectConvertType$PhysicsTypes("PHY_TARGETABLENONCOLLIDER", 16, "targetablenoncollider", 65536);
    public static final /* enum */ SFObjectConvertType$PhysicsTypes PHY_SEAMONSTER = new SFObjectConvertType$PhysicsTypes("PHY_SEAMONSTER", 17, "seamonster", 131072);
    public static final /* enum */ SFObjectConvertType$PhysicsTypes PHY_BIPEDMONSTER = new SFObjectConvertType$PhysicsTypes("PHY_BIPEDMONSTER", 18, "bipedmonster", 262144);
    public static final /* enum */ SFObjectConvertType$PhysicsTypes PHY_QUADPEDMONSTER = new SFObjectConvertType$PhysicsTypes("PHY_QUADPEDMONSTER", 19, "quadpedmonster", 524288);
    public static final /* enum */ SFObjectConvertType$PhysicsTypes PHY_FLYINGMONSTER = new SFObjectConvertType$PhysicsTypes("PHY_FLYINGMONSTER", 20, "flyingmonster", 0x100000);
    private String bvvp;
    private int Value;
    private static final /* synthetic */ SFObjectConvertType$PhysicsTypes[] bvvq;

    public static SFObjectConvertType$PhysicsTypes[] values() {
        return (SFObjectConvertType$PhysicsTypes[])bvvq.clone();
    }

    public static SFObjectConvertType$PhysicsTypes valueOf(String string) {
        return Enum.valueOf(SFObjectConvertType$PhysicsTypes.class, string);
    }

    /*
     * WARNING - void declaration
     */
    private SFObjectConvertType$PhysicsTypes() {
        void var4_2;
        void var3_1;
        void var2_-1;
        void var1_-1;
        this.bvvp = var3_1;
        this.Value = var4_2;
    }

    public String getXMLType() {
        return this.bvvp;
    }

    public int getValue() {
        return this.Value;
    }

    private static /* synthetic */ SFObjectConvertType$PhysicsTypes[] sye() {
        return new SFObjectConvertType$PhysicsTypes[]{PHY_STATIC, PHY_LIQUID, PHY_WATERFALL, PHY_RIVER, PHY_TOMBSTONE, PHY_LADDER, PHY_CHARACTER, PHY_MOUNT, PHY_TANK, PHY_SMALLBOAT, PHY_LARGEBOAT, PHY_ELEVATOR, PHY_SPAWNABLE, PHY_WILDLIFE, PHY_REPULSIVE, PHY_MEDIUMBOAT, PHY_TARGETABLENONCOLLIDER, PHY_SEAMONSTER, PHY_BIPEDMONSTER, PHY_QUADPEDMONSTER, PHY_FLYINGMONSTER};
    }

    static {
        bvvq = SFObjectConvertType$PhysicsTypes.sye();
    }
}

