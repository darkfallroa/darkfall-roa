// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.render.videooptions;

public final class SFVideoShadowOptions$ShadowQualityEnum
extends Enum
implements ndw {
    public static final /* enum */ SFVideoShadowOptions$ShadowQualityEnum Low = new SFVideoShadowOptions$ShadowQualityEnum("Low", 0, nfb.brxm);
    public static final /* enum */ SFVideoShadowOptions$ShadowQualityEnum Medium = new SFVideoShadowOptions$ShadowQualityEnum("Medium", 1, nfb.brxn);
    public static final /* enum */ SFVideoShadowOptions$ShadowQualityEnum High = new SFVideoShadowOptions$ShadowQualityEnum("High", 2, nfb.brxo);
    public static final /* enum */ SFVideoShadowOptions$ShadowQualityEnum Max = new SFVideoShadowOptions$ShadowQualityEnum("Max", 3, nfb.brxp);
    private nlg tud;
    private static final /* synthetic */ SFVideoShadowOptions$ShadowQualityEnum[] tuu;

    public static SFVideoShadowOptions$ShadowQualityEnum[] values() {
        return (SFVideoShadowOptions$ShadowQualityEnum[])tuu.clone();
    }

    public static SFVideoShadowOptions$ShadowQualityEnum valueOf(String string) {
        return Enum.valueOf(SFVideoShadowOptions$ShadowQualityEnum.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFVideoShadowOptions$ShadowQualityEnum() {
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
        return SFVideoShadowOptions$ShadowQualityEnum.class;
    }

    private static /* synthetic */ SFVideoShadowOptions$ShadowQualityEnum[] ieq() {
        return new SFVideoShadowOptions$ShadowQualityEnum[]{Low, Medium, High, Max};
    }

    static {
        tuu = SFVideoShadowOptions$ShadowQualityEnum.ieq();
    }
}

