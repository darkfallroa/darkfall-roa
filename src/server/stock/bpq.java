// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFColor;

public abstract class bpq
extends dzi {
    protected SFColor Sg = null;
    protected SFColor Sh = null;
    protected SFColor Si = null;
    protected boolean Sj = true;
    protected boolean Sk = true;
    protected boolean Sl = false;

    bpq() {
        super(8975);
    }

    bpq(int n2) {
        super(n2);
    }

    public SFColor nS() {
        return this.Sg;
    }

    public void a(SFColor sFColor) {
        this.Sg = sFColor;
    }

    public SFColor nO() {
        return this.Sh;
    }

    public void b(SFColor sFColor) {
        this.Sh = sFColor;
    }

    public SFColor nP() {
        return this.Si;
    }

    public void c(SFColor sFColor) {
        this.Si = sFColor;
    }

    public boolean nQ() {
        return this.Sj;
    }

    public void aa(boolean bl2) {
        this.Sj = bl2;
    }

    public boolean isOn() {
        return this.Sk;
    }

    public void setOn(boolean bl2) {
        this.Sk = bl2;
    }

    public boolean nR() {
        return this.Sl;
    }

    public void ab(boolean bl2) {
        this.Sl = bl2;
    }
}

