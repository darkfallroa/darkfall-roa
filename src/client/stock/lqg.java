// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class lqg
extends lqh {
    private int Message;
    private int WParam;
    private int LParam;
    private int X;
    private int Y;

    lqg() {
        this.Type = 4;
    }

    public int qlb() {
        return this.LParam;
    }

    public void dle(int n) {
        this.LParam = n;
    }

    public int qlc() {
        return this.Message;
    }

    public void dlf(int n) {
        this.Message = n;
    }

    public int qld() {
        return this.WParam;
    }

    public void dlg(int n) {
        this.WParam = n;
    }

    public int qdc() {
        return this.X;
    }

    public void dlh(int n) {
        this.X = n;
    }

    public int qdd() {
        return this.Y;
    }

    public void dli(int n) {
        this.Y = n;
    }
}

