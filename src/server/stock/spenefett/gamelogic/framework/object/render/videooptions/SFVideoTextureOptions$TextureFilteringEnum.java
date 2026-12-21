// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.render.videooptions;

public enum SFVideoTextureOptions$TextureFilteringEnum {
    Point,
    Linear,
    Anisotropic;

    public static SFVideoTextureOptions$TextureFilteringEnum[] Values;

    public static final int getValueCount() {
        return Values.length;
    }

    public static boolean isValidOrdinal(int n2) {
        return n2 >= 0 && n2 < SFVideoTextureOptions$TextureFilteringEnum.getValueCount();
    }

    public static final SFVideoTextureOptions$TextureFilteringEnum getValueByOrdinal(int n2) {
        if (!SFVideoTextureOptions$TextureFilteringEnum.isValidOrdinal(n2)) {
            return Anisotropic;
        }
        return Values[n2];
    }

    static {
        Values = (SFVideoTextureOptions$TextureFilteringEnum[])SFVideoTextureOptions$TextureFilteringEnum.class.getEnumConstants();
    }
}

