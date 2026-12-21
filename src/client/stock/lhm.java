// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFPoint;

public class lhm
extends lhl {
    private String TextureName;
    private SFPoint awtf;
    private SFPoint erc;
    private boolean bbzi = true;
    private boolean bbzj = true;

    public lhm(lid lid2, String string) {
        super(lid2, string, 1, 64, 0);
    }

    public final void beh(String string) {
        assert (this.pxs());
        assert (string.length() > 0);
        if (this.TextureName != null && this.TextureName.equals(string)) {
            return;
        }
        this.TextureName = string;
        this.djf(8);
    }

    public final void aci(SFPoint sFPoint) {
        assert (this.pxs());
        if (this.awtf != null && this.awtf.equals(sFPoint)) {
            return;
        }
        this.awtf = sFPoint;
        this.djf(2);
    }

    public final void acj(SFPoint sFPoint) {
        if (this.erc != null && this.erc.equals(sFPoint)) {
            return;
        }
        this.erc = sFPoint;
        this.djf(4);
    }

    public final void bhc(boolean bl) {
        if (this.bbzi == bl) {
            return;
        }
        this.bbzi = bl;
        this.djf(32);
    }

    public final void bhd(boolean bl) {
        if (this.bbzj == bl) {
            return;
        }
        this.bbzj = bl;
        this.djf(16);
    }

    public final void aaa(jzf jzf2) {
        this.acj(new SFPoint(50, 50));
        this.aci(jzf2.awtf);
        this.beh(jzf2.awte);
    }

    @Override
    protected void pxl() {
        assert (this.TextureName.length() > 0);
        mln mln2 = (mln)this.dje(263);
        int n = this.pxo();
        if ((n & 1) != 0) {
            mln2.bjk(true);
        }
        mln2.Type = n;
        if ((n & 1) != 0) {
            mln2.bjk(true);
        }
        if ((n & 5) != 0) {
            mln2.bmbg = this.erc.X;
            mln2.bmbh = this.erc.Y;
        }
        if ((n & 0x21) != 0) {
            mln2.bbzi = this.bbzi;
        }
        if ((n & 3) != 0) {
            mln2.bmbe = this.awtf.X;
            mln2.bmbf = this.awtf.Y;
        }
        if ((n & 9) != 0) {
            mln2.TextureName = this.TextureName;
        }
        if ((n & 0x11) != 0) {
            mln2.Visible = this.bbzj;
        }
        this.aab(mln2);
    }

    @Override
    protected void aab(mqs mqs2, mlr mlr2) {
        if (mlr2 instanceof mln) {
            mln mln2 = (mln)mlr2;
            if ((mln2.Type & 1) != 0) {
                switch (mqs2.kph()) {
                    case 0: {
                        this.pxp();
                        return;
                    }
                    case -1: {
                        if (mln2.TextureName.equals(this.bbyy.bccu)) {
                            return;
                        }
                        this.TextureName = this.bbyy.bccu;
                        this.pxq();
                        return;
                    }
                }
            }
        }
        super.aab(mqs2, mlr2);
    }

    private boolean pxs() {
        return (this.pxo() & 1) != 0;
    }
}

