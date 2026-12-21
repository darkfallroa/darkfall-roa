// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class jgg
extends kay {
    protected SFGuiDarkfall amkp;
    protected boolean Initialized;
    protected jjj atso;
    kbn arpo;
    public String atsp = "Set Variable: ConfirmationMessage";
    kdw atsq;
    static final kuw atsr = new kuw(nfb.bqla);
    static final kuw atss = new kuw(nfb.bqlb, false);
    protected final ndk atst = new jgh(this);
    final ndk atsu = new jgi(this);

    public jgg(SFGuiDarkfall sFGuiDarkfall, String string, SFPoint sFPoint, SFSize sFSize) {
        super(sFGuiDarkfall, string, sFPoint, sFSize);
        this.amkp = sFGuiDarkfall;
    }

    protected void nur() {
    }

    protected final long nvj() {
        return System.currentTimeMillis() / 1000L;
    }

    protected final ipi abg(hsc hsc2) {
        ipi ipi2 = new ipi(this.nvk(), null, new SFPoint(5, 5), null, hsc2, hsc2.mjw(), false, true, true, false);
        return ipi2;
    }

    public final String abp(long l) {
        int n = 0;
        int n2 = 0;
        int n3 = 0;
        int n4 = 0;
        int n5 = 0;
        String string = "";
        long l2 = this.nvj();
        long l3 = l / 1000L - l2;
        if (l <= 0L) {
            return "";
        }
        do {
            if (l3 >= 604800L) {
                ++n5;
                l3 -= 604800L;
                continue;
            }
            if (l3 >= 86400L) {
                ++n4;
                l3 -= 86400L;
                continue;
            }
            if (l3 >= 3600L) {
                ++n3;
                l3 -= 3600L;
                continue;
            }
            if (l3 >= 60L) {
                ++n2;
                l3 -= 60L;
                continue;
            }
            n = (int)l3;
            l3 = 0L;
        } while (l3 > 0L);
        nly nly2 = n5 > 0 ? nfb.brlb.aad(new nls(n5)) : new nly("");
        nly nly3 = n4 > 0 ? nfb.brla.aad(new nls(n4)) : new nly("");
        nly nly4 = n3 > 0 ? nfb.brkz.aad(new nls(n3)) : new nly("");
        nly nly5 = n2 > 0 ? nfb.brky.aad(new nls(n2)) : new nly("");
        nlg nlg2 = nfb.brkx.aad(new nls(n));
        return nfb.brlc.aad(nly2, nly3, nly4, nly5, nlg2).fjh();
    }

    protected final SFGuiDarkfall nvk() {
        return this.amkp;
    }

    public boolean nvl() {
        return false;
    }

    public void nvm() {
    }
}

