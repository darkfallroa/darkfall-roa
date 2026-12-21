// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.List;
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.darkfall.SFGuiManagerDarkfall;
import spenefett.gui.framework.SFComponent;
import spenefett.gui.framework.components.SFComponentBorder;
import spenefett.gui.framework.components.SFComponentText;
import spenefett.gui.framework.components.SFComponentText$ALIGNMENT_X;
import spenefett.gui.framework.components.SFComponentText$ALIGNMENT_Y;
import spenefett.gui.framework.components.controls.SFControlButton$Mode;
import spenefett.input.framework.winmsg.SFKeyModifier;
import spenefett.util.SFCursor;
import spenefett.util.SFPersistence;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class ktr
extends kay
implements ndu {
    private static final double cwxn = 30000.0;
    private double badr = 30000.0;
    private String bads = "";
    private final ndk badt = new kts(this);
    SFGuiDarkfall amkp;
    private boolean eri = false;
    kxb atoh;
    private kay cwxo;
    private int cwxp = -1;
    private int cwxq = -1;
    private ldp cwxr;
    private ldp cwxs;
    private SFComponentText cwxt;
    private SFComponentText cwxu;
    private ldp badu;
    nfo arpq;
    private SFPoint badv;
    public kay cwxv;
    public kay cwxw;
    public kay cwxx;
    public kay cwxy;
    public kay cwxz;
    private static final int cwya = 12;
    private static final int cwyb = 16;
    private static final int cwyc = 5;
    private static final int cwyd = 18;
    private kvo cwye;
    private lft cwyf;
    private int cwyg;
    private boolean cwyh;
    private static final float cwyi = 15.2f;
    private static final float cwyj = 2.0f;
    boolean badw = false;
    double agdz = 0.0;
    private ndk aqjx = new ktz(this);
    private final ndn cwyk = new sls(this);

    boolean aak(List list, String string) {
        if (list == null || list.isEmpty()) {
            return false;
        }
        this.amkp.aaa(null, list, new kdu(this.amkp.axbn, string));
        return true;
    }

    static List aae(SFGuiDarkfall sFGuiDarkfall, String string) {
        ArrayList<kdu> arrayList = new ArrayList<kdu>();
        kdv kdv2 = sFGuiDarkfall.cfuh;
        kdv kdv3 = sFGuiDarkfall.cfun;
        kdv kdv4 = sFGuiDarkfall.axbt;
        if ("OverlaysTileRating".equals(string)) {
            arrayList.add(new kdu(kdv2, nfb.clsh.fjh()));
            arrayList.add(new kdu(sFGuiDarkfall.axbi, nfb.clte.fjh()));
            arrayList.add(new kdu(sFGuiDarkfall.axbg, nfb.cltf.fjh()));
            arrayList.add(new kdu(sFGuiDarkfall.axbh, nfb.cltg.fjh()));
            arrayList.add(new kdu(kdv4, " "));
            arrayList.add(new kdu(kdv2, nfb.clsi.fjh()));
            arrayList.add(new kdu(sFGuiDarkfall.axbi, nfb.cltn.fjh()));
            arrayList.add(new kdu(sFGuiDarkfall.axbg, nfb.clto.fjh()));
            arrayList.add(new kdu(sFGuiDarkfall.axbh, nfb.cltp.fjh()));
            arrayList.add(new kdu(kdv3, nfb.cxrc.fjh()));
        } else if ("OverlaysClanRegions".equals(string)) {
            arrayList.add(new kdu(kdv2, nfb.cxqy.fjh()));
            arrayList.add(new kdu(kdv3, nfb.cxsr.fjh()));
            arrayList.add(new kdu(kdv4, " "));
            arrayList.add(new kdu(kdv2, nfb.cxqx.fjh()));
            arrayList.add(new kdu(kdv3, nfb.cxrh.fjh()));
        } else {
            if ("MarkersSpawnVeryEasy".equals(string) || "MarkersSpawnEasy".equals(string) || "MarkersSpawnMedium".equals(string) || "MarkersSpawnHard".equals(string) || "MarkersSpawnVeryHard".equals(string) || "MarkersSpawnBoss".equals(string) || "MarkersSpawnChampion".equals(string) || "MarkersSpawnDungeon".equals(string)) {
                nmc nmc2 = nfb.cxrs;
                if ("MarkersSpawnBoss".equals(string)) {
                    nmc2 = nfb.cxrt;
                } else if ("MarkersSpawnChampion".equals(string)) {
                    nmc2 = nfb.cxru;
                } else if ("MarkersSpawnDungeon".equals(string)) {
                    nmc2 = nfb.cxrv;
                }
                arrayList.add(new kdu(kdv3, ((nlg)nmc2).fjh()));
                arrayList.add(new kdu(kdv4, " "));
                arrayList.add(new kdu(sFGuiDarkfall.cfum, nfb.cxrw.fjh()));
                return arrayList;
            }
            if ("MarkersDungeons".equals(string)) {
                arrayList.add(new kdu(kdv3, nfb.cxrx.fjh()));
                return arrayList;
            }
            if ("MarkersNpcCity".equals(string)) {
                arrayList.add(new kdu(kdv3, nfb.cxry.fjh()));
                return arrayList;
            }
            if ("MarkersFactionPlayerCity".equals(string)) {
                arrayList.add(new kdu(kdv3, nfb.cxrz.fjh()));
                arrayList.add(new kdu(sFGuiDarkfall.cwfg, nfb.cxrd.fjh()));
                arrayList.add(new kdu(sFGuiDarkfall.cwfh, nfb.cxre.fjh()));
                arrayList.add(new kdu(sFGuiDarkfall.cwfi, nfb.cxrf.fjh()));
                arrayList.add(new kdu(kdv4, " "));
                arrayList.add(new kdu(sFGuiDarkfall.cfum, nfb.cxsa.fjh()));
                return arrayList;
            }
            if ("MarkersPlayerCity".equals(string)) {
                arrayList.add(new kdu(kdv3, nfb.cxsb.fjh()));
                return arrayList;
            }
            if ("MarkersChaosstone".equals(string)) {
                arrayList.add(new kdu(kdv3, nfb.cxsc.fjh()));
                arrayList.add(new kdu(kdv4, " "));
                arrayList.add(new kdu(sFGuiDarkfall.cfum, nfb.cxsd.fjh()));
                return arrayList;
            }
            if ("MarkersControlPoints".equals(string)) {
                arrayList.add(new kdu(kdv3, nfb.cxse.fjh()));
                return arrayList;
            }
            if ("MarkersKeyChests".equals(string)) {
                arrayList.add(new kdu(kdv3, nfb.cxsf.fjh()));
                return arrayList;
            }
            if ("MarkersWildernessBanks".equals(string)) {
                arrayList.add(new kdu(kdv3, nfb.cxsg.fjh()));
                return arrayList;
            }
            if ("AdvancedCoordinates".equals(string)) {
                arrayList.add(new kdu(kdv3, nfb.cxsh.fjh()));
                arrayList.add(new kdu(kdv4, " "));
                arrayList.add(new kdu(sFGuiDarkfall.cfum, nfb.cxsi.fjh()));
                return arrayList;
            }
            if ("OverlaysPolitical".equals(string)) {
                arrayList.add(new kdu(kdv2, nfb.cxqz.fjh()));
                arrayList.add(new kdu(kdv3, nfb.cxri.fjh()));
                arrayList.add(new kdu(kdv4, " "));
                arrayList.add(new kdu(kdv2, nfb.cxra.fjh()));
                arrayList.add(new kdu(sFGuiDarkfall.cwfg, nfb.cxrd.fjh()));
                arrayList.add(new kdu(sFGuiDarkfall.cwfh, nfb.cxre.fjh()));
                arrayList.add(new kdu(sFGuiDarkfall.cwfi, nfb.cxrf.fjh()));
                arrayList.add(new kdu(kdv4, " "));
                arrayList.add(new kdu(kdv2, nfb.cxrb.fjh()));
                arrayList.add(new kdu(kdv3, nfb.cxrg.fjh()));
                arrayList.add(new kdu(kdv3, nfb.cxrj.fjh()));
            } else {
                return arrayList;
            }
        }
        arrayList.add(new kdu(kdv4, " "));
        arrayList.add(new kdu(sFGuiDarkfall.cfum, nfb.cxrr.fjh()));
        return arrayList;
    }

    private kwy yqc() {
        return new kxa(this.amkp.awtk.awit, sjj.cwby, SFComponentText$ALIGNMENT_X.LEFT, SFComponentText$ALIGNMENT_Y.MIDDLE);
    }

    private kwy aaa(SFComponentText$ALIGNMENT_X sFComponentText$ALIGNMENT_X) {
        jze cfr_ignored_0 = this.amkp.awtk;
        return new kxa(this.amkp.awtk.awin, jze.awkw, sFComponentText$ALIGNMENT_X, SFComponentText$ALIGNMENT_Y.MIDDLE);
    }

    private kay crp(String string) {
        kay kay2 = new kay(this.amkp, null, SFPoint.ZERO, new SFSize(10, 10));
        kay2.bew(true);
        return kay2;
    }

    public void fro(int n) {
        if (n == this.cwyg || this.cwxo == null) {
            return;
        }
        this.cwyg = n;
        this.cwxo.aak(new SFSize(n, 28));
        if (this.cwye != null) {
            this.cwye.ous();
        }
        this.cwye = new kvo((kbr)this.amkp, null, SFPoint.ZERO, null, new nkh(n, 28, "gui/background/filter_background.dds", true, true));
        this.cwxo.aal(this.cwye);
        this.cwye.ovy();
        this.atoh.aak(new SFSize(Math.max(40, n - 40), 28));
        this.cwyf.ahl(n - 24, 4);
    }

    public kay aay(String string, int n, int n2) {
        kay kay2 = this.crp(string);
        this.aac(kay2, n, n2);
        kay2.bew(false);
        return kay2;
    }

    public void aac(kay kay2, int n, int n2) {
        kay2.aak(new SFSize(n, n2));
        kvo kvo2 = new kvo((kbr)this.amkp, null, SFPoint.ZERO, new SFSize(n, n2), this.amkp.awtk.awmg);
        qyi.aaa(kvo2, n, n2);
        kay2.aal(kvo2);
        kvo2.ovy();
        SFComponentBorder sFComponentBorder = new SFComponentBorder(this.amkp, null, SFPoint.ZERO, new SFSize(n, n2), this.amkp.axcr);
        kay2.aal(sFComponentBorder);
        sFComponentBorder.ovy();
        kvo2.ovy();
    }

    private SFComponentText aaa(kay kay2, int n, int n2, nlg nlg2) {
        SFComponentText sFComponentText = new SFComponentText(this.amkp, null, new SFPoint(12, n), new SFSize(n2 - 24, 18), this.yqc(), nlg2.fjh());
        kay2.aal(sFComponentText);
        return sFComponentText;
    }

    private void aaa(kay kay2, int n, int n2, int n3, String string) {
        this.aaa(kay2, n, n2, n3, string, null);
    }

    public void aaa(kay kay2, int n, int n2, int n3, String string, String string2) {
        hon hon2 = this.amkp.anvb.mcx();
        nqk nqk2 = hon2.ayz(string);
        kua kua2 = new kua(this, this.amkp, null, new SFPoint(n, n2), new SFSize(n3, 16), this.amkp.awys, string2 != null ? string2 : hon2.aza(string), nqk2);
        kua2.aal(ktr.aae(this.amkp, string), hon2.aza(string));
        kua2.pti().aaa(true, new ktt(this, kua2));
        kay2.aal(kua2);
    }

    private void aab(kay kay2, int n, int n2, int n3, String string) {
        hon hon2 = this.amkp.anvb.mcx();
        npu npu2 = (npu)hon2.btz(string);
        if (npu2 == null) {
            return;
        }
        slt slt2 = new slt(this, this.amkp, null, new SFPoint(n, n2), new SFSize(n3, 16), npu2, hon2.aza(string), string);
        slt2.pti().aaa(true, new ktu(this, npu2));
        kay2.aal(slt2);
    }

    public ktr(SFGuiDarkfall sFGuiDarkfall, SFSize sFSize, SFPoint sFPoint, SFSize sFSize2, nfo nfo2) {
        super(sFGuiDarkfall, null, sFPoint, new SFSize(1, 1));
        this.amkp = sFGuiDarkfall;
        this.arpq = nfo2;
        this.badv = SFPoint.ZERO;
        SFSize sFSize3 = new SFSize(240, 28);
        ktv ktv2 = new ktv(this, this.amkp, null, SFPoint.ZERO, sFSize3);
        this.cwxo = ktv2;
        String[] stringArray = new nkh(sFSize3.W, sFSize3.H, "gui/background/filter_background.dds", true, true);
        String[] stringArray2 = new kvo((kbr)this.amkp, null, SFPoint.ZERO, null, (nkh)stringArray);
        ktv2.aal((SFComponent)stringArray2);
        this.cwye = stringArray2;
        this.cwyg = sFSize3.W;
        this.atoh = new kxb(this.amkp, null, new SFPoint(5, 6), new SFSize(200, 28), this.amkp.awze, 50, 200);
        ktv2.aal(this.atoh);
        this.atoh.barz.mvk().aaa(true, new ktw(this));
        lft lft2 = new lft((kbr)this.amkp, null, new SFPoint(sFSize3.W - 24, 4), null, SFControlButton$Mode.Click, sFGuiDarkfall.awyr, sFGuiDarkfall.awtk.awpy);
        lft2.pti().aaa(true, new ktx(this));
        ktv2.aal(lft2);
        this.cwyf = lft2;
        int n = 240;
        this.cwxv = this.crp("Map Monsters Panel");
        int n2 = 12;
        this.aaa(this.cwxv, n2, 240, nfb.brry);
        this.cwxv.aal(new SFComponentText(sFGuiDarkfall, null, new SFPoint(12, n2 += 23), new SFSize(14, 25), this.aaa(SFComponentText$ALIGNMENT_X.LEFT), "0"));
        this.badu = new ldp(this.amkp, null, new SFPoint(30, n2), new SFSize(158, 25), this.amkp.axca, 0.0, 60000.0, false, 30000.0, 100.0, this.badt);
        this.cwxv.aal(this.badu);
        this.cwxv.aal(new SFComponentText(sFGuiDarkfall, null, new SFPoint(192, n2), new SFSize(36, 25), this.aaa(SFComponentText$ALIGNMENT_X.RIGHT), nfb.brrz.fjh()));
        this.cwxv.aal(new slr(sFGuiDarkfall, null, new SFPoint(12, n2 += 32), 216, false));
        this.aaa(this.cwxv, n2 += 8, 240, nfb.brrv);
        n2 += 23;
        for (String object : stringArray = new String[]{"MarkersSpawnVeryEasy", "MarkersSpawnEasy", "MarkersSpawnMedium", "MarkersSpawnHard", "MarkersSpawnVeryHard", "MarkersSpawnBoss", "MarkersSpawnChampion", "MarkersSpawnDungeon"}) {
            this.aaa(this.cwxv, 12, n2, 216, object);
            n2 += 21;
        }
        this.aac(this.cwxv, 240, n2 - 5 + 12);
        n = 200;
        this.cwxw = this.crp("Map Structures Panel");
        n2 = 12;
        for (String string : stringArray = new String[]{"MarkersDungeons", "MarkersNpcCity", "MarkersFactionPlayerCity", "MarkersPlayerCity", "MarkersChaosstone", "MarkersControlPoints", "MarkersKeyChests", "MarkersWildernessBanks"}) {
            this.aaa(this.cwxw, 12, n2, 176, string);
            n2 += 21;
        }
        this.aac(this.cwxw, 200, n2 - 5 + 12);
        n = 200;
        this.cwxx = this.crp("Map Overlays Panel");
        n2 = 12;
        for (String string : stringArray = new String[]{"OverlaysTileRating", "OverlaysClanRegions", "OverlaysPolitical", "OverlaysRoads"}) {
            this.aab(this.cwxx, 12, n2, 176, string);
            n2 += 21;
        }
        this.aac(this.cwxx, 200, n2 - 5 + 12);
        n = 290;
        n2 = Math.max(1, sFGuiDarkfall.ante.yoh());
        this.cwxy = this.crp("Map Double Click Panel");
        int n3 = 12;
        this.aaa(this.cwxy, n3, 290, nfb.cxua);
        n3 += 23;
        for (int i = 0; i < 2; ++i) {
            int n4 = i == 0 ? 1 : 0;
            this.cwxy.aal(new SFComponentText(sFGuiDarkfall, null, new SFPoint(12, n3), new SFSize(84, 22), this.aaa(SFComponentText$ALIGNMENT_X.LEFT), (n4 != 0 ? nfb.cxuj : nfb.cxuk).fjh()));
            ldp ldp2 = new ldp(this.amkp, null, new SFPoint(98, n3), new SFSize(130, 22), this.amkp.axca, 0.0, n2 - 1, false, 0.0, 1.0, new kty(this, n4 != 0));
            this.cwxy.aal(ldp2);
            SFComponentText sFComponentText = new SFComponentText(sFGuiDarkfall, null, new SFPoint(234, n3), new SFSize(44, 22), this.aaa(SFComponentText$ALIGNMENT_X.RIGHT), "");
            this.cwxy.aal(sFComponentText);
            if (n4) {
                this.cwxr = ldp2;
                this.cwxt = sFComponentText;
            } else {
                this.cwxs = ldp2;
                this.cwxu = sFComponentText;
            }
            n3 += 27;
        }
        this.aac(this.cwxy, 290, n3 - 5 + 12);
        this.yqg();
        String string = sFGuiDarkfall.anvb.mcx().aza("AdvancedCoordinates");
        n2 = sFGuiDarkfall.aaa((kbp)sFGuiDarkfall.awtk.awit, (String)string).W + 44;
        n3 = 24;
        this.cwxz = this.crp("Map Advanced Coordinates");
        this.aab(this.cwxz, 9, 4, n2 - 14, "AdvancedCoordinates");
        this.aac(this.cwxz, n2, 24);
        this.cwxz.bew(false);
        this.bew(true);
    }

    public kay yqd() {
        return this.cwxo;
    }

    public int yqe() {
        int n = Math.max(1, this.amkp.ante.yoh());
        return this.cwxp >= 0 ? Math.min(this.cwxp, n - 1) : this.amkp.ante.bhe(15.2f);
    }

    public int yqf() {
        int n = Math.max(1, this.amkp.ante.yoh());
        return this.cwxq >= 0 ? Math.min(this.cwxq, n - 1) : this.amkp.ante.bhe(2.0f);
    }

    private void yqg() {
        if (this.cwxr == null) {
            return;
        }
        this.cwyh = true;
        this.cwxr.aht(this.yqe());
        this.cwxs.aht(this.yqf());
        this.cwyh = false;
        this.cwxt.bdx(this.amkp.ante.fqu(this.yqe()));
        this.cwxu.bdx(this.amkp.ante.fqu(this.yqf()));
    }

    void cao(boolean bl) {
        if (this.cwyh) {
            return;
        }
        if (bl) {
            this.cwxp = Math.round((float)this.cwxr.puv());
        } else {
            this.cwxq = Math.round((float)this.cwxs.puv());
        }
        this.yqg();
    }

    @Override
    public void cnd() {
        super.cnd();
        this.bge(true);
        this.arpq.say();
    }

    @Override
    public boolean persistentPersist(SFPersistence sFPersistence) {
        String string;
        double d;
        boolean bl = false;
        if (sFPersistence.isReading()) {
            d = sFPersistence.persist("MonsterLocationRange", -1.0);
            if (d < 0.0) {
                double d2 = sFPersistence.persist("MapDistanceSlider", 0.0);
                d = d2 > 0.0 ? d2 : 30000.0;
            }
        } else {
            d = sFPersistence.persist("MonsterLocationRange", this.badr);
        }
        bl |= d != this.badr;
        this.badr = d;
        int n = sFPersistence.persist("DoubleClickZoomIn", this.cwxp);
        int n2 = sFPersistence.persist("DoubleClickZoomOut", this.cwxq);
        if (sFPersistence.isReading() && (n != this.cwxp || n2 != this.cwxq)) {
            this.cwxp = n;
            this.cwxq = n2;
            this.yqg();
        }
        boolean bl2 = !(string = sFPersistence.persist("MapTextFilter", this.bads)).equals(this.bads);
        this.bads = string;
        if ((bl |= bl2) && sFPersistence.isReading()) {
            this.badu.aht(this.badr);
            this.atoh.barz.bao(this.bads);
        }
        return bl;
    }

    protected final SFGuiDarkfall pmw() {
        return this.amkp;
    }

    protected final SFGuiManagerDarkfall pmx() {
        return this.pmw().mfz();
    }

    @Override
    public SFCursor mpq() {
        if (this.atoh.own()) {
            return this.amkp.axlb;
        }
        return super.mpq();
    }

    @Override
    public void cne() {
        super.cne();
        this.bge(false);
    }

    public void pmy() {
        SFSize sFSize = this.ovj().ovl();
        this.badv = new SFPoint(sFSize.W - 265, 0);
        this.abk(this.badv);
        if (this.eri) {
            this.ddx(this.ovj().ovu());
        }
    }

    public String nig() {
        return this.atoh.barz.mvl();
    }

    public void crq(String string) {
        this.atoh.barz.bao(string == null ? "" : string);
    }

    public double nih() {
        return this.badu.puv();
    }

    public nfo nif() {
        return this.arpq;
    }

    public boolean bii() {
        return this.eri;
    }

    void pmz() {
        this.arpq.say();
        this.badr = this.badu.puv();
    }

    public void mfj() {
        this.eri = !this.eri;
        this.bew(!this.eri);
        if (this.eri) {
            this.ovj().aar(null);
            this.ddx(this.ovj().ovu());
        }
    }

    void cap(boolean bl) {
        this.atoh.aaa(bl, this.cwyk, 27, SFKeyModifier.SetOfNone);
        this.atoh.aaa(bl, this.cwyk, 13, SFKeyModifier.SetOfNone);
    }

    void yqh() {
        if (this.ovj() != null) {
            this.ovj().owt();
        }
    }

    void pna() {
        this.bads = this.atoh.barz.mvl();
        this.agdz = this.amkp.axkj.ryj();
        this.badw = true;
    }

    private void dhf(int n) {
    }

    private void bge(boolean bl) {
        this.amkp.axkj.rym().aaa(bl, this.aqjx);
    }
}

