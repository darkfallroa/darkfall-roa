// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFColorRGBA;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class gvr
extends kac {
    private SFColorRGBA Color;
    private final att hKb;

    public gvr(hnf hnf2, String string, SFPoint sFPoint, SFSize sFSize, iwf iwf2, SFPoint sFPoint2, String string2, SFColorRGBA sFColorRGBA) {
        super(hnf2, string, sFPoint, sFSize, iwf2, sFPoint2, string2);
        this.Color = sFColorRGBA;
        this.hKb = new att(hnf2, (String)null, this.bkO(), null, kcc.kaV);
        this.hKb.b(this.Color);
        this.c(this.hKb);
    }

    public void setColor(SFColorRGBA sFColorRGBA) {
        this.Color = sFColorRGBA;
        this.hKb.b(sFColorRGBA);
    }

    private SFPoint bkO() {
        return new SFPoint(this.getSize().W - kcc.kaV.ang.W - 4, (this.getSize().H - kcc.kaV.ang.H) / 2);
    }

    @Override
    protected void cL() {
        super.cL();
        this.hKb.x(this.bkO());
    }
}

