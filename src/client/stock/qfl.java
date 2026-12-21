// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.List;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.framework.IViewport$ScrollbarUsage;
import spenefett.gui.framework.components.SFComponentText;
import spenefett.gui.framework.components.SFComponentText$ALIGNMENT_X;
import spenefett.gui.framework.components.SFComponentText$ALIGNMENT_Y;
import spenefett.gui.framework.components.controls.SFControlButton$Mode;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFGUID;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class qfl
extends kgd {
    private final SFGuiDarkfall ceja;
    final qfo cejb;
    private final SFComponentText cejc;
    private final SFComponentText cejd;
    private final SFComponentText ceje;
    private final SFComponentText cejf;
    private final SFComponentText cejg;
    private final SFComponentText cejh;
    private final List ceji = new ArrayList();
    private final List cejj = new ArrayList();
    private int cejk = 0;
    private int cejl = 0;
    private final SFComponentText cejm;
    private final SFComponentText cejn;
    private final lfp cejo;
    private final lev cejp;
    private final laz cejq;
    private final SFComponentText cejr;
    private final List cejs = new ArrayList();
    qdv cejt = null;
    private static final int ceju = 16;
    private static final int cejv = 8;
    private static final int cejw = 34;
    private static final int cejx = 20;
    private static final int cejy = 38;
    private static final int cejz = 18;
    private static final int ceka = 6;
    private static final int cekb = 140;
    private static final int cekc = 6;
    private static final int cekd = 2;
    private static final int ceke = 76;
    private static final SFColorRGBA cekf = new SFColorRGBA(0.45f, 0.95f, 0.45f, 1.0f);
    private static final SFColorRGBA cekg = new SFColorRGBA(0.95f, 0.45f, 0.45f, 1.0f);
    private final kwy cekh = new kwz(new kbp("Arial", 11, 600, false), jze.awkw, SFComponentText$ALIGNMENT_X.LEFT, SFComponentText$ALIGNMENT_Y.MIDDLE, false);
    private final kwy ceki = new kwz(new kbp("Arial", 10, 400, false), jze.awkw, SFComponentText$ALIGNMENT_X.LEFT, SFComponentText$ALIGNMENT_Y.MIDDLE, true);
    private final kwy cekj = new kwz(new kbp("Arial", 12, 700, false), jze.awkw, SFComponentText$ALIGNMENT_X.LEFT, SFComponentText$ALIGNMENT_Y.MIDDLE, false);
    private final kwy cekk = new kwz(new kbp("Arial", 11, 600, false), cekf, SFComponentText$ALIGNMENT_X.LEFT, SFComponentText$ALIGNMENT_Y.MIDDLE, false);
    private final kwy cekl = new kwz(new kbp("Arial", 11, 600, false), cekg, SFComponentText$ALIGNMENT_X.LEFT, SFComponentText$ALIGNMENT_Y.MIDDLE, false);
    private final qfj cekm = new qfm(this);
    private final ndk cekn = new qfn(this);

    public qfl(SFGuiDarkfall sFGuiDarkfall, String string, SFSize sFSize) {
        super(sFGuiDarkfall, string, SFPoint.ZERO, sFSize);
        this.ceja = sFGuiDarkfall;
        this.cejb = new qfo();
        int n = Math.max(0, this.ovt() - 32);
        int n2 = 8;
        this.cejc = new SFComponentText(sFGuiDarkfall, "Housing header", new SFPoint(16, n2), new SFSize(n, 34), sFGuiDarkfall.aaa(SFComponentText$ALIGNMENT_X.LEFT, SFComponentText$ALIGNMENT_Y.MIDDLE, false), nfb.ceug.fjh());
        this.aal(this.cejc);
        int n3 = 16 + Math.max(0, n - 140);
        int n4 = Math.max(0, n - 140 - 8);
        this.cejd = new SFComponentText(sFGuiDarkfall, "Housing name", new SFPoint(16, n2 += 40), new SFSize(n4, 20), this.cekh, "");
        this.aal(this.cejd);
        this.cejo = new lfp((kbr)sFGuiDarkfall, "Housing leave button", new SFPoint(n3, n2), new SFSize(140, 22), SFControlButton$Mode.Click, sFGuiDarkfall.awyx, nfb.ceur.fjh());
        this.aal(this.cejo);
        this.ceje = new SFComponentText(sFGuiDarkfall, "Housing tax", new SFPoint(16, n2 += 20), new SFSize(n, 20), this.cekk, "");
        this.aal(this.ceje);
        this.cejf = new SFComponentText(sFGuiDarkfall, "Housing description", new SFPoint(16, n2 += 20), new SFSize(n, 38), this.ceki, "");
        this.aal(this.cejf);
        this.cejg = new SFComponentText(sFGuiDarkfall, "Housing exteriors label", new SFPoint(16, n2 += 38), new SFSize(n, 20), this.cekh, nfb.ceum.fjh());
        this.aal(this.cejg);
        this.cejk = n2 += 20;
        this.cejh = new SFComponentText(sFGuiDarkfall, "Housing interiors label", new SFPoint(16, n2 += 76), new SFSize(n, 20), this.cekh, nfb.ceun.fjh());
        this.aal(this.cejh);
        this.cejl = n2 += 20;
        this.cejm = new SFComponentText(sFGuiDarkfall, "Housing tenants header", new SFPoint(16, n2 += 82), new SFSize(n, 20), this.cekj, nfb.ceuo.fjh());
        this.aal(this.cejm);
        this.cejn = new SFComponentText(sFGuiDarkfall, "Housing status", new SFPoint(16, n2 += 20), new SFSize(n, 18), this.ceki, "");
        this.aal(this.cejn);
        int n5 = n2 += 24;
        int n6 = Math.max(0, this.ovu() - n5);
        SFSize sFSize2 = new SFSize(this.ovt(), n6);
        this.cejp = new lev(sFGuiDarkfall, null, new SFPoint(0, n5), sFSize2, sFGuiDarkfall.axad, IViewport$ScrollbarUsage.Never, IViewport$ScrollbarUsage.IfNeeded);
        this.cejp.aaa(sFGuiDarkfall.awyn);
        this.aal(this.cejp);
        SFSize sFSize3 = new SFSize(Math.max(0, sFSize2.W - 25), Math.max(0, sFSize2.H - 25));
        this.cejq = new laz(sFGuiDarkfall, null, SFPoint.ZERO, sFSize3, sFGuiDarkfall.axac);
        this.cejp.pvk().ouf().aaa(this.cejq);
        int n7 = Math.max(0, sFSize3.W - 32);
        this.cejr = new SFComponentText(sFGuiDarkfall, null, new SFPoint(16, 6), new SFSize(n7, 30), this.ceki, nfb.ceup.fjh());
        this.cejq.aal(this.cejr);
        this.cejo.pti().aaa(true, this.cekn);
        this.cejb.aaa(this);
        this.aaa((qdv)null);
    }

    public void aaa(qdv qdv2) {
        this.cejt = qdv2;
        if (qdv2 == null) {
            this.bti(false);
            this.cejd.bdx(nfb.ceuh.fjh());
            this.uwf();
            return;
        }
        if (!qdv2.akbp) {
            this.bti(false);
            this.cejd.bdx(nfb.ceui.fjh());
            this.uwf();
            return;
        }
        this.bti(true);
        String string = this.eia(qdv2.cdzx);
        StringBuilder stringBuilder = new StringBuilder(string);
        if (qdv2.cdzz != null && qdv2.cdzz.length() > 0) {
            stringBuilder.append("  -  ").append(nfb.ceuj.fjh()).append(": ").append(qdv2.cdzz);
        }
        if (qdv2.ceaa != null && qdv2.ceaa.length() > 0) {
            stringBuilder.append("  -  ").append(nfb.brsf.aad(new nly(qdv2.ceaa)).fjh());
        }
        this.cejd.bdx(stringBuilder.toString());
        if (qdv2.aiad <= 0) {
            this.ceje.aab(this.cekk);
            this.ceje.bdx(nfb.ceuk.fjh());
        } else {
            this.ceje.aab(this.cekl);
            this.ceje.bdx(nfb.ceul.fjh() + ": " + nfb.brms.aad(new nly(String.valueOf(qdv2.aiad))).fjh());
        }
        this.cejf.bdx(this.ehy(qdv2.cdzx));
        this.aaa(qdv2.aiby, true);
        this.aaa(qdv2.aiby, false);
        this.cejo.bew(qdv2.cdzy);
        this.uwf();
    }

    public void ahw(int n, int n2) {
        this.bdd(this.dfe(n));
    }

    private void bti(boolean bl) {
        if (this.ceje != null) {
            this.ceje.bew(!bl);
        }
        if (this.cejf != null) {
            this.cejf.bew(!bl);
        }
        if (this.cejg != null) {
            this.cejg.bew(!bl);
        }
        if (this.cejh != null) {
            this.cejh.bew(!bl);
        }
        if (this.cejm != null) {
            this.cejm.bew(!bl);
        }
        if (!bl) {
            this.ahg(this.ceji);
            this.ahg(this.cejj);
            if (this.cejo != null) {
                this.cejo.bew(true);
            }
        }
    }

    void bdd(String string) {
        if (this.cejn != null) {
            this.cejn.bdx(string == null ? "" : string);
        }
    }

    private void uwf() {
        boolean bl;
        int n;
        if (this.cejq == null) {
            return;
        }
        qdv qdv2 = this.cejt;
        for (n = 0; n < this.cejs.size(); ++n) {
            ((qfg)this.cejs.get(n)).pex();
        }
        n = qdv2 != null && qdv2.akbp && qdv2.ceab != null ? qdv2.ceab.length : 0;
        boolean bl2 = bl = qdv2 != null && qdv2.akbp;
        if (n == 0) {
            if (this.cejr != null) {
                this.cejr.bdx(bl ? nfb.ceup.fjh() : "");
                this.cejr.ddv(6);
                this.cejr.bew(!bl);
            }
            this.ehs(36);
            return;
        }
        if (this.cejr != null) {
            this.cejr.bew(true);
        }
        this.dev(n);
        boolean bl3 = qdv2.cdzy;
        int n2 = 6;
        for (int i = 0; i < n; ++i) {
            qfg qfg2 = (qfg)this.cejs.get(i);
            String string = qdv2.ceac != null && i < qdv2.ceac.length ? qdv2.ceac[i] : "";
            boolean bl4 = qdv2.aibd != null && i < qdv2.aibd.length && qdv2.aibd[i];
            qfg2.aaa(string, qdv2.ceab[i], bl4, bl3);
            qfg2.ddv(n2);
            n2 += 30;
        }
        this.ehs(n2 + 6);
    }

    private void ehs(int n) {
        if (this.cejp == null || this.cejq == null) {
            return;
        }
        int n2 = Math.max(this.cejp.ovu() - 25, n);
        this.cejq.aak(new SFSize(this.cejq.ovt(), n2));
    }

    private void dev(int n) {
        if (this.cejq == null) {
            return;
        }
        int n2 = Math.max(0, this.cejq.ovt() - 32);
        while (this.cejs.size() < n) {
            qfg qfg2 = new qfg(this.ceja, new SFPoint(16, 0), new SFSize(n2, 30), this.cekm);
            this.cejq.aal(qfg2);
            this.cejs.add(qfg2);
        }
    }

    private String ehy(int n) {
        String string;
        ngx ngx2 = SFGamelogicInfo.sby().dxj(n);
        if (ngx2 instanceof njb && (string = ((njb)ngx2).getDescription()) != null) {
            return string;
        }
        return "";
    }

    private void aaa(int[] nArray, boolean bl) {
        int n;
        int n2;
        List list = bl ? this.ceji : this.cejj;
        int n3 = bl ? this.cejk : this.cejl;
        int n4 = bl ? SFResourceConstants.ucb : SFResourceConstants.ucc;
        this.ahg(list);
        if (nArray == null) {
            return;
        }
        ArrayList<Integer> arrayList = new ArrayList<Integer>();
        for (n2 = 0; n2 < nArray.length; ++n2) {
            n = nArray[n2];
            if (n <= 0 || !SFGamelogicInfo.sby().adz(n, n4)) continue;
            arrayList.add(n);
        }
        if (arrayList.isEmpty()) {
            return;
        }
        n2 = 38;
        n = Math.max(0, this.ovt() - 32);
        int n5 = Math.max(1, n / n2);
        int n6 = Math.min(arrayList.size(), n5 * 2);
        this.aai(list, n6);
        for (int i = 0; i < n6; ++i) {
            int n7 = (Integer)arrayList.get(i);
            qfk qfk2 = (qfk)list.get(i);
            qfk2.aaa(n7, this.ehz(n7), this.eib(n7), this.eic(n7));
            int n8 = i % n5;
            int n9 = i / n5;
            qfk2.ddu(16 + n8 * n2);
            qfk2.ddv(n3 + n9 * n2);
        }
    }

    private String ehz(int n) {
        return this.eia(n);
    }

    private String eia(int n) {
        String string;
        String string2 = SFGamelogicInfo.sby().dww(n);
        if (string2 != null && string2.length() > 0 && (string = new nmc("display_name_" + string2).fjh()) != null && string.length() > 0 && !string.startsWith("display_name_")) {
            return string;
        }
        string = SFResourceConstants.brt(n);
        return string == null ? "" : string;
    }

    private String eib(int n) {
        String string;
        ngx ngx2 = SFGamelogicInfo.sby().dxj(n);
        if (ngx2 instanceof njb && (string = ((njb)ngx2).getDescription()) != null) {
            return string;
        }
        return "";
    }

    private nkh eic(int n) {
        ngx ngx2 = SFGamelogicInfo.sby().dxj(n);
        if (!(ngx2 instanceof njb)) {
            return null;
        }
        nkh nkh2 = ((njb)ngx2).fja();
        if (nkh2 == null || nkh2.btxv == null) {
            return null;
        }
        return new nkh(nkh2.btxx, nkh2.btxv, true);
    }

    private void aai(List list, int n) {
        while (list.size() < n) {
            qfk qfk2 = new qfk(this.ceja, SFPoint.ZERO);
            this.aal(qfk2);
            list.add(qfk2);
        }
    }

    private void ahg(List list) {
        for (int i = 0; i < list.size(); ++i) {
            ((qfk)list.get(i)).pex();
        }
    }

    private String dfe(int n) {
        switch (n) {
            case 0: {
                return nfb.ceuy.fjh();
            }
            case 1: {
                return nfb.ceuz.fjh();
            }
            case 2: {
                return nfb.ceva.fjh();
            }
        }
        return "";
    }

    SFGUID[] abu(SFGUID sFGUID, boolean bl) {
        qdv qdv2 = this.cejt;
        if (qdv2 == null || qdv2.ceab == null) {
            return new SFGUID[0];
        }
        ArrayList<SFGUID> arrayList = new ArrayList<SFGUID>();
        for (int i = 0; i < qdv2.ceab.length; ++i) {
            boolean bl2;
            SFGUID sFGUID2 = qdv2.ceab[i];
            if (sFGUID2 == null) continue;
            boolean bl3 = bl2 = qdv2.aibd != null && i < qdv2.aibd.length && qdv2.aibd[i];
            if (sFGUID != null && sFGUID2.getObjectSpaceGUID() == sFGUID.getObjectSpaceGUID()) {
                bl2 = bl;
            }
            if (!bl2) continue;
            arrayList.add(sFGUID2);
        }
        return arrayList.toArray(new SFGUID[arrayList.size()]);
    }

    @Override
    public void cnd() {
        super.cnd();
        this.cejb.initialize();
    }

    @Override
    public void cne() {
        super.cne();
        if (this.cejo != null) {
            this.cejo.pti().aaa(false, this.cekn);
        }
        this.cejb.abg();
    }
}

