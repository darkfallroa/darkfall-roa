// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class brg {
    public int mlf;
    public int mlg;
    public String Filename;

    public brg(int n, int n2, String string) {
        this.mlf = n;
        this.mlg = n2;
        this.Filename = string;
    }

    public String toString() {
        return "StartTime=" + this.mlf + ", Inperolation=" + this.mlg + ", Filename=" + this.Filename;
    }
}

