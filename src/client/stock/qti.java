// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.List;
import spenefett.gamelogic.framework.object.pvemastery.SFPveMasteryConfig;
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.darkfall.SFGuiManagerDarkfall;
import spenefett.gui.darkfall.managers.SFManagerForCharacter;
import spenefett.gui.framework.SFComponent;
import spenefett.gui.framework.components.SFComponentText;
import spenefett.gui.framework.components.SFComponentText$ALIGNMENT_X;
import spenefett.gui.framework.components.SFComponentText$ALIGNMENT_Y;
import spenefett.gui.framework.components.controls.SFControlButton$Mode;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class qti
extends kgd
implements itz {
    public static final SFSize ciif = new SFSize(1080, 700);
    private static final int ciig = 22;
    private static final int ciih = 50;
    private static final int ciij = 92;
    private static final int ciik = 140;
    private static final int ciil = 96;
    private static final int ciim = 88;
    private static final int ciin = 128;
    private static final int ciio = 52;
    private static final int ciip = 44;
    private static final int ciiq = 30;
    private static final int ciir = 20;
    private final kvo[] ciis = new kvo[5];
    private static final int ciit = 52;
    private static final SFSize ciiu = new SFSize(32, 32);
    private static final SFSize ciiv = new SFSize(64, 64);
    private static final int ciiw = 630;
    private static final int ctzh = 88;
    private static final int ctzi = 4;
    private static final int ctzj = 116;
    private static final int ctzk = qti.ciif.H + 200;
    private final now[] ciix;
    private SFComponentText ciiz;
    private SFComponentText cija;
    private SFComponentText ckqg;
    private iuk cijb;
    private SFComponentText cijc;
    private SFComponentText cijd;
    private SFComponentText cije;
    private final List cijf = new ArrayList();
    private final List cijg = new ArrayList();
    private final List cijh = new ArrayList();
    private final List ciji = new ArrayList();
    private final SFComponentText[] cijj = new SFComponentText[5];
    private final SFComponentText[] cijk = new SFComponentText[5];
    private int cijl = 0;
    int cijm = 0;
    private static final int cijn = 10;
    private itr cijo;
    private lfp cijp;
    private SFComponentText cijq;
    private lfp cijr;
    private boolean cijs = false;
    private lfp ctzl;
    private lfp ctzm;
    private kvo ctzn;
    private sbc ctzo;
    private boolean ctzp = false;
    private final List ctzq = new ArrayList();
    private final ndk cijt = new qtj(this);

    private static SFSize cek(String string) {
        return string != null && string.startsWith("gui//resources//") ? ciiv : ciiu;
    }

    public qti(SFGuiDarkfall sFGuiDarkfall, String string, SFPoint sFPoint, SFSize sFSize) {
        super(sFGuiDarkfall, string, sFPoint, sFSize);
        int n;
        int n2;
        SFManagerForCharacter sFManagerForCharacter = this.lyu().aofz;
        ArrayList<jlv> arrayList = new ArrayList<jlv>();
        arrayList.add(SFManagerForCharacter.ciot);
        for (n2 = 0; n2 < 7; ++n2) {
            arrayList.add(SFManagerForCharacter.cipj[n2]);
        }
        for (n2 = 0; n2 < 7; ++n2) {
            arrayList.add(SFManagerForCharacter.cipk[n2]);
        }
        jlv[] jlvArray = arrayList.toArray(new jlv[arrayList.size()]);
        this.ciix = new now[jlvArray.length];
        for (n = 0; n < jlvArray.length; ++n) {
            this.ciix[n] = sFManagerForCharacter.auoo.btz(jlvArray[n].auuh);
        }
        this.ciiz = new SFComponentText(sFGuiDarkfall, null, new SFPoint(22, 8), new SFSize(560, 30), sFGuiDarkfall.aaa(SFComponentText$ALIGNMENT_X.LEFT, SFComponentText$ALIGNMENT_Y.MIDDLE, false), nfb.ciqa.fjh());
        this.aal(this.ciiz);
        n = 22;
        int n3 = sFSize.W - 22 - 380;
        this.cijc = new SFComponentText(sFGuiDarkfall, null, new SFPoint(n, 54), new SFSize(200, 16), sFGuiDarkfall.awvu, "");
        this.aal(this.cijc);
        this.cijb = new iuk(sFGuiDarkfall, null, new SFPoint(n + 210, 58), new SFSize(Math.max(60, n3 - n - 210), 10), qto.aab(sFGuiDarkfall, sFGuiDarkfall.annr.amyv), 0.0f, 1.0f, 0.0f, nly.bube);
        this.aal(this.cijb);
        this.cija = new SFComponentText(sFGuiDarkfall, null, new SFPoint(sFSize.W - 22 - 460, 10), new SFSize(460, 24), sFGuiDarkfall.aab(SFComponentText$ALIGNMENT_X.RIGHT, SFComponentText$ALIGNMENT_Y.MIDDLE, false), "");
        this.aal(this.cija);
        this.aaf(sFGuiDarkfall, sFSize);
        this.aaa(sFGuiDarkfall, 22, 84, sFSize.W - 44);
        int n4 = this.aag(sFGuiDarkfall, sFSize);
        this.ckqg = new SFComponentText(sFGuiDarkfall, null, new SFPoint(22, 92), new SFSize(n4 - 22 - 12, 16), sFGuiDarkfall.awvu, "");
        this.aal(this.ckqg);
        this.aae(sFGuiDarkfall, sFSize);
        this.ctzq.add(this.aaa(sFGuiDarkfall, 22, 618, sFSize.W - 44));
        this.cijd = new SFComponentText(sFGuiDarkfall, null, new SFPoint(22, 630), new SFSize(sFSize.W - 44, 18), sFGuiDarkfall.awvw, "");
        this.aal(this.cijd);
        this.ctzq.add(this.cijd);
        this.cije = new SFComponentText(sFGuiDarkfall, null, new SFPoint(22, 650), new SFSize(sFSize.W - 44, 34), sFGuiDarkfall.awwf, "");
        this.aal(this.cije);
        this.ctzq.add(this.cije);
        this.ctzo = new sbc(sFGuiDarkfall, null, new SFPoint(0, ctzk), new SFSize(sFSize.W, sFSize.H - 116));
        this.aal(this.ctzo);
        this.ctzo.bew(true);
        this.nco();
    }

    private int aag(SFGuiDarkfall sFGuiDarkfall, SFSize sFSize) {
        String string = hhp.akxx.ayf("mastery_rank_tab_track");
        String string2 = hhp.akxx.ayf("mastery_rank_tab_abilities");
        SFSize sFSize2 = qtz.aaa(sFGuiDarkfall, sFGuiDarkfall.axal, string);
        SFSize sFSize3 = qtz.aaa(sFGuiDarkfall, sFGuiDarkfall.axal, string2);
        int n = sFSize.W - 22 - sFSize3.W;
        int n2 = n - 4 - sFSize2.W;
        this.ctzl = this.aaa(sFGuiDarkfall, n2, sFSize2, string);
        this.ctzl.pti().aaa(true, new qtk(this));
        this.aal(this.ctzl);
        this.ctzm = this.aaa(sFGuiDarkfall, n, sFSize3, string2);
        this.ctzm.pti().aaa(true, new qtl(this));
        this.aal(this.ctzm);
        this.ctzn = new kvo((kbr)sFGuiDarkfall, null, new SFPoint(n2, 88 + sFSize2.H), new SFSize(sFSize2.W, 2), sFGuiDarkfall.annr.awhl);
        this.aal(this.ctzn);
        this.ctzn.abw(qto.cima);
        return n2;
    }

    private lfp aaa(SFGuiDarkfall sFGuiDarkfall, int n, SFSize sFSize, String string) {
        return new sbj(this, sFGuiDarkfall, null, new SFPoint(n, 88), sFSize, SFControlButton$Mode.Click, sFGuiDarkfall.axal, string);
    }

    void bzi(boolean bl) {
        if (this.ctzo == null || bl == this.ctzp) {
            return;
        }
        this.ctzp = bl;
        this.cijm = 0;
        for (int i = 0; i < this.ctzq.size(); ++i) {
            ((SFComponent)this.ctzq.get(i)).bew(bl);
        }
        this.ctzo.ahl(0, bl ? 116 : ctzk);
        this.ctzo.bew(!bl);
        lfp lfp2 = bl ? this.ctzm : this.ctzl;
        this.ctzn.ahl(lfp2.ovm().X, 88 + lfp2.ovu());
        this.ctzn.ahm(lfp2.ovt(), 2);
        this.nco();
    }

    private void aae(SFGuiDarkfall sFGuiDarkfall, SFSize sFSize) {
        for (int i = 0; i < 5; ++i) {
            int n = 140 + i * 96;
            this.cijj[i] = new SFComponentText(sFGuiDarkfall, null, new SFPoint(22, n + 20), new SFSize(128, 18), sFGuiDarkfall.awvw, nfb.ciqb.aad(new nls(i + 1)).fjh());
            this.aal(this.cijj[i]);
            this.ctzq.add(this.cijj[i]);
            this.cijk[i] = new SFComponentText(sFGuiDarkfall, null, new SFPoint(22, n + 40), new SFSize(128, 16), sFGuiDarkfall.awvu, "");
            this.aal(this.cijk[i]);
            this.ctzq.add(this.cijk[i]);
            kvo kvo2 = new kvo((kbr)sFGuiDarkfall, null, new SFPoint(150, n + 26), new SFSize(sFSize.W - 44 - 128, 2), sFGuiDarkfall.annr.awhl);
            this.aal(kvo2);
            kvo2.abw(qto.cimf);
            this.ciji.add(kvo2);
            this.ctzq.add(kvo2);
            kvo kvo3 = new kvo((kbr)sFGuiDarkfall, null, new SFPoint(150, n + 26), new SFSize(0, 2), sFGuiDarkfall.annr.awhl);
            this.aal(kvo3);
            kvo3.abw(qto.cilz);
            this.ciis[i] = kvo3;
            this.ctzq.add(kvo3);
            int n2 = 150;
            for (int j = 0; j < 10; ++j) {
                int n3 = n + 11;
                qtn qtn2 = new qtn(this, sFGuiDarkfall, 0, new SFPoint(n2, n3), 30);
                this.aal(qtn2);
                this.cijf.add(qtn2);
                this.ctzq.add(qtn2);
                SFComponentText sFComponentText = new SFComponentText(sFGuiDarkfall, null, new SFPoint(n2, n + 52 + 8), new SFSize(88, 14), sFGuiDarkfall.awwe, "");
                this.aal(sFComponentText);
                this.cijg.add(sFComponentText);
                this.ctzq.add(sFComponentText);
                SFComponentText sFComponentText2 = new SFComponentText(sFGuiDarkfall, null, new SFPoint(n2, n + 52 + 22), new SFSize(88, 14), sFGuiDarkfall.awwe, "");
                this.aal(sFComponentText2);
                this.cijh.add(sFComponentText2);
                this.ctzq.add(sFComponentText2);
                n2 += 88;
            }
        }
    }

    private void aaf(SFGuiDarkfall sFGuiDarkfall, SFSize sFSize) {
        int n = 50;
        this.cijq = new SFComponentText(sFGuiDarkfall, null, new SFPoint(sFSize.W - 22 - 366, n + 5), new SFSize(70, 16), sFGuiDarkfall.awvu, nfb.ciqo.fjh());
        this.aal(this.cijq);
        this.cijo = new itr(sFGuiDarkfall, "Mastery test level", new SFPoint(sFSize.W - 22 - 290, n - 2), SFSize.btwg, this, 10, 500, 0, 10, "");
        this.cijo.aak(this.cijo.nlv());
        this.aal(this.cijo);
        this.cijo.bcu(false);
        this.cijo.czx(10);
        this.cijr = qtz.aaa(sFGuiDarkfall, sFGuiDarkfall.awyx, sFSize.W - 22 - 176, n, nfb.ciqp.fjh());
        this.cijr.pti().aaa(true, new sbk(this));
        this.aal(this.cijr);
        this.cijp = qtz.aaa(sFGuiDarkfall, sFGuiDarkfall.awyx, sFSize.W - 22 - 60, n, 60, nfb.ciqq.fjh());
        this.cijp.pti().aaa(true, new sbl(this));
        this.aal(this.cijp);
    }

    @Override
    public void aaa(itr itr2) {
        if (this.cijs) {
            return;
        }
        int n = qti.emx(itr2.nmk());
        if (n != itr2.nmk()) {
            this.cijs = true;
            itr2.czx(n);
            this.cijs = false;
        }
    }

    private static int emx(int n) {
        int n2 = 10;
        int n3 = 500;
        return n < n2 ? n2 : (n > n3 ? n3 : n);
    }

    void vlg() {
        if (this.cijo == null || this.cijl <= 0 || !qti.aab(this.lyt(), this.cijl)) {
            return;
        }
        int n = qti.emx(this.cijo.nmk()) / 10;
        this.lyu().aad("mastery_level " + this.cijl + " " + n, null, "");
    }

    private static int emy(int n) {
        return n;
    }

    private static int emz(int n) {
        return 7 + n;
    }

    public void epp(int n) {
        if (!qsz.elf(n) || !qti.aab(this.lyt(), n)) {
            return;
        }
        this.cijl = n;
        this.nco();
    }

    void nco() {
        boolean bl;
        int n;
        int n2;
        int n3;
        int n4;
        int n5;
        boolean bl2;
        SFPveMasteryConfig sFPveMasteryConfig = SFGamelogicInfo.vlv();
        boolean bl3 = bl2 = qto.vlk() && sFPveMasteryConfig != null && sFPveMasteryConfig.isTestLevelSetEnabled();
        if (this.cijq != null) {
            this.cijq.bew(!bl2);
        }
        if (this.cijo != null) {
            this.cijo.bew(!bl2);
        }
        if (this.cijr != null) {
            this.cijr.bew(!bl2);
        }
        if (this.cijp != null) {
            this.cijp.bew(!bl2);
        }
        int n6 = this.enc(0);
        if (this.cijl <= 0) {
            int n7 = this.cijl = n6 > 0 ? n6 : 1;
        }
        if (!qti.aab(this.lyt(), this.cijl)) {
            this.cijl = qti.ena(1);
        }
        int n8 = this.enc(qti.emy(this.cijl));
        int n9 = this.enc(qti.emz(this.cijl));
        int n10 = sFPveMasteryConfig != null ? sFPveMasteryConfig.getLevelForMp(n8) : 0;
        int n11 = Math.max(0, n9 * 10);
        this.ciiz.bdx(nfb.ciqc.aad(new nly(qto.eni(this.cijl))).fjh());
        this.ckqg.bdx(qto.eri(this.cijl));
        if (this.cijo != null && n10 > 0) {
            this.cijs = true;
            this.cijo.czx(qti.emx(n10 * 10));
            this.cijs = false;
        }
        this.cija.bdx((this.cijl == n6 ? nfb.ciqe : nfb.ciqd).aad(new nls(n10), new nls(n11), new nls(n9), new nls(5)).fjh());
        this.aaa(sFPveMasteryConfig, n8, n10);
        if (this.ctzp && this.ctzo != null) {
            this.ctzo.aap(this.cijl, n10, n9 > 0);
            return;
        }
        int[][] nArray = qto.vln();
        for (n5 = 0; n5 < 5; ++n5) {
            n4 = 140 + n5 * 96;
            n3 = 150;
            for (n2 = 0; n2 < 10 && (n = n5 * 10 + n2) < this.cijf.size(); ++n2) {
                boolean bl4 = n5 < nArray.length && n2 < nArray[n5].length;
                bl = bl4 ? nArray[n5][n2] : false;
                ((qtn)this.cijf.get(n)).abc(bl ? 1 : 0, n3, n4, qti.alt(this.cijl, bl ? 1 : 0));
                boolean bl5 = bl4 && !qsz.aln(this.cijl, bl ? 1 : 0);
                ((SFComponentText)this.cijg.get(n)).bew(!bl5);
                ((SFComponentText)this.cijh.get(n)).bew(!bl5);
                n3 += 88;
            }
        }
        n5 = qti.ciif.W - 44 - 128;
        for (n4 = 0; n4 < this.ciis.length; ++n4) {
            if (this.ciis[n4] == null) continue;
            n3 = n4 * 10 + 1;
            n2 = Math.min(n10, n3 + 10 - 1) - n3;
            n = n2 < 0 ? 0 : (n2 >= 9 ? n5 : n2 * 88 + 44);
            this.ciis[n4].ahm(n, 2);
            if (n4 >= this.ciji.size()) continue;
            ((kvo)this.ciji.get(n4)).abw(n10 >= n3 ? qto.cime : qto.cimf);
        }
        n4 = this.cijm;
        for (n3 = 0; n3 < this.cijf.size(); ++n3) {
            qtn qtn2 = (qtn)this.cijf.get(n3);
            if (qtn2.aamw <= 0) continue;
            n = n10 >= qtn2.aamw ? 1 : 0;
            String string = qto.alu(this.cijl, qtn2.aamw);
            qtn2.cika.aag(new nkh(qti.cek(string), string, true));
            qtn2.ygu();
            qtn2.cika.abw(n != 0 ? qto.cily : qto.cimb);
            qtn2.abr(qsz.anx(this.cijl, qtn2.aamw), qsz.all(this.cijl, qtn2.aamw) && !qsz.fbh(n10));
            bl = qsz.all(this.cijl, qtn2.aamw) || qsz.aln(this.cijl, qtn2.aamw);
            qtn2.cijz.bew(bl);
            qtn2.cijz.abw(n != 0 ? qto.cilz : qto.cimd);
            ((SFComponentText)this.cijg.get(n3)).bdx(this.enb(qtn2.aamw));
            ((SFComponentText)this.cijg.get(n3)).abw(n != 0 ? qto.cily : qto.cimb);
            ((SFComponentText)this.cijh.get(n3)).bdx(nfb.ciqf.aad(new nls(qtn2.aamw)).fjh());
            ((SFComponentText)this.cijh.get(n3)).abw(n != 0 ? qto.cily : qto.cimb);
        }
        for (n3 = 0; n3 < this.cijk.length; ++n3) {
            int n12 = n3 + 1;
            n = n3 * 10 + 1;
            int n13 = n12 * 10;
            this.cijk[n3].bdx(n9 >= n12 ? nfb.ciqg.aad(new nls(n), new nls(n13)).fjh() : (n9 == n12 - 1 ? nfb.ciqh.fjh() : nfb.ciqi.fjh()));
        }
        int n14 = n3 = n4 > 0 ? n4 : 0;
        if (n3 > 0) {
            nly nly2 = new nly(qto.alv(this.cijl, n3));
            this.cijd.bdx((n10 >= n3 ? nfb.ciqj.aad(nly2) : nfb.ciqk.aad(nly2, new nls(n3))).fjh());
            this.cije.bdx(qto.aab(this.cijl, n3, n10, sFPveMasteryConfig));
        } else {
            this.cijd.bdx("");
            this.cije.bdx(nfb.ciql.fjh());
        }
    }

    private static int alt(int n, int n2) {
        if (qsz.aln(n, n2)) {
            return 20;
        }
        return qsz.alk(n, n2) ? 52 : 44;
    }

    private void aaa(SFPveMasteryConfig sFPveMasteryConfig, int n, int n2) {
        boolean bl;
        if (this.cijb == null) {
            return;
        }
        int[] nArray = sFPveMasteryConfig != null ? sFPveMasteryConfig.getLevelMpThresholds() : null;
        boolean bl2 = bl = nArray != null && nArray.length >= 50;
        if (bl && n2 > 0 && n2 < 50) {
            int n3 = nArray[n2 - 1];
            int n4 = nArray[n2];
            qto.aaa(this.cijb, (double)(n - n3), n4 - n3);
            this.cijc.bdx(nfb.ciqm.aad(new nls(n - n3), new nls(n4 - n3), new nls(n2 + 1)).fjh());
        } else if (bl && n2 <= 0) {
            qto.aaa(this.cijb, (double)n, nArray[0]);
            this.cijc.bdx(nfb.ciqm.aad(new nls(n), new nls(nArray[0]), new nls(1)).fjh());
        } else {
            qto.aaa(this.cijb, 1.0, 1.0);
            this.cijc.bdx(n2 >= 50 ? nfb.ciqn.fjh() : "");
        }
    }

    private static int ena(int n) {
        for (int i = 1; i <= 7; ++i) {
            if (!qti.aab(null, i)) continue;
            return i;
        }
        return n;
    }

    private static boolean aab(SFGuiDarkfall sFGuiDarkfall, int n) {
        SFPveMasteryConfig sFPveMasteryConfig = SFGamelogicInfo.vlv();
        return sFPveMasteryConfig == null || sFPveMasteryConfig.isMasteryAvailable(n);
    }

    private String enb(int n) {
        SFGuiDarkfall sFGuiDarkfall = this.lyt();
        kwy kwy2 = sFGuiDarkfall.awwe;
        String string = qto.alv(this.cijl, n);
        int n2 = qto.alw(this.cijl, n);
        if (n2 <= 0) {
            return qtz.aaa(sFGuiDarkfall, kwy2, string, 82);
        }
        String string2 = " " + n2;
        String string3 = qto.alx(this.cijl, n);
        int n3 = sFGuiDarkfall.aaa((kbp)kwy2.bapz, (String)string2).W;
        return qtz.aaa(sFGuiDarkfall, kwy2, string3, 82 - n3) + string2;
    }

    private int enc(int n) {
        now now2 = this.ciix[n];
        if (!(now2 instanceof nra)) {
            return 0;
        }
        return ((nra)now2).sti();
    }

    private kvo aaa(SFGuiDarkfall sFGuiDarkfall, int n, int n2, int n3) {
        kvo kvo2 = new kvo((kbr)sFGuiDarkfall, null, new SFPoint(n, n2), new SFSize(n3, 1), sFGuiDarkfall.annr.awhl);
        this.aal(kvo2);
        kvo2.abw(qto.cilu);
        return kvo2;
    }

    @Override
    public void cnd() {
        super.cnd();
        this.bal(true);
        this.nco();
    }

    @Override
    public void cne() {
        this.bal(false);
        super.cne();
    }

    private void bal(boolean bl) {
        for (int i = 0; i < this.ciix.length; ++i) {
            if (this.ciix[i] == null) continue;
            this.ciix[i].sqw().aaa(bl, this.cijt);
        }
    }

    private SFGuiDarkfall lyt() {
        return (SFGuiDarkfall)this.axfv;
    }

    SFGuiManagerDarkfall lyu() {
        return ((SFGuiDarkfall)this.axfv).mfz();
    }
}

