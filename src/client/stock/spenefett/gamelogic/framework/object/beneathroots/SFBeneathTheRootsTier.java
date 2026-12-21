// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.beneathroots;

public final class SFBeneathTheRootsTier
extends Enum {
    public static final /* enum */ SFBeneathTheRootsTier GREY = new SFBeneathTheRootsTier("GREY", 0, "Grey", 0);
    public static final /* enum */ SFBeneathTheRootsTier WHITE = new SFBeneathTheRootsTier("WHITE", 1, "White", 1);
    public static final /* enum */ SFBeneathTheRootsTier GREEN = new SFBeneathTheRootsTier("GREEN", 2, "Green", 2);
    public static final /* enum */ SFBeneathTheRootsTier BLUE = new SFBeneathTheRootsTier("BLUE", 3, "Blue", 3);
    public static final /* enum */ SFBeneathTheRootsTier PURPLE = new SFBeneathTheRootsTier("PURPLE", 4, "Purple", 4);
    public static final /* enum */ SFBeneathTheRootsTier GOLD = new SFBeneathTheRootsTier("GOLD", 5, "Gold", 5);
    private final String cjfp;
    private final int cjfq;
    private static final /* synthetic */ SFBeneathTheRootsTier[] cjfr;

    public static SFBeneathTheRootsTier[] values() {
        return (SFBeneathTheRootsTier[])cjfr.clone();
    }

    public static SFBeneathTheRootsTier valueOf(String string) {
        return Enum.valueOf(SFBeneathTheRootsTier.class, string);
    }

    /*
     * WARNING - void declaration
     */
    private SFBeneathTheRootsTier() {
        void var4_2;
        void var3_1;
        void var2_-1;
        void var1_-1;
        this.cjfp = var3_1;
        this.cjfq = var4_2;
    }

    public String getDisplayName() {
        return this.cjfp;
    }

    public int getMinEquipmentTier() {
        return this.cjfq;
    }

    public static SFBeneathTheRootsTier fromString(String string) {
        for (SFBeneathTheRootsTier sFBeneathTheRootsTier : SFBeneathTheRootsTier.values()) {
            if (!sFBeneathTheRootsTier.name().equalsIgnoreCase(string)) continue;
            return sFBeneathTheRootsTier;
        }
        return null;
    }

    public static SFBeneathTheRootsTier fromEquipmentTier(int n) {
        SFBeneathTheRootsTier sFBeneathTheRootsTier = GREY;
        for (SFBeneathTheRootsTier sFBeneathTheRootsTier2 : SFBeneathTheRootsTier.values()) {
            if (sFBeneathTheRootsTier2.cjfq > n) continue;
            sFBeneathTheRootsTier = sFBeneathTheRootsTier2;
        }
        return sFBeneathTheRootsTier;
    }

    private static /* synthetic */ SFBeneathTheRootsTier[] vrz() {
        return new SFBeneathTheRootsTier[]{GREY, WHITE, GREEN, BLUE, PURPLE, GOLD};
    }

    static {
        cjfr = SFBeneathTheRootsTier.vrz();
    }
}

