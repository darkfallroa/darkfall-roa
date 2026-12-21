// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFPoint;
import spenefett.util.SFRectangle;
import spenefett.util.SFSize;
import spenefett.util.SFVector3;

public class huj {
    public final SFPoint aopd;
    public final nkh aope;
    public final nkh aopf;
    public int aopg = 1;
    public int ork = -1;
    private String aoph = "No Description";
    private String aopi = "No Name";
    private SFVector3 aopj = null;

    public huj(SFPoint sFPoint, nkh nkh2, nkh nkh3) {
        this.aopd = sFPoint;
        this.aope = nkh2;
        this.aopf = nkh3;
    }

    public final SFPoint aaf(hsc hsc2) {
        SFRectangle sFRectangle = hsc2.mjw().ftw();
        SFPoint sFPoint = new SFPoint(this.aopd.X + (this.aope.btxx.W - sFRectangle.W) / 2, this.aopd.Y + (this.aope.btxx.H - sFRectangle.H) / 2);
        return sFPoint;
    }

    public final SFRectangle mok() {
        return new SFRectangle(this.aopd, new SFSize(328, 72));
    }

    public int mol() {
        return this.aopg;
    }

    public void cxu(int n) {
        this.aopg = n;
    }

    public int mom() {
        return this.ork;
    }

    public void cxv(int n) {
        this.ork = n;
    }

    public String mon() {
        return this.aoph;
    }

    public void azl(String string) {
        this.aoph = string;
    }

    public String moo() {
        return this.aopi;
    }

    public void azm(String string) {
        this.aopi = string;
    }

    public SFVector3 mop() {
        return this.aopj;
    }

    public void aht(SFVector3 sFVector3) {
        this.aopj = sFVector3;
    }
}

