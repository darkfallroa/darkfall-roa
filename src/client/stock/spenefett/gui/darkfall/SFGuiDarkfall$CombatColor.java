// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gui.darkfall;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public final class SFGuiDarkfall$CombatColor
extends Enum
implements ndw {
    public static final /* enum */ SFGuiDarkfall$CombatColor DEFAULT = new SFGuiDarkfall$CombatColor("DEFAULT", 0, nfb.cxnf, null);
    public static final /* enum */ SFGuiDarkfall$CombatColor RED = new SFGuiDarkfall$CombatColor("RED", 1, nfb.cxmw, new float[]{1.0f, 0.12f, 0.06f});
    public static final /* enum */ SFGuiDarkfall$CombatColor ORANGE = new SFGuiDarkfall$CombatColor("ORANGE", 2, nfb.cxmx, new float[]{1.0f, 0.6f, 0.0f});
    public static final /* enum */ SFGuiDarkfall$CombatColor YELLOW = new SFGuiDarkfall$CombatColor("YELLOW", 3, nfb.cxmy, new float[]{1.0f, 0.92f, 0.2f});
    public static final /* enum */ SFGuiDarkfall$CombatColor GREEN = new SFGuiDarkfall$CombatColor("GREEN", 4, nfb.cxng, new float[]{0.2f, 1.0f, 0.25f});
    public static final /* enum */ SFGuiDarkfall$CombatColor CYAN = new SFGuiDarkfall$CombatColor("CYAN", 5, nfb.cxnh, new float[]{0.3f, 0.9f, 1.0f});
    public static final /* enum */ SFGuiDarkfall$CombatColor BLUE = new SFGuiDarkfall$CombatColor("BLUE", 6, nfb.cxmz, new float[]{0.35f, 0.6f, 1.0f});
    public static final /* enum */ SFGuiDarkfall$CombatColor PURPLE = new SFGuiDarkfall$CombatColor("PURPLE", 7, nfb.cxna, new float[]{0.8f, 0.45f, 1.0f});
    public static final /* enum */ SFGuiDarkfall$CombatColor WHITE = new SFGuiDarkfall$CombatColor("WHITE", 8, nfb.cxnb, new float[]{1.0f, 1.0f, 1.0f});
    public static final List ListOfValue;
    private final nlg crjm;
    public final float[] crjn;
    private static final /* synthetic */ SFGuiDarkfall$CombatColor[] crjo;

    public static SFGuiDarkfall$CombatColor[] values() {
        return (SFGuiDarkfall$CombatColor[])crjo.clone();
    }

    public static SFGuiDarkfall$CombatColor valueOf(String string) {
        return Enum.valueOf(SFGuiDarkfall$CombatColor.class, string);
    }

    /*
     * WARNING - void declaration
     */
    private SFGuiDarkfall$CombatColor() {
        void var4_2;
        void var3_1;
        void var2_-1;
        void var1_-1;
        this.crjm = var3_1;
        this.crjn = var4_2;
    }

    @Override
    public String utterDisplayName() {
        return this.crjm.fjh();
    }

    @Override
    public Class getEnumClass() {
        return SFGuiDarkfall$CombatColor.class;
    }

    private static /* synthetic */ SFGuiDarkfall$CombatColor[] xuk() {
        return new SFGuiDarkfall$CombatColor[]{DEFAULT, RED, ORANGE, YELLOW, GREEN, CYAN, BLUE, PURPLE, WHITE};
    }

    static {
        crjo = SFGuiDarkfall$CombatColor.xuk();
        ListOfValue = Collections.unmodifiableList(Arrays.asList((SFGuiDarkfall$CombatColor[])SFGuiDarkfall$CombatColor.class.getEnumConstants()));
    }
}

