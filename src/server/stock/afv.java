// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.render.videooptions.SFVideoShaderOptions$ShaderVersionEnum;

public class afv
extends ixg {
    public static final SFVideoShaderOptions$ShaderVersionEnum aqa = SFVideoShaderOptions$ShaderVersionEnum.DEVICE_DEFAULT;
    private SFVideoShaderOptions$ShaderVersionEnum aqb = aqa;

    @Override
    public void a(itp itp2) {
        if (itp2.bJx().gL() != this.vi()) {
            this.a((SFVideoShaderOptions$ShaderVersionEnum)itp2.bJx().gL());
            this.vh();
        }
    }

    @Override
    public void b(itp itp2) {
        itp2.bJx().a(this.vi());
    }

    private void vh() {
        lfi lfi2 = this.bhP();
        lfi2.kXg = 1;
        lfi2.kXh = this.aqb.ordinal();
        this.MessageDelegator.a(lfi2);
    }

    public SFVideoShaderOptions$ShaderVersionEnum vi() {
        return this.aqb;
    }

    public void a(SFVideoShaderOptions$ShaderVersionEnum sFVideoShaderOptions$ShaderVersionEnum) {
        this.aqb = sFVideoShaderOptions$ShaderVersionEnum;
    }
}

