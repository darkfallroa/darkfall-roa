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
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class kho
extends kgd {
    private final SFGuiDarkfall ayhg;
    final khs ayhh;
    private final SFComponentText ayhi;
    private final lev ayhj;
    private final laz ayhk;
    private final SFComponentText ayhl;
    private final SFComponentText ayhm;
    private final SFComponentText ayhn;
    private final SFComponentText ayho;
    private final List ayhp = new ArrayList();
    private final List ayhq = new ArrayList();
    private int ayhr = 0;
    private int ayhs = 0;
    private static final int ayht = 24;
    private static final int ayhu = 16;
    private static final int ayhv = 24;
    private static final int ayhw = 12;
    private final kwy ayhx = new kwz(new kbp("Arial", 10, 600, false), jze.awkw, SFComponentText$ALIGNMENT_X.LEFT, SFComponentText$ALIGNMENT_Y.MIDDLE, false);
    private final kwy ayhy = new kwz(new kbp("Arial", 10, 400, false), jze.awkw, SFComponentText$ALIGNMENT_X.LEFT, SFComponentText$ALIGNMENT_Y.MIDDLE, false);
    private final kwy ayhz = new kwz(new kbp("Arial", 11, 700, false), jze.awkw, SFComponentText$ALIGNMENT_X.LEFT, SFComponentText$ALIGNMENT_Y.MIDDLE, false);
    private final kgw ayia = new khp(this);
    private final kgw ayib = new khq(this);
    private final kgw ayic = new khr(this);

    public kho(SFGuiDarkfall sFGuiDarkfall, String string, SFSize sFSize, khs khs2) {
        super(sFGuiDarkfall, string, SFPoint.ZERO, sFSize);
        this.ayhg = sFGuiDarkfall;
        this.ayhh = khs2;
        this.ayhi = new SFComponentText(sFGuiDarkfall, "Requests status", new SFPoint(16, 8), new SFSize(Math.max(0, this.ovt() - 32), 20), this.ayhx, "");
        this.aal(this.ayhi);
        int n = 44;
        SFPoint sFPoint = new SFPoint(0, n);
        SFSize sFSize2 = new SFSize(this.ovt(), Math.max(0, this.ovu() - n));
        this.ayhj = new lev(sFGuiDarkfall, null, sFPoint, sFSize2, sFGuiDarkfall.axad, IViewport$ScrollbarUsage.Never, IViewport$ScrollbarUsage.IfNeeded);
        this.ayhj.aaa(sFGuiDarkfall.awyn);
        this.aal(this.ayhj);
        SFSize sFSize3 = new SFSize(Math.max(0, sFSize2.W - 25), Math.max(0, sFSize2.H - 25));
        this.ayhk = new laz(sFGuiDarkfall, null, SFPoint.ZERO, sFSize3, sFGuiDarkfall.axac);
        this.ayhj.pvk().ouf().aaa(this.ayhk);
        int n2 = 16;
        int n3 = Math.max(0, sFSize3.W - 32);
        this.ayhl = new SFComponentText(sFGuiDarkfall, null, new SFPoint(n2, 0), new SFSize(n3, 24), this.ayhz, "");
        this.ayhk.aal(this.ayhl);
        this.ayhn = new SFComponentText(sFGuiDarkfall, null, new SFPoint(n2 + 16, 0), new SFSize(n3, 26), this.ayhy, nfb.bssh.fjh());
        this.ayhn.bew(true);
        this.ayhk.aal(this.ayhn);
        this.ayhm = new SFComponentText(sFGuiDarkfall, null, new SFPoint(n2, 0), new SFSize(n3, 24), this.ayhz, "");
        this.ayhk.aal(this.ayhm);
        this.ayho = new SFComponentText(sFGuiDarkfall, null, new SFPoint(n2 + 16, 0), new SFSize(n3, 26), this.ayhy, nfb.bssi.fjh());
        this.ayho.bew(true);
        this.ayhk.aal(this.ayho);
    }

    public void aad(Map map2, Map map3) {
        Integer n;
        int n2;
        this.ayhr = map2 == null ? 0 : map2.size();
        int n3 = this.ayhs = map3 == null ? 0 : map3.size();
        if (this.ayhl != null) {
            this.ayhl.bdx(this.aaw(nfb.bssy.fjh(), this.ayhr));
        }
        if (this.ayhm != null) {
            this.ayhm.bdx(this.aaw(nfb.bssz.fjh(), this.ayhs));
        }
        this.dew(this.ayhr);
        this.dex(this.ayhs);
        for (n2 = 0; n2 < this.ayhp.size(); ++n2) {
            ((kgt)this.ayhp.get(n2)).pex();
        }
        for (n2 = 0; n2 < this.ayhq.size(); ++n2) {
            ((kgt)this.ayhq.get(n2)).pex();
        }
        n2 = 0;
        if (map2 != null) {
            for (Map.Entry entry : map2.entrySet()) {
                if (n2 >= this.ayhp.size()) break;
                n = (Integer)entry.getKey();
                if (n == null) continue;
                ((kgt)this.ayhp.get(n2++)).aax(n, entry.getValue() == null ? "" : (String)entry.getValue());
            }
        }
        n2 = 0;
        if (map3 != null) {
            for (Map.Entry entry : map3.entrySet()) {
                if (n2 >= this.ayhq.size()) break;
                n = (Integer)entry.getKey();
                if (n == null) continue;
                ((kgt)this.ayhq.get(n2++)).aax(n, entry.getValue() == null ? "" : (String)entry.getValue());
            }
        }
        this.nxh();
    }

    private void nxh() {
        int n;
        if (this.ayhk == null) {
            return;
        }
        for (n = 0; n < this.ayhr && n < this.ayhp.size(); ++n) {
            ((kgt)this.ayhp.get(n)).bew(false);
        }
        for (n = 0; n < this.ayhs && n < this.ayhq.size(); ++n) {
            ((kgt)this.ayhq.get(n)).bew(false);
        }
        n = 12;
        n = this.aaa(n, this.ayhl, this.ayhn, this.ayhp, this.ayhr);
        n += 12;
        n = this.aaa(n, this.ayhm, this.ayho, this.ayhq, this.ayhs);
        if (this.ayhj != null) {
            int n2 = Math.max(this.ayhj.ovu() - 25, n + 12);
            this.ayhk.aak(new SFSize(this.ayhk.ovt(), n2));
        }
    }

    private int aaa(int n, SFComponentText sFComponentText, SFComponentText sFComponentText2, List list, int n2) {
        if (sFComponentText != null) {
            sFComponentText.ddv(n);
        }
        n += 24;
        if (n2 == 0) {
            if (sFComponentText2 != null) {
                sFComponentText2.ddv(n);
                sFComponentText2.bew(false);
            }
            n += 26;
        } else {
            if (sFComponentText2 != null) {
                sFComponentText2.bew(true);
            }
            for (int i = 0; i < n2 && i < list.size(); ++i) {
                ((kgt)list.get(i)).ddv(n);
                n += 26;
            }
        }
        return n;
    }

    private void dew(int n) {
        if (this.ayhk == null) {
            return;
        }
        int n2 = Math.max(0, this.ayhk.ovt() - 32);
        while (this.ayhp.size() < n) {
            kgt kgt2 = new kgt(this.ayhg, new SFPoint(16, 0), new SFSize(n2, 26), nfb.bsta.fjh(), nfb.bstb.fjh(), this.ayia, this.ayib);
            this.ayhk.aal(kgt2);
            this.ayhp.add(kgt2);
        }
    }

    private void dex(int n) {
        if (this.ayhk == null) {
            return;
        }
        int n2 = Math.max(0, this.ayhk.ovt() - 32);
        while (this.ayhq.size() < n) {
            kgt kgt2 = new kgt(this.ayhg, new SFPoint(16, 0), new SFSize(n2, 26), nfb.bstc.fjh(), null, this.ayic, null);
            this.ayhk.aal(kgt2);
            this.ayhq.add(kgt2);
        }
    }

    void bdd(String string) {
        if (this.ayhi == null) {
            return;
        }
        this.ayhi.bdx(string == null ? "" : string);
    }

    private String aaw(String string, int n) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(string == null ? "" : string);
        stringBuilder.append(" (").append(n).append(")");
        return stringBuilder.toString();
    }
}

