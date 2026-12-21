// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.beneathroots;

public final class SFBeneathTheRootsArenaBuff
extends Enum {
    public static final /* enum */ SFBeneathTheRootsArenaBuff ENDURING_ROOTS = new SFBeneathTheRootsArenaBuff("ENDURING_ROOTS", 0, "Enduring Roots", "All players gain increased maximum health.", 3712, 0.15f, true);
    public static final /* enum */ SFBeneathTheRootsArenaBuff SWIFT_BRANCHES = new SFBeneathTheRootsArenaBuff("SWIFT_BRANCHES", 1, "Swift Branches", "All players gain increased movement speed.", 3024, 0.1f, true);
    public static final /* enum */ SFBeneathTheRootsArenaBuff THORNED_BARK = new SFBeneathTheRootsArenaBuff("THORNED_BARK", 2, "Thorned Bark", "All players deal increased melee damage.", 3904, 0.1f, true);
    public static final /* enum */ SFBeneathTheRootsArenaBuff ANCIENT_WISDOM = new SFBeneathTheRootsArenaBuff("ANCIENT_WISDOM", 3, "Ancient Wisdom", "All players gain increased magic damage.", 2960, 0.12f, true);
    public static final /* enum */ SFBeneathTheRootsArenaBuff IRON_HEARTWOOD = new SFBeneathTheRootsArenaBuff("IRON_HEARTWOOD", 4, "Iron Heartwood", "All players gain increased physical protection.", 4912, 10.0f, false);
    public static final /* enum */ SFBeneathTheRootsArenaBuff DEEP_ROOTS = new SFBeneathTheRootsArenaBuff("DEEP_ROOTS", 5, "Deep Roots", "All players gain increased stamina regeneration.", 464, 0.2f, true);
    public static final /* enum */ SFBeneathTheRootsArenaBuff WILD_GROWTH = new SFBeneathTheRootsArenaBuff("WILD_GROWTH", 6, "Wild Growth", "All players gain increased health regeneration.", 416, 0.25f, true);
    public static final /* enum */ SFBeneathTheRootsArenaBuff NONE = new SFBeneathTheRootsArenaBuff("NONE", 7, "No Buff", "No special modifiers are active.", 0, 0.0f, false);
    private String DisplayName;
    private String Description;
    private int AttributeType;
    private float hix;
    private boolean cjar;
    private static final /* synthetic */ SFBeneathTheRootsArenaBuff[] cjas;

    public static SFBeneathTheRootsArenaBuff[] values() {
        return (SFBeneathTheRootsArenaBuff[])cjas.clone();
    }

    public static SFBeneathTheRootsArenaBuff valueOf(String string) {
        return Enum.valueOf(SFBeneathTheRootsArenaBuff.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFBeneathTheRootsArenaBuff(int n, float f, boolean bl) {
        void var7_5;
        void var6_4;
        void var2_-1;
        void var1_-1;
        this.DisplayName = (String)n;
        this.Description = (String)f;
        this.AttributeType = bl ? 1 : 0;
        this.hix = var6_4;
        this.cjar = var7_5;
    }

    public String getDisplayName() {
        return this.DisplayName;
    }

    public String getDescription() {
        return this.Description;
    }

    public int cdo() {
        return this.AttributeType;
    }

    public float cih() {
        return this.hix;
    }

    public boolean isPercentage() {
        return this.cjar;
    }

    public static SFBeneathTheRootsArenaBuff getRandomBuff() {
        SFBeneathTheRootsArenaBuff[] sFBeneathTheRootsArenaBuffArray = SFBeneathTheRootsArenaBuff.values();
        int n = (int)(Math.random() * (double)(sFBeneathTheRootsArenaBuffArray.length - 1));
        return sFBeneathTheRootsArenaBuffArray[n];
    }

    private static /* synthetic */ SFBeneathTheRootsArenaBuff[] vno() {
        return new SFBeneathTheRootsArenaBuff[]{ENDURING_ROOTS, SWIFT_BRANCHES, THORNED_BARK, ANCIENT_WISDOM, IRON_HEARTWOOD, DEEP_ROOTS, WILD_GROWTH, NONE};
    }

    static {
        cjas = SFBeneathTheRootsArenaBuff.vno();
    }
}

