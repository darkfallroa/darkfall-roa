// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.resource;

public final class SFResourceConstants$ItemTier
extends Enum {
    public static final /* enum */ SFResourceConstants$ItemTier Common = new SFResourceConstants$ItemTier("Common", 0);
    public static final /* enum */ SFResourceConstants$ItemTier Uncommon = new SFResourceConstants$ItemTier("Uncommon", 1);
    public static final /* enum */ SFResourceConstants$ItemTier Rare = new SFResourceConstants$ItemTier("Rare", 2);
    public static final /* enum */ SFResourceConstants$ItemTier Epic = new SFResourceConstants$ItemTier("Epic", 3);
    public static final /* enum */ SFResourceConstants$ItemTier Legendary = new SFResourceConstants$ItemTier("Legendary", 4);
    private static final /* synthetic */ SFResourceConstants$ItemTier[] vjf;

    public static SFResourceConstants$ItemTier[] values() {
        return (SFResourceConstants$ItemTier[])vjf.clone();
    }

    public static SFResourceConstants$ItemTier valueOf(String string) {
        return Enum.valueOf(SFResourceConstants$ItemTier.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFResourceConstants$ItemTier() {
        void var2_-1;
        void var1_-1;
    }

    public static SFResourceConstants$ItemTier byRank(float f) {
        if (f >= 80.0f) {
            return Legendary;
        }
        if (f >= 70.0f) {
            return Epic;
        }
        if (f >= 60.0f) {
            return Rare;
        }
        if (f >= 50.0f) {
            return Uncommon;
        }
        return Common;
    }

    public int getRankBandMin() {
        switch (this.ordinal()) {
            case 1: {
                return 50;
            }
            case 2: {
                return 60;
            }
            case 3: {
                return 70;
            }
            case 4: {
                return 80;
            }
        }
        return 0;
    }

    public int getRankBandMax() {
        switch (this.ordinal()) {
            case 0: {
                return 49;
            }
            case 1: {
                return 59;
            }
            case 2: {
                return 69;
            }
            case 3: {
                return 79;
            }
        }
        return Integer.MAX_VALUE;
    }

    private static /* synthetic */ SFResourceConstants$ItemTier[] igq() {
        return new SFResourceConstants$ItemTier[]{Common, Uncommon, Rare, Epic, Legendary};
    }

    static {
        vjf = SFResourceConstants$ItemTier.igq();
    }
}

