// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.clientcontrol;

public final class SFAlignmentHandler$LocationTransition
extends Enum {
    public static final /* enum */ SFAlignmentHandler$LocationTransition FromLawfulAreaToLawfulArea = new SFAlignmentHandler$LocationTransition("FromLawfulAreaToLawfulArea", 0);
    public static final /* enum */ SFAlignmentHandler$LocationTransition FromLawfulAreaToLawlessArea = new SFAlignmentHandler$LocationTransition("FromLawfulAreaToLawlessArea", 1);
    public static final /* enum */ SFAlignmentHandler$LocationTransition FromLawlessAreaToLawfulArea = new SFAlignmentHandler$LocationTransition("FromLawlessAreaToLawfulArea", 2);
    public static final /* enum */ SFAlignmentHandler$LocationTransition FromLawlessAreaToLawlessArea = new SFAlignmentHandler$LocationTransition("FromLawlessAreaToLawlessArea", 3);
    public static final /* enum */ SFAlignmentHandler$LocationTransition FromLawfulAreaToCapitalArea = new SFAlignmentHandler$LocationTransition("FromLawfulAreaToCapitalArea", 4);
    public static final /* enum */ SFAlignmentHandler$LocationTransition FromCapitalAreaToLawfulArea = new SFAlignmentHandler$LocationTransition("FromCapitalAreaToLawfulArea", 5);
    public static final /* enum */ SFAlignmentHandler$LocationTransition FromLawlessAreaToCapitalArea = new SFAlignmentHandler$LocationTransition("FromLawlessAreaToCapitalArea", 6);
    public static final /* enum */ SFAlignmentHandler$LocationTransition FromCapitalAreaToLawlessArea = new SFAlignmentHandler$LocationTransition("FromCapitalAreaToLawlessArea", 7);
    private static final /* synthetic */ SFAlignmentHandler$LocationTransition[] dbl;

    public static SFAlignmentHandler$LocationTransition[] values() {
        return (SFAlignmentHandler$LocationTransition[])dbl.clone();
    }

    public static SFAlignmentHandler$LocationTransition valueOf(String string) {
        return Enum.valueOf(SFAlignmentHandler$LocationTransition.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFAlignmentHandler$LocationTransition() {
        void var2_-1;
        void var1_-1;
    }

    private static /* synthetic */ SFAlignmentHandler$LocationTransition[] arh() {
        return new SFAlignmentHandler$LocationTransition[]{FromLawfulAreaToLawfulArea, FromLawfulAreaToLawlessArea, FromLawlessAreaToLawfulArea, FromLawlessAreaToLawlessArea, FromLawfulAreaToCapitalArea, FromCapitalAreaToLawfulArea, FromLawlessAreaToCapitalArea, FromCapitalAreaToLawlessArea};
    }

    static {
        dbl = SFAlignmentHandler$LocationTransition.arh();
    }
}

