// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFVector3;

public class dpk
extends dpi {
    private dph[] ynn = null;

    public dph[] jfc() {
        return this.ynn;
    }

    public void aaa(dph[] dphArray) {
        this.ynn = dphArray;
    }

    @Override
    public int jez() {
        return this.ynn.length;
    }

    public final SFVector3 ann(float f) {
        float f2;
        int n;
        int n2;
        int n3 = this.jez();
        assert (n3 > 0);
        if (n3 == 1) {
            return this.ynn[0].jel();
        }
        if (!this.jep()) {
            if (f < 0.0f) {
                return this.ynn[0].jel();
            }
            if (f > this.getDuration()) {
                return this.ynn[n3 - 1].jel();
            }
        }
        if ((n2 = (n = this.anl(f2 = nhd.aaw(f, 0.0f, this.getDuration()))) + 1) >= n3) {
            n2 = 0;
        }
        float f3 = this.aaa(n, this.ynn[n].jef(), this.ynn[n2].jeg(), f2);
        float f4 = f3 * f3;
        float f5 = f4 * f3;
        SFVector3 sFVector3 = this.ynn[n].jel();
        SFVector3 sFVector32 = this.ynn[n2].jel();
        SFVector3 sFVector33 = this.ynn[n].jen();
        SFVector3 sFVector34 = this.ynn[n2].jem();
        SFVector3 sFVector35 = null;
        SFVector3 sFVector36 = new SFVector3(sFVector3);
        sFVector36.multiply(2.0f * f5 - 3.0f * f4 + 1.0f);
        sFVector35 = new SFVector3(sFVector33);
        sFVector35.multiply(f5 - 2.0f * f4 + f3);
        sFVector36.add(sFVector35);
        sFVector35 = new SFVector3(sFVector32);
        sFVector35.multiply(-2.0f * f5 + 3.0f * f4);
        sFVector36.add(sFVector35);
        sFVector35 = new SFVector3(sFVector34);
        sFVector35.multiply(f5 - f4);
        sFVector36.add(sFVector35);
        return sFVector36;
    }

    @Override
    public final void jex() {
        SFVector3 sFVector3;
        Object object;
        Object object2;
        dph dph2;
        int n = this.jez();
        if (n < 2) {
            return;
        }
        if (n == 2) {
            dph dph3 = this.ynn[0];
            dph dph4 = this.ynn[1];
            SFVector3 sFVector32 = new SFVector3(dph4.jel());
            sFVector32.subtract(dph3.jel());
            sFVector32.multiply(1.0f - dph3.jec());
            dph3.afn(sFVector32);
            sFVector32 = new SFVector3(dph4.jel());
            sFVector32.subtract(dph3.jel());
            sFVector32.multiply(1.0f - dph4.jec());
            dph4.afm(sFVector32);
            return;
        }
        for (int i = 1; i < n - 1; ++i) {
            dph2 = this.ynn[i - 1];
            object2 = this.ynn[i];
            object = this.ynn[i + 1];
            sFVector3 = new SFVector3(((dph)object2).jel());
            sFVector3.subtract(dph2.jel());
            sFVector3.multiply(1.0f + ((dpf)object2).jee());
            SFVector3 sFVector33 = new SFVector3(((dph)object).jel());
            sFVector33.subtract(((dph)object2).jel());
            sFVector33.multiply(1.0f - ((dpf)object2).jee());
            SFVector3 sFVector34 = new SFVector3(sFVector33);
            sFVector34.subtract(sFVector3);
            SFVector3 sFVector35 = new SFVector3(sFVector34);
            sFVector35.multiply(0.5f + 0.5f * ((dpf)object2).jed());
            sFVector35.add(sFVector3);
            sFVector35.multiply(1.0f - ((dpf)object2).jec());
            ((dph)object2).afm(sFVector35);
            sFVector35 = new SFVector3(sFVector34);
            sFVector35.multiply(0.5f - 0.5f * ((dpf)object2).jed());
            sFVector35.add(sFVector3);
            sFVector35.multiply(1.0f - ((dpf)object2).jec());
            ((dph)object2).afn(sFVector35);
        }
        dph dph5 = this.ynn[0];
        dph2 = this.ynn[1];
        object2 = new SFVector3(dph2.jel());
        ((SFVector3)object2).subtract(dph5.jel());
        ((SFVector3)object2).multiply(1.5f);
        object = new SFVector3(dph2.jem());
        ((SFVector3)object).multiply(0.5f);
        ((SFVector3)object2).subtract((SFVector3)object);
        ((SFVector3)object2).multiply(1.0f - dph5.jec());
        dph5.afn((SFVector3)object2);
        int n2 = n - 1;
        dph2 = this.ynn[n2];
        object2 = this.ynn[n2 - 1];
        object = new SFVector3(dph2.jel());
        ((SFVector3)object).subtract(((dph)object2).jel());
        ((SFVector3)object).multiply(1.5f);
        sFVector3 = new SFVector3(((dph)object2).jen());
        sFVector3.multiply(0.5f);
        ((SFVector3)object).subtract(sFVector3);
        ((SFVector3)object).multiply(1.0f - dph2.jec());
        dph2.afm((SFVector3)object);
    }

    @Override
    public dpi jey() {
        dpk dpk2 = new dpk();
        this.aaa(dpk2);
        return dpk2;
    }

    @Override
    protected void aaa(dpi dpi2) {
        assert (this.ynn != null);
        super.aaa(dpi2);
        dpk dpk2 = (dpk)dpi2;
        dph[] dphArray = new dph[this.ynn.length];
        for (int i = 0; i < this.ynn.length; ++i) {
            dphArray[i] = (dph)this.ynn[i].jeh();
        }
        dpk2.aaa(dphArray);
    }
}

