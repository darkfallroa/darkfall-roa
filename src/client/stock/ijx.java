// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedList;
import java.util.Locale;
import spenefett.gamelogic.darkfall.alignment.SFRaceAlliance;
import spenefett.gamelogic.framework.object.factionwar.SFFactionQuartermasterConfig;
import spenefett.gamelogic.framework.object.factionwar.SFFactionQuartermasterEntry;
import spenefett.gamelogic.framework.object.factionwar.SFFactionQuartermasterStockRow;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.gamelogic.framework.object.slayer.SFSlayerConfig;
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.darkfall.SFGuiManagerDarkfall;
import spenefett.gui.darkfall.managers.SFManagerForCharacter;
import spenefett.gui.framework.components.SFComponentText;
import spenefett.gui.framework.components.controls.SFControlButton;
import spenefett.gui.framework.components.controls.SFControlButton$Mode;
import spenefett.util.SFGUID;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFListItemTree;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class ijx
extends kub {
    private final now aqos;
    private final now ctnh;
    private final now ctni;
    private final now[] ctnj;
    private final kvp ctnk;
    private final SFComponentText ctnl;
    private static final int ctnm = 24;
    private final ndk ctnn = new ijy(this);
    private final ndk ctno = new ijz(this);
    private static final SFSize aqot = new SFSize(0, 4);
    private static final int aqou = 450;
    static final kuw aqov = new kuw(nfb.bqla);
    private static final kuw aqow = new kuw(nfb.bqlb, true);
    final ArrayList aqox = new ArrayList();
    final ArrayList aqoy = new ArrayList();
    final ArrayList ctnp = new ArrayList();
    private final SFGUID aqoz;
    private final kuh aqpa;
    private final SFControlButton aqpb;
    private final kvo aqpc;
    private final boolean aqpd = true;
    private final ndk aqpe = new ika(this);
    private final ndk aqpf = new ikb(this);
    private final ndk aqpg = new ikc(this);
    private final ndk aqph = new ikd(this);
    private final ndk aqpi = new ike(this);
    private final ndk aqpj = new ikf(this);
    private final ndk aqpk = new ikg(this);
    private final ndk aqpl = new rzr(this);
    private final ndk aqpm = new rzs(this);
    boolean Initialized;
    kdw apbi;
    private final lev aqpn;
    private final jaf aqpo;
    private final ikj aqpp;
    private final nky aqpq = new nky();
    private leg apgu;
    private SFComponentText ctnq;
    private static boolean ctnr = false;
    private static final String[] ctns = new String[]{"r_Mastery Items", "r_Slayer Services", "r_Specialty Scrolls"};

    private static kpe aaa(SFGuiDarkfall sFGuiDarkfall) {
        return new kpe(sFGuiDarkfall.anqw, SFPoint.ZERO, SFPoint.ZERO, SFSize.btwg);
    }

    public ijx(SFGuiDarkfall sFGuiDarkfall, String string, SFPoint sFPoint, SFSize sFSize, SFGUID sFGUID) {
        super(sFGuiDarkfall, string, sFPoint, sFSize, new SFSize(1, 3), SFPoint.ZERO);
        assert (sFGUID != null);
        this.aqoz = sFGUID;
        int n = ijx.aqot.W;
        int n2 = ijx.aqot.H;
        jal jal2 = new jal(sFGuiDarkfall.axch, 16, sFGuiDarkfall.awub, sFGuiDarkfall.awub, sFGuiDarkfall.awts, sFGuiDarkfall.awuc, jze.awqk);
        this.aqpp = new ikj(sFGuiDarkfall.axav, sFGuiDarkfall.axad, jal2, sFGuiDarkfall.awyx);
        this.aqpn = new lev(this.axfv, null, new SFPoint(n, 0), SFSize.btwg, this.aqpp.aqqj);
        n2 += this.aqpn.ovu();
        n2 += ijx.aqot.H;
        this.aqpo = new jaf(this.nbl(), null, SFPoint.ZERO, SFSize.btwg, this.aqpp.aqqk, this.aqpq);
        this.aqpn.pvk().ouf().aaa(this.aqpo);
        this.aac(0, 0, this.aqpn);
        this.aar(this.aqpn);
        this.aqpc = new kvo((kbr)sFGuiDarkfall, null, SFPoint.ZERO, SFSize.btwg, sFGuiDarkfall.annr.amrg);
        this.aal(this.aqpc);
        this.aqpa = new kuh(sFGuiDarkfall, null, new SFPoint(0, this.ovu() - 40), new SFSize(sFSize.W - 1 - 2 * ijx.aqot.W, 40), sFGuiDarkfall.axar);
        this.aal(this.aqpa);
        this.aqpb = new lfp((kbr)sFGuiDarkfall, null, new SFPoint(338, 4), new SFSize(120, 32), SFControlButton$Mode.Click, sFGuiDarkfall.awyx, nfb.bqmj.fjh());
        this.aqpb.pti().aaa(true, this.aqpe);
        this.aqpb.bga(true);
        this.aqpa.aal(this.aqpb);
        n = 200;
        n2 = 8;
        SFComponentText sFComponentText = this.ctnq = new SFComponentText(sFGuiDarkfall, null, new SFPoint(n, n2 + 4), new SFSize(80, 16), sFGuiDarkfall.awwn, nfb.bqyp.fjh());
        this.aqpa.aal(sFComponentText);
        this.apgu = new iki(this, this.axfv, null, new SFPoint(n + 78, n2), new SFSize(54, 31), sFGuiDarkfall.axbz, 1.0, 500.0, 1.0, 0, 1.0);
        this.aqpa.aal(this.apgu);
        this.aqos = this.nbk().aofz.auoo.btz("Currency");
        this.ctnh = this.nbk().aofz.auoo.btz(SFManagerForCharacter.cviq.auuh);
        this.ctni = this.nbk().aofz.auoo.btz(SFManagerForCharacter.cvir.auuh);
        this.ctnj = new now[]{this.nbk().aofz.auoo.btz(SFManagerForCharacter.cvis.auuh), this.nbk().aofz.auoo.btz(SFManagerForCharacter.cvit.auuh), this.nbk().aofz.auoo.btz(SFManagerForCharacter.cviu.auuh)};
        this.ctnk = sfk.aaa(sFGuiDarkfall, null, 24);
        this.ctnk.ahl(10, 8);
        this.aqpa.aal(this.ctnk);
        this.ctnl = new SFComponentText(sFGuiDarkfall, null, new SFPoint(38, 12), new SFSize(150, 16), sFGuiDarkfall.awwn, "");
        this.aqpa.aal(this.ctnl);
        this.ydq();
    }

    @Override
    public void cnd() {
        assert (!this.Initialized);
        super.cnd();
        this.bal(true);
        this.Initialized = true;
        if (this.aqox.isEmpty()) {
            Collection collection = this.nbk().aofx.okf().mmo();
            this.aqox.clear();
            this.ctnp.clear();
            for (hrv hrv2 : collection) {
                if (!(hrv2 instanceof hsc)) continue;
                this.aqox.add(hrv2);
                if (ijx.abb(hrv2) != null) {
                    this.ctnp.add(new rzt((hsc)hrv2));
                    continue;
                }
                this.aqoy.add(hrv2.aobs);
            }
        }
        this.mrg();
        this.nbn();
    }

    @Override
    public void cne() {
        assert (this.Initialized);
        if (this.apbi != null) {
            this.nbm();
        }
        this.bal(false);
        super.cne();
        this.aqox.clear();
        this.aqoy.clear();
        this.ctnp.clear();
        this.Initialized = false;
    }

    @Override
    public void lzw() {
        super.lzw();
    }

    @Override
    public void lzu() {
        assert (this.Initialized);
        if (this.aqpo.yjj() || !this.ctnk.ovr() && this.ctnk.ovz()) {
            sfk.aaw(this.nbj());
            return;
        }
        hry hry2 = (hry)this.aqpo.prl();
        if (hry2 == null) {
            return;
        }
        hsc hsc2 = this.aak(hry2);
        if (hsc2 != null) {
            SFFactionQuartermasterStockRow sFFactionQuartermasterStockRow;
            LinkedList<kdu> linkedList = new LinkedList<kdu>();
            this.nbj().aaa(hsc2, hsc2.aobs, linkedList);
            SFFactionQuartermasterEntry sFFactionQuartermasterEntry = ijx.abk(this.nbk());
            if (sFFactionQuartermasterEntry != null && ijx.aaa(sFFactionQuartermasterEntry, this.nbk())) {
                linkedList.add(new kdu(this.nbj().axba, ijx.aaa(sFFactionQuartermasterEntry)));
            }
            if ((sFFactionQuartermasterStockRow = ijx.aac(hsc2, this.nbk())) != null && sFFactionQuartermasterStockRow.MinRank > ijx.aaa(this.nbk(), SFManagerForCharacter.cvis)) {
                linkedList.add(new kdu(this.nbj().axba, nfb.cyha.aad(new nly(Integer.toString(sFFactionQuartermasterStockRow.MinRank))).fjh()));
            }
            if (ijx.aab(sFFactionQuartermasterStockRow)) {
                linkedList.add(new kdu(this.nbj().axba, nfb.cyhc.fjh()));
            }
            this.axfv.aaa(hsc2.aobs.fja(), linkedList);
            return;
        }
        super.lzu();
    }

    hsc nbi() {
        hry hry2 = (hry)this.aqpo.prk();
        if (hry2 == null) {
            return null;
        }
        if (!this.aqpq.aca(hry2)) {
            return null;
        }
        hsc hsc2 = this.aak(hry2);
        if (hsc2 == null) {
            return null;
        }
        return hsc2;
    }

    private final hsc aak(hry hry2) {
        for (hrv hrv2 : this.nbk().aofx.okf().mmo()) {
            if (!(hrv2 instanceof hsc) || !ijx.aaa(hry2, hrv2)) continue;
            return (hsc)hrv2;
        }
        return null;
    }

    void mrg() {
        int n = this.ovu() - ijx.aqot.H * 2 - this.aqpb.ovu();
        this.aqpn.ahm(this.ovt(), n);
        int n2 = this.aqpn.pvk().ouf().otl().W;
        if (n2 < 450) {
            n2 = 450;
        }
        this.aqpo.dau(n2);
        this.aqpa.ddv(this.ovu() - 40);
    }

    private SFGuiDarkfall nbj() {
        return (SFGuiDarkfall)this.axfv;
    }

    protected final SFGuiManagerDarkfall nbk() {
        return this.nbj().mfz();
    }

    void aai(hrv hrv2) {
        if (this.nbl().anvb.mdj().sse()) {
            nlg nlg2 = hrv2.mia();
            float f = hrv2.mid();
            int n = this.aba(hrv2);
            int n2 = hrv2.aobs.Type;
            int n3 = SFResourceConstants.brr(n2) * n;
            int n4 = ijx.aaa(hrv2, this.nbk());
            nlg nlg3 = n4 > 0 ? new nly(ijx.afz((long)n4 * (long)n) + " Slayer Points") : new nlv(f *= (float)n);
            nls nls2 = new nls(n3);
            this.apbi = this.nbl().aaa(nfb.brbc.aad(nls2, nlg2, nlg3).fjh(), null, new kuw[]{aqov, aqow}, nfb.bqll.fjh(), !this.nbl().anvb.mdj().sse(), (Object)new ikh(hrv2), aqov, aqow, this.aqpf);
        } else {
            this.aak(hrv2);
        }
    }

    void aak(hrv hrv2) {
        int n = this.aba(hrv2);
        this.nbk().aofz.aam(this.aqoz, hrv2.aobr, n);
    }

    private int aba(hrv hrv2) {
        SFFactionQuartermasterStockRow sFFactionQuartermasterStockRow = ijx.aac(hrv2, this.nbk());
        if (sFFactionQuartermasterStockRow != null) {
            return rjk.and((int)this.apgu.pvh().oub(), sFFactionQuartermasterStockRow.MaxPerPurchase);
        }
        if (SFSlayerConfig.isSoldForPoints(hrv2.aobs.Type)) {
            return 1;
        }
        if (SFSlayerConfig.isUnlockToken(SFSlayerConfig.getSlayerBuyKind(hrv2.aobs.Type))) {
            return 1;
        }
        return (int)this.apgu.pvh().oub();
    }

    protected final SFGuiDarkfall nbl() {
        return (SFGuiDarkfall)this.axfv;
    }

    void mtx() {
        hsc hsc2 = this.nbi();
        this.aqpb.bga(hsc2 == null || !this.aaj(hsc2));
    }

    private void nbm() {
        assert (this.Initialized);
        assert (this.apbi != null);
        this.axfv.aav(this.apbi);
        assert (this.apbi == null);
    }

    boolean aaj(hsc hsc2) {
        if (ijx.abk(this.nbk()) != null) {
            return !ijx.aaa(ijx.abk(this.nbk()), this.nbk()) && SFFactionQuartermasterConfig.canAfford(ijx.aac(hsc2, this.nbk()), this.aba(hsc2), ijx.aaa(this.nbk(), SFManagerForCharacter.cvir), ijx.aaa(this.nbk(), SFManagerForCharacter.cvis));
        }
        if (SFSlayerConfig.isSoldForPoints(hsc2.aobs.Type)) {
            int n = ijx.aaa(hsc2, this.nbk());
            return n > 0 && (long)n * (long)this.aba(hsc2) <= (long)this.ydr() && ijx.aab(hsc2, this.nbk()) == 0;
        }
        float f = hsc2.mid();
        int n = (int)this.apgu.pvh().oub();
        return this.nbk().aofz.bca(Float.toString(f * (float)n));
    }

    static int aaa(hrv hrv2, SFGuiManagerDarkfall sFGuiManagerDarkfall) {
        int n = SFSlayerConfig.getSlayerBuyKind(hrv2.aobs.Type);
        SFSlayerConfig sFSlayerConfig = SFGamelogicInfo.yrl();
        if (sFSlayerConfig == null || n == -1) {
            return 0;
        }
        return sFSlayerConfig.getPointCost(n, ijx.aaa(sFGuiManagerDarkfall, SFManagerForCharacter.cviw), ijx.aaa(sFGuiManagerDarkfall, SFManagerForCharacter.cvix), ijx.aaa(sFGuiManagerDarkfall, SFManagerForCharacter.cvja));
    }

    static int aab(hrv hrv2, SFGuiManagerDarkfall sFGuiManagerDarkfall) {
        if (SFSlayerConfig.getSlayerBuyKind(hrv2.aobs.Type) != 5) {
            return 0;
        }
        SFSlayerConfig sFSlayerConfig = SFGamelogicInfo.yrl();
        if (sFSlayerConfig == null) {
            return 0;
        }
        int n = sFSlayerConfig.getTalismanSlotLevel(ijx.aaa(sFGuiManagerDarkfall, SFManagerForCharacter.cvja));
        int n2 = sFSlayerConfig.getLevelForXp(ijx.aaa(sFGuiManagerDarkfall, SFManagerForCharacter.cvip));
        return n2 < n ? n : 0;
    }

    static SFFactionQuartermasterEntry abk(SFGuiManagerDarkfall sFGuiManagerDarkfall) {
        if (sFGuiManagerDarkfall == null || sFGuiManagerDarkfall.aofx == null || !SFGamelogicInfo.yro().isEnabled()) {
            return null;
        }
        SFGUID sFGUID = sFGuiManagerDarkfall.aofx.ylm();
        if (sFGUID == null) {
            return null;
        }
        SFFactionQuartermasterEntry sFFactionQuartermasterEntry = SFGamelogicInfo.yro().entryForObject(sFGUID.getObjectSpaceGUID(), sFGUID.getObjectGUID());
        String string = null;
        if (sFFactionQuartermasterEntry == null) {
            string = chu.bvh(sFGUID);
            sFFactionQuartermasterEntry = SFGamelogicInfo.yro().entryForVendor(string);
        }
        if (!ctnr) {
            ctnr = true;
            nhv.aav(2, "SFComponentInteractionBuy", "vendor interaction manager " + String.valueOf(sFGUID) + " name '" + string + "'" + (String)(sFFactionQuartermasterEntry == null ? " (not a quartermaster)" : " = quartermaster " + sFFactionQuartermasterEntry.Template));
        }
        return sFFactionQuartermasterEntry;
    }

    static SFFactionQuartermasterStockRow aac(hrv hrv2, SFGuiManagerDarkfall sFGuiManagerDarkfall) {
        SFFactionQuartermasterEntry sFFactionQuartermasterEntry = ijx.abk(sFGuiManagerDarkfall);
        if (sFFactionQuartermasterEntry == null || hrv2 == null || hrv2.aobs == null) {
            return null;
        }
        return SFGamelogicInfo.yro().rowFor(sFFactionQuartermasterEntry, hrv2.aobs.Type, ijx.abb(hrv2));
    }

    static String abb(hrv hrv2) {
        cfh cfh2 = hrv2 == null ? null : hrv2.mif();
        String string = cfh2 instanceof cen ? ((cen)cfh2).wml() : null;
        return string == null || string.trim().length() == 0 ? null : string;
    }

    static boolean aaa(hry hry2, hrv hrv2) {
        if (hry2 == null || hrv2 == null || hrv2.aobs == null) {
            return false;
        }
        return riu.aaa(hry2 instanceof rzt ? ((rzt)hry2).ctnx.aobr : null, hry2.Type, hrv2.aobr, hrv2.aobs.Type, ijx.abb(hrv2));
    }

    static boolean aab(SFFactionQuartermasterStockRow sFFactionQuartermasterStockRow) {
        return sFFactionQuartermasterStockRow != null && sFFactionQuartermasterStockRow.Skin != null && SFResourceConstants.fdn(sFFactionQuartermasterStockRow.ResourceType) && res.aaa(true, rcq.cgq(sFFactionQuartermasterStockRow.Skin), sFFactionQuartermasterStockRow.Skin) != null;
    }

    static boolean aaa(SFFactionQuartermasterEntry sFFactionQuartermasterEntry, SFGuiManagerDarkfall sFGuiManagerDarkfall) {
        if (sFFactionQuartermasterEntry == null || sFGuiManagerDarkfall == null || sFGuiManagerDarkfall.aofz == null) {
            return false;
        }
        int n = ijx.aaa(sFGuiManagerDarkfall, SFManagerForCharacter.cvit);
        now now2 = sFGuiManagerDarkfall.aofz.auoo.btz(SFManagerForCharacter.cviu.auuh);
        boolean bl = now2 instanceof npu && ((npu)now2).sse();
        return n != sFFactionQuartermasterEntry.Alliance || !bl;
    }

    public static int aaa(SFGuiManagerDarkfall sFGuiManagerDarkfall, jlv jlv2) {
        now now2 = sFGuiManagerDarkfall.aofz.auoo.btz(jlv2.auuh);
        return now2 instanceof nra ? ((nra)now2).sti() : 0;
    }

    static String afz(long l) {
        return String.format(Locale.US, "%,d", l);
    }

    void ydq() {
        Collection collection;
        if (ijx.abk(this.nbk()) != null) {
            this.ctnk.bew(true);
            this.ctnl.bew(false);
            SFFactionQuartermasterEntry sFFactionQuartermasterEntry = ijx.abk(this.nbk());
            if (ijx.aaa(sFFactionQuartermasterEntry, this.nbk())) {
                this.aaa(this.nbj().awwb, 10, 4, Math.max(150, this.aqpa.ovt() - 20), 32);
                this.ctnl.bdx(ijx.aaa(sFFactionQuartermasterEntry));
                if (this.ctnq != null) {
                    this.ctnq.bew(true);
                }
                if (this.apgu != null) {
                    this.apgu.bew(true);
                }
                this.aqpb.bew(true);
                return;
            }
            int n = this.ctnq != null ? this.ctnq.ovn() : this.aqpb.ovn();
            this.aaa(this.nbj().awwb, 10, 4, Math.max(150, n - 16), 32);
            this.aqpb.bew(false);
            this.ctnl.bdx(nfb.cygz.aad(new nly(ijx.afz(ijx.aaa(this.nbk(), SFManagerForCharacter.cvir))), new nly(Integer.toString(ijx.aaa(this.nbk(), SFManagerForCharacter.cvis)))).fjh());
            if (this.ctnq != null) {
                this.ctnq.bew(false);
            }
            if (this.apgu != null) {
                this.apgu.bew(false);
            }
            return;
        }
        this.aaa(this.nbj().awwn, 38, 12, 150, 16);
        this.aqpb.bew(false);
        boolean bl = false;
        htr htr2 = this.nbk().aofx.okf();
        Collection collection2 = collection = htr2 == null ? null : htr2.mmo();
        if (collection != null) {
            for (hrv hrv2 : collection) {
                if (!(hrv2 instanceof hsc) || !SFSlayerConfig.isSoldForPoints(hrv2.aobs.Type)) continue;
                bl = true;
                break;
            }
        }
        this.ctnk.bew(!bl);
        this.ctnl.bew(!bl);
        if (this.ctnq != null) {
            this.ctnq.bew(bl);
        }
        if (this.apgu != null) {
            this.apgu.bew(bl);
        }
        if (bl) {
            this.ctnl.bdx(ijx.afz(this.ydr()));
        }
    }

    private void aaa(kwy kwy2, int n, int n2, int n3, int n4) {
        if (this.ctnl.pqp() == kwy2) {
            this.ctnl.aaj(n, n2, n3, n4);
            return;
        }
        String string = this.ctnl.pqo();
        this.ctnl.aab(kwy2);
        this.ctnl.bdx("");
        this.ctnl.aaj(n, n2, n3, n4);
        this.ctnl.bdx(string);
    }

    private static String aaa(SFFactionQuartermasterEntry sFFactionQuartermasterEntry) {
        SFRaceAlliance sFRaceAlliance = SFRaceAlliance.getRaceAllianceFromOrdinal(sFFactionQuartermasterEntry.Alliance);
        return nfb.cyhb.aad(sFRaceAlliance == null ? new nly("") : sFRaceAlliance.getDisplayUtterance()).fjh();
    }

    private int ydr() {
        now now2 = this.nbk().aofz.auoo.btz(SFManagerForCharacter.cviq.auuh);
        return now2 instanceof nra ? ((nra)now2).sti() : 0;
    }

    void nbn() {
        this.aqpq.slr();
        int[] nArray = new int[]{SFResourceConstants.ugv, SFResourceConstants.ugi, SFResourceConstants.ugd, SFResourceConstants.ugg, SFResourceConstants.ugf, SFResourceConstants.ugh, SFResourceConstants.ugm, SFResourceConstants.ugt, SFResourceConstants.ugu, SFResourceConstants.uge, SFResourceConstants.ugn, SFResourceConstants.ugj, SFResourceConstants.ujp, SFResourceConstants.ujb, SFResourceConstants.uka, SFResourceConstants.ukc, SFResourceConstants.urt, SFResourceConstants.ula, SFResourceConstants.ulb, SFResourceConstants.urk, SFResourceConstants.uli, SFResourceConstants.ukq, SFResourceConstants.ukr, SFResourceConstants.vao, SFResourceConstants.ukz, SFResourceConstants.ukz, SFResourceConstants.utb, SFResourceConstants.vak, SFResourceConstants.ugy, SFResourceConstants.vap, SFResourceConstants.vay, SFResourceConstants.ulc};
        SFListItemTree sFListItemTree = SFGamelogicInfo.sby();
        int n = 0;
        for (int i = 0; i < nArray.length; ++i) {
            ngx ngx2 = sFListItemTree.dxj(nArray[i]);
            hry hry2 = hry.cxk(ngx2.getType());
            n += this.aaa(this.aqpq, sFListItemTree, hry2, null);
        }
        for (String string : ctns) {
            int n2 = sFListItemTree.arm(string);
            if (n2 <= 0) {
                nhv.aav(5, "SFComponentInteractionBuy", "refreshSkillTree() '" + string + "' is not in the resource tree - its items cannot be bought.");
                continue;
            }
            n += this.aaa(this.aqpq, sFListItemTree, hry.cxk(n2), null);
        }
        this.aqpq.aaa((Object)null, hry.aoci, true);
        this.aqpo.asze.pwj();
        this.ydq();
    }

    private int aaa(nky nky2, SFListItemTree sFListItemTree, hry hry2, hry hry3) {
        if (hry2.miv() == null) {
            if (this.aqoy.isEmpty()) {
                // empty if block
            }
            int n = 0;
            if (this.aqoy.contains(hry2)) {
                nky2.aaa((Object)hry2, (Object)hry3, null);
                ++n;
            }
            for (rzt rzt2 : this.ctnp) {
                if (rzt2.Type != hry2.Type || nky2.abz(rzt2)) continue;
                nky2.aaa((Object)rzt2, (Object)hry3, null);
                ++n;
            }
            return n;
        }
        nky2.aaa((Object)hry2, (Object)hry3, null);
        int n = 0;
        for (hry hry4 = (hry)hry2.miv(); hry4 != null; hry4 = (hry)hry4.miw()) {
            n += this.aaa(nky2, sFListItemTree, hry4, hry2);
        }
        if (n == 0) {
            nky2.acc(hry2);
        }
        return n;
    }

    private void bal(boolean bl) {
        this.nbk().aofx.okf().mma().aaa(bl, this.aqpg);
        this.aqpo.ouz().aaa(bl, this.aqpj);
        this.aqpo.prj().aaa(bl, this.aqpk);
        this.aqpo.bavg.pbq().aaa(bl, this.aqpi);
        this.aqpn.pvk().ouf().otk().aaa(bl, this.aqpl);
        this.nbk().aofz.aumq.mma().aaa(bl, this.aqpm);
        this.aqos.sqw().aaa(bl, this.aqph);
        if (this.ctnh != null) {
            this.ctnh.sqw().aaa(bl, this.ctnn);
        }
        if (this.ctni != null) {
            this.ctni.sqw().aaa(bl, this.ctnn);
        }
        for (now now2 : this.ctnj) {
            if (now2 == null) continue;
            now2.sqw().aaa(bl, this.ctno);
        }
    }
}

