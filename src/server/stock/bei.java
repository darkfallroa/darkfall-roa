// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class bei
extends fcv {
    private int cmi = 0;
    private abm[] cmj = null;
    private String cmk = null;
    private lzk hO = null;

    public int Kk() {
        return this.cmi;
    }

    public void hi(int n2) {
        this.cmi = n2;
    }

    public abm[] Kl() {
        return this.cmj;
    }

    public void a(abm[] abmArray) {
        this.cmj = abmArray;
    }

    public String Km() {
        return this.cmk;
    }

    public void dF(String string) {
        this.cmk = string;
    }

    public lzk kS() {
        return this.hO;
    }

    public void b(lzk lzk2) {
        this.hO = lzk2;
    }

    public boolean Kn() {
        return this.cmj != null;
    }

    public String Ko() {
        return nc.bg(this.cmi);
    }

    public abm hj(int n2) {
        if (this.cmj == null) {
            return null;
        }
        int n3 = this.cmj.length;
        for (int i2 = 0; i2 < n3; ++i2) {
            if (this.cmj[i2].AttributeType != n2) continue;
            return this.cmj[i2];
        }
        return null;
    }
}

