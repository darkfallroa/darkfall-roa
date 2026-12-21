// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFVector3;

public class nlj
extends nlg {
    private final SFVector3 buak;

    protected nlj() {
        this.buak = null;
    }

    public nlj(SFVector3 sFVector3) {
        this.buak = sFVector3;
    }

    @Override
    public String fjh() {
        ngk ngk2 = SFDarkfallConfig.ajn(this.buak);
        String string = null;
        if (ngk2.qdc() < 0) {
            string = "W";
            ngk2.dlh(-ngk2.qdc());
        } else {
            string = ngk2.qdc() > 0 ? "E" : "";
        }
        int n = ngk2.qdc() / 60;
        int n2 = ngk2.qdc() % 60;
        String string2 = null;
        if (ngk2.qdd() < 0) {
            string2 = "N";
            ngk2.dli(-ngk2.qdd());
        } else {
            string2 = ngk2.qdd() > 0 ? "S" : "";
        }
        int n3 = ngk2.qdd() / 60;
        int n4 = ngk2.qdd() % 60;
        nlg nlg2 = nfb.brcc.aad(new nls(n), new nls(n2), new nly(string), new nls(n3), new nls(n4), new nly(string2));
        return nlg2.fjh();
    }

    public boolean aaa(nlj nlj2) {
        return this.buak.equals(nlj2.buak);
    }

    @Override
    public boolean equals(Object object) {
        if (object instanceof nlj) {
            return this.aaa((nlj)object);
        }
        return super.equals(object);
    }

    public final int aab(nlj nlj2) {
        int n = (int)(this.buak.x - nlj2.buak.x);
        if (n != 0) {
            return n;
        }
        n = (int)(this.buak.z - nlj2.buak.z);
        if (n != 0) {
            return n;
        }
        n = (int)(this.buak.y - nlj2.buak.y);
        return n;
    }

    @Override
    protected int aam(nlg nlg2) {
        if (nlg2 instanceof nlj) {
            return this.aab((nlj)nlg2);
        }
        return this.fjh().compareTo(nlg2.fjh());
    }
}

