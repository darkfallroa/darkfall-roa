// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFVector3;

public class lpa {
    private final lzi WU;
    private fcx lpR;
    private boolean lpS;
    private int lpT;
    private float iMq;
    private int size;
    private int[][][] lpU;
    n lpV;
    n lpW;
    n lpX;
    n lpY;
    SFVector3 bBC;

    public float coR() {
        return this.iMq;
    }

    public lpa(lzi lzi2) {
        this.WU = lzi2;
        this.lpS = false;
        this.lpT = 8;
        this.size = 2;
        this.iMq = 2.0f * (float)this.size / (float)this.lpT;
        if (this.WU.lDf == null) {
            return;
        }
        this.lpR = new fcx();
        this.lpR.fWU = new SFVector3(0.0f, 0.0f, 0.0f);
        this.lpR.fWV = new SFVector3(0.0f, 0.0f, 0.0f);
        this.lpV = new n(this.lpT, this.lpT, this.lpT);
        this.lpW = new n(0, 0, 0);
        this.lpX = new n(0, 0, 0);
        this.lpY = new n(0, 0, 0);
        this.bBC = new SFVector3(0.0f, 0.0f, 0.0f);
        this.lpU = new int[this.lpT][this.lpT][this.lpT];
        this.coU();
    }

    public boolean s(SFVector3 sFVector3, SFVector3 sFVector32) {
        if (sFVector3 == null) {
            return true;
        }
        if (sFVector32 == null) {
            return true;
        }
        if (this.WU.lDf == null) {
            return true;
        }
        if (this.lpS) {
            return false;
        }
        this.a(sFVector3, this.lpW);
        this.a(sFVector32, this.lpX);
        int n2 = this.lpX.X - this.lpW.X;
        int n3 = this.lpX.Y - this.lpW.Y;
        int n4 = this.lpX.D - this.lpW.D;
        int n5 = Math.abs(n2);
        if (Math.abs(n3) > n5) {
            n5 = Math.abs(n3);
        }
        if (Math.abs(n4) > n5) {
            n5 = Math.abs(n4);
        }
        if (n5 == 0) {
            return true;
        }
        for (int i2 = 0; i2 <= n5; ++i2) {
            this.lpY.X = i2 * n2 / n5 + this.lpW.X;
            this.lpY.Y = i2 * n3 / n5 + this.lpW.Y;
            this.lpY.D = i2 * n4 / n5 + this.lpW.D;
            if (!this.m(this.lpY) || this.lpY.equals(this.lpW) || this.n(this.lpY)) continue;
            return false;
        }
        return true;
    }

    public boolean coS() {
        if (this.WU.lDf == null) {
            return false;
        }
        if (this.lpS) {
            return false;
        }
        SFVector3 sFVector3 = this.WU.cts().getPosition();
        float f2 = (float)this.size / 3.0f;
        float f3 = sFVector3.x - (this.lpR.fWU.x + this.lpR.fWV.x) / 2.0f;
        float f4 = sFVector3.y - (this.lpR.fWU.y + this.lpR.fWV.y) / 2.0f;
        float f5 = sFVector3.z - (this.lpR.fWU.z + this.lpR.fWV.z) / 2.0f;
        if (Math.abs(f3) > f2) {
            return true;
        }
        if (Math.abs(f4) > f2) {
            return true;
        }
        return Math.abs(f5) > f2;
    }

    public void coT() {
        if (this.WU.lDf == null) {
            return;
        }
        SFVector3 sFVector3 = this.WU.cts().getPosition();
        this.lpR.fWU.set(sFVector3.x - (float)this.size, sFVector3.y - (float)this.size, sFVector3.z - (float)this.size);
        this.lpR.fWV.set(sFVector3.x + (float)this.size, sFVector3.y + (float)this.size, sFVector3.z + (float)this.size);
        gtf gtf2 = (gtf)this.WU.getMessageDelegator().ef(2827);
        gtf2.i(this.WU.getGUID());
        gtf2.hFz = this.lpR;
        gtf2.hFA = this.lpV;
        gtf2.fXp = -4130;
        this.WU.getMessageDelegator().a(gtf2);
        this.lpS = true;
    }

    public void b(jjq jjq2) {
        if (this.WU.lDf == null) {
            return;
        }
        this.coU();
        for (hmg hmg2 : jjq2.jGM) {
            this.lpU[hmg2.ipn.X][hmg2.ipn.Y][hmg2.ipn.D] = 1;
        }
        this.lpS = false;
    }

    private void a(SFVector3 sFVector3, n n2) {
        n2.X = (int)Math.floor((sFVector3.x - this.lpR.fWU.x) / this.iMq);
        n2.Y = (int)Math.floor((sFVector3.y - this.lpR.fWU.y) / this.iMq);
        n2.D = (int)Math.floor((sFVector3.z - this.lpR.fWU.z) / this.iMq);
    }

    private boolean m(n n2) {
        if (n2.X < 0 || n2.X >= this.lpT) {
            return false;
        }
        if (n2.Y < 0 || n2.Y >= this.lpT) {
            return false;
        }
        return n2.D >= 0 && n2.D < this.lpT;
    }

    private boolean n(n n2) {
        int n3 = this.lpT + 1;
        for (int i2 = this.lpT - 1; i2 >= 0; --i2) {
            if (this.lpU[n2.X][i2][n2.D] != 1) continue;
            if (n3 - i2 > 2) {
                return true;
            }
            n3 = i2;
        }
        return false;
    }

    private void coU() {
        for (int i2 = 0; i2 < this.lpT; ++i2) {
            for (int i3 = 0; i3 < this.lpT; ++i3) {
                for (int i4 = 0; i4 < this.lpT; ++i4) {
                    this.lpU[i2][i3][i4] = 0;
                }
            }
        }
    }
}

