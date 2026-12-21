// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import spenefett.util.SFVector3;

public class bf {
    private int MaxNumBranchPoints = 10;
    private float MaxRadius = 1.0f;
    private List bV = null;
    private boolean YAxisDeviation = true;
    private boolean XAxisDeviation = true;
    private boolean ZAxisDeviation = true;
    private boolean AnimateEndPoint = false;
    private SFVector3 bW = null;

    public void al() {
        this.an();
    }

    public void updatePoints() {
        this.ao();
    }

    private SFVector3 am() {
        SFVector3 sFVector3 = new SFVector3(this.bW);
        sFVector3.normalize();
        return sFVector3;
    }

    private void an() {
        SFVector3 sFVector3;
        assert (this.bW != null);
        this.bV = kvs.Il(this.MaxNumBranchPoints);
        SFVector3 sFVector32 = this.am();
        float f2 = this.bW.length();
        float f3 = f2 / (float)this.MaxNumBranchPoints;
        double d2 = Math.PI / (double)this.MaxNumBranchPoints;
        for (int i2 = 0; i2 < this.MaxNumBranchPoints; ++i2) {
            float f4;
            sFVector3 = new SFVector3(sFVector32);
            sFVector3.multiply((float)i2 * f3);
            if (this.YAxisDeviation) {
                f4 = izc.bLP();
                sFVector3.y += f4 * this.MaxRadius;
            }
            if (this.XAxisDeviation) {
                f4 = izc.bLP();
                sFVector3.x += f4 * this.MaxRadius;
            }
            if (this.ZAxisDeviation) {
                f4 = izc.bLP();
                sFVector3.z += f4 * this.MaxRadius;
            }
            this.bV.add(sFVector3);
        }
        SFVector3 sFVector33 = (SFVector3)this.bV.get(0);
        sFVector33.y = 0.0f;
        sFVector33.z = 0.0f;
        sFVector33.x = 0.0f;
        sFVector3 = (SFVector3)this.bV.get(this.MaxNumBranchPoints - 1);
        sFVector3.x = this.bW.x;
        sFVector3.y = this.bW.y;
        sFVector3.z = this.bW.z;
    }

    private void ao() {
        SFVector3 sFVector3;
        SFVector3 sFVector32 = this.am();
        float f2 = this.bW.length();
        float f3 = f2 / (float)this.MaxNumBranchPoints;
        for (int i2 = 1; i2 < this.MaxNumBranchPoints - 1; ++i2) {
            float f4;
            sFVector3 = (SFVector3)this.bV.get(i2);
            SFVector3 sFVector33 = new SFVector3(sFVector32);
            sFVector33.multiply((float)i2 * f3);
            if (this.YAxisDeviation) {
                f4 = izc.bLP();
                sFVector33.y += f4 * this.MaxRadius;
            }
            if (this.XAxisDeviation) {
                f4 = izc.bLP();
                sFVector33.x += f4 * this.MaxRadius;
            }
            if (this.ZAxisDeviation) {
                f4 = izc.bLP();
                sFVector33.z += f4 * this.MaxRadius;
            }
            sFVector3.x = sFVector33.x;
            sFVector3.y = sFVector33.y;
            sFVector3.z = sFVector33.z;
        }
        SFVector3 sFVector34 = (SFVector3)this.bV.get(this.MaxNumBranchPoints - 1);
        sFVector34.x = this.bW.x;
        sFVector34.y = this.bW.y;
        sFVector34.z = this.bW.z;
        sFVector34 = (SFVector3)this.bV.get(this.MaxNumBranchPoints - 2);
        sFVector34.x = this.bW.x;
        sFVector34.y = this.bW.y;
        sFVector34.z = this.bW.z;
        if (this.AnimateEndPoint) {
            sFVector3 = (SFVector3)this.bV.get(this.MaxNumBranchPoints - 1);
            if (this.YAxisDeviation) {
                float f5 = izc.bLP();
                sFVector3.y += f5 * this.MaxRadius;
            }
            if (this.XAxisDeviation) {
                float f6 = izc.bLP();
                sFVector3.x += f6 * this.MaxRadius;
            }
            if (this.ZAxisDeviation) {
                float f7 = izc.bLP();
                sFVector3.z += f7 * this.MaxRadius;
            }
            sFVector3 = (SFVector3)this.bV.get(this.MaxNumBranchPoints - 2);
            if (this.YAxisDeviation) {
                float f8 = izc.bLP();
                sFVector3.y += f8 * this.MaxRadius;
            }
            if (this.XAxisDeviation) {
                float f9 = izc.bLP();
                sFVector3.x += f9 * this.MaxRadius;
            }
            if (this.ZAxisDeviation) {
                float f10 = izc.bLP();
                sFVector3.z += f10 * this.MaxRadius;
            }
        }
    }

    public int getMaxNumBranchPoints() {
        return this.MaxNumBranchPoints;
    }

    public void setMaxNumBranchPoints(int n2) {
        this.MaxNumBranchPoints = n2;
    }

    public float getMaxRadius() {
        return this.MaxRadius;
    }

    public void setMaxRadius(float f2) {
        this.MaxRadius = f2;
    }

    public List ap() {
        return this.bV;
    }

    public void b(List list) {
        this.bV = list;
    }

    public boolean isYAxisDeviation() {
        return this.YAxisDeviation;
    }

    public void setYAxisDeviation(boolean bl2) {
        this.YAxisDeviation = bl2;
    }

    public boolean isXAxisDeviation() {
        return this.XAxisDeviation;
    }

    public void setXAxisDeviation(boolean bl2) {
        this.XAxisDeviation = bl2;
    }

    public boolean isZAxisDeviation() {
        return this.ZAxisDeviation;
    }

    public void setZAxisDeviation(boolean bl2) {
        this.ZAxisDeviation = bl2;
    }

    public boolean isAnimateEndPoint() {
        return this.AnimateEndPoint;
    }

    public void setAnimateEndPoint(boolean bl2) {
        this.AnimateEndPoint = bl2;
    }

    public SFVector3 aq() {
        return this.bW;
    }

    public void a(SFVector3 sFVector3) {
        this.bW = sFVector3;
    }
}

