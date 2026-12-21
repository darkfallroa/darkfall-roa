// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.ai.monster.SFAIMonster;
import spenefett.util.SFVector3;

public class bcw {
    private final SFAIMonster ikg;
    private nem ikh;
    private boolean iki;
    private int ikj;
    private float ikk;
    private int ezm;
    private int[][][] ikl;
    ngl ikm;
    ngl ikn;
    ngl iko;
    ngl ikp;
    SFVector3 ikq;

    public float cwz() {
        return this.ikk;
    }

    public bcw(SFAIMonster sFAIMonster) {
        this.ikg = sFAIMonster;
        this.iki = false;
        this.ikj = 8;
        this.ezm = 2;
        this.ikk = 2.0f * (float)this.ezm / (float)this.ikj;
        if (this.ikg.ifr == null) {
            return;
        }
        this.ikh = new nem();
        this.ikh.bopt = new SFVector3(0.0f, 0.0f, 0.0f);
        this.ikh.bopu = new SFVector3(0.0f, 0.0f, 0.0f);
        this.ikm = new ngl(this.ikj, this.ikj, this.ikj);
        this.ikn = new ngl(0, 0, 0);
        this.iko = new ngl(0, 0, 0);
        this.ikp = new ngl(0, 0, 0);
        this.ikq = new SFVector3(0.0f, 0.0f, 0.0f);
        this.ikl = new int[this.ikj][this.ikj][this.ikj];
        this.cxc();
    }

    public boolean aac(SFVector3 sFVector3, SFVector3 sFVector32) {
        if (sFVector3 == null) {
            return true;
        }
        if (sFVector32 == null) {
            return true;
        }
        if (this.ikg.ifr == null) {
            return true;
        }
        if (this.iki) {
            return false;
        }
        this.aaa(sFVector3, this.ikn);
        this.aaa(sFVector32, this.iko);
        int n = this.iko.X - this.ikn.X;
        int n2 = this.iko.Y - this.ikn.Y;
        int n3 = this.iko.btfs - this.ikn.btfs;
        int n4 = Math.abs(n);
        if (Math.abs(n2) > n4) {
            n4 = Math.abs(n2);
        }
        if (Math.abs(n3) > n4) {
            n4 = Math.abs(n3);
        }
        if (n4 == 0) {
            return true;
        }
        for (int i = 0; i <= n4; ++i) {
            this.ikp.X = i * n / n4 + this.ikn.X;
            this.ikp.Y = i * n2 / n4 + this.ikn.Y;
            this.ikp.btfs = i * n3 / n4 + this.ikn.btfs;
            if (!this.aaa(this.ikp) || this.ikp.equals(this.ikn) || this.aab(this.ikp)) continue;
            return false;
        }
        return true;
    }

    public boolean cxa() {
        if (this.ikg.ifr == null) {
            return false;
        }
        if (this.iki) {
            return false;
        }
        SFVector3 sFVector3 = this.ikg.ctq().getPosition();
        float f = (float)this.ezm / 3.0f;
        float f2 = sFVector3.x - (this.ikh.bopt.x + this.ikh.bopu.x) / 2.0f;
        float f3 = sFVector3.y - (this.ikh.bopt.y + this.ikh.bopu.y) / 2.0f;
        float f4 = sFVector3.z - (this.ikh.bopt.z + this.ikh.bopu.z) / 2.0f;
        if (Math.abs(f2) > f) {
            return true;
        }
        if (Math.abs(f3) > f) {
            return true;
        }
        return Math.abs(f4) > f;
    }

    public void cxb() {
        if (this.ikg.ifr == null) {
            return;
        }
        SFVector3 sFVector3 = this.ikg.ctq().getPosition();
        this.ikh.bopt.set(sFVector3.x - (float)this.ezm, sFVector3.y - (float)this.ezm, sFVector3.z - (float)this.ezm);
        this.ikh.bopu.set(sFVector3.x + (float)this.ezm, sFVector3.y + (float)this.ezm, sFVector3.z + (float)this.ezm);
        mho mho2 = (mho)this.ikg.getMessageDelegator().aae(2827);
        mho2.blu(this.ikg.getGUID());
        mho2.bkro = this.ikh;
        mho2.bkrp = this.ikm;
        mho2.bkrq = -4130;
        this.ikg.getMessageDelegator().aaa(mho2);
        this.iki = true;
    }

    public void aaa(mrm mrm2) {
        if (this.ikg.ifr == null) {
            return;
        }
        this.cxc();
        for (ngc ngc2 : mrm2.bncv) {
            this.ikl[ngc2.btew.X][ngc2.btew.Y][ngc2.btew.btfs] = 1;
        }
        this.iki = false;
    }

    private void aaa(SFVector3 sFVector3, ngl ngl2) {
        ngl2.X = (int)Math.floor((sFVector3.x - this.ikh.bopt.x) / this.ikk);
        ngl2.Y = (int)Math.floor((sFVector3.y - this.ikh.bopt.y) / this.ikk);
        ngl2.btfs = (int)Math.floor((sFVector3.z - this.ikh.bopt.z) / this.ikk);
    }

    private boolean aaa(ngl ngl2) {
        if (ngl2.X < 0 || ngl2.X >= this.ikj) {
            return false;
        }
        if (ngl2.Y < 0 || ngl2.Y >= this.ikj) {
            return false;
        }
        return ngl2.btfs >= 0 && ngl2.btfs < this.ikj;
    }

    private boolean aab(ngl ngl2) {
        int n = this.ikj + 1;
        for (int i = this.ikj - 1; i >= 0; --i) {
            if (this.ikl[ngl2.X][i][ngl2.btfs] != 1) continue;
            if (n - i > 2) {
                return true;
            }
            n = i;
        }
        return false;
    }

    private void cxc() {
        for (int i = 0; i < this.ikj; ++i) {
            for (int j = 0; j < this.ikj; ++j) {
                for (int k = 0; k < this.ikj; ++k) {
                    this.ikl[i][j][k] = 0;
                }
            }
        }
    }
}

