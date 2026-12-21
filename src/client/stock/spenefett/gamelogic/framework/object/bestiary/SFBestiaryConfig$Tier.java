// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.bestiary;

public final class SFBestiaryConfig$Tier
extends Enum {
    public static final /* enum */ SFBestiaryConfig$Tier LOW = new SFBestiaryConfig$Tier("LOW", 0);
    public static final /* enum */ SFBestiaryConfig$Tier MID = new SFBestiaryConfig$Tier("MID", 1);
    public static final /* enum */ SFBestiaryConfig$Tier HIGH = new SFBestiaryConfig$Tier("HIGH", 2);
    public static final /* enum */ SFBestiaryConfig$Tier BOSS = new SFBestiaryConfig$Tier("BOSS", 3);
    private static final /* synthetic */ SFBestiaryConfig$Tier[] cmme;

    public static SFBestiaryConfig$Tier[] values() {
        return (SFBestiaryConfig$Tier[])cmme.clone();
    }

    public static SFBestiaryConfig$Tier valueOf(String string) {
        return Enum.valueOf(SFBestiaryConfig$Tier.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFBestiaryConfig$Tier() {
        void var2_-1;
        void var1_-1;
    }

    private static /* synthetic */ SFBestiaryConfig$Tier[] wpj() {
        return new SFBestiaryConfig$Tier[]{LOW, MID, HIGH, BOSS};
    }

    static {
        cmme = SFBestiaryConfig$Tier.wpj();
    }
}

