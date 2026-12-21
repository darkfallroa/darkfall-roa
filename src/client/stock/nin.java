// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFColorRGBA;
import spenefett.util.SFVector3;

public class nin {
    private SFVector3 afp = null;
    private SFColorRGBA Color = null;

    public nin() {
    }

    public nin(SFVector3 sFVector3, SFColorRGBA sFColorRGBA) {
        this.afp = sFVector3;
        this.Color = sFColorRGBA;
    }

    public SFColorRGBA getColor() {
        return this.Color;
    }

    public void setColor(SFColorRGBA sFColorRGBA) {
        this.Color = sFColorRGBA;
    }

    public SFVector3 she() {
        return this.afp;
    }

    public void aka(SFVector3 sFVector3) {
        this.afp = sFVector3;
    }
}

