// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gui.darkfall.components;

import java.awt.Color;

public final class SFComponentTargeting$AlignmentColors
extends Enum {
    public static final /* enum */ SFComponentTargeting$AlignmentColors SAINT = new SFComponentTargeting$AlignmentColors("SAINT", 0, 999, new Color(255, 255, 255));
    public static final /* enum */ SFComponentTargeting$AlignmentColors P800 = new SFComponentTargeting$AlignmentColors("P800", 1, 799, new Color(50, 175, 255));
    public static final /* enum */ SFComponentTargeting$AlignmentColors P600 = new SFComponentTargeting$AlignmentColors("P600", 2, 599, new Color(24, 155, 245));
    public static final /* enum */ SFComponentTargeting$AlignmentColors P400 = new SFComponentTargeting$AlignmentColors("P400", 3, 399, new Color(24, 135, 234));
    public static final /* enum */ SFComponentTargeting$AlignmentColors P10 = new SFComponentTargeting$AlignmentColors("P10", 4, 199, new Color(20, 125, 210));
    public static final /* enum */ SFComponentTargeting$AlignmentColors P0 = new SFComponentTargeting$AlignmentColors("P0", 5, -1, new Color(20, 105, 190));
    public static final /* enum */ SFComponentTargeting$AlignmentColors N10 = new SFComponentTargeting$AlignmentColors("N10", 6, -11, new Color(136, 16, 204));
    public static final /* enum */ SFComponentTargeting$AlignmentColors N200 = new SFComponentTargeting$AlignmentColors("N200", 7, -201, new Color(136, 16, 204));
    public static final /* enum */ SFComponentTargeting$AlignmentColors N400 = new SFComponentTargeting$AlignmentColors("N400", 8, -401, new Color(235, 0, 0));
    public static final /* enum */ SFComponentTargeting$AlignmentColors N600 = new SFComponentTargeting$AlignmentColors("N600", 9, -601, new Color(225, 0, 0));
    public static final /* enum */ SFComponentTargeting$AlignmentColors N800 = new SFComponentTargeting$AlignmentColors("N800", 10, -801, new Color(215, 0, 0));
    public static final /* enum */ SFComponentTargeting$AlignmentColors VILLAIN = new SFComponentTargeting$AlignmentColors("VILLAIN", 11, -1001, new Color(205, 0, 0));
    private final int asqi;
    private final Color asqj;
    private static final /* synthetic */ SFComponentTargeting$AlignmentColors[] asqk;

    public static SFComponentTargeting$AlignmentColors[] values() {
        return (SFComponentTargeting$AlignmentColors[])asqk.clone();
    }

    public static SFComponentTargeting$AlignmentColors valueOf(String string) {
        return Enum.valueOf(SFComponentTargeting$AlignmentColors.class, string);
    }

    /*
     * WARNING - void declaration
     */
    private SFComponentTargeting$AlignmentColors() {
        void var4_2;
        void var3_1;
        void var2_-1;
        void var1_-1;
        this.asqi = var3_1;
        this.asqj = var4_2;
    }

    private static /* synthetic */ SFComponentTargeting$AlignmentColors[] npd() {
        return new SFComponentTargeting$AlignmentColors[]{SAINT, P800, P600, P400, P10, P0, N10, N200, N400, N600, N800, VILLAIN};
    }

    static {
        asqk = SFComponentTargeting$AlignmentColors.npd();
    }
}

