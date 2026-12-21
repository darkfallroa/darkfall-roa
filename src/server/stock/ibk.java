// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class ibk {
    private final int iIG;
    private final float Magnitude;
    private final float iIH;
    private final int exZ;

    public ibk(String string, String string2, float f2, float f3) {
        this.iIG = hsj.bvG().getType(string);
        this.exZ = (Integer)hsj.bvM().get(string2);
        this.Magnitude = f2;
        this.iIH = f3;
    }

    public int bAO() {
        return this.iIG;
    }

    public float OQ() {
        return this.Magnitude;
    }

    public float bAP() {
        return this.iIH;
    }

    public int bAQ() {
        return this.exZ;
    }
}

