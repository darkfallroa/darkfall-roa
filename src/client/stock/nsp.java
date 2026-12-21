// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import spenefett.util.SFVector3;

public class nsp {
    private float Length = 10.0f;
    private int MaxNumBranchPoints = 10;
    private int NumSubBranches = 0;
    private float MaxRadius = 1.0f;
    private float MaxRadiusPercentageDeviation = 0.1f;
    private float MaxNeighBourRadiusPercentageDeviation = 0.1f;
    private List bvnn = null;
    private List bvno = null;
    private List bvnp = null;
    private boolean YAxisDeviation = true;
    private boolean XAxisDeviation = true;
    private boolean AnimateEndPoint = false;
    private boolean AnimateSubBranchEndPoint = true;
    private float bvnq = 0.0f;
    private float bvnr = 0.0f;
    private float MaxSubBranchAngle = 0.19625f;

    public void svr() {
        this.svs();
        this.bvnp = ner.rzj();
        this.bvno = ner.rzj();
        Random random = new Random();
        for (int i = 0; i < this.NumSubBranches; ++i) {
            int n = random.nextInt(this.MaxNumBranchPoints);
            SFVector3 sFVector3 = (SFVector3)this.bvnn.get(n);
            Integer n2 = new Integer(n);
            this.bvnp.add(n2);
            List list = this.akp(sFVector3);
            this.bvno.add(list);
        }
    }

    public List eat(int n) {
        if (n >= this.bvno.size()) {
            return null;
        }
        List list = (List)this.bvno.get(n);
        return list;
    }

    public void updatePoints() {
        this.svt();
        for (int i = 0; i < this.bvno.size(); ++i) {
            List list = (List)this.bvno.get(i);
            Integer n = (Integer)this.bvnp.get(i);
            SFVector3 sFVector3 = (SFVector3)this.bvnn.get(n);
            this.aaa(list, sFVector3);
        }
    }

    private void svs() {
        SFVector3 sFVector3;
        this.bvnn = ner.rzj();
        float f = this.Length / (float)this.MaxNumBranchPoints;
        double d = Math.PI / (double)this.MaxNumBranchPoints;
        for (int i = 0; i < this.MaxNumBranchPoints; ++i) {
            double d2;
            sFVector3 = new SFVector3();
            sFVector3.z = (float)i * f;
            if (this.YAxisDeviation) {
                if (this.bvnr != 0.0f) {
                    d2 = (double)i * d;
                    sFVector3.y = (float)Math.sin(d2) * this.bvnr;
                } else {
                    float f2 = nhd.sgo();
                    sFVector3.y = f2 * this.MaxRadius;
                }
            } else {
                sFVector3.y = 0.0f;
            }
            if (this.XAxisDeviation) {
                if (this.bvnq != 0.0f) {
                    d2 = (double)i * d;
                    sFVector3.x = (float)Math.sin(d2) * this.bvnq;
                } else {
                    float f3 = nhd.sgo();
                    sFVector3.x = f3 * this.MaxRadius;
                }
            } else {
                sFVector3.x = 0.0f;
            }
            this.bvnn.add(sFVector3);
        }
        SFVector3 sFVector32 = (SFVector3)this.bvnn.get(0);
        sFVector32.y = 0.0f;
        sFVector32.z = 0.0f;
        sFVector32.x = 0.0f;
        sFVector3 = (SFVector3)this.bvnn.get(this.MaxNumBranchPoints - 1);
        sFVector3.y = 0.0f;
        sFVector3.x = 0.0f;
        sFVector3.z = this.Length;
    }

    private List akp(SFVector3 sFVector3) {
        Object object;
        float f = nhd.sgo() * this.MaxSubBranchAngle;
        float f2 = nhd.sgo() * this.MaxSubBranchAngle;
        float f3 = sFVector3.z;
        float f4 = this.Length - f3;
        float f5 = f4 + (float)Math.random() * f4;
        int n = (int)(f4 / this.Length * (float)this.MaxNumBranchPoints);
        if (n < 2) {
            n = 2;
        } else if (n >= this.MaxNumBranchPoints) {
            n = this.MaxNumBranchPoints - 1;
        }
        ArrayList arrayList = ner.rzj();
        float f6 = f5 / (float)n;
        float f7 = this.MaxRadiusPercentageDeviation * this.MaxRadius;
        for (int i = 0; i < n; ++i) {
            float f8;
            object = new SFVector3();
            ((SFVector3)object).z = (float)i * f6;
            if (this.YAxisDeviation) {
                f8 = nhd.sgo();
                ((SFVector3)object).y = f8 * f7;
            } else {
                ((SFVector3)object).y = 0.0f;
            }
            if (this.XAxisDeviation) {
                f8 = nhd.sgo();
                ((SFVector3)object).x = f8 * f7;
            } else {
                ((SFVector3)object).x = 0.0f;
            }
            arrayList.add(object);
        }
        SFVector3 sFVector32 = (SFVector3)arrayList.get(0);
        sFVector32.y = 0.0f;
        sFVector32.z = 0.0f;
        sFVector32.x = 0.0f;
        object = new nsk();
        nir nir2 = new nir(f, f2, 0.0f);
        ((nsk)object).acs(nir2);
        for (int i = 0; i < arrayList.size(); ++i) {
            SFVector3 sFVector33 = (SFVector3)arrayList.get(i);
            SFVector3 sFVector34 = ((nsk)object).akm(sFVector33);
            sFVector34.z += sFVector3.z;
            sFVector33.copyFrom(sFVector34);
        }
        return arrayList;
    }

