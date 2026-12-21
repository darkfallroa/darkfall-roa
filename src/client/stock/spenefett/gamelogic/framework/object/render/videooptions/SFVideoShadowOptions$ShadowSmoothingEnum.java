// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.render.videooptions;

public final class SFVideoShadowOptions$ShadowSmoothingEnum
extends Enum
implements ndw {
    public static final /* enum */ SFVideoShadowOptions$ShadowSmoothingEnum Low = new SFVideoShadowOptions$ShadowSmoothingEnum("Low", 0, nfb.brxm);
    public static final /* enum */ SFVideoShadowOptions$ShadowSmoothingEnum Medium = new SFVideoShadowOptions$ShadowSmoothingEnum("Medium", 1, nfb.brxn);
    public static final /* enum */ SFVideoShadowOptions$ShadowSmoothingEnum High = new SFVideoShadowOptions$ShadowSmoothingEnum("High", 2, nfb.brxo);
    public static final /* enum */ SFVideoShadowOptions$ShadowSmoothingEnum Max = new SFVideoShadowOptions$ShadowSmoothingEnum("Max", 3, nfb.brxp);
    private nlg tud;
    private static final /* synthetic */ SFVideoShadowOptions$ShadowSmoothingEnum[] tuv;

    public static SFVideoShadowOptions$ShadowSmoothingEnum[] values() {
        return (SFVideoShadowOptions$ShadowSmoothingEnum[])tuv.clone();
    }

    public static SFVideoShadowOptions$ShadowSmoothingEnum valueOf(String string) {
        return Enum.valueOf(SFVideoShadowOptions$ShadowSmoothingEnum.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFVideoShadowOptions$ShadowSmoothingEnum() {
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
        return SFVideoShadowOptions$ShadowSmoothingEnum.class;
    }

    private static /* synthetic */ SFVideoShadowOptions$ShadowSmoothingEnum[] ier() {
        return new SFVideoShadowOptions$ShadowSmoothingEnum[]{Low, Medium, High, Max};
    }

    static {
        tuv = SFVideoShadowOptions$ShadowSmoothingEnum.ier();
    }
}

