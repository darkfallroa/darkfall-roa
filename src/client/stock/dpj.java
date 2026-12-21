// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class dpj
extends dpi {
    private dpg[] ynl = null;

    public dpg[] jfb() {
        return this.ynl;
    }

    public void aaa(dpg[] dpgArray) {
        this.ynl = dpgArray;
    }

    @Override
    public int jez() {
        return this.ynl.length;
    }

    public dpg ccl(int n) {
        if (n < 0 || n >= this.ynl.length) {
            return null;
        }
        return this.ynl[n];
    }

    @Override
    public void jex() {
        nir nir2;
        Object object;
        Object object2;
        dpg dpg2;
        int n = this.jez();
        if (n < 2) {
            return;
        }
        if (n == 2) {
            dpg dpg3 = this.ynl[0];
            dpg dpg4 = this.ynl[1];
            nir nir3 = new nir(dpg4.jei());
            nir3.acr(dpg3.jei());
            nir3.multiply(1.0f - dpg3.jec());
            dpg3.abj(nir3);
            nir3 = new nir(dpg4.jei());
            nir3.acr(dpg3.jei());
            nir3.multiply(1.0f - dpg4.jec());
            dpg4.abi(nir3);
            return;
        }
        for (int i = 1; i < n - 1; ++i) {
            dpg2 = this.ynl[i - 1];
            object2 = this.ynl[i];
            object = this.ynl[i + 1];
            nir2 = new nir(((dpg)object2).jei());
            nir2.acr(dpg2.jei());
            nir2.multiply(1.0f + ((dpf)object2).jee());
            nir nir4 = new nir(((dpg)object).jei());
            nir4.acr(((dpg)object2).jei());
            nir4.multiply(1.0f - ((dpf)object2).jee());
            nir nir5 = new nir(nir4);
            nir5.acr(nir2);
            nir nir6 = new nir(nir5);
            nir6.multiply(0.5f + 0.5f * ((dpf)object2).jed());
            nir6.acq(nir2);
            nir6.multiply(1.0f - ((dpf)object2).jec());
            ((dpg)object2).abi(nir6);
            nir6 = new nir(nir5);
            nir6.multiply(0.5f - 0.5f * ((dpf)object2).jed());
            nir6.acq(nir2);
            nir6.multiply(1.0f - ((dpf)object2).jec());
            ((dpg)object2).abj(nir6);
        }
        dpg dpg5 = this.ynl[0];
        dpg2 = this.ynl[1];
        object2 = new nir(dpg2.jei());
        ((nir)object2).acr(dpg5.jei());
        ((nir)object2).multiply(1.5f);
        object = new nir(dpg2.jej());
        ((nir)object).multiply(0.5f);
        ((nir)object2).acr((nir)object);
        ((nir)object2).multiply(1.0f - dpg5.jec());
        dpg5.abj((nir)object2);
        int n2 = n - 1;
        dpg2 = this.ynl[n2];
        object2 = this.ynl[n2 - 1];
        object = new nir(dpg2.jei());
        ((nir)object).acr(((dpg)object2).jei());
        ((nir)object).multiply(1.5f);
        nir2 = new nir(((dpg)object2).jek());
        nir2.multiply(0.5f);
        ((nir)object).acr(nir2);
        ((nir)object).multiply(1.0f - dpg2.jec());
        dpg2.abi((nir)object);
    }

    public nir anm(float f) {
        float f2;
        int n;
        int n2;
        int n3 = this.jez();
        assert (n3 > 0);
        if (n3 == 1) {
            return this.ynl[0].jei();
        }
        if (!this.jep()) {
            if (f < 0.0f) {
                return this.ynl[0].jei();
            }
            if (f > this.getDuration()) {
                return this.ynl[n3 - 1].jei();
            }
        }
        if ((n2 = (n = this.anl(f2 = nhd.aaw(f, 0.0f, this.getDuration()))) + 1) >= n3) {
            n2 = 0;
        }
        float f3 = this.aaa(n, this.ynl[n].jef(), this.ynl[n2].jeg(), f2);
        float f4 = f3 * f3;
        float f5 = f4 * f3;
        nir nir2 = this.ynl[n].jei();
        nir nir3 = this.ynl[n2].jei();
        nir nir4 = this.ynl[n].jek();
        nir nir5 = this.ynl[n2].jej();
        nir nir6 = null;
        nir nir7 = new nir(nir2);
        nir7.multiply(2.0f * f5 - 3.0f * f4 + 1.0f);
        nir6 = new nir(nir4);
        nir6.multiply(f5 - 2.0f * f4 + f3);
        nir7.acq(nir6);
        nir6 = new nir(nir3);
        nir6.multiply(-2.0f * f5 + 3.0f * f4);
        nir7.acq(nir6);
        nir6 = new nir(nir5);
        nir6.multiply(f5 - f4);
        nir7.acq(nir6);
        nir.aaa(nir7, nir7);
        return nir7;
    }

    @Override
    public dpi jey() {
        dpj dpj2 = new dpj();
        this.aaa(dpj2);
        return dpj2;
    }

    @Override
    protected void aaa(dpi dpi2) {
        assert (this.ynl != null);
        super.aaa(dpi2);
        dpj dpj2 = (dpj)dpi2;
        dpg[] dpgArray = new dpg[this.ynl.length];
        for (int i = 0; i < this.ynl.length; ++i) {
            dpgArray[i] = (dpg)this.ynl[i].jeh();
        }
        dpj2.aaa(dpgArray);
    }
}

