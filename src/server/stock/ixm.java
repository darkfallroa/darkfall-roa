// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.render.videooptions.SFVideoTextureOptions$TextureAnisotropyLevelEnum;
import spenefett.gamelogic.framework.object.render.videooptions.SFVideoTextureOptions$TextureFilteringEnum;
import spenefett.gamelogic.framework.object.render.videooptions.SFVideoTextureOptions$TextureQualityEnum;

public class ixm
extends ixg {
    public static final SFVideoTextureOptions$TextureQualityEnum jln = SFVideoTextureOptions$TextureQualityEnum.DEFAULT;
    private SFVideoTextureOptions$TextureQualityEnum jlo = jln;
    public static final SFVideoTextureOptions$TextureFilteringEnum jlp = SFVideoTextureOptions$TextureFilteringEnum.Anisotropic;
    private SFVideoTextureOptions$TextureFilteringEnum jlq = jlp;
    public static final SFVideoTextureOptions$TextureAnisotropyLevelEnum jlr = SFVideoTextureOptions$TextureAnisotropyLevelEnum.High;
    private SFVideoTextureOptions$TextureAnisotropyLevelEnum jls = jlr;

    @Override
    public void a(itp itp2) {
        if (itp2.bJy().gL() != this.bLt()) {
            this.a((SFVideoTextureOptions$TextureQualityEnum)itp2.bJy().gL());
        }
        if (itp2.bJz().gL() != this.bLu()) {
            this.a((SFVideoTextureOptions$TextureFilteringEnum)itp2.bJz().gL());
            this.bLs();
        }
        if (itp2.bJA().gL() != this.bLv()) {
            this.a((SFVideoTextureOptions$TextureAnisotropyLevelEnum)itp2.bJA().gL());
            this.bLs();
        }
    }

    @Override
    public void b(itp itp2) {
        itp2.bJy().a(this.bLt());
        itp2.bJz().a(this.bLu());
        itp2.bJA().a(this.bLv());
    }

    private void bLs() {
        fbx fbx2 = this.bhL();
        fbx2.ss(0x600000);
        fbx2.sv(this.jlq.ordinal());
        fbx2.sw(this.jls.ordinal());
        this.MessageDelegator.a(fbx2);
    }

    public SFVideoTextureOptions$TextureQualityEnum bLt() {
        return this.jlo;
    }

    public void a(SFVideoTextureOptions$TextureQualityEnum sFVideoTextureOptions$TextureQualityEnum) {
        this.jlo = sFVideoTextureOptions$TextureQualityEnum;
    }

    public SFVideoTextureOptions$TextureFilteringEnum bLu() {
        return this.jlq;
    }

    public void a(SFVideoTextureOptions$TextureFilteringEnum sFVideoTextureOptions$TextureFilteringEnum) {
        this.jlq = sFVideoTextureOptions$TextureFilteringEnum;
    }

    public void Ep(int n2) {
        this.a(SFVideoTextureOptions$TextureFilteringEnum.getValueByOrdinal(n2));
    }

    public SFVideoTextureOptions$TextureAnisotropyLevelEnum bLv() {
        return this.jls;
    }

    public void a(SFVideoTextureOptions$TextureAnisotropyLevelEnum sFVideoTextureOptions$TextureAnisotropyLevelEnum) {
        this.jls = sFVideoTextureOptions$TextureAnisotropyLevelEnum;
    }
}

