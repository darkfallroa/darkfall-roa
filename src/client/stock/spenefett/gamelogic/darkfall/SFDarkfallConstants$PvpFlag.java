// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.darkfall;

public final class SFDarkfallConstants$PvpFlag
extends Enum {
    public static final /* enum */ SFDarkfallConstants$PvpFlag blue = new SFDarkfallConstants$PvpFlag("blue", 0, "Lawful");
    public static final /* enum */ SFDarkfallConstants$PvpFlag red = new SFDarkfallConstants$PvpFlag("red", 1, "Lawless");
    String amo;
    private static final /* synthetic */ SFDarkfallConstants$PvpFlag[] amp;

    public static SFDarkfallConstants$PvpFlag[] values() {
        return (SFDarkfallConstants$PvpFlag[])amp.clone();
    }

    public static SFDarkfallConstants$PvpFlag valueOf(String string) {
        return Enum.valueOf(SFDarkfallConstants$PvpFlag.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFDarkfallConstants$PvpFlag() {
        void var3_1;
        void var2_-1;
        void var1_-1;
        this.amo = var3_1;
    }

    public String getName() {
        return this.amo;
    }

    public boolean isLawful() {
        return this.equals((Object)blue);
    }

    public boolean isLawless() {
        return this.equals((Object)red);
    }

    public static SFDarkfallConstants$PvpFlag getFlag(int n) {
        if (n < 0) {
            return blue;
        }
        if (n > 1) {
            return red;
        }
        return SFDarkfallConstants$PvpFlag.values()[n];
    }

    public static boolean isHostile(int n) {
        return n == red.ordinal();
    }

    private static /* synthetic */ SFDarkfallConstants$PvpFlag[] acu() {
        return new SFDarkfallConstants$PvpFlag[]{blue, red};
    }

    static {
        amp = SFDarkfallConstants$PvpFlag.acu();
    }
}

