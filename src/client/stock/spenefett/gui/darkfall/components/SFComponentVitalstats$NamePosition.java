// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gui.darkfall.components;

public final class SFComponentVitalstats$NamePosition
extends Enum
implements ndw {
    public static final /* enum */ SFComponentVitalstats$NamePosition AboveBars = new SFComponentVitalstats$NamePosition("AboveBars", 0, nfb.cxvw);
    public static final /* enum */ SFComponentVitalstats$NamePosition InsideHealthBar = new SFComponentVitalstats$NamePosition("InsideHealthBar", 1, nfb.cxvx);
    private final nlg cuxp;
    private static final /* synthetic */ SFComponentVitalstats$NamePosition[] cuxq;

    public static SFComponentVitalstats$NamePosition[] values() {
        return (SFComponentVitalstats$NamePosition[])cuxq.clone();
    }

    public static SFComponentVitalstats$NamePosition valueOf(String string) {
        return Enum.valueOf(SFComponentVitalstats$NamePosition.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFComponentVitalstats$NamePosition() {
        void var3_1;
        void var2_-1;
        void var1_-1;
        this.cuxp = var3_1;
    }

    @Override
    public String utterDisplayName() {
        return this.cuxp.fjh();
    }

    @Override
    public Class getEnumClass() {
        return SFComponentVitalstats$NamePosition.class;
    }

    private static /* synthetic */ SFComponentVitalstats$NamePosition[] yjn() {
        return new SFComponentVitalstats$NamePosition[]{AboveBars, InsideHealthBar};
    }

    static {
        cuxq = SFComponentVitalstats$NamePosition.yjn();
    }
}

