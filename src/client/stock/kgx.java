// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.framework.IViewport$ScrollbarUsage;
import spenefett.gui.framework.components.SFComponentText;
import spenefett.gui.framework.components.SFComponentText$ALIGNMENT_X;
import spenefett.gui.framework.components.SFComponentText$ALIGNMENT_Y;
import spenefett.gui.framework.components.controls.SFControlButton$Mode;
import spenefett.input.framework.winmsg.SFKeyModifier;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class kgx
extends kgd {
    private final SFGuiDarkfall aydp;
    final khs aydq;
    private final SFComponentText aydr;
    private final let ayds;
    private final lfp aydt;
    private final SFComponentText aydu;
    private final lev aydv;
    private final laz aydw;
    private final SFComponentText aydx;
    private final SFComponentText aydy;
    private final List aydz = new ArrayList();
    private int ayea = 0;
    private static final int ayeb = 36;
    private static final int ayec = 24;
    private static final int ayed = 16;
    private static final int ayee = 220;
    private static final int ayef = 220;
    private static final int ayeg = 120;
    private static final int ayeh = 8;
    private static final int ayei = 64;
    private static final int ayej = 24;
    private static final int ayek = 12;
    private final kwy ayel = new kwz(new kbp("Arial", 10, 600, false), jze.awkw, SFComponentText$ALIGNMENT_X.LEFT, SFComponentText$ALIGNMENT_Y.MIDDLE, false);
    private final kwy ayem = new kwz(new kbp("Arial", 10, 600, false), jze.awkw, SFComponentText$ALIGNMENT_X.LEFT, SFComponentText$ALIGNMENT_Y.MIDDLE, false);
    private final kwy ayen = new kwz(new kbp("Arial", 10, 400, false), jze.awkw, SFComponentText$ALIGNMENT_X.LEFT, SFComponentText$ALIGNMENT_Y.MIDDLE, false);
    private final kwy ayeo = new kwz(new kbp("Arial", 11, 700, false), jze.awkw, SFComponentText$ALIGNMENT_X.LEFT, SFComponentText$ALIGNMENT_Y.MIDDLE, false);
    private final kgr ayep = new kgy(this);
    private final ndk ayeq = new kgz(this);
    private final ndn ayer = new kha(this);

    public kgx(SFGuiDarkfall sFGuiDarkfall, String string, SFSize sFSize, khs khs2) {
        super(sFGuiDarkfall, string, SFPoint.ZERO, sFSize);
        this.aydp = sFGuiDarkfall;
        this.aydq = khs2;
        int n = 8;
        this.aydr = new SFComponentText(sFGuiDarkfall, "Block label", new SFPoint(16, n + 6), new SFSize(220, 24), this.ayel, nfb.bstm.fjh());
        this.aal(this.aydr);
        int n2 = 244;
        this.ayds = new let(sFGuiDarkfall, "Block name edit", new SFPoint(n2, n + 4), new SFSize(220, 28), sFGuiDarkfall.axag, 64);
        this.aal(this.ayds);
        int n3 = n2 + 220 + 8;
        this.aydt = new lfp((kbr)sFGuiDarkfall, "Block button", new SFPoint(n3, n + 4), new SFSize(120, 28), SFControlButton$Mode.Click, sFGuiDarkfall.awyx, nfb.bstn.fjh());
        this.aal(this.aydt);
        int n4 = n + 36;
        this.aydu = new SFComponentText(sFGuiDarkfall, "Block status", new SFPoint(16, n4 + 2), new SFSize(Math.max(0, this.ovt() - 32), 20), this.ayem, "");
        this.aal(this.aydu);
        int n5 = n4 + 24 + 12;
        SFPoint sFPoint = new SFPoint(0, n5);
        SFSize sFSize2 = new SFSize(this.ovt(), Math.max(0, this.ovu() - n5));
        this.aydv = new lev(sFGuiDarkfall, null, sFPoint, sFSize2, sFGuiDarkfall.axad, IViewport$ScrollbarUsage.Never, IViewport$ScrollbarUsage.IfNeeded);
        this.aydv.aaa(sFGuiDarkfall.awyn);
        this.aal(this.aydv);
        SFSize sFSize3 = new SFSize(Math.max(0, sFSize2.W - 25), Math.max(0, sFSize2.H - 25));
        this.aydw = new laz(sFGuiDarkfall, null, SFPoint.ZERO, sFSize3, sFGuiDarkfall.axac);
        this.aydv.pvk().ouf().aaa(this.aydw);
        int n6 = 16;
        int n7 = Math.max(0, sFSize3.W - 32);
        this.aydx = new SFComponentText(sFGuiDarkfall, null, new SFPoint(n6, 0), new SFSize(n7, 24), this.ayeo, "");
        this.aydw.aal(this.aydx);
        this.aydy = new SFComponentText(sFGuiDarkfall, null, new SFPoint(n6 + 16, 0), new SFSize(n7, 26), this.ayen, nfb.bssj.fjh());
        this.aydy.bew(true);
        this.aydw.aal(this.aydy);
        this.aydt.pti().aaa(true, this.ayeq);
        this.ayds.aaa(true, this.ayer, 13, SFKeyModifier.SetOfNone);
    }

    public void aax(Map map2) {
        int n;
        int n2 = this.ayea = map2 == null ? 0 : map2.size();
        if (this.aydx != null) {
            this.aydx.bdx(this.aaw(nfb.bstj.fjh(), this.ayea));
        }
        this.deu(this.ayea);
        for (n = 0; n < this.aydz.size(); ++n) {
            ((kgn)this.aydz.get(n)).pex();
        }
        n = 0;
        if (map2 != null) {
            for (String string : map2.values()) {
                kgn kgn2;
                if (n >= this.aydz.size()) break;
                if ((kgn2 = (kgn)this.aydz.get(n++)) == null) continue;
                kgn2.aae(string == null ? "" : string, nfb.bstl.fjh(), false);
            }
        }
        this.nxh();
    }

    private void nxh() {
        int n;
        int n2;
        if (this.aydw == null) {
            return;
        }
        for (n2 = 0; n2 < this.ayea && n2 < this.aydz.size(); ++n2) {
            ((kgn)this.aydz.get(n2)).bew(false);
        }
        n2 = 12;
        if (this.aydx != null) {
            this.aydx.ddv(n2);
        }
        n2 += 24;
        if (this.ayea == 0) {
            if (this.aydy != null) {
                this.aydy.ddv(n2);
                this.aydy.bew(false);
            }
            n2 += 26;
        } else {
            if (this.aydy != null) {
                this.aydy.bew(true);
            }
            for (n = 0; n < this.ayea && n < this.aydz.size(); ++n) {
                ((kgn)this.aydz.get(n)).ddv(n2);
                n2 += 26;
            }
        }
        if (this.aydv != null) {
            n = Math.max(this.aydv.ovu() - 25, n2 + 12);
            this.aydw.aak(new SFSize(this.aydw.ovt(), n));
        }
    }

    private void deu(int n) {
        if (this.aydw == null) {
            return;
        }
        int n2 = Math.max(0, this.aydw.ovt() - 32);
        while (this.aydz.size() < n) {
            kgn kgn2 = new kgn(this.aydp, new SFPoint(16, 0), new SFSize(n2, 26), this.ayep, nfb.bstk.fjh(), false);
            this.aydw.aal(kgn2);
            this.aydz.add(kgn2);
        }
    }

    void pfb() {
        String[] stringArray;
        if (this.ayds == null) {
            return;
        }
        String string = this.ayds.pvj().mvl();
        if (string == null) {
            string = "";
        }
        if ((stringArray = khk.bde(string = string.trim())) == null) {
            this.bdd(nfb.bssq.fjh());
            return;
        }
        if (this.aydq.abx(stringArray[0], stringArray[1])) {
            this.bdd("");
            this.ayds.pvj().bao("");
        } else {
            this.bdd(nfb.bssq.fjh());
        }
    }

    void bdd(String string) {
        if (this.aydu == null) {
            return;
        }
        this.aydu.bdx(string == null ? "" : string);
    }

    private String aaw(String string, int n) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(string == null ? "" : string);
        stringBuilder.append(" (").append(n).append(")");
        return stringBuilder.toString();
    }

    @Override
    public void cne() {
        super.cne();
        if (this.aydt != null) {
            this.aydt.pti().aaa(false, this.ayeq);
        }
        if (this.ayds != null) {
            this.ayds.aaa(false, this.ayer, 13, SFKeyModifier.SetOfNone);
        }
    }
}

