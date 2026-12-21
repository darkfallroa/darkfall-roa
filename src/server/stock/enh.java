// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class enh {
    public jwr[] ftl = null;

    public enh aEV() {
        assert (this.ftl != null);
        assert (this.ftl[0] instanceof nl) : this.ftl[0].getClass().getName();
        enh enh2 = new enh();
        jwr[] jwrArray = new jwr[this.ftl.length];
        int n2 = this.ftl.length;
        for (int i2 = 0; i2 < n2; ++i2) {
            jwrArray[i2] = this.ftl[i2].bVB();
        }
        enh2.ftl = jwrArray;
        return enh2;
    }

    public int aEW() {
        assert (this.ftl != null);
        assert (this.ftl[0] instanceof nl);
        nl nl2 = (nl)this.ftl[0];
        return nl2.kI().oG();
    }

    public arq aEX() {
        assert (this.ftl != null);
        int n2 = this.ftl.length;
        for (int i2 = 0; i2 < n2; ++i2) {
            if (!(this.ftl[i2] instanceof arq)) continue;
            return (arq)this.ftl[i2];
        }
        return null;
    }
}

