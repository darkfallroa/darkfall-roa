// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gui.darkfall.components;

public final class SFComponentVitalstats$TextType
extends Enum
implements ndw {
    public static final /* enum */ SFComponentVitalstats$TextType Blank = new SFComponentVitalstats$TextType("Blank", 0, nfb.brxe);
    public static final /* enum */ SFComponentVitalstats$TextType ValueOnly = new SFComponentVitalstats$TextType("ValueOnly", 1, nfb.brxf);
    public static final /* enum */ SFComponentVitalstats$TextType PercentageOnly = new SFComponentVitalstats$TextType("PercentageOnly", 2, nfb.brxg);
    public static final /* enum */ SFComponentVitalstats$TextType ValueAndPercentage = new SFComponentVitalstats$TextType("ValueAndPercentage", 3, nfb.brxh);
    public static final /* enum */ SFComponentVitalstats$TextType ValueOverMax = new SFComponentVitalstats$TextType("ValueOverMax", 4, nfb.brxi);
    public static final /* enum */ SFComponentVitalstats$TextType Full = new SFComponentVitalstats$TextType("Full", 5, nfb.cxvu);
    public static final /* enum */ SFComponentVitalstats$TextType StateOnly = new SFComponentVitalstats$TextType("StateOnly", 6, nfb.cxvv);
    private nlg tud;
    private static final /* synthetic */ SFComponentVitalstats$TextType[] atct;

    public static SFComponentVitalstats$TextType[] values() {
        return (SFComponentVitalstats$TextType[])atct.clone();
    }

    public static SFComponentVitalstats$TextType valueOf(String string) {
        return Enum.valueOf(SFComponentVitalstats$TextType.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFComponentVitalstats$TextType() {
        void var3_1;
        void var2_-1;
        void var1_-1;
        this.tud = var3_1;
    }

    @Override
    public String utterDisplayName() {
        return this.tud.fjh();
    }

    @Override
    public Class getEnumClass() {
        return SFComponentVitalstats$TextType.class;
    }

    private static /* synthetic */ SFComponentVitalstats$TextType[] nsb() {
        return new SFComponentVitalstats$TextType[]{Blank, ValueOnly, PercentageOnly, ValueAndPercentage, ValueOverMax, Full, StateOnly};
    }

    static {
        atct = SFComponentVitalstats$TextType.nsb();
    }
}

