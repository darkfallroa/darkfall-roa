// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFColorRGBA;
import spenefett.util.SFVector3;

public class ccb {
    private SFVector3 dxd = null;
    private SFColorRGBA Color = null;

    public ccb() {
    }

    public ccb(SFVector3 sFVector3, SFColorRGBA sFColorRGBA) {
        this.dxd = sFVector3;
        this.Color = sFColorRGBA;
    }

    public SFColorRGBA getColor() {
        return this.Color;
    }

    public void setColor(SFColorRGBA sFColorRGBA) {
        this.Color = sFColorRGBA;
    }

    public SFVector3 abx() {
        return this.dxd;
    }

    public void af(SFVector3 sFVector3) {
        this.dxd = sFVector3;
    }
}

