// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class dbs
extends dca {
    public int tik;
    public int bac;
    public int til;
    public int tim;
    public int tin;
    public int tio;
    public int tip;
    public int tiq;
    public int tir;
    public int tis;
    public int tit;
    public int tiu;
    public dbt tiv = new dbt();

    @Override
    public Object clone() {
        dbs dbs2 = (dbs)super.clone();
        dbs2.tiv = (dbt)this.tiv.clone();
        return dbs2;
    }

    public void aab(mfn mfn2) {
        this.bmz(mfn2.tik);
        this.bna(mfn2.bac);
        this.bnb(mfn2.til);
        this.bnc(mfn2.tim);
        this.bnd(mfn2.tin);
        this.bne(mfn2.tio);
        this.bnf(mfn2.tip);
        this.bng(mfn2.tiq);
        this.bnh(mfn2.tir);
        this.bni(mfn2.tis);
        this.bnj(mfn2.tit);
        this.bnk(mfn2.tiu);
    }

    public void bmz(int n) {
        this.tik = n;
        if (this.tik > this.tiv.tix) {
            this.tiv.tix = this.tik;
        }
        if (this.tik < this.tiv.tiw) {
            this.tiv.tiw = this.tik;
        }
    }

    public void bna(int n) {
        this.bac = n;
        if (this.bac > this.tiv.tiz) {
            this.tiv.tiz = this.bac;
        }
        if (this.bac < this.tiv.tiy) {
            this.tiv.tiy = this.bac;
        }
    }

    public void bnb(int n) {
        this.til = n;
        if (this.til > this.tiv.tjb) {
            this.tiv.tjb = this.til;
        }
        if (this.til < this.tiv.tja) {
            this.tiv.tja = this.til;
        }
    }

    public void bnc(int n) {
        this.tim = n;
        if (this.tim > this.tiv.tjd) {
            this.tiv.tjd = this.tim;
        }
        if (this.tim < this.tiv.tjc) {
            this.tiv.tjc = this.tim;
        }
    }

    public void bnd(int n) {
        this.tin = n;
        if (this.tin > this.tiv.tjf) {
            this.tiv.tjf = this.tin;
        }
        if (this.tin < this.tiv.tje) {
            this.tiv.tje = this.tin;
        }
    }

    public void bne(int n) {
        this.tio = n;
        if (this.tio > this.tiv.tjh) {
            this.tiv.tjh = this.tio;
        }
        if (this.tio < this.tiv.tjg) {
            this.tiv.tjg = this.tio;
        }
    }

    public void bnf(int n) {
        this.tip = n;
        if (this.tip > this.tiv.tjj) {
            this.tiv.tjj = this.tip;
        }
        if (this.tip < this.tiv.tji) {
            this.tiv.tji = this.tip;
        }
    }

    public void bng(int n) {
        this.tiq = n;
        if (this.tiq > this.tiv.tjl) {
            this.tiv.tjl = this.tiq;
        }
        if (this.tiq < this.tiv.tjk) {
            this.tiv.tjk = this.tiq;
        }
    }

    public void bnh(int n) {
        this.tir = n;
        if (this.tir > this.tiv.tjn) {
            this.tiv.tjn = this.tir;
        }
        if (this.tir < this.tiv.tjm) {
            this.tiv.tjm = this.tir;
        }
    }

    public void bni(int n) {
        this.tis = n;
        if (this.tis > this.tiv.tjp) {
            this.tiv.tjp = this.tis;
        }
        if (this.tis < this.tiv.tjo) {
            this.tiv.tjo = this.tis;
        }
    }

    public void bnj(int n) {
        this.tit = n;
        if (this.tit > this.tiv.tjr) {
            this.tiv.tjr = this.tit;
        }
        if (this.tit < this.tiv.tjq) {
            this.tiv.tjq = this.tit;
        }
    }

    public void bnk(int n) {
        this.tiu = n;
        if (this.tiu > this.tiv.tjt) {
            this.tiv.tjt = this.tiu;
        }
        if (this.tiu < this.tiv.tjs) {
            this.tiv.tjs = this.tiu;
        }
    }
}

