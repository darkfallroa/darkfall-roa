// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFColor;
import spenefett.util.SFVector3;

public abstract class uj
extends lzg {
    protected static final int Sa = 1;
    protected static final int Sb = 2;
    protected static final int Sc = 3;
    protected static final int Sd = 4;
    protected static final int Se = 5;
    protected static final int Sf = 6;
    protected SFColor Sg = new SFColor();
    protected SFColor Sh = new SFColor();
    protected SFColor Si = new SFColor();
    protected boolean Sj = true;
    protected boolean Sk = true;
    protected boolean Sl = false;

    public void a(SFColor sFColor) {
        this.Sg = sFColor;
        this.ge |= 2;
    }

    public SFColor nO() {
        return this.Sh;
    }

    public void b(SFColor sFColor) {
        this.Sh = sFColor;
        this.ge |= 4;
    }

    public SFColor nP() {
        return this.Si;
    }

    public void c(SFColor sFColor) {
        this.Si = sFColor;
        this.ge |= 8;
    }

    public boolean nQ() {
        return this.Sj;
    }

    public void aa(boolean bl2) {
        this.Sj = bl2;
        this.ge |= 0x10;
    }

    public boolean isOn() {
        return this.Sk;
    }

    public void setOn(boolean bl2) {
        this.Sk = bl2;
        this.ge |= 0x20;
    }

    public boolean nR() {
        return this.Sl;
    }

    public void ab(boolean bl2) {
        this.Sl = bl2;
        this.ge |= 0x40;
    }

    public SFColor nS() {
        return this.Sg;
    }

    protected void nT() {
    }

    protected void a(bbg bbg2) {
        if ((this.ge & 2) != 0) {
            bbg2.gM(bbg2.HQ() | 8);
            bbg2.ar(new SFVector3(this.Sg.R, this.Sg.G, this.Sg.B));
        }
        if ((this.ge & 4) != 0) {
            bbg2.gM(bbg2.HQ() | 0x10);
            bbg2.as(new SFVector3(this.Sh.R, this.Sh.G, this.Sh.B));
        }
        if ((this.ge & 8) != 0) {
            bbg2.gM(bbg2.HQ() | 0x20);
            bbg2.at(new SFVector3(this.Si.R, this.Si.G, this.Si.B));
        }
        if ((this.ge & 0x10) != 0) {
            // empty if block
        }
        if ((this.ge & 0x20) != 0) {
            bbg2.gM(bbg2.HQ() | 0x2000);
            bbg2.setOn(this.Sk);
        }
        if ((this.ge & 0x40) != 0) {
            // empty if block
        }
    }

    @Override
    public void cleanUp() {
        iny iny2 = (iny)this.MessageDelegator.ef(1539);
        iny2.mP(false);
        iny2.ey(false);
        iny2.i(this.GUID);
        iny2.gh(this.GUID);
        iny2.DD(iny.iZR);
        this.MessageDelegator.a(iny2);
    }
}

