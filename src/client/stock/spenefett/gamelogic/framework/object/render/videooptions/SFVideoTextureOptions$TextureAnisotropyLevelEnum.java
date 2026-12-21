// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.render.videooptions;

public final class SFVideoTextureOptions$TextureAnisotropyLevelEnum
extends Enum
implements ndw {
    public static final /* enum */ SFVideoTextureOptions$TextureAnisotropyLevelEnum Low = new SFVideoTextureOptions$TextureAnisotropyLevelEnum("Low", 0, nfb.ccgr);
    public static final /* enum */ SFVideoTextureOptions$TextureAnisotropyLevelEnum Medium = new SFVideoTextureOptions$TextureAnisotropyLevelEnum("Medium", 1, nfb.ccgs);
    public static final /* enum */ SFVideoTextureOptions$TextureAnisotropyLevelEnum High = new SFVideoTextureOptions$TextureAnisotropyLevelEnum("High", 2, nfb.ccgt);
    private nlg tud;
    private static final /* synthetic */ SFVideoTextureOptions$TextureAnisotropyLevelEnum[] tvc;

    public static SFVideoTextureOptions$TextureAnisotropyLevelEnum[] values() {
        return (SFVideoTextureOptions$TextureAnisotropyLevelEnum[])tvc.clone();
    }

    public static SFVideoTextureOptions$TextureAnisotropyLevelEnum valueOf(String string) {
        return Enum.valueOf(SFVideoTextureOptions$TextureAnisotropyLevelEnum.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFVideoTextureOptions$TextureAnisotropyLevelEnum() {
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
        return SFVideoTextureOptions$TextureAnisotropyLevelEnum.class;
    }

    private static /* synthetic */ SFVideoTextureOptions$TextureAnisotropyLevelEnum[] iew() {
        return new SFVideoTextureOptions$TextureAnisotropyLevelEnum[]{Low, Medium, High};
    }

    static {
        tvc = SFVideoTextureOptions$TextureAnisotropyLevelEnum.iew();
    }
}

