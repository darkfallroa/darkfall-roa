// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class igx
extends lze {
    private dxp[] iSa = null;

    public dxp[] bEF() {
        return this.iSa;
    }

    public void a(dxp[] dxpArray) {
        this.iSa = dxpArray;
    }

    @Override
    public int Sw() {
        return this.iSa.length;
    }

    public dxp CF(int n2) {
        if (n2 < 0 || n2 >= this.iSa.length) {
            return null;
        }
        return this.iSa[n2];
    }

    @Override
    public void Sx() {
        jei jei2;
        Object object;
        Object object2;
        dxp dxp2;
        int n2 = this.Sw();
        if (n2 < 2) {
            return;
        }
        if (n2 == 2) {
            dxp dxp3 = this.iSa[0];
            dxp dxp4 = this.iSa[1];
            jei jei3 = new jei(dxp4.axr());
            jei3.S(dxp3.axr());
            jei3.multiply(1.0f - dxp3.bmJ());
            dxp3.w(jei3);
            jei3 = new jei(dxp4.axr());
            jei3.S(dxp3.axr());
            jei3.multiply(1.0f - dxp4.bmJ());
            dxp4.v(jei3);
            return;
        }
        for (int i2 = 1; i2 < n2 - 1; ++i2) {
            dxp2 = this.iSa[i2 - 1];
            object2 = this.iSa[i2];
            object = this.iSa[i2 + 1];
            jei2 = new jei(((dxp)object2).axr());
            jei2.S(dxp2.axr());
            jei2.multiply(1.0f + ((haa)object2).bmL());
            jei jei4 = new jei(((dxp)object).axr());
            jei4.S(((dxp)object2).axr());
            jei4.multiply(1.0f - ((haa)object2).bmL());
            jei jei5 = new jei(jei4);
            jei5.S(jei2);
            jei jei6 = new jei(jei5);
            jei6.multiply(0.5f + 0.5f * ((haa)object2).bmK());
            jei6.R(jei2);
            jei6.multiply(1.0f - ((haa)object2).bmJ());
            ((dxp)object2).v(jei6);
            jei6 = new jei(jei5);
            jei6.multiply(0.5f - 0.5f * ((haa)object2).bmK());
            jei6.R(jei2);
            jei6.multiply(1.0f - ((haa)object2).bmJ());
            ((dxp)object2).w(jei6);
        }
        dxp dxp5 = this.iSa[0];
        dxp2 = this.iSa[1];
        object2 = new jei(dxp2.axr());
        ((jei)object2).S(dxp5.axr());
        ((jei)object2).multiply(1.5f);
        object = new jei(dxp2.axs());
        ((jei)object).multiply(0.5f);
        ((jei)object2).S((jei)object);
        ((jei)object2).multiply(1.0f - dxp5.bmJ());
        dxp5.w((jei)object2);
        int n3 = n2 - 1;
        dxp2 = this.iSa[n3];
        object2 = this.iSa[n3 - 1];
        object = new jei(dxp2.axr());
        ((jei)object).S(((dxp)object2).axr());
        ((jei)object).multiply(1.5f);
        jei2 = new jei(((dxp)object2).axt());
        jei2.multiply(0.5f);
        ((jei)object).S(jei2);
        ((jei)object).multiply(1.0f - dxp2.bmJ());
        dxp2.v((jei)object);
    }

    public jei hY(float f2) {
        float f3;
        int n2;
        int n3;
        int n4 = this.Sw();
        assert (n4 > 0);
        if (n4 == 1) {
            return this.iSa[0].axr();
        }
        if (!this.csn()) {
            if (f2 < 0.0f) {
                return this.iSa[0].axr();
            }
            if (f2 > this.getDuration()) {
                return this.iSa[n4 - 1].axr();
            }
        }
        if ((n3 = (n2 = this.kn(f3 = izc.q(f2, 0.0f, this.getDuration()))) + 1) >= n4) {
            n3 = 0;
        }
        float f4 = this.a(n2, this.iSa[n2].bmM(), this.iSa[n3].bmN(), f3);
        float f5 = f4 * f4;
        float f6 = f5 * f4;
        jei jei2 = this.iSa[n2].axr();
        jei jei3 = this.iSa[n3].axr();
        jei jei4 = this.iSa[n2].axt();
        jei jei5 = this.iSa[n3].axs();
        jei jei6 = null;
        jei jei7 = new jei(jei2);
        jei7.multiply(2.0f * f6 - 3.0f * f5 + 1.0f);
        jei6 = new jei(jei4);
        jei6.multiply(f6 - 2.0f * f5 + f4);
        jei7.R(jei6);
        jei6 = new jei(jei3);
        jei6.multiply(-2.0f * f6 + 3.0f * f5);
        jei7.R(jei6);
        jei6 = new jei(jei5);
        jei6.multiply(f6 - f5);
        jei7.R(jei6);
        jei.a(jei7, jei7);
        return jei7;
    }

    @Override
    public lze Sy() {
        igx igx2 = new igx();
        this.a(igx2);
        return igx2;
    }

    @Override
    protected void a(lze lze2) {
        assert (this.iSa != null);
        super.a(lze2);
        igx igx2 = (igx)lze2;
        dxp[] dxpArray = new dxp[this.iSa.length];
        for (int i2 = 0; i2 < this.iSa.length; ++i2) {
            dxpArray[i2] = (dxp)this.iSa[i2].axu();
        }
        igx2.a(dxpArray);
    }
}

