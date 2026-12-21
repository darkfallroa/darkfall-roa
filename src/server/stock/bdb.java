// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.LinkedHashSet;
import spenefett.util.SFVector3;

public class bdb {
    private final float bBz = 0.5f;
    private final float bBA = 5.0f;
    private final float bBB = 30.0f;
    private lzi WU;
    private SFVector3 bBC;
    private SFVector3 bBD;
    private LinkedHashSet bBE = new LinkedHashSet();
    private LinkedHashSet bBF = new LinkedHashSet();

    public bdb(lzi lzi2) {
        this.WU = lzi2;
        this.bBC = new SFVector3(0.0f, 0.0f, 0.0f);
        this.bBD = new SFVector3(0.0f, 0.0f, 0.0f);
    }

    public static float ca(float f2) {
        float f3 = f2;
        if ((double)f3 > Math.PI) {
            f3 = (float)((double)f3 - Math.PI * 2);
        } else if ((double)f3 < -Math.PI) {
            f3 = (float)((double)f3 + Math.PI * 2);
        }
        return f3;
    }

    public float a(SFVector3 sFVector3, SFVector3 sFVector32, float f2) {
        SFVector3.subtract(sFVector32, sFVector3, this.bBC);
        float f3 = hpf.cg(this.bBC);
        float f4 = bdb.ca(f2 - f3);
        float f5 = 1.0f;
        if ((double)f4 < -0.0) {
            f5 = -1.0f;
        }
        float f6 = 1.5707964f;
        if (Math.abs(f4) > f6) {
            return f2;
        }
        return bdb.ca(f3 + f5 * f6);
    }

    public void clear() {
        for (aae aae2 : this.bBF) {
            this.bBE.remove(aae2);
        }
        this.bBF.clear();
    }

    public float a(double d2, SFVector3 sFVector3, float f2, SFVector3 sFVector32) {
        this.clear();
        if (this.WU.lDf == null) {
            return f2;
        }
        if (sFVector3 == null) {
            return f2;
        }
        if (this.bBE.size() == 0) {
            return f2;
        }
        float f3 = Float.MAX_VALUE;
        for (aae aae2 : this.bBE) {
            float f4 = (float)Math.abs(aae2.abT - d2);
            float f5 = aae2.abS.distanceLength(sFVector3);
            if (f5 < 0.5f) continue;
            if (f4 > 30.0f) {
                this.bBF.add(aae2);
                continue;
            }
            if (!((f5 *= 1.0f + f4 / 30.0f) < f3)) continue;
            this.bBD.copyFrom(aae2.abS);
            f3 = f5;
        }
        if (f3 > 5.0f) {
            return f2;
        }
        float f6 = 1.0f - f3 / 5.0f;
        float f7 = this.a(sFVector3, this.bBD, hpf.cg(sFVector32));
        return bdb.ca(f2 + f6 * bdb.ca(f7 - f2));
    }

    public boolean a(SFVector3 sFVector3, double d2) {
        if (this.WU.lDf == null) {
            return false;
        }
        for (aae aae2 : this.bBE) {
            if (!(aae2.abS.distanceLength(sFVector3) < 0.25f)) continue;
            aae2.abT = d2;
            return false;
        }
        aae aae3 = new aae(this);
        aae3.abS = sFVector3.createCopy();
        aae3.abT = d2;
        this.bBE.add(aae3);
        return true;
    }

    public void terminate() {
        this.WU = null;
        this.bBE.clear();
        this.bBE = null;
        this.bBF.clear();
        this.bBF = null;
    }
}

