// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class lhn
extends lhl {
    private String Name = "";
    private int Size;
    private int zlk;
    private boolean axkd;

    public lhn(lid lid2, String string) {
        super(lid2, string, 1, 2, 0);
    }

    public final void bei(String string) {
        assert ((this.pxo() & 1) != 0);
        assert (string.length() > 0);
        if (this.Name.equals(string)) {
            return;
        }
        this.Name = string;
    }

    public final void djg(int n) {
        assert ((this.pxo() & 1) != 0);
        if (this.Size == n) {
            return;
        }
        this.Size = n;
    }

    public final void djh(int n) {
        assert ((this.pxo() & 1) != 0);
        if (this.zlk == n) {
            return;
        }
        this.zlk = n;
    }

    public final void bhe(boolean bl) {
        assert ((this.pxo() & 1) != 0);
        if (this.axkd == bl) {
            return;
        }
        this.axkd = bl;
    }

    @Override
    protected void pxl() {
        assert (this.Name.length() > 0);
        mlo mlo2 = (mlo)this.dje(261);
        int n = this.pxo();
        if ((n & 1) != 0) {
            mlo2.bjk(true);
        }
        mlo2.drx(n);
        if ((n & 1) != 0) {
            mlo2.setTheFont(this.Name);
            mlo2.setFontSize(this.Size);
            mlo2.setFontWeight(this.zlk);
            mlo2.setItalic(this.axkd);
            mlo2.setFontPitch(0);
        }
        this.aab(mlo2);
    }

    @Override
    protected void aab(mqs mqs2, mlr mlr2) {
        mlo mlo2;
        if (mlr2 instanceof mlo && ((mlo2 = (mlo)mlr2).rid() & 1) != 0) {
            switch (mqs2.kph()) {
                case 0: {
                    this.pxp();
                    return;
                }
            }
        }
        super.aab(mqs2, mlr2);
    }
}

