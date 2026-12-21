// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class mak
extends maj {
    private boolean ajnu;
    private int agaa;
    private maz[] biwn;

    mak() {
        this.ctw(513);
    }

    public int qqw() {
        return this.agaa;
    }

    public void dmf(int n) {
        this.agaa = n;
    }

    public maz[] qqx() {
        return this.biwn;
    }

    public void aaa(maz[] mazArray) {
        this.biwn = mazArray;
    }

    public boolean qqy() {
        return this.ajnu;
    }

    public void bjk(boolean bl) {
        this.ajnu = bl;
    }

    public String toString() {
        Object object = "Operations:\n";
        for (maz maz2 : this.biwn) {
            object = (String)object + "Operation: " + maz2.toString() + "\n";
        }
        return object;
    }
}

