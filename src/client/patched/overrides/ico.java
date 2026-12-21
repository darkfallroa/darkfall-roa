// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.framework.SFComponent;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class ico {
    final String appn;
    final icf appo;
    final long appp;
    int appq = -1;
    int appr = -1;
    int apps = -1;
    icc appt = null;
    hkc apnx;
    final /* synthetic */ ich appu;

    ico(ich ich2, String string, kbp kbp2, SFColorRGBA sFColorRGBA, long l) {
        this.appu = ich2;
        this.appn = string;
        this.appo = new icf(kbp2, sFColorRGBA);
        this.appp = l;
        this.apnx = new hkc(ich2.apos.apeq.apde.anur.anyk, string, kbp2, sFColorRGBA, false, l);
    }

    int cyn(int n) {
        if (n == this.apps) {
            return this.appr;
        }
        this.apps = n;
        this.apnx.afy(n, n / 2);
        this.appr = this.apnx.lzt();
        return this.appr;
    }

    hkc cyo(int n) {
        this.cyn(n);
        return this.apnx;
    }

    icc aab(SFPoint sFPoint, SFSize sFSize) {
        this.cyn(sFSize.W);
        if (this.appt == null) {
            this.appt = new icc(this.appu.apos.apeq.apde, "Chat Entry", sFPoint, sFSize, this.apnx, true);
            this.appu.aal((SFComponent)this.appt);
        } else {
            this.appt.abk(sFPoint);
            this.appt.aak(sFSize);
        }
        return this.appt;
    }

    void mwm() {
        if (this.appt != null) {
            this.appt.ous();
            this.appt = null;
        }
    }
}

