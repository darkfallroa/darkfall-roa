// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;

public class dza {
    public static final int aaqt = 1;
    public static final int aaqu = 2;
    private List aaqv = null;

    public dyz cgr(int n) {
        if (this.aaqv == null) {
            return null;
        }
        int n2 = this.cgs(n);
        if (n2 >= 0) {
            return (dyz)this.aaqv.get(n2);
        }
        return null;
    }

    public dyz[] kfd() {
        dyz[] dyzArray = new dyz[this.aaqv.size()];
        for (int i = 0; i < this.aaqv.size(); ++i) {
            dyzArray[i] = ((dyz)this.aaqv.get(i)).kfc();
        }
        return dyzArray;
    }

    public int aaa(dyz dyz2) {
        if (this.aaqv == null) {
            this.aaqv = ner.dwb(1);
            this.aaqv.add(dyz2);
            return 1;
        }
        int n = this.cgs(dyz2.grl());
        if (n >= 0) {
            this.aaqv.set(n, dyz2);
            return 2;
        }
        this.aaqv.add(dyz2);
        return 1;
    }

    public String toString() {
        if (this.aaqv == null) {
            return "SFShaderList: Shaders=null";
        }
        return "SFShaderList: Shaders=" + this.aaqv.size();
    }

    private int cgs(int n) {
        if (this.aaqv == null) {
            return -1;
        }
        dyz dyz2 = null;
        for (int i = 0; i < this.aaqv.size(); ++i) {
            dyz2 = (dyz)this.aaqv.get(i);
            if (dyz2.grl() != n) continue;
            return i;
        }
        return -1;
    }
}

