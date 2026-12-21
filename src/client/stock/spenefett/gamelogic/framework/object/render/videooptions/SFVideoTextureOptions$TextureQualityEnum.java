// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.render.videooptions;

public final class SFVideoTextureOptions$TextureQualityEnum
extends Enum
implements ndw {
    public static final /* enum */ SFVideoTextureOptions$TextureQualityEnum DEFAULT = new SFVideoTextureOptions$TextureQualityEnum("DEFAULT", 0, nfb.brxl);
    public static final /* enum */ SFVideoTextureOptions$TextureQualityEnum Max = new SFVideoTextureOptions$TextureQualityEnum("Max", 1, nfb.brxp);
    public static final /* enum */ SFVideoTextureOptions$TextureQualityEnum Medium = new SFVideoTextureOptions$TextureQualityEnum("Medium", 2, nfb.brxn);
    public static final /* enum */ SFVideoTextureOptions$TextureQualityEnum Low = new SFVideoTextureOptions$TextureQualityEnum("Low", 3, nfb.brxm);
    private nlg tud;
    private static final /* synthetic */ SFVideoTextureOptions$TextureQualityEnum[] tve;

    public static SFVideoTextureOptions$TextureQualityEnum[] values() {
        return (SFVideoTextureOptions$TextureQualityEnum[])tve.clone();
    }

    public static SFVideoTextureOptions$TextureQualityEnum valueOf(String string) {
        return Enum.valueOf(SFVideoTextureOptions$TextureQualityEnum.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFVideoTextureOptions$TextureQualityEnum() {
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
        return SFVideoTextureOptions$TextureQualityEnum.class;
    }

    private static /* synthetic */ SFVideoTextureOptions$TextureQualityEnum[] iey() {
        return new SFVideoTextureOptions$TextureQualityEnum[]{DEFAULT, Max, Medium, Low};
    }

    static {
        tve = SFVideoTextureOptions$TextureQualityEnum.iey();
    }
}

