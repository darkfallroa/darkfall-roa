// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class ckf
extends dtj {
    private boolean awP;
    private int bxN;
    private bro[] dHo;

    ckf() {
        this.setMessageType(513);
    }

    public int getContext() {
        return this.bxN;
    }

    public void setContext(int n2) {
        this.bxN = n2;
    }

    public bro[] afI() {
        return this.dHo;
    }

    public void a(bro[] broArray) {
        this.dHo = broArray;
    }

    public boolean afJ() {
        return this.awP;
    }

    public void ey(boolean bl2) {
        this.awP = bl2;
    }

    public String toString() {
        String string = "Operations:\n";
        for (bro bro2 : this.dHo) {
            string = string + "Operation: " + bro2.toString() + "\n";
        }
        return string;
    }
}

