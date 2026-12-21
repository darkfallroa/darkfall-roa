// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.render.videooptions;

import spenefett.gamelogic.framework.object.render.videooptions.SFVideoShaderOptions$ShaderVersionEnum;

public class SFVideoShaderOptions
extends ddg {
    public static final SFVideoShaderOptions$ShaderVersionEnum tuf = SFVideoShaderOptions$ShaderVersionEnum.PS3_0;
    private SFVideoShaderOptions$ShaderVersionEnum tug = tuf;

    @Override
    public void aaa(dbk dbk2) {
        if (dbk2.ibd().sss() != this.ied()) {
            this.aaa((SFVideoShaderOptions$ShaderVersionEnum)dbk2.ibd().sss());
            this.iec();
        }
    }

    @Override
    public void aab(dbk dbk2) {
        dbk2.ibd().aaa(this.ied());
    }

    private void iec() {
        mpx mpx2 = this.dvs();
        mpx2.bmwk = 1;
        mpx2.bmwl = this.tug.ordinal();
        this.MessageDelegator.aaa(mpx2);
    }

    public SFVideoShaderOptions$ShaderVersionEnum ied() {
        return this.tug;
    }

    public void aaa(SFVideoShaderOptions$ShaderVersionEnum sFVideoShaderOptions$ShaderVersionEnum) {
        this.tug = sFVideoShaderOptions$ShaderVersionEnum;
    }
}

