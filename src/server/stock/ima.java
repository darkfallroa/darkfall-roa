// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class ima
extends bnj {
    private int Message;
    private int WParam;
    private int LParam;
    private int X;
    private int Y;

    ima() {
        this.Type = 4;
    }

    public int bFY() {
        return this.LParam;
    }

    public void Da(int n2) {
        this.LParam = n2;
    }

    public int bFZ() {
        return this.Message;
    }

    public void setMessage(int n2) {
        this.Message = n2;
    }

    public int bGa() {
        return this.WParam;
    }

    public void Db(int n2) {
        this.WParam = n2;
    }

    public int getX() {
        return this.X;
    }

    public void a(int n2) {
        this.X = n2;
    }

    public int getY() {
        return this.Y;
    }

    public void b(int n2) {
        this.Y = n2;
    }
}

