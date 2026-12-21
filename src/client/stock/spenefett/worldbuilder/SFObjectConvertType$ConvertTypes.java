// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.worldbuilder;

public final class SFObjectConvertType$ConvertTypes
extends Enum {
    public static final /* enum */ SFObjectConvertType$ConvertTypes DEFAULT = new SFObjectConvertType$ConvertTypes("DEFAULT", 0);
    public static final /* enum */ SFObjectConvertType$ConvertTypes DUMMY = new SFObjectConvertType$ConvertTypes("DUMMY", 1);
    public static final /* enum */ SFObjectConvertType$ConvertTypes TERRAIN = new SFObjectConvertType$ConvertTypes("TERRAIN", 2);
    public static final /* enum */ SFObjectConvertType$ConvertTypes TREE = new SFObjectConvertType$ConvertTypes("TREE", 3);
    public static final /* enum */ SFObjectConvertType$ConvertTypes LIQUID = new SFObjectConvertType$ConvertTypes("LIQUID", 4);
    public static final /* enum */ SFObjectConvertType$ConvertTypes WATERFALL = new SFObjectConvertType$ConvertTypes("WATERFALL", 5);
    public static final /* enum */ SFObjectConvertType$ConvertTypes TOMBSTONE = new SFObjectConvertType$ConvertTypes("TOMBSTONE", 6);
    public static final /* enum */ SFObjectConvertType$ConvertTypes LADDER = new SFObjectConvertType$ConvertTypes("LADDER", 7);
    public static final /* enum */ SFObjectConvertType$ConvertTypes TANK = new SFObjectConvertType$ConvertTypes("TANK", 8);
    public static final /* enum */ SFObjectConvertType$ConvertTypes SMALLBOAT = new SFObjectConvertType$ConvertTypes("SMALLBOAT", 9);
    public static final /* enum */ SFObjectConvertType$ConvertTypes LARGEBOAT = new SFObjectConvertType$ConvertTypes("LARGEBOAT", 10);
    public static final /* enum */ SFObjectConvertType$ConvertTypes ELEVATOR = new SFObjectConvertType$ConvertTypes("ELEVATOR", 11);
    public static final /* enum */ SFObjectConvertType$ConvertTypes CHARACTER = new SFObjectConvertType$ConvertTypes("CHARACTER", 12);
    public static final /* enum */ SFObjectConvertType$ConvertTypes MOUNT = new SFObjectConvertType$ConvertTypes("MOUNT", 13);
    public static final /* enum */ SFObjectConvertType$ConvertTypes SPAWNABLE = new SFObjectConvertType$ConvertTypes("SPAWNABLE", 14);
    private static final /* synthetic */ SFObjectConvertType$ConvertTypes[] bvvo;

    public static SFObjectConvertType$ConvertTypes[] values() {
        return (SFObjectConvertType$ConvertTypes[])bvvo.clone();
    }

    public static SFObjectConvertType$ConvertTypes valueOf(String string) {
        return Enum.valueOf(SFObjectConvertType$ConvertTypes.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFObjectConvertType$ConvertTypes() {
        void var2_-1;
        void var1_-1;
    }

    private static /* synthetic */ SFObjectConvertType$ConvertTypes[] syd() {
        return new SFObjectConvertType$ConvertTypes[]{DEFAULT, DUMMY, TERRAIN, TREE, LIQUID, WATERFALL, TOMBSTONE, LADDER, TANK, SMALLBOAT, LARGEBOAT, ELEVATOR, CHARACTER, MOUNT, SPAWNABLE};
    }

    static {
        bvvo = SFObjectConvertType$ConvertTypes.syd();
    }
}

