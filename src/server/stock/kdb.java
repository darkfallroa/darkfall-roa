// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class kdb
extends qe {
    public final att aEX;

    public kdb(hnf hnf2, String string, SFPoint sFPoint, SFSize sFSize, cwe cwe2, ani ani2) {
        super(hnf2, string, sFPoint, sFSize, cwe2, ani2);
        this.aEX = new att(hnf2, string, SFPoint.ZERO, sFSize, lzk.lEn);
        this.c(this.aEX);
    }

    @Override
    protected void mc() {
        this.resize();
    }

    @Override
    protected void cL() {
        this.resize();
    }

    private void resize() {
        int n2 = this.mb();
        this.aEX.f(n2, 0, this.getWidth() - n2, this.getHeight());
    }
}