    private void svt() {
        SFVector3 sFVector3;
        float f = this.MaxRadiusPercentageDeviation * this.MaxRadius;
        float f2 = this.MaxRadius * this.MaxNeighBourRadiusPercentageDeviation;
        for (int i = 1; i < this.MaxNumBranchPoints - 1; ++i) {
            float f3;
            sFVector3 = (SFVector3)this.bvnn.get(i - 1);
            SFVector3 sFVector32 = (SFVector3)this.bvnn.get(i);
            SFVector3 sFVector33 = (SFVector3)this.bvnn.get(i + 1);
            if (this.YAxisDeviation) {
                f3 = nhd.sgo();
                sFVector32.y += f3 * f;
                if (sFVector32.y > sFVector3.y + f2) {
                    sFVector32.y = sFVector3.y + f2;
                }
                if (sFVector32.y < sFVector3.y - f2) {
                    sFVector32.y = sFVector3.y - f2;
                }
                if (sFVector32.y > sFVector33.y + f2) {
                    sFVector32.y = sFVector33.y + f2;
                }
                if (sFVector32.y < sFVector33.y - f2) {
                    sFVector32.y = sFVector33.y - f2;
                }
                if (sFVector32.y > this.MaxRadius) {
                    sFVector32.y = this.MaxRadius;
                }
                if (sFVector32.y < -this.MaxRadius) {
                    sFVector32.y = -this.MaxRadius;
                }
            }
            if (!this.XAxisDeviation) continue;
            f3 = nhd.sgo();
            sFVector32.x += f3 * f;
            if (sFVector32.x > sFVector3.x + f2) {
                sFVector32.x = sFVector3.x + f2;
            }
            if (sFVector32.x < sFVector3.x - f2) {
                sFVector32.x = sFVector3.x - f2;
            }
            if (sFVector32.x > sFVector33.x + f2) {
                sFVector32.x = sFVector33.x + f2;
            }
            if (sFVector32.x < sFVector33.x - f2) {
                sFVector32.x = sFVector33.x - f2;
            }
            if (sFVector32.x > this.MaxRadius) {
                sFVector32.x = this.MaxRadius;
            }
            if (!(sFVector32.x < -this.MaxRadius)) continue;
            sFVector32.x = -this.MaxRadius;
        }
        if (this.AnimateEndPoint) {
            SFVector3 sFVector34 = (SFVector3)this.bvnn.get(this.MaxNumBranchPoints - 2);
            sFVector3 = (SFVector3)this.bvnn.get(this.MaxNumBranchPoints - 1);
            if (this.YAxisDeviation) {
                float f4 = nhd.sgo();
                sFVector3.y += f4 * f;
                if (sFVector3.y > sFVector34.y + f2) {
                    sFVector3.y = sFVector34.y + f2;
                }
                if (sFVector3.y < sFVector34.y - f2) {
                    sFVector3.y = sFVector34.y - f2;
                }
                if (sFVector3.y > this.MaxRadius) {
                    sFVector3.y = this.MaxRadius;
                }
                if (sFVector3.y < -this.MaxRadius) {
                    sFVector3.y = -this.MaxRadius;
                }
            }
            if (this.XAxisDeviation) {
                float f5 = nhd.sgo();
                sFVector3.x += f5 * f;
                if (sFVector3.x > sFVector34.x + f2) {
                    sFVector3.x = sFVector34.x + f2;
                }
                if (sFVector3.x < sFVector34.x - f2) {
                    sFVector3.x = sFVector34.x - f2;
                }
                if (sFVector3.x > this.MaxRadius) {
                    sFVector3.x = this.MaxRadius;
                }
                if (sFVector3.x < -this.MaxRadius) {
                    sFVector3.x = -this.MaxRadius;
                }
            }
        }
    }

