// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import spenefett.gamelogic.framework.enchantment.SFEnchantmentConstants$EnchantmentSlotTypes;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants;
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.darkfall.components.SFComponentInventory;
import spenefett.gui.darkfall.managers.SFManagerForCharacter;
import spenefett.gui.framework.IViewport$ScrollbarUsage;
import spenefett.gui.framework.SFComponent;
import spenefett.gui.framework.components.SFComponentText;
import spenefett.gui.framework.components.SFComponentText$ALIGNMENT_X;
import spenefett.gui.framework.components.SFComponentText$ALIGNMENT_Y;
import spenefett.gui.framework.components.controls.SFControlButton$Mode;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFPoint;
import spenefett.util.SFRectangle;
import spenefett.util.SFSize;

public class iwr
extends SFComponentInventory {
    private final ndk cuqz = new iws(this);
    private final ndk asli = new iwt(this);
    private final ndk aslj = new iwu(this);
    private final ndk aslk = new iwv(this);
    private final ndk asll = new iww(this);
    private final ndk ckmb = new qzt(this);
    private final ndk asln = new sdj(this);
    private DecimalFormat aslo = nfe.bqt("#,###,##0");
    DecimalFormat aslp = nfe.bqt("#0.00");
    private static final int cura = 48;
    private static final int curb = 60;
    private static final int curc = 22;
    private static final int curd = 52;
    private static final int cure = 116;
    private sdm curf;
    private sdm curg;
    private SFComponentText curh;
    private final ndk curi = new sdl(this);
    private hsc aslq;
    SFGuiDarkfall anzq;
    private lev aqdc;
    private laz aqdd;
    private kvo aslr;
    private SFComponentText asls;
    private SFComponentText aslt;
    private SFComponentText aslu;
    private SFComponentText aslv;
    private SFComponentText aslw;
    private lfp aslx;
    private SFComponentText asly;
    private SFComponentText aslz;
    private SFComponentText asma;
    private SFComponentText asmb;
    SFComponentText curj;
    private SFComponentText asmc;
    private SFComponentText asmd;
    private kay curk;
    private iwx asme;
    private int asmf;
    private int curl;
    int curm;
    private SFGUID curn;
    private boolean curo;
    private List asmg = new ArrayList();
    dhn[] asmh;
    private SFSize asmi;
    double asmj = 0.0;
    iwy asml = null;
    private String curp = null;

    double yim() {
        return SFSkillConstants.bxn(this.anzq.mfz().aofz.bas());
    }

    private int yin() {
        return SFSkillConstants.bxo(this.anzq.mfz().aofz.bas());
    }

    static List ace(hsc hsc2) {
        return rnn.aaa(hsc2.aobs.Type, iwr.acf(hsc2), hsc2.adl(12544));
    }

    static int aag(hsc hsc2, int n) {
        return rnn.aaa(n, hsc2.aobs.Type, iwr.acf(hsc2), hsc2.adl(12544));
    }

    private static String acf(hsc hsc2) {
        aft aft2 = hsc2.cxr(1440);
        return aft2 != null && aft2.getEnchantmentInfo() != null ? aft2.getEnchantmentInfo().Name : null;
    }

    void yio() {
        if (this.aslq != null) {
            this.anzq.mfz().aofu.acs(this.aslq.aobr, this.curl);
        }
    }

    private void ajd(List list) {
        ljb ljb2 = new ljb(this.anzq);
        for (Integer n : list) {
            ljb2.aaa(SFSkillConstants.bwo(n), new sdk(this, n));
        }
        ljb2.pzv();
    }

    kvo aab(SFPoint sFPoint, SFSize sFSize, nkh nkh2) {
        kvo kvo2 = new kvo((kbr)this.anzq, null, sFPoint, sFSize, nkh2);
        if (nkh2 != null && nkh2.btxx != null && nkh2.btxx.W > 0 && nkh2.btxx.H > 0) {
            kvo2.abi((float)sFSize.W / (float)nkh2.btxx.W, (float)sFSize.H / (float)nkh2.btxx.H);
        }
        return kvo2;
    }

    private int aaa(jlv jlv2) {
        now now2 = this.anzq.mfz().aofz.auoo.btz(jlv2.auuh);
        return now2 instanceof nra ? ((nra)now2).sti() : 0;
    }

    private int fph(int n) {
        kay kay2 = new kay(this.anzq, null, new SFPoint(0, n), new SFSize(this.asmi.W, 116));
        this.aal(kay2);
        kay2.aal(new slr(this.anzq, null, new SFPoint(10, -6), this.asmi.W - 20, false));
        int n2 = (this.asmi.W - 20) / 2;
        SFComponentText sFComponentText = new SFComponentText(this.anzq, null, new SFPoint(10, 6), new SFSize(n2, 22), new kxa(this.anzq.awtk.awiq, sjj.cwby, SFComponentText$ALIGNMENT_X.LEFT, SFComponentText$ALIGNMENT_Y.MIDDLE), nfb.cxvj.fjh());
        kay2.aal(sFComponentText);
        this.curh = new SFComponentText(this.anzq, null, new SFPoint(10 + n2, 6), new SFSize(n2 - 26, 22), new kxa(this.anzq.awtk.awin, sjj.cwcc, SFComponentText$ALIGNMENT_X.RIGHT, SFComponentText$ALIGNMENT_Y.MIDDLE), "");
        kay2.aal(this.curh);
        kxa kxa2 = new kxa(this.anzq.awtk.awin, sjj.cwce, SFComponentText$ALIGNMENT_X.LEFT, SFComponentText$ALIGNMENT_Y.MIDDLE);
        SFComponentText sFComponentText2 = new SFComponentText(this.anzq, null, new SFPoint(10, 28), new SFSize(this.asmi.W - 20, 18), kxa2, nfb.cxvi.fjh());
        kay2.aal(sFComponentText2);
        int n3 = (this.asmi.W - 30) / 2;
        this.curf = new sdm(this, kay2, new SFPoint(10, 52), n3, rnn.xfz(), sjj.cwbx);
        this.curg = new sdm(this, kay2, new SFPoint(20 + n3, 52), n3, rnn.xga(), sjj.cwbx);
        return 116;
    }

    void yip() {
        if (this.curf == null || this.curg == null) {
            return;
        }
        boolean bl = this.anzq.mfz().aofz.bas();
        int n = this.aaa(SFManagerForCharacter.cvjd);
        int n2 = this.aaa(SFManagerForCharacter.cvje);
        int n3 = rnn.bxl(bl);
        int n4 = rnn.bxm(bl);
        this.curf.aan(n, n3, nfb.cxvg.aad(new nly("" + n), new nly("" + n3)).fjh());
        this.curg.aan(n2, n4, nfb.cxvh.aad(new nly("" + n2), new nly("" + n4)).fjh());
        int n5 = Math.min(n / 5, n2 / 1);
        this.curh.bdx(nfb.cxvk.aad(new nls(n5)).fjh());
    }

    public iwr(SFGuiDarkfall sFGuiDarkfall, String string, SFSize sFSize, htr htr2) {
        super(sFGuiDarkfall, string, SFPoint.ZERO, sFSize, sFGuiDarkfall.anrf, htr2, null);
        this.anzq = sFGuiDarkfall;
        this.asmi = sFSize;
        SFRectangle sFRectangle = this.getClientRect();
        kay kay2 = new kay(sFGuiDarkfall, null, new SFPoint(0, 0), new SFSize(sFSize.W, 148));
        this.aal(kay2);
        this.asme = new iwx(this, new SFPoint(10, 10), kay2);
        int n = kay2.ovu() + 0;
        sFRectangle.setSize(sFRectangle.getSize().aav(new SFSize(0, n)));
        this.aqdc = new lev(sFGuiDarkfall, null, new SFPoint(0, n), sFRectangle.getSize(), sFGuiDarkfall.cwfd, IViewport$ScrollbarUsage.Never, IViewport$ScrollbarUsage.Always);
        this.aal(this.aqdc);
        this.aqdd = new laz(sFGuiDarkfall, null, new SFPoint(1, 1), SFSize.btwg, sFGuiDarkfall.axac);
        this.aqdc.pvk().ouf().aaa(this.aqdd);
        this.aal(new SFPoint(0, n), sFRectangle.getSize());
        int n2 = 265;
        int n3 = this.asme.asms.ovn() + this.asme.asms.ovt() + 5;
        int n4 = 10;
        kay kay3 = new kay(sFGuiDarkfall, null, new SFPoint(n3, n4), new SFSize(n2, this.asme.asms.ovu()));
        this.aal(kay3);
        this.asls = new SFComponentText(sFGuiDarkfall, null, new SFPoint(n3, kay3.ovw().getPointToCenter((SFSize)new SFSize((int)n2, (int)24)).Y), new SFSize(n2, 24), new kwz(sFGuiDarkfall.awtk.awin, sjj.cwca, SFComponentText$ALIGNMENT_X.CENTER, SFComponentText$ALIGNMENT_Y.MIDDLE, false), nfb.brte.fjh());
        this.aal(this.asls);
        n3 = 10;
        n4 = 5;
        this.asly = new SFComponentText(sFGuiDarkfall, null, new SFPoint(n3, n4), new SFSize(100, 24), sFGuiDarkfall.awub, nfb.brtf.fjh());
        kay3.aal(this.asly);
        n3 = this.asly.ovn() + this.asly.ovt();
        this.asly.bew(true);
        this.aslt = new SFComponentText(sFGuiDarkfall, null, new SFPoint(n3, n4), new SFSize(150, 24), sFGuiDarkfall.awuc, "...");
        kay3.aal(this.aslt);
        this.aslt.bew(true);
        n3 = this.asly.ovn();
        this.aslz = new SFComponentText(sFGuiDarkfall, null, new SFPoint(n3, n4 += this.aslt.ovu()), new SFSize(100, 24), sFGuiDarkfall.awub, nfb.brtg.fjh());
        kay3.aal(this.aslz);
        n3 = this.aslz.ovn() + this.aslz.ovt();
        this.aslz.bew(true);
        this.aslu = new SFComponentText(sFGuiDarkfall, null, new SFPoint(n3, n4), new SFSize(150, 24), sFGuiDarkfall.awuc, "...");
        kay3.aal(this.aslu);
        this.aslu.bew(true);
        n3 = this.asly.ovn();
        this.asma = new SFComponentText(sFGuiDarkfall, null, new SFPoint(n3, n4 += this.aslu.ovu()), new SFSize(100, 24), sFGuiDarkfall.awub, nfb.brth.fjh());
        kay3.aal(this.asma);
        n3 = this.asma.ovn() + this.asma.ovt();
        this.asma.bew(true);
        this.aslv = new SFComponentText(sFGuiDarkfall, null, new SFPoint(n3, n4), new SFSize(150, 24), sFGuiDarkfall.awuc, "...");
        kay3.aal(this.aslv);
        this.aslv.bew(true);
        n3 = this.asma.ovn();
        this.asmb = new SFComponentText(sFGuiDarkfall, null, new SFPoint(n3, n4 += this.aslv.ovu()), new SFSize(100, 24), sFGuiDarkfall.awub, nfb.brti.fjh());
        kay3.aal(this.asmb);
        n3 = this.asmb.ovn() + this.asmb.ovt();
        this.asmb.bew(true);
        this.aslw = new SFComponentText(sFGuiDarkfall, null, new SFPoint(n3, n4), new SFSize(150, 24), sFGuiDarkfall.awuc, "...");
        kay3.aal(this.aslw);
        this.aslw.bew(true);
        n3 = this.aslw.ovt() + this.aslw.ovn();
        this.aslx = new lfp((kbr)sFGuiDarkfall, null, new SFPoint(n3 - 100, n4 += this.aslw.ovu()), new SFSize(100, 24), SFControlButton$Mode.Click, sFGuiDarkfall.awyx, nfb.brtj.fjh());
        kay3.aal(this.aslx);
        this.aslx.bga(true);
        this.aqdd.ddw(sFRectangle.W - 25);
        this.noj();
        n3 = kay3.ovn() + kay3.ovt() + 15;
        n4 = kay3.ovo();
        kvo kvo2 = new kvo((kbr)sFGuiDarkfall, null, new SFPoint(n3 + 2, n4), new SFSize(1, kay3.ovu()), sFGuiDarkfall.annr.awhl);
        kvo2.abi(0.03125f, (float)kay3.ovu() / 32.0f);
        kvo2.abw(sjj.cwbu);
        this.aal(kvo2);
        n3 = this.ovt() - 138;
        n4 = kay3.ovo();
        kay kay4 = new kay(sFGuiDarkfall, null, new SFPoint(n3, n4), new SFSize(145, this.asme.asms.ovu()));
        this.aal(kay4);
        n3 = 0;
        n4 = 5;
        kxa kxa2 = new kxa(sFGuiDarkfall.awtk.awiq, sjj.cwby, SFComponentText$ALIGNMENT_X.CENTER, SFComponentText$ALIGNMENT_Y.TOP);
        kxa kxa3 = new kxa(sFGuiDarkfall.awtk.awin, sjj.cwce, SFComponentText$ALIGNMENT_X.CENTER, SFComponentText$ALIGNMENT_Y.TOP);
        this.curj = new SFComponentText(sFGuiDarkfall, null, new SFPoint(n3, n4), new SFSize(kay4.ovt(), 24), kxa2, nfb.brtk.aad(new nly(SFGameTime.getFormatedTimeRemaining(this.yim()))).fjh());
        kay4.aal(this.curj);
        SFComponentText sFComponentText = new SFComponentText(sFGuiDarkfall, null, new SFPoint(n3, n4 += this.curj.ovu()), new SFSize(kay4.ovt(), 24), kxa3, nfb.brtl.fjh());
        kay4.aal(sFComponentText);
        n4 = sFComponentText.ovo() + sFComponentText.ovu();
        this.asmc = new SFComponentText(sFGuiDarkfall, null, new SFPoint(n3, n4), new SFSize(kay4.ovt(), 24), sFGuiDarkfall.awud, "...");
        kay4.aal(this.asmc);
        n3 = this.asmc.ovn();
        SFComponentText sFComponentText2 = new SFComponentText(sFGuiDarkfall, null, new SFPoint(n3, n4 += this.asmc.ovu()), new SFSize(kay4.ovt(), 24), kxa3, nfb.brtm.fjh());
        kay4.aal(sFComponentText2);
        n4 = sFComponentText2.ovo() + sFComponentText2.ovu();
        this.asmd = new SFComponentText(sFGuiDarkfall, null, new SFPoint(n3, n4), new SFSize(kay4.ovt(), 24), sFGuiDarkfall.awud, "0 / " + this.yin());
        kay4.aal(this.asmd);
        kyv kyv2 = new kyv(sFGuiDarkfall, null, new SFPoint(this.asme.asms.ovn() + this.asme.asms.ovt() + 15, kay2.ovu() - 36), new SFSize(18, 22), sFGuiDarkfall.awud, "?", nfb.cxuz.fjh(), sFGuiDarkfall.cfuh, this.yiq(), sFGuiDarkfall.axbq);
        this.aal(kyv2);
        this.yip();
    }

    private String[] yiq() {
        ArrayList<String> arrayList = new ArrayList<String>();
        arrayList.add(nfb.cxvb.fjh());
        arrayList.add(nfb.cxvc.aad(new nls(5)).fjh());
        arrayList.add(nfb.cxvd.fjh());
        arrayList.add(nfb.cxve.fjh());
        arrayList.add(nfb.cxvf.fjh());
        String[] stringArray = new String[arrayList.size()];
        for (int i = 0; i < stringArray.length; ++i) {
            stringArray[i] = i + 1 + ". " + (String)arrayList.get(i);
        }
        return stringArray;
    }

    private void aal(SFPoint sFPoint, SFSize sFSize) {
        int n = 15;
        int n2 = sFSize.W - n * 2 - 20;
        this.curk = new kay(this.anzq, null, new SFPoint(sFPoint.X + n, sFPoint.Y + n), new SFSize(n2, sFSize.H - n * 2));
        this.aal(this.curk);
        kwz kwz2 = new kwz(this.anzq.awtk.awin, sjj.cwcc, SFComponentText$ALIGNMENT_X.LEFT, SFComponentText$ALIGNMENT_Y.TOP, true);
        SFComponentText sFComponentText = new SFComponentText(this.anzq, null, SFPoint.ZERO, new SFSize(n2, 24), new kxa(this.anzq.awtk.awiq, sjj.cwby, SFComponentText$ALIGNMENT_X.LEFT, SFComponentText$ALIGNMENT_Y.MIDDLE), nfb.cxuz.fjh());
        this.curk.aal(sFComponentText);
        int n3 = sFComponentText.ovu() + 8;
        for (String string : this.yiq()) {
            SFComponentText sFComponentText2 = new SFComponentText(this.anzq, null, new SFPoint(0, n3), new SFSize(n2, 24), kwz2, string);
            sFComponentText2.ddx(sFComponentText2.pqn() * sFComponentText2.pqq());
            this.curk.aal(sFComponentText2);
            n3 += sFComponentText2.ovu() + 8;
        }
    }

    @Override
    public void cnd() {
        super.cnd();
        this.bal(true);
        this.yip();
    }

    @Override
    public void cne() {
        this.bal(false);
        for (hrv hrv2 : this.aqzq.mmo()) {
            this.anzq.mfz().aaa((hsc)hrv2, this.anzq.anru.ory());
        }
        super.cne();
    }

    @Override
    public SFPoint aal(hsc hsc2) {
        SFRectangle sFRectangle = hsc2.mjw().ftw();
        SFPoint sFPoint = this.asme.asmr;
        SFSize sFSize = this.asme.asms.ovl();
        sFPoint = new SFPoint(sFPoint.X + (sFSize.W - sFRectangle.W) / 2, sFPoint.Y + (sFSize.H - sFRectangle.H) / 2);
        return sFPoint;
    }

    @Override
    public boolean aaa(ipi ipi2, boolean bl, boolean bl2, int n) {
        if (bl2) {
            return false;
        }
        hsc hsc2 = ipi2.ngb();
        kay kay2 = this.nde().anuw.otp();
        if (kay2 == this) {
            return false;
        }
        if (hsc2.mke()) {
            return false;
        }
        if (this.asme == null) {
            return false;
        }
        if (rnn.fdu(hsc2.aobs.Type)) {
            return super.aaa(ipi2, bl, bl2, SFEnchantmentConstants$EnchantmentSlotTypes.ITEM.ordinal());
        }
        if (!this.asme.aab(hsc2, bl)) {
            return false;
        }
        boolean bl3 = super.aaa(ipi2, bl, bl2, SFEnchantmentConstants$EnchantmentSlotTypes.ITEM.ordinal());
        if (bl3 && !bl) {
            this.curo = true;
            this.curm = 0;
            this.curn = null;
        }
        return bl3;
    }

    @Override
    public void ndd() {
        super.ndd();
        this.map();
    }

    @Override
    public void bcd(boolean bl) {
        super.bcd(bl);
    }

    @Override
    public Collection mmz() {
        return super.mmz();
    }

    @Override
    public void aaa(hsc hsc2, int n, int n2, SFPoint sFPoint, int n3) {
        super.aaa(hsc2, n, n2, sFPoint, n3);
    }

    @Override
    public boolean aab(hsc hsc2, SFPoint sFPoint) {
        return false;
    }

    @Override
    public boolean cww(int n) {
        if (this.aqdc.own()) {
            int n2 = Math.abs(n) * this.axfv.pac() * 10;
            int n3 = n2 * n;
            this.aqdd.ddv(this.aqdd.ovo() + n3);
        }
        return super.cww(n);
    }

    void noj() {
        int n;
        this.asmh = this.anzq.mfz().aofu.onf();
        String string = this.aaa(this.asmh);
        if (string.equals(this.curp)) {
            ArrayList arrayList = new ArrayList(this.aqdd.oxp());
            if (this.asmh != null) {
                for (int i = 0; i < arrayList.size() && i < this.asmh.length; ++i) {
                    SFComponent sFComponent = (SFComponent)arrayList.get(i);
                    if (!(sFComponent instanceof iwy)) continue;
                    ((iwy)sFComponent).aac(this.asmh[i]);
                }
            }
            this.wab();
            return;
        }
        this.curp = string;
        ArrayList arrayList = new ArrayList(this.aqdd.oxp());
        for (n = 0; n < arrayList.size(); ++n) {
            ((SFComponent)arrayList.get(n)).ous();
        }
        this.asml = null;
        n = 1;
        int n2 = 0;
        if (this.asmh != null) {
            for (dhn dhn2 : this.asmh) {
                iwy iwy2 = this.aab(dhn2, n2);
                this.aqdd.aal(iwy2);
                SFPoint sFPoint = new SFPoint(iwy2.ovm().X, iwy2.ovm().Y);
                iwy2.ahl(sFPoint.X, 0);
                iwy2.aaa(sFPoint, 1500.0f);
                n += iwy2.ovu() + 4;
                ++n2;
            }
        }
        this.aqdd.ddx(n);
        this.wab();
    }

    void wab() {
        this.asmj = 0.0;
        if (this.asmh != null) {
            for (dhn dhn2 : this.asmh) {
                this.asmj += Math.max(0.0, Math.ceil(dhn2.fns())) * 60.0;
            }
        }
        if (this.asmc != null) {
            this.asmc.bdx(SFGameTime.getFormatedTimeRemaining(this.asmj));
        }
        if (this.asmd != null) {
            this.asmd.bdx((this.asmh != null ? this.asmh.length : 0) + " / " + this.yin());
        }
        if (this.curk != null) {
            this.curk.bew(this.asmh != null && this.asmh.length > 0);
        }
    }

    private String aaa(dhn[] dhnArray) {
        if (dhnArray == null || dhnArray.length == 0) {
            return "";
        }
        StringBuilder stringBuilder = new StringBuilder();
        for (dhn dhn2 : dhnArray) {
            stringBuilder.append(dhn2.getResourceType());
            stringBuilder.append(dhn2.isActive() ? "*|" : "|");
        }
        return stringBuilder.toString();
    }

    private iwy aab(dhn dhn2, int n) {
        nkh nkh2;
        njb njb2 = (njb)SFGamelogicInfo.sby().dxj(dhn2.getResourceType());
        int n2 = 64;
        int n3 = n * 4;
        int n4 = 6;
        int n5 = this.asmi.W - 2 * n4 - 24;
        iwy iwy2 = new iwy(this, this.anzq, new SFPoint(n4, n2 * n + n3), new SFSize(n5, n2), dhn2);
        iwy2.ddv(iwy2.ovu() * n + n3);
        int n6 = 60;
        SFPoint sFPoint = new SFPoint(8, (iwy2.ovu() - n6) / 2);
        iwy2.aal(this.aab(sFPoint, new SFSize(n6, n6), this.anzq.annr.amuq));
        nkh nkh3 = nkh2 = njb2 != null ? njb2.fja() : null;
        if (nkh2 != null && nkh2.btxx != null && nkh2.btxx.W > 0 && nkh2.btxx.H > 0) {
            int n7 = n6 - 8;
            float f = Math.min((float)n7 / (float)nkh2.btxx.W, (float)n7 / (float)nkh2.btxx.H);
            int n8 = Math.max(1, Math.round((float)nkh2.btxx.W * f));
            int n9 = Math.max(1, Math.round((float)nkh2.btxx.H * f));
            iwy2.aal(this.aab(new SFPoint(sFPoint.X + (n6 - n8) / 2, sFPoint.Y + (n6 - n9) / 2), new SFSize(n8, n9), nkh2));
        }
        if (dhn2.isActive()) {
            this.asml = iwy2;
        }
        return iwy2;
    }

    private void bdc(boolean bl) {
        this.asls.bew(!bl);
        this.asly.bew(bl);
        this.aslz.bew(bl);
        this.asma.bew(bl);
        this.asmb.bew(bl);
        this.aslt.bew(bl);
        this.aslu.bew(bl);
        this.aslv.bew(bl);
        this.aslw.bew(bl);
    }

    void map() {
        this.aslq = null;
        boolean bl = false;
        boolean bl2 = false;
        this.aslt.bdx("...");
        this.aslu.bdx("...");
        this.aslv.bdx("...");
        this.asme.asmt.aag(nkh.btxu);
        this.aslx.bga(true);
        this.bdc(true);
        if (this.aqzq.mmo().size() != 1) {
            return;
        }
        for (hrv hrv2 : this.aqzq.mmo()) {
            int n;
            Object object;
            float f;
            int n2;
            if (!(hrv2 instanceof hsc)) continue;
            this.aslq = (hsc)hrv2;
            if (rnn.fdv(this.aslq.aobs.Type)) {
                this.curl = this.aslq.adi(10384).aop();
                n2 = this.aslq.adi(11296).aop();
                var7_6 = this.aslq.adb(11312);
                f = var7_6 == null ? 0.0f : ((afu)var7_6).aom();
            } else {
                var7_6 = iwr.ace(this.aslq);
                if (var7_6.isEmpty()) break;
                ArrayList<Integer> arrayList = new ArrayList<Integer>();
                object = var7_6.iterator();
                while (object.hasNext()) {
                    n = (Integer)object.next();
                    if (!this.asme.aaq(n, iwr.aag(this.aslq, n), true)) continue;
                    arrayList.add(n);
                }
                if (!arrayList.isEmpty()) {
                    var7_6 = arrayList;
                }
                this.curl = var7_6.contains(this.curm) ? this.curm : (Integer)var7_6.get(0);
                n2 = iwr.aag(this.aslq, this.curl);
                f = dhc.fdt(this.aslq.aobs.Type);
                if (var7_6.size() > 1 && this.curm == 0) {
                    bl2 = true;
                    if (!this.aslq.aobr.equals(this.curn)) {
                        this.curn = this.aslq.aobr;
                        this.ajd((List)var7_6);
                    }
                }
            }
            this.asmf = this.curl;
            this.asls.bew(true);
            this.aslt.bdx(SFSkillConstants.bwo(this.asmf));
            this.aslt.bew(false);
            double d = 300.0;
            this.aslu.bdx("" + n2);
            this.aslv.bdx(SFGameTime.getFormatedTimeRemaining(d));
            object = this.ndf().aofz.aag(hsa.cxo(this.asmf));
            if (object == null) break;
            if (((hsf)object).mkr() >= 100.0f && (n = dhc.bwg(this.asmf))) {
                this.asmf = n;
            }
            if ((object = this.ndf().aofz.aag(hsa.cxo(this.asmf))) == null) break;
            n = SFSkillConstants.bwo(((hsf)object).aobs.Type).toLowerCase().contains("mastery") ? 1 : 0;
            float f2 = ((hsf)object).getAdvancementRate();
            int n3 = SFSkillConstants.aad(((hsf)object).mkr(), n != 0);
            if (n2 < n3) {
                this.aslw.bdx(nfb.brtr.fjh());
                break;
            }
            float f3 = this.ndf().aofu.dcw(((hsf)object).aobs.Type);
            float f4 = this.ndf().aofu.aaa(5.0, f3, f2, n2, n != 0, f);
            float f5 = this.ndf().aofu.eqx(((hsf)object).aobs.Type);
            this.bdc(false);
            if (f4 > f5) {
                f4 = f5;
            }
            if (((hsf)object).mkr() >= f5 || f3 >= f5) {
                this.aslx.bga(true);
                this.aslw.bdx(nfb.brts.fjh());
                break;
            }
            this.aslw.bdx(this.aslp.format(f4));
            int n4 = this.ndf().aofu.dcv(((hsf)object).aobs.Type);
            if (n2 < n4) {
                this.aslx.bga(true);
                break;
            }
            if (!(d > 0.0)) break;
            this.aslx.bga(false);
            bl = true;
            break;
        }
        if (this.curo && this.aslq != null && !bl2) {
            this.curo = false;
            if (bl) {
                this.yio();
            }
        }
    }

    private void bal(boolean bl) {
        this.aslx.pti().aaa(bl, this.asli);
        this.aqzq.mma().aaa(bl, this.aslj);
        this.aqzq.mlx().aaa(bl, this.aslk);
        this.anzq.mfz().aofu.ond().aaa(bl, this.asll);
        this.anzq.mfz().aofu.one().aaa(bl, this.asln);
        this.anzq.mfz().aofz.aumq.mma().aaa(bl, this.ckmb);
        this.anzq.mfz().aofz.oej().aaa(bl, this.cuqz);
        this.aaa(bl, SFManagerForCharacter.cvjd);
        this.aaa(bl, SFManagerForCharacter.cvje);
    }

    private void aaa(boolean bl, jlv jlv2) {
        now now2 = this.anzq.mfz().aofz.auoo.btz(jlv2.auuh);
        if (now2 != null) {
            now2.sqw().aaa(bl, this.curi);
        }
    }
}

