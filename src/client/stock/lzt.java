// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFVector3;

public class lzt {
    public String jqk;
    public String bitw;
    public int aol;
    public int dfe;
    public int bitx = 0;
    public int aamw = -1;

    public void bjh(boolean bl) {
        this.bitx = bl ? 1 : 0;
    }

    public void aaa(int n, String string, SFVector3 sFVector3, String string2, int n2, float f, boolean bl) {
        this.jqk = "type: " + n + " | charactername: " + string + " | position: " + String.valueOf(sFVector3) + " | a_string: " + string2 + " | a_int: " + n2 + " | a_float: " + f + " | a_bool: " + bl;
    }

    public void aam(String string, int n, int n2) {
        this.jqk = "type: " + n2 + " | resourcename: " + string + " | quantity: " + n;
    }

    public void aab(int n, int n2, float f, float f2) {
        this.jqk = "type:" + n + " | effectType:" + n2 + " | duration: " + f + " | magnitude: " + f2;
    }

    public String qqi() {
        return this.aol + ", " + this.dfe + ", " + this.bitx + ", " + ebq.aoj(this.bitw) + ", " + ebq.aoj(this.jqk) + ", " + this.aamw;
    }
}

