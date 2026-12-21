// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.util;

final class SFTilePropertyFinder$TestingStates
extends Enum {
    public static final /* enum */ SFTilePropertyFinder$TestingStates IDLE = new SFTilePropertyFinder$TestingStates("IDLE", 0);
    public static final /* enum */ SFTilePropertyFinder$TestingStates LOADING_TILE = new SFTilePropertyFinder$TestingStates("LOADING_TILE", 1);
    public static final /* enum */ SFTilePropertyFinder$TestingStates TILE_LOADED = new SFTilePropertyFinder$TestingStates("TILE_LOADED", 2);
    public static final /* enum */ SFTilePropertyFinder$TestingStates SENT_RAYS = new SFTilePropertyFinder$TestingStates("SENT_RAYS", 3);
    public static final /* enum */ SFTilePropertyFinder$TestingStates TEST_COMPLETE = new SFTilePropertyFinder$TestingStates("TEST_COMPLETE", 4);
    private static final /* synthetic */ SFTilePropertyFinder$TestingStates[] aaxq;

    public static SFTilePropertyFinder$TestingStates[] values() {
        return (SFTilePropertyFinder$TestingStates[])aaxq.clone();
    }

    public static SFTilePropertyFinder$TestingStates valueOf(String string) {
        return Enum.valueOf(SFTilePropertyFinder$TestingStates.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFTilePropertyFinder$TestingStates() {
        void var2_-1;
        void var1_-1;
    }

    private static /* synthetic */ SFTilePropertyFinder$TestingStates[] kiv() {
        return new SFTilePropertyFinder$TestingStates[]{IDLE, LOADING_TILE, TILE_LOADED, SENT_RAYS, TEST_COMPLETE};
    }

    static {
        aaxq = SFTilePropertyFinder$TestingStates.kiv();
    }
}

