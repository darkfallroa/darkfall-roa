// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class qwb
extends gxv {
    public static final int cjjl = 0;
    public static final int cjjm = 1;
    public static final int cjjn = 2;
    public static final int cjjo = 3;
    public String cjjp = "";
    public String cjjq = "";
    public int dfe = 0;
    public int agoz = 0;

    qwb() {
        super(11126);
    }

    public void vsz() {
        if (this.cjjp == null) {
            this.cjjp = "";
        }
        if (this.cjjq == null) {
            this.cjjq = "";
        }
    }

    @Override
    public String toString() {
        return "SFSystemClientTransferMessage[character=" + this.dfe + " address=" + this.cjjp + " reason=" + this.agoz + "]";
    }
}

