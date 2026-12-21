// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.beneathroots;

public final class SFBeneathTheRootsArenaSize
extends Enum {
    public static final /* enum */ SFBeneathTheRootsArenaSize SIZE_2V2 = new SFBeneathTheRootsArenaSize("SIZE_2V2", 0, "2v2", 2);
    public static final /* enum */ SFBeneathTheRootsArenaSize SIZE_5V5 = new SFBeneathTheRootsArenaSize("SIZE_5V5", 1, "5v5", 5);
    public static final /* enum */ SFBeneathTheRootsArenaSize SIZE_10V10 = new SFBeneathTheRootsArenaSize("SIZE_10V10", 2, "10v10", 10);
    private final String cjat;
    private final int cjau;
    private static final /* synthetic */ SFBeneathTheRootsArenaSize[] cjav;

    public static SFBeneathTheRootsArenaSize[] values() {
        return (SFBeneathTheRootsArenaSize[])cjav.clone();
    }

    public static SFBeneathTheRootsArenaSize valueOf(String string) {
        return Enum.valueOf(SFBeneathTheRootsArenaSize.class, string);
    }

    /*
     * WARNING - void declaration
     */
    private SFBeneathTheRootsArenaSize() {
        void var4_2;
        void var3_1;
        void var2_-1;
        void var1_-1;
        this.cjat = var3_1;
        this.cjau = var4_2;
    }

    public String getDisplayName() {
        return this.cjat;
    }

    public int getPlayersPerTeam() {
        return this.cjau;
    }

    public static SFBeneathTheRootsArenaSize fromString(String string) {
        for (SFBeneathTheRootsArenaSize sFBeneathTheRootsArenaSize : SFBeneathTheRootsArenaSize.values()) {
            if (!sFBeneathTheRootsArenaSize.name().equalsIgnoreCase(string) && !sFBeneathTheRootsArenaSize.cjat.equalsIgnoreCase(string)) continue;
            return sFBeneathTheRootsArenaSize;
        }
        return null;
    }

    public static SFBeneathTheRootsArenaSize fromPlayerCount(int n) {
        for (SFBeneathTheRootsArenaSize sFBeneathTheRootsArenaSize : SFBeneathTheRootsArenaSize.values()) {
            if (sFBeneathTheRootsArenaSize.cjau != n) continue;
            return sFBeneathTheRootsArenaSize;
        }
        return null;
    }

    private static /* synthetic */ SFBeneathTheRootsArenaSize[] vnp() {
        return new SFBeneathTheRootsArenaSize[]{SIZE_2V2, SIZE_5V5, SIZE_10V10};
    }

    static {
        cjav = SFBeneathTheRootsArenaSize.vnp();
    }
}