    private void aaa(List list, SFVector3 sFVector3) {
        SFVector3 sFVector32;
        SFVector3 sFVector33 = (SFVector3)list.get(0);
        sFVector33.copyFrom(sFVector3);
        float f = this.MaxRadiusPercentageDeviation * this.MaxRadius;
        float f2 = this.MaxRadius * this.MaxNeighBourRadiusPercentageDeviation;
        for (int i = 1; i < list.size() - 1; ++i) {
            float f3;
            sFVector32 = (SFVector3)list.get(i - 1);
            SFVector3 sFVector34 = (SFVector3)list.get(i);
            SFVector3 sFVector35 = (SFVector3)list.get(i + 1);
            if (this.YAxisDeviation) {
                f3 = nhd.sgo();
                sFVector34.y += f3 * f;
                if (sFVector34.y > sFVector32.y + f2) {
                    sFVector34.y = sFVector32.y + f2;
                }
                if (sFVector34.y < sFVector32.y - f2) {
                    sFVector34.y = sFVector32.y - f2;
                }
                if (sFVector34.y > sFVector35.y + f2) {
                    sFVector34.y = sFVector35.y + f2;
                }
                if (sFVector34.y < sFVector35.y - f2) {
                    sFVector34.y = sFVector35.y - f2;
                }
                if (sFVector34.y > this.MaxRadius) {
                    sFVector34.y = this.MaxRadius;
                }
                if (sFVector34.y < -this.MaxRadius) {
                    sFVector34.y = -this.MaxRadius;
                }
            }
            if (!this.XAxisDeviation) continue;
            f3 = nhd.sgo();
            sFVector34.x += f3 * f;
            if (sFVector34.x > sFVector32.x + f2) {
                sFVector34.x = sFVector32.x + f2;
            }
            if (sFVector34.x < sFVector32.x - f2) {
                sFVector34.x = sFVector32.x - f2;
            }
            if (sFVector34.x > sFVector35.x + f2) {
                sFVector34.x = sFVector35.x + f2;
            }
            if (sFVector34.x < sFVector35.x - f2) {
                sFVector34.x = sFVector35.x - f2;
            }
            if (sFVector34.x > this.MaxRadius) {
                sFVector34.x = this.MaxRadius;
            }
            if (!(sFVector34.x < -this.MaxRadius)) continue;
            sFVector34.x = -this.MaxRadius;
        }
        if (this.AnimateSubBranchEndPoint) {
            SFVector3 sFVector36 = (SFVector3)list.get(list.size() - 2);
            sFVector32 = (SFVector3)list.get(list.size() - 1);
            if (this.YAxisDeviation) {
                float f4 = nhd.sgo();
                sFVector32.y += f4 * f;
                if (sFVector32.y > sFVector36.y + f2) {
                    sFVector32.y = sFVector36.y + f2;
                }
                if (sFVector32.y < sFVector36.y - f2) {
                    sFVector32.y = sFVector36.y - f2;
                }
                if (sFVector32.y > this.MaxRadius) {
                    sFVector32.y = this.MaxRadius;
                }
                if (sFVector32.y < -this.MaxRadius) {
                    sFVector32.y = -this.MaxRadius;
                }
            }
            if (this.XAxisDeviation) {
                float f5 = nhd.sgo();
                sFVector32.x += f5 * f;
                if (sFVector32.x > sFVector36.x + f2) {
                    sFVector32.x = sFVector36.x + f2;
                }
                if (sFVector32.x < sFVector36.x - f2) {
                    sFVector32.x = sFVector36.x - f2;
                }
                if (sFVector32.x > this.MaxRadius) {
                    sFVector32.x = this.MaxRadius;
                }
                if (sFVector32.x < -this.MaxRadius) {
                    sFVector32.x = -this.MaxRadius;
                }
            }
        }
    }

    public float getLength() {
        return this.Length;
    }

    public void setLength(float f) {
        this.Length = f;
    }

    public List svu() {
        return this.bvnn;
    }

    public float getMaxNeighBourRadiusPercentageDeviation() {
        return this.MaxNeighBourRadiusPercentageDeviation;
    }

    public void setMaxNeighBourRadiusPercentageDeviation(float f) {
        this.MaxNeighBourRadiusPercentageDeviation = f;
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

    public float getMaxRadiusPercentageDeviation() {
        return this.MaxRadiusPercentageDeviation;
    }

    public void setMaxRadiusPercentageDeviation(float f) {
        this.MaxRadiusPercentageDeviation = f;
    }

    public int svv() {
        return this.NumSubBranches;
    }

    public void eau(int n) {
        this.NumSubBranches = n;
    }

    public List svw() {
        return this.bvno;
    }

    public void afp(List list) {
        this.bvno = list;
    }

    public boolean isXAxisDeviation() {
        return this.XAxisDeviation;
    }

    public void setXAxisDeviation(boolean bl) {
        this.XAxisDeviation = bl;
    }

    public boolean isYAxisDeviation() {
        return this.YAxisDeviation;
    }

    public void setYAxisDeviation(boolean bl) {
        this.YAxisDeviation = bl;
    }

    public boolean isAnimateEndPoint() {
        return this.AnimateEndPoint;
    }

    public void setAnimateEndPoint(boolean bl) {
        this.AnimateEndPoint = bl;
    }

    public boolean isAnimateSubBranchEndPoint() {
        return this.AnimateSubBranchEndPoint;
    }

    public void setAnimateSubBranchEndPoint(boolean bl) {
        this.AnimateSubBranchEndPoint = bl;
    }

    public float getMaxSubBranchAngle() {
        return this.MaxSubBranchAngle;
    }

    public void setMaxSubBranchAngle(float f) {
        this.MaxSubBranchAngle = f;
    }

    public float svx() {
        return this.bvnq;
    }

    public void azo(float f) {
        this.bvnq = f;
    }

    public float svy() {
        return this.bvnr;
    }

    public void azp(float f) {
        this.bvnr = f;
    }
}

