// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class lad {
    public void a(beo beo2, gcu gcu2, float f2) {
        assert (beo2 != null);
        assert (gcu2 != null);
        assert (f2 > 0.0f);
        fyb fyb2 = euj.fBn;
        efr efr2 = gcu2.aup().jt(fyb2.AttributeType);
        if (efr2 != null) {
            this.a(efr2, gcu2, fyb2, f2);
            efr efr3 = gcu2.aup().jt(1232);
            float f3 = lgv.a(beo2, gcu2.br(), efr3.OX());
            if (f3 > 0.0f) {
                efr2.fw(f3);
            }
            efr3.cL(efr2.OX());
        }
        fyb2 = euj.fBp;
        efr2 = gcu2.aup().jt(fyb2.AttributeType);
        if (efr2 != null) {
            this.a(efr2, gcu2, fyb2, f2);
        }
        this.a(gcu2, euj.fBo, f2);
    }

    public void a(gcu gcu2, gcu gcu3, float f2) {
        assert (gcu2 != null);
        assert (gcu3 != null);
        assert (f2 >= 0.0f);
        if (gcu2.aup().jr(1232)) {
            this.a(gcu2, gcu3, 1232);
            this.a(gcu2, gcu3, 1234);
            this.a(gcu2, gcu3, 1236);
        }
        fyb fyb2 = hwh.fBp;
        efr efr2 = gcu3.aup().jt(fyb2.AttributeType);
        if (efr2 != null) {
            this.a(efr2, gcu3, fyb2, f2);
        }
        this.a(gcu3, hwh.fBo, f2);
    }

    private float a(float f2, float f3, fyb fyb2) {
        float f4 = (fyb2.gZn - fyb2.gZm) * f3 / 100.0f + fyb2.gZm;
        float f5 = (fyb2.gZp - fyb2.gZo) * f3 / 100.0f + fyb2.gZo;
        float f6 = f4 - f5;
        float f7 = lbh.ckg().IL(1) * f6 + f5;
        return f2 + f7;
    }

    private float b(float f2, float f3, fyb fyb2) {
        float f4 = (fyb2.gZn - fyb2.gZm) * f3 / 100.0f + fyb2.gZm + 1.0f;
        float f5 = (fyb2.gZp - fyb2.gZo) * f3 / 100.0f + fyb2.gZo + 1.0f;
        float f6 = f4 - f5;
        float f7 = lbh.ckg().IL(1) * f6 + f5;
        return f2 * f7;
    }

    private void a(gcu gcu2, fyb fyb2, float f2) {
        assert (gcu2 != null);
        assert (fyb2 != null);
        assert (f2 >= 0.0f);
        for (dsy dsy2 : gcu2.aup().getAttributeMap().values()) {
            if (!nc.bq(dsy2.getType())) continue;
            this.a((efr)dsy2, gcu2, fyb2, f2);
        }
    }

    private void a(efr efr2, gcu gcu2, fyb fyb2, float f2) {
        assert (efr2 != null);
        assert (gcu2 != null);
        assert (fyb2 != null);
        assert (f2 >= 0.0f);
        float f3 = efr2.OX();
        float f4 = 0.0f;
        f4 = fyb2.gZl ? this.a(f3, f2, fyb2) : this.b(f3, f2, fyb2);
        if (nc.bl(efr2.getType())) {
            float f5 = gcu2.aup().q(nc.k(efr2.getType(), 2));
            if (f4 > f5) {
                return;
            }
            float f6 = gcu2.aup().q(nc.k(efr2.getType(), 1));
            if (f4 < f6) {
                return;
            }
        }
        efr2.cL(f4);
    }

    private void a(gcu gcu2, gcu gcu3, int n2) {
        efr efr2 = gcu2.aup().jt(n2);
        efr efr3 = gcu3.aup().jt(n2);
        float f2 = efr2.OX();
        float f3 = efr3.OX();
        float f4 = (f2 + f3) / 2.0f;
        efr3.cL(f4);
    }
}

