// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.List;
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.framework.IViewport$ScrollbarUsage;
import spenefett.gui.framework.components.SFComponentText;
import spenefett.gui.framework.components.SFComponentText$ALIGNMENT_X;
import spenefett.gui.framework.components.SFComponentText$ALIGNMENT_Y;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class qsg
extends kgd {
    private static final int chka = 12;
    private static final int chkb = 24;
    private static final int chkc = 6;
    final SFGuiDarkfall chkd;
    private final SFComponentText chke;
    private final lev chkf;
    private final laz chkg;
    private final SFComponentText chkh;
    private final List chki = new ArrayList();
    private final kwy chkj = new kwz(new kbp("Arial", 12, 700, false), jze.awkw, SFComponentText$ALIGNMENT_X.LEFT, SFComponentText$ALIGNMENT_Y.MIDDLE, false);
    private final kwy chkk = new kwz(new kbp("Arial", 11, 400, false), jze.awkw, SFComponentText$ALIGNMENT_X.LEFT, SFComponentText$ALIGNMENT_Y.MIDDLE, false);
    private final qsf chkl = new qsh(this);

    public qsg(SFGuiDarkfall sFGuiDarkfall, String string, SFSize sFSize) {
        super(sFGuiDarkfall, string, SFPoint.ZERO, sFSize);
        this.chkd = sFGuiDarkfall;
        this.chke = new SFComponentText(sFGuiDarkfall, null, new SFPoint(12, 6), new SFSize(Math.max(0, sFSize.W - 24), 24), this.chkj, "");
        this.aal(this.chke);
        int n = 36;
        SFPoint sFPoint = new SFPoint(0, n);
        SFSize sFSize2 = new SFSize(sFSize.W, Math.max(0, sFSize.H - n));
        this.chkf = new lev(sFGuiDarkfall, null, sFPoint, sFSize2, sFGuiDarkfall.axad, IViewport$ScrollbarUsage.Never, IViewport$ScrollbarUsage.IfNeeded);
        this.chkf.aaa(sFGuiDarkfall.awyn);
        this.aal(this.chkf);
        SFSize sFSize3 = new SFSize(Math.max(0, sFSize2.W - 25), Math.max(0, sFSize2.H - 25));
        this.chkg = new laz(sFGuiDarkfall, null, SFPoint.ZERO, sFSize3, sFGuiDarkfall.axac);
        this.chkf.pvk().ouf().aaa(this.chkg);
        this.chkh = new SFComponentText(sFGuiDarkfall, null, new SFPoint(12, 0), new SFSize(Math.max(0, sFSize3.W - 24), 24), this.chkk, "No players in range");
        this.chkh.bew(true);
        this.chkg.aal(this.chkh);
    }

    public void aaa(qrx[] qrxArray, int n) {
        int n2;
        int n3;
        int n4 = qrxArray == null ? 0 : qrxArray.length;
        this.chke.bdx("Players within " + n + "m: " + n4);
        this.dev(n4);
        for (n3 = 0; n3 < this.chki.size(); ++n3) {
            ((qsc)this.chki.get(n3)).pex();
        }
        n3 = 0;
        for (n2 = 0; n2 < n4 && n2 < this.chki.size(); ++n2) {
            qrx qrx2 = qrxArray[n2];
            qsc qsc2 = (qsc)this.chki.get(n2);
            qsc2.ace(qrx2 == null ? "" : qrx2.getName(), qrx2 == null ? 0 : qrx2.vhu());
            qsc2.ddv(n3);
            n3 += 24;
        }
        if (n4 == 0) {
            this.chkh.ddv(0);
            this.chkh.bew(false);
            n3 += 24;
        } else {
            this.chkh.bew(true);
        }
        n2 = Math.max(this.chkf.ovu() - 25, n3);
        this.chkg.aak(new SFSize(this.chkg.ovt(), n2));
    }

    private void dev(int n) {
        int n2 = Math.max(0, this.chkg.ovt() - 24);
        while (this.chki.size() < n) {
            qsc qsc2 = new qsc(this.chkd, new SFPoint(12, 0), new SFSize(n2, 24), this.chkl);
            this.chkg.aal(qsc2);
            this.chki.add(qsc2);
        }
    }
}

