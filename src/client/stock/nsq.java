// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import spenefett.util.SFVector3;

public class nsq {
    private int MaxNumBranchPoints = 10;
    private float MaxRadius = 1.0f;
    private List bvnn = null;
    private boolean YAxisDeviation = true;
    private boolean XAxisDeviation = true;
    private boolean ZAxisDeviation = true;
    private boolean AnimateEndPoint = false;
    private SFVector3 avw = null;

    public void svr() {
        this.svs();
    }

    public void updatePoints() {
        this.svt();
    }

    private SFVector3 jho() {
        SFVector3 sFVector3 = new SFVector3(this.avw);
        sFVector3.normalize();
        return sFVector3;
    }

    private void svs() {
        SFVector3 sFVector3;
        assert (this.avw != null);
        this.bvnn = ner.dwb(this.MaxNumBranchPoints);
        SFVector3 sFVector32 = this.jho();
        float f = this.avw.length();
        float f2 = f / (float)this.MaxNumBranchPoints;
        double d = Math.PI / (double)this.MaxNumBranchPoints;
        for (int i = 0; i < this.MaxNumBranchPoints; ++i) {
            float f3;
            sFVector3 = new SFVector3(sFVector32);
            sFVector3.multiply((float)i * f2);
            if (this.YAxisDeviation) {
                f3 = nhd.sgo();
                sFVector3.y += f3 * this.MaxRadius;
            }
            if (this.XAxisDeviation) {
                f3 = nhd.sgo();
                sFVector3.x += f3 * this.MaxRadius;
            }
            if (this.ZAxisDeviation) {
                f3 = nhd.sgo();
                sFVector3.z += f3 * this.MaxRadius;
            }
            this.bvnn.add(sFVector3);
        }
        SFVector3 sFVector33 = (SFVector3)this.bvnn.get(0);
        sFVector33.y = 0.0f;
        sFVector33.z = 0.0f;
        sFVector33.x = 0.0f;
        sFVector3 = (SFVector3)this.bvnn.get(this.MaxNumBranchPoints - 1);
        sFVector3.x = this.avw.x;
        sFVector3.y = this.avw.y;
        sFVector3.z = this.avw.z;
    }

    private void svt() {
        SFVector3 sFVector3;
        SFVector3 sFVector32 = this.jho();
        float f = this.avw.length();
        float f2 = f / (float)this.MaxNumBranchPoints;
        for (int i = 1; i < this.MaxNumBranchPoints - 1; ++i) {
            float f3;
            sFVector3 = (SFVector3)this.bvnn.get(i);
            SFVector3 sFVector33 = new SFVector3(sFVector32);
            sFVector33.multiply((float)i * f2);
            if (this.YAxisDeviation) {
                f3 = nhd.sgo();
                sFVector33.y += f3 * this.MaxRadius;
            }
            if (this.XAxisDeviation) {
                f3 = nhd.sgo();
                sFVector33.x += f3 * this.MaxRadius;
            }
            if (this.ZAxisDeviation) {
                f3 = nhd.sgo();
                sFVector33.z += f3 * this.MaxRadius;
            }
            sFVector3.x = sFVector33.x;
            sFVector3.y = sFVector33.y;
            sFVector3.z = sFVector33.z;
        }
        SFVector3 sFVector34 = (SFVector3)this.bvnn.get(this.MaxNumBranchPoints - 1);
        sFVector34.x = this.avw.x;
        sFVector34.y = this.avw.y;
        sFVector34.z = this.avw.z;
        sFVector34 = (SFVector3)this.bvnn.get(this.MaxNumBranchPoints - 2);
        sFVector34.x = this.avw.x;
        sFVector34.y = this.avw.y;
        sFVector34.z = this.avw.z;
        if (this.AnimateEndPoint) {
            sFVector3 = (SFVector3)this.bvnn.get(this.MaxNumBranchPoints - 1);
            if (this.YAxisDeviation) {
                float f4 = nhd.sgo();
                sFVector3.y += f4 * this.MaxRadius;
            }
            if (this.XAxisDeviation) {
                float f5 = nhd.sgo();
                sFVector3.x += f5 * this.MaxRadius;
            }
            if (this.ZAxisDeviation) {
                float f6 = nhd.sgo();
                sFVector3.z += f6 * this.MaxRadius;
            }
            sFVector3 = (SFVector3)this.bvnn.get(this.MaxNumBranchPoints - 2);
            if (this.YAxisDeviation) {
                float f7 = nhd.sgo();
                sFVector3.y += f7 * this.MaxRadius;
            }
            if (this.XAxisDeviation) {
                float f8 = nhd.sgo();
                sFVector3.x += f8 * this.MaxRadius;
            }
            if (this.ZAxisDeviation) {
                float f9 = nhd.sgo();
                sFVector3.z += f9 * this.MaxRadius;
            }
        }
    }

    public int getMaxNumBranchPoints() {
        return this.MaxNumBranchPoints;
    }

    public void setMaxNumBranchPoints(int n) {
        this.MaxNumBranchPoints = n;
    }

    public float getMaxRadius() {
        return this.MaxRadius;
    }

    public void setMaxRadius(float f) {
        this.MaxRadius = f;
    }

    public List svu() {
        return this.bvnn;
    }

    public void afq(List list) {
        this.bvnn = list;
    }

    public boolean isYAxisDeviation() {
        return this.YAxisDeviation;
    }

    public void setYAxisDeviation(boolean bl) {
        this.YAxisDeviation = bl;
    }

    public boolean isXAxisDeviation() {
        return this.XAxisDeviation;
    }

    public void setXAxisDeviation(boolean bl) {
        this.XAxisDeviation = bl;
    }

    public boolean isZAxisDeviation() {
        return this.ZAxisDeviation;
    }

    public void setZAxisDeviation(boolean bl) {
        this.ZAxisDeviation = bl;
    }

    public boolean isAnimateEndPoint() {
        return this.AnimateEndPoint;
    }

    public void setAnimateEndPoint(boolean bl) {
        this.AnimateEndPoint = bl;
    }

    public SFVector3 svz() {
        return this.avw;
    }

    public void akq(SFVector3 sFVector3) {
        this.avw = sFVector3;
    }
}

