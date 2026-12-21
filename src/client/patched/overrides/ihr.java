// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import spenefett.gui.darkfall.SFCraftingQuestIndicator;
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.darkfall.SFGuiItemClass;
import spenefett.gui.darkfall.SFGuiManagerDarkfall;
import spenefett.gui.darkfall.managers.HotbarEntry;
import spenefett.gui.framework.SFComponent;
import spenefett.gui.framework.components.SFComponentText;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFDimension;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class ihr
extends kay
implements jzv {
    public static final SFSize aqhp = new SFSize(16, 16);
    public static final SFSize aqhq = new SFSize(32, 32);
    private static final int ctiz = 2;
    private static final int ctja = 3;
    protected kvo aqhr;
    protected kvo aqhs;
    protected kvo aqht;
    protected kcc aqhu;
    protected sex csfs;
    protected kvo aqhv;
    protected SFSize aqhw;
    private jus aqhx;
    private List aqhy = new ArrayList();
    private List aqhz = new ArrayList();
    private lmr alpx;
    private int aqia;
    private int aqib;
    protected SFSize aqic = aqhp;
    protected SFSize aqid = aqhq;
    protected sdf ctjb;
    private SFGuiItemClass ctjc;
    int ctjd = -1;
    private boolean aqie = true;
    private List aqif = new ArrayList();
    private final ndk aqig = new ihs(this);
    private final ndk aqih = new iht(this);
    private final ndk aqii = new ihu(this);
    private boolean Initialized;

    public ihr(SFGuiDarkfall sFGuiDarkfall, String string, SFPoint sFPoint, int n, int n2, boolean bl, boolean bl2) {
        this(sFGuiDarkfall, string, sFPoint, n, n2, bl, aqhp, aqhq, bl2);
    }

    public ihr(SFGuiDarkfall sFGuiDarkfall, String string, SFPoint sFPoint, int n, int n2, boolean bl, SFSize sFSize, SFSize sFSize2, boolean bl2) {
        this(sFGuiDarkfall, string, sFPoint, n, n2, bl, sFSize, sFSize2, bl2, false);
    }

    public ihr(SFGuiDarkfall sFGuiDarkfall, String string, SFPoint sFPoint, int n, int n2, boolean bl, SFSize sFSize, SFSize sFSize2, boolean bl2, boolean bl3) {
        super((kbr)((Object)sFGuiDarkfall), string, sFPoint, new sex(bl3, n, n2, sFSize, sFSize2).ykh());
        int n3;
        assert (sFGuiDarkfall.annr.amrt.btyc.H == sFGuiDarkfall.annr.amru.btyc.H);
        this.aqic = sFSize;
        this.aqid = sFSize2;
        this.aqia = n;
        this.aqib = n2;
        this.aqie = bl;
        this.csfs = new sex(bl3, n, n2, sFSize, sFSize2);
        this.aqhu = new kcc(this.csfs.yki(), null);
        this.aqhw = new SFSize(n, n2);
        this.aqhx = this.mzz().ansg;
        for (n3 = 0; n3 < this.aqhu.aag(SFDimension.VERTICAL); ++n3) {
            this.aqhu.aaa(SFDimension.VERTICAL, n3, this.csfs.aau(SFDimension.VERTICAL, n3));
        }
        for (n3 = 0; n3 < this.aqhu.aag(SFDimension.HORIZONTAL); ++n3) {
            this.aqhu.aaa(SFDimension.HORIZONTAL, n3, this.csfs.aau(SFDimension.HORIZONTAL, n3));
        }
        this.aqhs = new kvo(this.axfv, null, this.abm(0, 0, sFSize.W + sFSize2.W * n, sFSize.H), this.aqy(sFSize.W + sFSize2.W * n, sFSize.H), new nkh(sFSize2.W, sFSize2.H, "gui/border/hotbar/hotbar_tile.dds"));
        this.aal(this.aqhs);
        if (bl2) {
            this.aqht = new kvo(this.axfv, null, this.abm(0, sFSize.H, sFSize.W, sFSize.H + sFSize2.H * n2), this.aqy(sFSize.W, sFSize.H + sFSize2.H * n2), sFGuiDarkfall.annr.amsc);
            this.aal(this.aqht);
        }
        for (n3 = 0; n3 < n; ++n3) {
            for (int i = 0; i < n2; ++i) {
                kvo kvo2 = new kvo(this.axfv, null, this.csfs.arp(n3, i), new SFSize(sFSize2.W, sFSize2.H), sFGuiDarkfall.annr.amsc);
                this.aal(kvo2);
            }
        }
        this.ctjb = new sdf(this.axfv, null, this.aqv(1, 1), sFSize2, 2, -2, 3);
        this.aal((SFComponent)this.ctjb);
        this.aqhv = new kvo(this.axfv, null, this.aqv(0, 1), this.aqw(0, 1), bl3 ? sFGuiDarkfall.annr.crgu : sFGuiDarkfall.annr.awhn);
        this.aal(this.aqhv);
        this.aqhv.abw(new SFColorRGBA(1.0f, 1.0f, 1.0f, 1.0f));
        for (n3 = 0; n3 < n; ++n3) {
            SFComponentText sFComponentText = new SFComponentText(this.axfv, null, this.abm(sFSize.W + (n3 * sFSize2.W + 1), 0, sFSize2.W, sFSize.H), this.aqy(sFSize2.W, sFSize.H), sFGuiDarkfall.awwd, this instanceof iia ? String.valueOf(1 + n3) : (n3 == 9 ? "0" : String.valueOf(1 + n3)));
            this.aqhy.add(sFComponentText);
            this.aal(sFComponentText);
        }
        if (bl2) {
            for (n3 = 0; n3 < n2; ++n3) {
                SFComponentText sFComponentText = new SFComponentText(this.axfv, null, this.abm(0, sFSize.H + n3 * sFSize2.H, sFSize.W, sFSize2.H), this.aqy(sFSize.W, sFSize2.H), sFGuiDarkfall.awwd, String.valueOf(n3));
                this.aqhz.add(sFComponentText);
                this.aal(sFComponentText);
            }
        }
    }

    public boolean mzx() {
        return this.aqie;
    }

    public void bby(boolean bl) {
        this.aqie = bl;
    }

    public void mzy() {
        if (this.mzx()) {
            for (kyq kyq2 : this.aqif) {
                kyq2.ous();
            }
            this.aqif = new ArrayList();
            this.mzz();
            this.alpx = SFGuiDarkfall.anuk;
            for (int i = 0; i < this.aqia; ++i) {
                for (int j = 0; j < this.aqib; ++j) {
                    SFPoint sFPoint = this.csfs.arp(i, j);
                    this.aqif.add(this.aaa(i, j, new SFPoint(sFPoint.X + 2, sFPoint.Y + this.aqic.H * 9 / 4 - this.aqic.H), new SFSize(this.aqid.W * 4 / 5, this.aqid.H / 2)));
                }
            }
        }
    }

    private kyq aaa(int n, int n2, SFPoint sFPoint, SFSize sFSize) {
        lml lml2;
        String string = "";
        if (n < lll.bdch.length && n2 < lll.bdch.length) {
            lml2 = lll.bdch[n][n2];
            lmn lmn2 = this.alpx.aaj((lmi)lml2);
            string = jjo.aaa((lmn)lmn2);
        }
        lml2 = new kyq(this.axfv, null, sFPoint, sFSize, this.mzz().awzg, String.valueOf(string));
        this.aal((SFComponent)lml2);
        return lml2;
    }

    public final int aab(SFDimension sFDimension, int n) {
        return this.csfs.aas(sFDimension, n);
    }

    public final int aac(SFDimension sFDimension, int n) {
        assert (n >= 0 && n < this.aqhw.aaf(sFDimension));
        return this.csfs.aat(sFDimension, n);
    }

    public final SFPoint aal(SFPoint sFPoint) {
        return this.csfs.arq(sFPoint.X, sFPoint.Y);
    }

    public final SFPoint aam(SFPoint sFPoint) {
        return this.csfs.arp(sFPoint.X, sFPoint.Y);
    }

    public final boolean ycq() {
        return this.csfs.cvcc;
    }

    protected final SFPoint aqv(int n, int n2) {
        return this.aqhu.ahr(this.csfs.arr(n, n2), this.csfs.ars(n, n2));
    }

    protected final SFSize aqw(int n, int n2) {
        return this.aqhu.ahq(this.csfs.arr(n, n2), this.csfs.ars(n, n2));
    }

    protected final SFComponent aqx(int n, int n2) {
        return this.aqhu.ahp(this.csfs.arr(n, n2), this.csfs.ars(n, n2));
    }

    protected final void aae(int n, int n2, SFComponent sFComponent) {
        this.aqhu.aaa(this.csfs.arr(n, n2), this.csfs.ars(n, n2), sFComponent);
    }

    protected final SFComponent aaf(int n, int n2, SFComponent sFComponent) {
        return this.aqhu.aab(this.csfs.arr(n, n2), this.csfs.ars(n, n2), sFComponent);
    }

    protected final SFPoint abm(int n, int n2, int n3, int n4) {
        return this.csfs.abp(n, n2, n3, n4);
    }

    protected final SFSize aqy(int n, int n2) {
        return sex.aab((boolean)this.csfs.cvcc, (int)n, (int)n2);
    }

    protected void aae(int n, int n2, int n3, int n4) {
        this.naa().aogg.aah(n, n2, n3, n4);
        this.mzy();
        jup jup2 = this.mzz().ansf;
        if (jup2 != null && jup2.mfm()) {
            jup2.mfp();
        }
    }

    public boolean aaa(hjp hjp2, boolean bl) {
        assert (this.mzz().anuw.otp() == this);
        SFPoint sFPoint = this.ovk();
        SFPoint sFPoint2 = this.aal(sFPoint);
        if (sFPoint2 != null) {
            if (!bl) {
                if (hjp2 instanceof hjq) {
                    return false;
                }
                hjp2.aad(this);
                hjp2.abk(this.mzz().anuw.otq());
                this.aae(sFPoint2.Y, sFPoint2.X, hjp2.alhk, hjp2.alhl);
            }
            return true;
        }
        return false;
    }

    public boolean aab(iot iot2, boolean bl) {
        SFPoint sFPoint = this.ovk();
        SFPoint sFPoint2 = this.aal(sFPoint);
        if (sFPoint2 != null) {
            kay kay2;
            if (iot2.aric == null) {
                return false;
            }
            if (!iot2.arip.ftt()) {
                return false;
            }
            if (!this.naa().aofz.aumq.aad(iot2.aric)) {
                return false;
            }
            if (!bl) {
                HotbarEntry hotbarEntry;
                boolean bl2 = this.aag(this.aqz(sFPoint2.Y, sFPoint2.X));
                HotbarEntry hotbarEntry2 = hotbarEntry = bl2 ? this.aqz(sFPoint2.Y, sFPoint2.X) : null;
                if (hotbarEntry != null && !hotbarEntry.nyn().isEmpty()) {
                    if (!ihr.aaa(hotbarEntry, iot2.arip)) {
                        hotbarEntry.aaa(hotbarEntry.nyn().size(), iot2.aric);
                    }
                } else {
                    this.aaa(sFPoint2.Y, sFPoint2.X, iot2.aric);
                }
                this.naa().aogb.adi(iot2.arip.Type, iot2.arip instanceof hsa);
                if (bl2) {
                    this.mzz().crid.aaa(SFCraftingQuestIndicator.Indicators.HOTBAR_SLOT);
                }
                return false;
            }
            if (!(this instanceof iia)) {
                this.aqhx.mfp();
            }
            if ((kay2 = (kay)this.aaa(this.ovk(), kay.class)) != null && kay2 instanceof hjp) {
                hjp hjp2 = (hjp)kay2;
                hjp2.aaa(iot2, bl);
                iot2.ovx();
            }
            return true;
        }
        if (!bl) {
            // empty if block
        }
        return false;
    }

    protected void aaa(int n, int n2, hrv hrv2) {
        this.naa().aogg.aab(n, n2, hrv2);
    }

    protected HotbarEntry aqz(int n, int n2) {
        jjn jjn2 = this.naa().aogg.afw(n, n2);
        return jjn2 instanceof HotbarEntry ? (HotbarEntry)jjn2 : null;
    }

    protected boolean aag(HotbarEntry hotbarEntry) {
        int n = this.mzz().xuh();
        if (hotbarEntry == null || n < 0) {
            return false;
        }
        jnv jnv2 = this.naa().aogg;
        return hotbarEntry == jnv2.afw(n, jnv2.avcm.sti());
    }

    public boolean aab(SFComponent sFComponent) {
        assert (this.Initialized);
        if (sFComponent instanceof hjp) {
            return true;
        }
        return sFComponent instanceof iot;
    }

    public void mot() {
    }

    public void mou() {
    }

    public void cnd() {
        assert (!this.Initialized);
        this.Initialized = true;
        super.cnd();
        this.bal(true);
        if (!(this instanceof iia)) {
            this.ctjc = this.mzz().xug();
            this.ctjd = this.mzz().xuh();
        }
        this.nac();
        this.nad();
        this.mzy();
    }

    public void cne() {
        assert (this.Initialized);
        this.bal(false);
        super.cne();
        this.Initialized = false;
    }

    protected hrv afv(int n, int n2) {
        return this.naa().aogg.afv(n, n2);
    }

    public void lyq() {
        if (!(this instanceof iia)) {
            this.aqhx.mfp();
        }
        super.lyq();
    }

    public void lyr() {
        this.aqhx.mfp();
        super.lyr();
    }

    public void lzu() {
        assert (this.Initialized);
        SFPoint sFPoint = this.ovk();
        SFPoint sFPoint2 = this.aal(sFPoint);
        if (sFPoint2 != null) {
            hrv hrv2;
            hrv hrv3 = this.afv(sFPoint2.Y, sFPoint2.X);
            if (hrv3 instanceof hsf && hrv3.aobs instanceof hsa) {
                this.mzz();
                lmn lmn2 = SFGuiDarkfall.anuk.aaj((lmi)lll.bdcg[sFPoint2.Y]);
                String string = lmn2 == null ? null : nfb.brcd.aad(new nlg[]{lmn2.qgx()}).fjh();
                this.axfv.aaa((nkh)null, sdt.aaa((SFGuiDarkfall)this.mzz(), (hsa)((hsa)hrv3.aobs), (String)string));
                return;
            }
            LinkedList<kdu> linkedList = new LinkedList<kdu>();
            nkh nkh2 = null;
            SFGuiItemClass sFGuiItemClass = this.afx(sFPoint2.Y, sFPoint2.X);
            if (sFGuiItemClass == null) {
                linkedList.add(new kdu(this.mzz().axbn, nfb.bqur.fjh()));
                linkedList.add(new kdu(this.mzz().axbq, nfb.bqus.fjh()));
            } else {
                hrv2 = this.afv(sFPoint2.Y, sFPoint2.X);
                this.mzz().aaa(hrv2, sFGuiItemClass, linkedList);
                nkh2 = sFGuiItemClass.fja();
            }
            hrv2 = lll.bdcg[sFPoint2.Y];
            this.mzz();
            lmn lmn3 = SFGuiDarkfall.anuk.aaj((lmi)hrv2);
            if (lmn3 != null) {
                nlg nlg2 = lmn3.qgx();
                nlg nlg3 = nfb.brcd.aad(new nlg[]{nlg2});
                linkedList.add(new kdu(this.mzz().axba, nlg3.fjh()));
            }
            this.axfv.aaa(nkh2, linkedList);
            return;
        }
        LinkedList<kdu> linkedList = new LinkedList<kdu>();
        linkedList.add(new kdu(this.mzz().axba, nfb.bquq.fjh()));
        this.axfv.aaa(null, linkedList);
    }

    public void mpr() {
        if (!(this instanceof iia) || !this.ycq()) {
            this.aqhx.mfp();
        }
        super.mpr();
    }

    protected final SFGuiDarkfall mzz() {
        return (SFGuiDarkfall)((Object)this.axfv);
    }

    protected final SFGuiManagerDarkfall naa() {
        return this.mzz().mfz();
    }

    protected SFGuiItemClass afx(int n, int n2) {
        return this.naa().aogg.agj(n, n2);
    }

    public void nab() {
        this.nac();
    }

    protected void nac() {
        boolean bl = false;
        for (int i = 0; i < this.aqhw.H; ++i) {
            for (int j = 0; j < this.aqhw.W; ++j) {
                bl |= this.amj(i, j);
            }
        }
        if (bl) {
            this.mzy();
            this.ycs();
        }
    }

    protected boolean amj(int n, int n2) {
        boolean bl;
        hjp hjp2 = (hjp)this.aqx(n + 1, n2 + 1);
        SFGuiItemClass sFGuiItemClass = this.afx(n, n2);
        boolean bl2 = bl = sFGuiItemClass == null != (hjp2 == null);
        if (bl) {
            hjp2 = this.aaa(sFGuiItemClass, n, n2);
            if (hjp2 != null) {
                this.aal((SFComponent)hjp2);
            }
            this.aaf(n + 1, n2 + 1, (SFComponent)hjp2);
        }
        if (hjp2 != null) {
            hjp2.imx();
        }
        return bl;
    }

    protected hjp aaa(SFGuiItemClass sFGuiItemClass, int n, int n2) {
        return sFGuiItemClass == null ? null : new hjp(this.mzz(), null, SFPoint.ZERO, this.aqid, this.mzz().awyr, n, n2, this.aqhx);
    }

    protected void nad() {
        int n = this.naa().aogg.avcm.sti();
        this.aqhv.abk(this.aqv(0, 1 + n));
    }

    public void aag(SFGuiItemClass sFGuiItemClass) {
        this.ctjc = sFGuiItemClass;
        this.ycs();
    }

    public void fnb(int n) {
        if (this instanceof iia) {
            return;
        }
        this.ctjd = n;
        this.ycs();
    }

    public SFGuiItemClass ycr() {
        return this.ctjc;
    }

    protected void ycs() {
        SFPoint sFPoint;
        if (this.ctjb == null) {
            return;
        }
        if (this.ctjd >= 0 && this.ctjd < this.aqhw.H) {
            sFPoint = new SFPoint(this.naa().aogg.avcm.sti(), this.ctjd);
        } else {
            SFPoint sFPoint2 = sFPoint = this.ctjc == null ? null : this.aah(this.ctjc);
        }
        if (sFPoint == null) {
            this.ctjb.bzt(false);
            return;
        }
        if (this.ctjd >= 0 && this.yct()) {
            this.ctjb.bzt(false);
            return;
        }
        this.ctjb.acx(this.aqv(1 + sFPoint.Y, 1 + sFPoint.X));
        this.ctjb.bzt(true);
        this.aam((SFComponent)this.ctjb);
    }

    protected boolean yct() {
        if (this.aqhx == null || !this.aqhx.mfm()) {
            return false;
        }
        iia iia2 = this.aqhx.ors();
        return iia2 != null && iia2.ouu() && this.aag(iia2.ycv());
    }

    protected static boolean aaa(HotbarEntry hotbarEntry, SFGuiItemClass sFGuiItemClass) {
        for (SFGuiItemClass sFGuiItemClass2 : hotbarEntry.nzo()) {
            if (!ihr.aab(sFGuiItemClass2, sFGuiItemClass)) continue;
            return true;
        }
        return false;
    }

    protected SFPoint aah(SFGuiItemClass sFGuiItemClass) {
        if (sFGuiItemClass == null) {
            return null;
        }
        for (int i = 0; i < this.aqhw.H; ++i) {
            for (int j = 0; j < this.aqhw.W; ++j) {
                if (ihr.aab(this.afx(i, j), sFGuiItemClass)) {
                    return new SFPoint(j, i);
                }
                jjn jjn2 = this.naa().aogg.afw(i, j);
                if (!(jjn2 instanceof HotbarEntry)) continue;
                for (SFGuiItemClass sFGuiItemClass2 : ((HotbarEntry)jjn2).nzo()) {
                    if (!ihr.aab(sFGuiItemClass2, sFGuiItemClass)) continue;
                    return new SFPoint(j, i);
                }
            }
        }
        return null;
    }

    protected static boolean aab(SFGuiItemClass sFGuiItemClass, SFGuiItemClass sFGuiItemClass2) {
        if (sFGuiItemClass == null || sFGuiItemClass2 == null) {
            return false;
        }
        if (sFGuiItemClass.Type != sFGuiItemClass2.Type) {
            return false;
        }
        return sFGuiItemClass instanceof hry == sFGuiItemClass2 instanceof hry;
    }

    protected void bal(boolean bl) {
        this.naa().aogg.ojm().aaa(bl, (ndm)this.aqig);
        this.naa().aogg.avcm.sqw().aaa(bl, (ndm)this.aqih);
        this.naa().aogg.ojo().aaa(bl, (ndm)this.aqii);
    }
}

