// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class bta {
    public static final int cPb = 0;
    public static final int cPc = 1;
    public static final int cPd = 2;
    public static final int cPe = 3;
    public static final int cPf = 4;
    public static final int cPg = 5;
    public static final int cPh = 6;
    public static final int cPi = 7;
    public static final int cPj = 8;
    public static final int cPk = 9;
    public static final int cPl = 10;
    public static final int cPm = 11;
    public static final String[] cPn = new String[]{"Level 0", "Level 1-9", "Level 10-19", "Level 20-29", "Level 30-39", "Level 40-49", "Level 50-59", "Level 60-69", "Level 70-79", "Level 80-89", "Level 90-99", "Level 100"};
    private String cPo = null;
    private float[] cPp = null;

    public String getTableName() {
        return this.cPo;
    }

    public void setTableName(String string) {
        this.cPo = string;
    }

    public float[] VT() {
        return this.cPp;
    }

    public void b(float[] fArray) {
        this.cPp = fArray;
    }

    public float dj(float f2) {
        if (f2 == 0.0f) {
            return this.cPp[0];
        }
        int n2 = (int)(f2 / 10.0f + 1.0f);
        return this.cPp[n2];
    }

    public bta VU() {
        bta bta2 = new bta();
        bta2.setTableName(this.cPo);
        float[] fArray = new float[this.cPp.length];
        for (int i2 = 0; i2 < this.cPp.length; ++i2) {
            fArray[i2] = this.cPp[i2];
        }
        bta2.b(fArray);
        return bta2;
    }
}

