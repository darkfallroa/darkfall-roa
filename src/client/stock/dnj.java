// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class dnj {
    public static final int xrh = 0;
    public static final int xri = 1;
    public static final int xrj = 2;
    public static final int xrk = 3;
    public static final int xrl = 4;
    public static final int xrm = 5;
    public static final int xrn = 6;
    public static final int xro = 7;
    public static final int xrp = 8;
    public static final int xrq = 9;
    public static final int xrr = 10;
    public static final int xrs = 11;
    public static final String[] xrt = new String[]{"Level 0", "Level 1-9", "Level 10-19", "Level 20-29", "Level 30-39", "Level 40-49", "Level 50-59", "Level 60-69", "Level 70-79", "Level 80-89", "Level 90-99", "Level 100"};
    private String fin = null;
    private float[] xru = null;

    public String jac() {
        return this.fin;
    }

    public void arh(String string) {
        this.fin = string;
    }

    public float[] jad() {
        return this.xru;
    }

    public void aad(float[] fArray) {
        this.xru = fArray;
    }

    public float amy(float f) {
        if (f == 0.0f) {
            return this.xru[0];
        }
        int n = (int)(f / 10.0f + 1.0f);
        return this.xru[n];
    }

    public dnj jae() {
        dnj dnj2 = new dnj();
        dnj2.arh(this.fin);
        float[] fArray = new float[this.xru.length];
        for (int i = 0; i < this.xru.length; ++i) {
            fArray[i] = this.xru[i];
        }
        dnj2.aad(fArray);
        return dnj2;
    }
}

