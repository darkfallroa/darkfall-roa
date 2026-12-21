// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class dnt {
    public dns[] xth = null;

    public dnt jbg() {
        assert (this.xth != null);
        assert (this.xth[0] instanceof dnr) : this.xth[0].getClass().getName();
        dnt dnt2 = new dnt();
        dns[] dnsArray = new dns[this.xth.length];
        int n = this.xth.length;
        for (int i = 0; i < n; ++i) {
            dnsArray[i] = this.xth[i].jbe();
        }
        dnt2.xth = dnsArray;
        return dnt2;
    }

    public int jbh() {
        assert (this.xth != null);
        assert (this.xth[0] instanceof dnr);
        dnr dnr2 = (dnr)this.xth[0];
        return dnr2.jba().gmb();
    }

    public dnv jbi() {
        assert (this.xth != null);
        int n = this.xth.length;
        for (int i = 0; i < n; ++i) {
            if (!(this.xth[i] instanceof dnv)) continue;
            return (dnv)this.xth[i];
        }
        return null;
    }
}

