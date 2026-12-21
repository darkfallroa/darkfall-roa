// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import spenefett.util.SFVector3;

public class io {
    private float Length = 10.0f;
    private int MaxNumBranchPoints = 10;
    private int NumSubBranches = 0;
    private float MaxRadius = 1.0f;
    private float MaxRadiusPercentageDeviation = 0.1f;
    private float MaxNeighBourRadiusPercentageDeviation = 0.1f;
    private List bV = null;
    private List of = null;
    private List og = null;
    private boolean YAxisDeviation = true;
    private boolean XAxisDeviation = true;
    private boolean AnimateEndPoint = false;
    private boolean AnimateSubBranchEndPoint = true;
    private float oh = 0.0f;
    private float oi = 0.0f;
    private float MaxSubBranchAngle = 0.19625f;

    public void al() {
        this.an();
        this.og = kvs.cgy();
        this.of = kvs.cgy();
        Random random = new Random();
        for (int i2 = 0; i2 < this.NumSubBranches; ++i2) {
            int n2 = random.nextInt(this.MaxNumBranchPoints);
            SFVector3 sFVector3 = (SFVector3)this.bV.get(n2);
            Integer n3 = new Integer(n2);
            this.og.add(n3);
            List list = this.g(sFVector3);
            this.of.add(list);
        }
    }

    public List ap(int n2) {
        if (n2 >= this.of.size()) {
            return null;
        }
        List list = (List)this.of.get(n2);
        return list;
    }

    public void updatePoints() {
        this.ao();
        for (int i2 = 0; i2 < this.of.size(); ++i2) {
            List list = (List)this.of.get(i2);
            Integer n2 = (Integer)this.og.get(i2);
            SFVector3 sFVector3 = (SFVector3)this.bV.get(n2);
            this.a(list, sFVector3);
        }
    }

    private void an() {
        SFVector3 sFVector3;
        this.bV = kvs.cgy();
        float f2 = this.Length / (float)this.MaxNumBranchPoints;
        double d2 = Math.PI / (double)this.MaxNumBranchPoints;
        for (int i2 = 0; i2 < this.MaxNumBranchPoints; ++i2) {
            double d3;
            sFVector3 = new SFVector3();
            sFVector3.z = (float)i2 * f2;
            if (this.YAxisDeviation) {
                if (this.oi != 0.0f) {
                    d3 = (double)i2 * d2;
                    sFVector3.y = (float)Math.sin(d3) * this.oi;
                } else {
                    float f3 = izc.bLP();
                    sFVector3.y = f3 * this.MaxRadius;
                }
            } else {
                sFVector3.y = 0.0f;
            }
            if (this.XAxisDeviation) {
                if (this.oh != 0.0f) {
                    d3 = (double)i2 * d2;
                    sFVector3.x = (float)Math.sin(d3) * this.oh;
                } else {
                    float f4 = izc.bLP();
                    sFVector3.x = f4 * this.MaxRadius;
                }
            } else {
                sFVector3.x = 0.0f;
            }
            this.bV.add(sFVector3);
        }
        SFVector3 sFVector32 = (SFVector3)this.bV.get(0);
        sFVector32.y = 0.0f;
        sFVector32.z = 0.0f;
        sFVector32.x = 0.0f;
        sFVector3 = (SFVector3)this.bV.get(this.MaxNumBranchPoints - 1);
        sFVector3.y = 0.0f;
        sFVector3.x = 0.0f;
        sFVector3.z = this.Length;
    }

    private List g(SFVector3 sFVector3) {
        Object object;
        float f2 = izc.bLP() * this.MaxSubBranchAngle;
        float f3 = izc.bLP() * this.MaxSubBranchAngle;
        float f4 = sFVector3.z;
        float f5 = this.Length - f4;
        float f6 = f5 + (float)Math.random() * f5;
        int n2 = (int)(f5 / this.Length * (float)this.MaxNumBranchPoints);
        if (n2 < 2) {
            n2 = 2;
        } else if (n2 >= this.MaxNumBranchPoints) {
            n2 = this.MaxNumBranchPoints - 1;
        }
        ArrayList arrayList = kvs.cgy();
        float f7 = f6 / (float)n2;
        float f8 = this.MaxRadiusPercentageDeviation * this.MaxRadius;
        for (int i2 = 0; i2 < n2; ++i2) {
            float f9;
            object = new SFVector3();
            ((SFVector3)object).z = (float)i2 * f7;
            if (this.YAxisDeviation) {
                f9 = izc.bLP();
                ((SFVector3)object).y = f9 * f8;
            } else {
                ((SFVector3)object).y = 0.0f;
            }
            if (this.XAxisDeviation) {
                f9 = izc.bLP();
                ((SFVector3)object).x = f9 * f8;
            } else {
                ((SFVector3)object).x = 0.0f;
            }
            arrayList.add(object);
        }
        SFVector3 sFVector32 = (SFVector3)arrayList.get(0);
        sFVector32.y = 0.0f;
        sFVector32.z = 0.0f;
        sFVector32.x = 0.0f;
        object = new eii();
        jei jei2 = new jei(f2, f3, 0.0f);
        ((eii)object).y(jei2);
        for (int i3 = 0; i3 < arrayList.size(); ++i3) {
            SFVector3 sFVector33 = (SFVector3)arrayList.get(i3);
            SFVector3 sFVector34 = ((eii)object).aL(sFVector33);
            sFVector34.z += sFVector3.z;
            sFVector33.copyFrom(sFVector34);
        }
        return arrayList;
    }

