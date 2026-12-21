// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.render.videooptions;

import spenefett.gamelogic.framework.object.render.videooptions.SFVideoTextureOptions$TextureAnisotropyLevelEnum;
import spenefett.gamelogic.framework.object.render.videooptions.SFVideoTextureOptions$TextureFilteringEnum;
import spenefett.gamelogic.framework.object.render.videooptions.SFVideoTextureOptions$TextureQualityEnum;

public class SFVideoTextureOptions
extends ddg {
    public static final SFVideoTextureOptions$TextureQualityEnum tuw = SFVideoTextureOptions$TextureQualityEnum.DEFAULT;
    private SFVideoTextureOptions$TextureQualityEnum tux = tuw;
    public static final SFVideoTextureOptions$TextureFilteringEnum tuy = SFVideoTextureOptions$TextureFilteringEnum.Anisotropic;
    private SFVideoTextureOptions$TextureFilteringEnum tuz = tuy;
    public static final SFVideoTextureOptions$TextureAnisotropyLevelEnum tva = SFVideoTextureOptions$TextureAnisotropyLevelEnum.High;
    private SFVideoTextureOptions$TextureAnisotropyLevelEnum tvb = tva;

    @Override
    public void aaa(dbk dbk2) {
        if (dbk2.ibe().sss() != this.iet()) {
            this.aaa((SFVideoTextureOptions$TextureQualityEnum)dbk2.ibe().sss());
        }
        if (dbk2.ibf().sss() != this.ieu()) {
            this.aaa((SFVideoTextureOptions$TextureFilteringEnum)dbk2.ibf().sss());
            this.ies();
        }
        if (dbk2.ibg().sss() != this.iev()) {
            this.aaa((SFVideoTextureOptions$TextureAnisotropyLevelEnum)dbk2.ibg().sss());
            this.ies();
        }
    }

    @Override
    public void aab(dbk dbk2) {
        dbk2.ibe().aaa(this.iet());
        dbk2.ibf().aaa(this.ieu());
        dbk2.ibg().aaa(this.iev());
    }

    private void ies() {
        mfg mfg2 = this.dvo();
        mfg2.dnm(0x600000);
        mfg2.dnp(this.tuz.ordinal());
        mfg2.dnq(this.tvb.ordinal());
        this.MessageDelegator.aab(mfg2);
    }

    public SFVideoTextureOptions$TextureQualityEnum iet() {
        return this.tux;
    }

    public void aaa(SFVideoTextureOptions$TextureQualityEnum sFVideoTextureOptions$TextureQualityEnum) {
        this.tux = sFVideoTextureOptions$TextureQualityEnum;
    }

    public SFVideoTextureOptions$TextureFilteringEnum ieu() {
        return this.tuz;
    }

    public void aaa(SFVideoTextureOptions$TextureFilteringEnum sFVideoTextureOptions$TextureFilteringEnum) {
        this.tuz = sFVideoTextureOptions$TextureFilteringEnum;
    }

    public void bpp(int n) {
        this.aaa(SFVideoTextureOptions$TextureFilteringEnum.getValueByOrdinal(n));
    }

    public SFVideoTextureOptions$TextureAnisotropyLevelEnum iev() {
        return this.tvb;
    }

    public void aaa(SFVideoTextureOptions$TextureAnisotropyLevelEnum sFVideoTextureOptions$TextureAnisotropyLevelEnum) {
        this.tvb = sFVideoTextureOptions$TextureAnisotropyLevelEnum;
    }
}

