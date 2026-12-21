// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.render.videooptions;

public final class SFVideoTextureOptions$TextureFilteringEnum
extends Enum
implements ndw {
    public static final /* enum */ SFVideoTextureOptions$TextureFilteringEnum Point = new SFVideoTextureOptions$TextureFilteringEnum("Point", 0, nfb.brxs);
    public static final /* enum */ SFVideoTextureOptions$TextureFilteringEnum Linear = new SFVideoTextureOptions$TextureFilteringEnum("Linear", 1, nfb.brxt);
    public static final /* enum */ SFVideoTextureOptions$TextureFilteringEnum Anisotropic = new SFVideoTextureOptions$TextureFilteringEnum("Anisotropic", 2, nfb.brxu);
    private nlg tud;
    public static SFVideoTextureOptions$TextureFilteringEnum[] Values;
    private static final /* synthetic */ SFVideoTextureOptions$TextureFilteringEnum[] tvd;

    public static SFVideoTextureOptions$TextureFilteringEnum[] values() {
        return (SFVideoTextureOptions$TextureFilteringEnum[])tvd.clone();
    }

    public static SFVideoTextureOptions$TextureFilteringEnum valueOf(String string) {
        return Enum.valueOf(SFVideoTextureOptions$TextureFilteringEnum.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFVideoTextureOptions$TextureFilteringEnum() {
        void var3_1;
        void var2_-1;
        void var1_-1;
        this.tud = var3_1;
    }

    public static final int getValueCount() {
        return Values.length;
    }

    public static boolean isValidOrdinal(int n) {
        return n >= 0 && n < SFVideoTextureOptions$TextureFilteringEnum.getValueCount();
    }

    public static final SFVideoTextureOptions$TextureFilteringEnum getValueByOrdinal(int n) {
        if (!SFVideoTextureOptions$TextureFilteringEnum.isValidOrdinal(n)) {
            return Anisotropic;
        }
        return Values[n];
    }

    @Override
    public String utterDisplayName() {
        return this.tud.fjh();
    }

    @Override
    public Class getEnumClass() {
        return SFVideoTextureOptions$TextureFilteringEnum.class;
    }

    private static /* synthetic */ SFVideoTextureOptions$TextureFilteringEnum[] iex() {
        return new SFVideoTextureOptions$TextureFilteringEnum[]{Point, Linear, Anisotropic};
    }

    static {
        tvd = SFVideoTextureOptions$TextureFilteringEnum.iex();
        Values = (SFVideoTextureOptions$TextureFilteringEnum[])SFVideoTextureOptions$TextureFilteringEnum.class.getEnumConstants();
    }
}

