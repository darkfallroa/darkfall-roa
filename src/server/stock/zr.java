// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class zr
extends bib {
    private float aaD = 0.0f;
    private float aaE = 0.0f;
    private float aaF = 0.0f;
    private float aaG = 0.0f;
    private float aaH = 0.0f;
    private float aaI = 0.0f;

    public void au(float f2) {
        this.aaD = f2;
    }

    public void av(float f2) {
        this.aaE = f2;
    }

    public void aw(float f2) {
        this.aaF = f2;
    }

    public void ax(float f2) {
        this.aaG = f2;
    }

    public void ay(float f2) {
        this.aaH = f2;
    }

    public void az(float f2) {
        this.aaI = f2;
    }

    @Override
    public float D(int n2) {
        switch (n2) {
            case 2: {
                return this.aaD;
            }
            case 4: {
                return this.aaE;
            }
            case 5: {
                return this.aaF;
            }
            case 8: {
                return this.aaG;
            }
            case 9: {
                return this.aaH;
            }
            case 10: {
                return this.aaI;
            }
        }
        return super.D(n2);
    }

    @Override
    protected void a(oe oe2) {
        oe2.SourcePosition = this.HM.bWI().bu() != null ? this.HM.bWI().bu().getPosition() : oe2.TargetPosition;
        oe2.IW = this.HM.bWI().getGUID();
        oe2.IX = this.HM.bWI().getObjectType();
        oe2.IY = this.SkillType;
        oe2.IZ = 0.0f;
        oe2.Magnitude = djw.c((kor)this, 772);
        oe2.Duration = 0.0f;
    }

    @Override
    protected void a(kor kor2) {
        super.a(kor2);
        zr zr2 = (zr)kor2;
        zr2.au(this.aaD);
        zr2.av(this.aaE);
        zr2.aw(this.aaF);
        zr2.ax(this.aaG);
        zr2.ay(this.aaH);
        zr2.az(this.aaI);
    }
}

