// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.framework.IViewport$ScrollbarUsage;
import spenefett.gui.framework.components.SFComponentText;
import spenefett.gui.framework.components.SFComponentText$ALIGNMENT_X;
import spenefett.gui.framework.components.SFComponentText$ALIGNMENT_Y;
import spenefett.gui.framework.components.controls.SFControlButton$Mode;
import spenefett.input.framework.winmsg.SFKeyModifier;
import spenefett.util.SFGUID;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class khb
extends kgd {
    final SFGuiDarkfall ayev;
    final khs ayew;
    private final SFComponentText ayex;
    private final let ayey;
    private final lfp ayez;
    private final SFComponentText ayfa;
    final let ayfb;
    private final SFComponentText ayfc;
    private final lev ayfd;
    private final laz ayfe;
    private final SFComponentText ayff;
    private final SFComponentText ayfg;
    private final List ayfh = new ArrayList();
    private final List ayfi = new ArrayList();
    private int ayfj = 0;
    String ayfk = "";
    private static final int ayfl = 36;
    private static final int ayfm = 24;
    private static final int ayfn = 16;
    private static final int ayfo = 220;
    private static final int ayfp = 220;
    private static final int ayfq = 120;
    private static final int ayfr = 8;
    private static final int ayfs = 64;
    private static final int ayft = 24;
    private static final int ayfu = 12;
    private static final int ayfv = 60;
    private static final int ayfw = 24;
    private static final int ayfx = 240;
    private static final double ayfy = 6.0;
    private final kwy ayfz = new kwz(new kbp("Arial", 10, 600, false), jze.awkw, SFComponentText$ALIGNMENT_X.LEFT, SFComponentText$ALIGNMENT_Y.MIDDLE, false);
    private final kwy ayga = new kwz(new kbp("Arial", 10, 600, false), jze.awkw, SFComponentText$ALIGNMENT_X.LEFT, SFComponentText$ALIGNMENT_Y.MIDDLE, false);
    private final kwy aygb = new kwz(new kbp("Arial", 10, 400, false), jze.awkw, SFComponentText$ALIGNMENT_X.LEFT, SFComponentText$ALIGNMENT_Y.MIDDLE, false);
    private final kwy aygc = new kwz(new kbp("Arial", 11, 700, false), jze.awkw, SFComponentText$ALIGNMENT_X.LEFT, SFComponentText$ALIGNMENT_Y.MIDDLE, false);
    private final nkq aygd;
    private static final Comparator ayge = new khc();
    private final ndk aygf = new khd(this);
    private final ndk aygg = new khe(this);
    private final ndn aygh = new khf(this);
    private final kgr aygi = new khg(this);
    private final kgs aygj = new khh(this);
    private final ndk aygk = new khi(this);

    public khb(SFGuiDarkfall sFGuiDarkfall, String string, SFSize sFSize, khs khs2) {
        super(sFGuiDarkfall, string, SFPoint.ZERO, sFSize);
        this.ayev = sFGuiDarkfall;
        this.ayew = khs2;
        int n = 8;
        this.ayex = new SFComponentText(sFGuiDarkfall, "Friends add label", new SFPoint(16, n + 6), new SFSize(220, 24), this.ayfz, nfb.bssm.fjh());
        this.aal(this.ayex);
        int n2 = 244;
        this.ayey = new let(sFGuiDarkfall, "Friends add name edit", new SFPoint(n2, n + 4), new SFSize(220, 28), sFGuiDarkfall.axag, 64);
        this.aal(this.ayey);
        int n3 = n2 + 220 + 8;
        this.ayez = new lfp((kbr)sFGuiDarkfall, "Friends add send button", new SFPoint(n3, n + 4), new SFSize(120, 28), SFControlButton$Mode.Click, sFGuiDarkfall.awyx, nfb.bssn.fjh());
        this.aal(this.ayez);
        int n4 = n + 36;
        this.ayfa = new SFComponentText(sFGuiDarkfall, "Friends add status", new SFPoint(16, n4 + 2), new SFSize(Math.max(0, this.ovt() - 32), 20), this.ayga, "");
        this.aal(this.ayfa);
        int n5 = n4 + 24 + 12;
        SFPoint sFPoint = new SFPoint(0, n5);
        SFSize sFSize2 = new SFSize(this.ovt(), Math.max(0, this.ovu() - n5));
        this.ayfd = new lev(sFGuiDarkfall, null, sFPoint, sFSize2, sFGuiDarkfall.axad, IViewport$ScrollbarUsage.Never, IViewport$ScrollbarUsage.IfNeeded);
        this.ayfd.aaa(sFGuiDarkfall.awyn);
        this.aal(this.ayfd);
        SFSize sFSize3 = new SFSize(Math.max(0, sFSize2.W - 25), Math.max(0, sFSize2.H - 25));
        this.ayfe = new laz(sFGuiDarkfall, null, SFPoint.ZERO, sFSize3, sFGuiDarkfall.axac);
        this.ayfd.pvk().ouf().aaa(this.ayfe);
        int n6 = 16;
        int n7 = Math.max(0, sFSize3.W - 32);
        this.ayfc = new SFComponentText(sFGuiDarkfall, null, new SFPoint(n6, 0), new SFSize(60, 24), this.ayfz, nfb.bssf.fjh());
        this.ayfe.aal(this.ayfc);
        int n8 = Math.min(240, Math.max(0, n7 - 60 - 8));
        this.ayfb = new let(sFGuiDarkfall, "Friends filter edit", new SFPoint(n6 + 60 + 8, 0), new SFSize(n8, 24), sFGuiDarkfall.axag, 64);
        this.ayfe.aal(this.ayfb);
        this.ayfb.pvj().mvk().aaa(true, this.aygf);
        this.ayff = new SFComponentText(sFGuiDarkfall, null, new SFPoint(n6, 0), new SFSize(n7, 24), this.aygc, "");
        this.ayfe.aal(this.ayff);
        this.ayfg = new SFComponentText(sFGuiDarkfall, null, new SFPoint(n6 + 16, 0), new SFSize(n7, 26), this.aygb, nfb.bssg.fjh());
        this.ayfg.bew(true);
        this.ayfe.aal(this.ayfg);
        this.ayez.pti().aaa(true, this.aygg);
        this.ayey.aaa(true, this.aygh, 13, SFKeyModifier.SetOfNone);
        this.aygd = new nkq(sFGuiDarkfall.axkk, false);
        this.aygd.slb().aaa(true, this.aygk);
    }

    public void aac(Map map2, Map map3) {
        int n;
        SFGUID sFGUID;
        this.ayfi.clear();
        if (map2 != null) {
            for (Map.Entry entry : map2.entrySet()) {
                sFGUID = (SFGUID)entry.getKey();
                n = sFGUID == null ? 0 : sFGUID.getObjectSpaceGUID();
                this.ayfi.add(new khj(entry.getValue() == null ? "" : (String)entry.getValue(), true, n));
            }
        }
        if (map3 != null) {
            for (Map.Entry entry : map3.entrySet()) {
                sFGUID = (SFGUID)entry.getKey();
                n = sFGUID == null ? 0 : sFGUID.getObjectSpaceGUID();
                this.ayfi.add(new khj(entry.getValue() == null ? "" : (String)entry.getValue(), false, n));
            }
        }
        Collections.sort(this.ayfi, ayge);
        this.pfd();
        this.nxh();
    }

    public void pfc() {
        cij cij2 = cij.fys();
        if (cij2 == null) {
            return;
        }
        for (int i = 0; i < this.ayfh.size(); ++i) {
            int n;
            kgn kgn2 = (kgn)this.ayfh.get(i);
            if (kgn2 == null || (n = kgn2.pez()) <= 0) continue;
            cik cik2 = cij2.bdz(n);
            if (cik2 != null) {
                kgn2.ahu(cik2.pih, cik2.pii);
                continue;
            }
            kgn2.pfa();
        }
    }

    public void aae(boolean bl, String string) {
        this.pfg();
        if (bl) {
            this.bdd(nfb.bssp.fjh());
        } else {
            this.bdd(nfb.bssr.fjh());
        }
    }

    void pfd() {
        Object object;
        Object object2;
        int n;
        int n2;
        int n3 = 0;
        for (n2 = 0; n2 < this.ayfi.size(); ++n2) {
            if (!this.aaa((khj)this.ayfi.get(n2))) continue;
            ++n3;
        }
        this.ayfj = n3;
        this.dev(n3);
        for (n2 = 0; n2 < this.ayfh.size(); ++n2) {
            kgn kgn2 = (kgn)this.ayfh.get(n2);
            if (kgn2 == null) continue;
            kgn2.pex();
        }
        cij cij2 = cij.fys();
        int n4 = 0;
        for (n = 0; n < this.ayfi.size() && n4 < this.ayfh.size(); ++n) {
            object2 = (khj)this.ayfi.get(n);
            if (!this.aaa((khj)object2) || (object = (kgn)this.ayfh.get(n4++)) == null) continue;
            String string = ((khj)object2).aygs ? nfb.bssc.fjh() : nfb.bssd.fjh();
            ((kgn)object).aae(((khj)object2).aygr, string, ((khj)object2).aygs);
            ((kgn)object).det(((khj)object2).aygt);
            if (cij2 == null || ((khj)object2).aygt <= 0) continue;
            cik cik2 = cij2.bdz(((khj)object2).aygt);
            if (cik2 != null) {
                ((kgn)object).ahu(cik2.pih, cik2.pii);
                continue;
            }
            ((kgn)object).pfa();
        }
        if (this.ayff != null) {
            n = this.ayfi.size();
            object2 = nfb.bsse.fjh();
            object = this.ayfk.length() == 0 || n3 == n ? (String)object2 + " (" + n + ")" : (String)object2 + " (" + n3 + " / " + n + ")";
            this.ayff.bdx((String)object);
        }
        if (this.ayfg != null) {
            if (this.ayfk.length() > 0 && n3 == 0 && this.ayfi.size() > 0) {
                this.ayfg.bdx(nfb.bssk.fjh());
            } else {
                this.ayfg.bdx(nfb.bssg.fjh());
            }
        }
    }

    private boolean aaa(khj khj2) {
        if (this.ayfk.length() == 0) {
            return true;
        }
        if (khj2 == null || khj2.aygr == null) {
            return false;
        }
        return khj2.aygr.toLowerCase(Locale.ROOT).contains(this.ayfk);
    }

    void nxh() {
        int n;
        if (this.ayfe == null) {
            return;
        }
        int n2 = 12;
        if (this.ayfc != null) {
            this.ayfc.ddv(n2);
        }
        if (this.ayfb != null) {
            this.ayfb.ddv(n2);
        }
        n2 += 36;
        for (n = 0; n < this.ayfj && n < this.ayfh.size(); ++n) {
            ((kgn)this.ayfh.get(n)).bew(false);
        }
        if (this.ayff != null) {
            this.ayff.ddv(n2);
        }
        n2 += 24;
        if (this.ayfj == 0) {
            if (this.ayfg != null) {
                this.ayfg.ddv(n2);
                this.ayfg.bew(false);
            }
            n2 += 26;
        } else {
            if (this.ayfg != null) {
                this.ayfg.bew(true);
            }
            for (n = 0; n < this.ayfj && n < this.ayfh.size(); ++n) {
                ((kgn)this.ayfh.get(n)).ddv(n2);
                n2 += 26;
            }
        }
        if (this.ayfd != null) {
            n = Math.max(this.ayfd.ovu() - 25, n2 + 12);
            this.ayfe.aak(new SFSize(this.ayfe.ovt(), n));
        }
    }

    private void dev(int n) {
        if (this.ayfe == null) {
            return;
        }
        int n2 = Math.max(0, this.ayfe.ovt() - 32);
        while (this.ayfh.size() < n) {
            kgn kgn2 = new kgn(this.ayev, new SFPoint(16, 0), new SFSize(n2, 26), this.aygi, this.aygj);
            this.ayfe.aal(kgn2);
            this.ayfh.add(kgn2);
        }
    }

    void pfe() {
        String[] stringArray;
        if (this.ayey == null) {
            return;
        }
        String string = this.ayey.pvj().mvl();
        if (string == null) {
            string = "";
        }
        if ((stringArray = khk.bde(string = string.trim())) == null) {
            this.bdd(nfb.bssq.fjh());
            return;
        }
        boolean bl = this.ayew.abv(stringArray[0], stringArray[1]);
        if (bl) {
            this.bdd(nfb.bsso.fjh());
            this.ayey.pvj().bao("");
            this.pff();
        } else {
            this.bdd(nfb.bssq.fjh());
        }
    }

    void bdd(String string) {
        if (this.ayfa == null) {
            return;
        }
        this.ayfa.bdx(string == null ? "" : string);
    }

    private void pff() {
        if (this.aygd == null) {
            return;
        }
        if (this.aygd.sla()) {
            this.aygd.slc();
        }
        this.aygd.aiw(6.0);
    }

    private void pfg() {
        if (this.aygd != null && this.aygd.sla()) {
            this.aygd.slc();
        }
    }

    @Override
    public void cne() {
        super.cne();
        if (this.ayez != null) {
            this.ayez.pti().aaa(false, this.aygg);
        }
        if (this.ayey != null) {
            this.ayey.aaa(false, this.aygh, 13, SFKeyModifier.SetOfNone);
        }
        if (this.ayfb != null) {
            this.ayfb.pvj().mvk().aaa(false, this.aygf);
        }
        if (this.aygd != null) {
            this.aygd.slb().aaa(false, this.aygk);
            if (this.aygd.sla()) {
                this.aygd.slc();
            }
        }
    }
}

