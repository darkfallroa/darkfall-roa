// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFVector3;

public class smu
extends nlg {
    private final SFVector3 cyko;

    protected smu() {
        this.cyko = null;
    }

    public smu(SFVector3 sFVector3) {
        this.cyko = sFVector3;
    }

    @Override
    public String fjh() {
        if (this.cyko == null) {
            return "";
        }
        double d = SFDarkfallConfig.bpkg.x;
        double d2 = SFDarkfallConfig.bpkg.z;
        if (d <= 0.0 || d2 <= 0.0) {
            return "";
        }
        ngk ngk2 = SFDarkfallConfig.ajg(this.cyko);
        if (ngk2 == null) {
            return "";
        }
        double d3 = (double)(ngk2.qdc() - SFDarkfallConfig.bpke.X) * d;
        double d4 = (double)(SFDarkfallConfig.bpkf.H - SFDarkfallConfig.bpke.btfs - ngk2.qdd() - 1) * d2;
        int n = (int)Math.floor((double)this.cyko.x - d3);
        int n2 = (int)Math.floor((double)this.cyko.z - d4);
        n = smu.aas(n, d);
        n2 = smu.aas(n2, d2);
        return nfb.cxtn.aad(new nls(n), new nls(n2)).fjh();
    }

    private static int aas(int n, double d) {
        if (n < 0) {
            return 0;
        }
        int n2 = (int)d - 1;
        return n > n2 ? n2 : n;
    }
}

