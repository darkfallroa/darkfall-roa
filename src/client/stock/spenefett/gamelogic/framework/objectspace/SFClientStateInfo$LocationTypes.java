// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.objectspace;

public final class SFClientStateInfo$LocationTypes
extends Enum {
    public static final /* enum */ SFClientStateInfo$LocationTypes TILE = new SFClientStateInfo$LocationTypes("TILE", 0);
    public static final /* enum */ SFClientStateInfo$LocationTypes DUNGEON = new SFClientStateInfo$LocationTypes("DUNGEON", 1);
    public static final /* enum */ SFClientStateInfo$LocationTypes CHARACTER_CREATOR = new SFClientStateInfo$LocationTypes("CHARACTER_CREATOR", 2);
    private static final /* synthetic */ SFClientStateInfo$LocationTypes[] aafa;

    public static SFClientStateInfo$LocationTypes[] values() {
        return (SFClientStateInfo$LocationTypes[])aafa.clone();
    }

    public static SFClientStateInfo$LocationTypes valueOf(String string) {
        return Enum.valueOf(SFClientStateInfo$LocationTypes.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFClientStateInfo$LocationTypes() {
        void var2_-1;
        void var1_-1;
    }

    private static /* synthetic */ SFClientStateInfo$LocationTypes[] kaz() {
        return new SFClientStateInfo$LocationTypes[]{TILE, DUNGEON, CHARACTER_CREATOR};
    }

    static {
        aafa = SFClientStateInfo$LocationTypes.kaz();
    }
}