    private void ao() {
        SFVector3 sFVector3;
        float f2 = this.MaxRadiusPercentageDeviation * this.MaxRadius;
        float f3 = this.MaxRadius * this.MaxNeighBourRadiusPercentageDeviation;
        for (int i2 = 1; i2 < this.MaxNumBranchPoints - 1; ++i2) {
            float f4;
            sFVector3 = (SFVector3)this.bV.get(i2 - 1);
            SFVector3 sFVector32 = (SFVector3)this.bV.get(i2);
            SFVector3 sFVector33 = (SFVector3)this.bV.get(i2 + 1);
            if (this.YAxisDeviation) {
                f4 = izc.bLP();
                sFVector32.y += f4 * f2;
                if (sFVector32.y > sFVector3.y + f3) {
                    sFVector32.y = sFVector3.y + f3;
                }
                if (sFVector32.y < sFVector3.y - f3) {
                    sFVector32.y = sFVector3.y - f3;
                }
                if (sFVector32.y > sFVector33.y + f3) {
                    sFVector32.y = sFVector33.y + f3;
                }
                if (sFVector32.y < sFVector33.y - f3) {
                    sFVector32.y = sFVector33.y - f3;
                }
                if (sFVector32.y > this.MaxRadius) {
                    sFVector32.y = this.MaxRadius;
                }
                if (sFVector32.y < -this.MaxRadius) {
                    sFVector32.y = -this.MaxRadius;
                }
            }
            if (!this.XAxisDeviation) continue;
            f4 = izc.bLP();
            sFVector32.x += f4 * f2;
            if (sFVector32.x > sFVector3.x + f3) {
                sFVector32.x = sFVector3.x + f3;
            }
            if (sFVector32.x < sFVector3.x - f3) {
                sFVector32.x = sFVector3.x - f3;
            }
            if (sFVector32.x > sFVector33.x + f3) {
                sFVector32.x = sFVector33.x + f3;
            }
            if (sFVector32.x < sFVector33.x - f3) {
                sFVector32.x = sFVector33.x - f3;
            }
            if (sFVector32.x > this.MaxRadius) {
                sFVector32.x = this.MaxRadius;
            }
            if (!(sFVector32.x < -this.MaxRadius)) continue;
            sFVector32.x = -this.MaxRadius;
        }
        if (this.AnimateEndPoint) {
            SFVector3 sFVector34 = (SFVector3)this.bV.get(this.MaxNumBranchPoints - 2);
            sFVector3 = (SFVector3)this.bV.get(this.MaxNumBranchPoints - 1);
            if (this.YAxisDeviation) {
                float f5 = izc.bLP();
                sFVector3.y += f5 * f2;
                if (sFVector3.y > sFVector34.y + f3) {
                    sFVector3.y = sFVector34.y + f3;
                }
                if (sFVector3.y < sFVector34.y - f3) {
                    sFVector3.y = sFVector34.y - f3;
                }
                if (sFVector3.y > this.MaxRadius) {
                    sFVector3.y = this.MaxRadius;
                }
                if (sFVector3.y < -this.MaxRadius) {
                    sFVector3.y = -this.MaxRadius;
                }
            }
            if (this.XAxisDeviation) {
                float f6 = izc.bLP();
                sFVector3.x += f6 * f2;
                if (sFVector3.x > sFVector34.x + f3) {
                    sFVector3.x = sFVector34.x + f3;
                }
                if (sFVector3.x < sFVector34.x - f3) {
                    sFVector3.x = sFVector34.x - f3;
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

    private void a(List list, SFVector3 sFVector3) {
        SFVector3 sFVector32;
        SFVector3 sFVector33 = (SFVector3)list.get(0);
        sFVector33.copyFrom(sFVector3);
        float f2 = this.MaxRadiusPercentageDeviation * this.MaxRadius;
        float f3 = this.MaxRadius * this.MaxNeighBourRadiusPercentageDeviation;
        for (int i2 = 1; i2 < list.size() - 1; ++i2) {
            float f4;
            sFVector32 = (SFVector3)list.get(i2 - 1);
            SFVector3 sFVector34 = (SFVector3)list.get(i2);
            SFVector3 sFVector35 = (SFVector3)list.get(i2 + 1);
            if (this.YAxisDeviation) {
                f4 = izc.bLP();
                sFVector34.y += f4 * f2;
                if (sFVector34.y > sFVector32.y + f3) {
                    sFVector34.y = sFVector32.y + f3;
                }
                if (sFVector34.y < sFVector32.y - f3) {
                    sFVector34.y = sFVector32.y - f3;
                }
                if (sFVector34.y > sFVector35.y + f3) {
                    sFVector34.y = sFVector35.y + f3;
                }
                if (sFVector34.y < sFVector35.y - f3) {
                    sFVector34.y = sFVector35.y - f3;
                }
                if (sFVector34.y > this.MaxRadius) {
                    sFVector34.y = this.MaxRadius;
                }
                if (sFVector34.y < -this.MaxRadius) {
                    sFVector34.y = -this.MaxRadius;
                }
            }
            if (!this.XAxisDeviation) continue;
            f4 = izc.bLP();
            sFVector34.x += f4 * f2;
            if (sFVector34.x > sFVector32.x + f3) {
                sFVector34.x = sFVector32.x + f3;
            }
            if (sFVector34.x < sFVector32.x - f3) {
                sFVector34.x = sFVector32.x - f3;
            }
            if (sFVector34.x > sFVector35.x + f3) {
                sFVector34.x = sFVector35.x + f3;
            }
            if (sFVector34.x < sFVector35.x - f3) {
                sFVector34.x = sFVector35.x - f3;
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
                float f5 = izc.bLP();
                sFVector32.y += f5 * f2;
                if (sFVector32.y > sFVector36.y + f3) {
                    sFVector32.y = sFVector36.y + f3;
                }
                if (sFVector32.y < sFVector36.y - f3) {
                    sFVector32.y = sFVector36.y - f3;
                }
                if (sFVector32.y > this.MaxRadius) {
                    sFVector32.y = this.MaxRadius;
                }
                if (sFVector32.y < -this.MaxRadius) {
                    sFVector32.y = -this.MaxRadius;
                }
            }
            if (this.XAxisDeviation) {
                float f6 = izc.bLP();
                sFVector32.x += f6 * f2;
                if (sFVector32.x > sFVector36.x + f3) {
                    sFVector32.x = sFVector36.x + f3;
                }
                if (sFVector32.x < sFVector36.x - f3) {
                    sFVector32.x = sFVector36.x - f3;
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

    public void setLength(float f2) {
        this.Length = f2;
    }

    public List ap() {
        return this.bV;
    }

    public float getMaxNeighBourRadiusPercentageDeviation() {
        return this.MaxNeighBourRadiusPercentageDeviation;
    }

    public void setMaxNeighBourRadiusPercentageDeviation(float f2) {
        this.MaxNeighBourRadiusPercentageDeviation = f2;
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

    public float getMaxRadiusPercentageDeviation() {
        return this.MaxRadiusPercentageDeviation;
    }

    public void setMaxRadiusPercentageDeviation(float f2) {
        this.MaxRadiusPercentageDeviation = f2;
    }

    public int gm() {
        return this.NumSubBranches;
    }

    public void aq(int n2) {
        this.NumSubBranches = n2;
    }

    public List gn() {
        return this.of;
    }

    public void g(List list) {
        this.of = list;
    }

    public boolean isXAxisDeviation() {
        return this.XAxisDeviation;
    }

    public void setXAxisDeviation(boolean bl2) {
        this.XAxisDeviation = bl2;
    }

    public boolean isYAxisDeviation() {
        return this.YAxisDeviation;
    }

    public void setYAxisDeviation(boolean bl2) {
        this.YAxisDeviation = bl2;
    }

    public boolean isAnimateEndPoint() {
        return this.AnimateEndPoint;
    }

    public void setAnimateEndPoint(boolean bl2) {
        this.AnimateEndPoint = bl2;
    }

    public boolean isAnimateSubBranchEndPoint() {
        return this.AnimateSubBranchEndPoint;
    }

    public void setAnimateSubBranchEndPoint(boolean bl2) {
        this.AnimateSubBranchEndPoint = bl2;
    }

    public float getMaxSubBranchAngle() {
        return this.MaxSubBranchAngle;
    }

    public void setMaxSubBranchAngle(float f2) {
        this.MaxSubBranchAngle = f2;
    }

    public float go() {
        return this.oh;
    }

    public void I(float f2) {
        this.oh = f2;
    }

    public float gp() {
        return this.oi;
    }

    public void J(float f2) {
        this.oi = f2;
    }
}

