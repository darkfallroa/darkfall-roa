// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import spenefett.gamelogic.framework.objectspace.SFClientStateInfo;
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.framework.SFComponent;
import spenefett.gui.framework.components.SFComponentText;
import spenefett.gui.framework.components.SFComponentText$ALIGNMENT_X;
import spenefett.gui.framework.components.SFComponentText$ALIGNMENT_Y;
import spenefett.gui.framework.components.controls.SFControlButton;
import spenefett.gui.framework.components.controls.SFControlButton$Mode;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFCursor;
import spenefett.util.SFDimension;
import spenefett.util.SFPersistence;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;
import spenefett.util.SFVector2;
import spenefett.util.SFVector3;

public class irh
extends irc
implements ndu,
qzh {
    private final kay arpg;
    private final SFControlButton arph;
    private final SFControlButton arpi;
    private final SFControlButton arpj;
    private final ldp arpk;
    private final SFControlButton arpl;
    private final nra arpm;
    private static final int ctrd = 4;
    private final kau arpn = new kau(null);
    private final kbn arpo;
    final ktr arpp;
    final lfp[] ctre = new lfp[3];
    private final kvo[] ctrf = new kvo[3];
    final kay[] ctrg = new kay[3];
    final lfp ctrh;
    private final kvo ctri;
    private final lfp ctrj;
    private final kvo ctrk;
    private kay ctrl;
    private List ctrm;
    private boolean ctrn;
    private SFPoint ctro;
    private static final int ctrp = 4;
    private static final boolean ctrq = false;
    boolean ctrr;
    private final lfp ctrs;
    private kay ctrt;
    boolean ctru;
    int ctrv;
    String ctrw = "";
    int ctrx;
    boolean ctry;
    private static final int ctrz = 260;
    private static final int ctsa = 22;
    private static final int ctsb = 10;
    private static final int ctsc = 36;
    private static final int ctsd = 10;
    private kay ctse;
    private SFComponent ctsf;
    private boolean ctsg = true;
    private static final int ctsh = 240;
    private static final int ctsi = 140;
    private static final int ctsj = 28;
    private static final int ctsk = 10;
    private static final int ctsl = 24;
    private static final int ctsm = 6;
    private static final int ctsn = 16;
    private static final int ctso = 64;
    private static final int ctsp = 16;
    private static final int ctsq = 110;
    private static final int ctsr = 560;
    private nfo arpq = new nfo();
    private final ndk arpr = new iri(this);
    private final ndk arps = new irj(this);
    private final ndk arpt = new irk(this);
    private final ndk arpu = new irl(this);
    private boolean Initialized;
    boolean arpv;
    private final boolean ctss;
    private final kvo ctst;
    private boolean ctsu;
    boolean ctsv;
    private final ndk ctsw = new sat(this);

    public irh(SFGuiDarkfall sFGuiDarkfall, String string, SFPoint sFPoint, SFSize sFSize, float f, ndc ndc2, nra nra2) {
        super(sFGuiDarkfall, string, sFPoint, sFSize, new ise(sFGuiDarkfall, null, f, ndc2));
        int n;
        this.arpm = nra2;
        SFClientStateInfo sFClientStateInfo = SFClientStateInfo.kaj();
        boolean bl = this.ctss = sFClientStateInfo != null && sFClientStateInfo.xqy();
        if (this.ctss) {
            this.ctst = new kvo((kbr)sFGuiDarkfall, null, SFPoint.ZERO, sFSize, new nkh(256, 256, "gui/map/tile_overlay_lawful.dds", true, true));
            this.ctst.abw(new SFColorRGBA(0.02f, 0.02f, 0.02f, 1.0f));
        } else {
            this.ctst = new kvo((kbr)sFGuiDarkfall, null, SFPoint.ZERO, sFSize, sFGuiDarkfall.awtk.awmg);
            this.ctst.abw(sFGuiDarkfall.awtk.awnd);
        }
        this.aal(this.ctst);
        this.ctst.ovy();
        this.arpg = new kay(sFGuiDarkfall, null, new SFPoint(6, 6), SFSize.btwg);
        this.aal(this.arpg);
        this.arpo = new kbn(sFGuiDarkfall.axkj, this.arpn, 5.0f, 5.0f);
        int n2 = 4;
        int n3 = 4;
        this.arph = new lft((kbr)sFGuiDarkfall, null, new SFPoint(n3, n2), null, SFControlButton$Mode.Click, sFGuiDarkfall.awyr, sFGuiDarkfall.annr.anlh);
        this.arpg.aal(this.arph);
        this.arpi = new lft((kbr)sFGuiDarkfall, null, new SFPoint(n3, n2 += this.arph.ovu()), null, SFControlButton$Mode.Toggle, sFGuiDarkfall.awyr, sFGuiDarkfall.annr.anli);
        this.arpg.aal(this.arpi);
        this.arpj = new lft((kbr)sFGuiDarkfall, null, new SFPoint(n3, n2 += this.arpi.ovu()), null, SFControlButton$Mode.Keyboard, sFGuiDarkfall.awyr, sFGuiDarkfall.annr.anlj);
        this.arpg.aal(this.arpj);
        this.arpk = new lee(sFGuiDarkfall, null, new SFPoint(n3, n2 += this.arpj.ovu()), sFGuiDarkfall.annr.anlm.btxx, sFGuiDarkfall.anrk, this.arpm, true);
        this.arpg.aal(this.arpk);
        this.arpl = new lft((kbr)sFGuiDarkfall, null, new SFPoint(n3, n2 += this.arpk.ovu()), null, SFControlButton$Mode.Keyboard, sFGuiDarkfall.awyr, sFGuiDarkfall.annr.anlk);
        this.arpg.aal(this.arpl);
        int n4 = sFGuiDarkfall.annr.anlh.btyc.W + 8;
        int n5 = (n2 += this.arpl.ovu()) + 4;
        this.arpg.ahm(n4, n5);
        sdi sdi2 = new sdi(sFGuiDarkfall, null, new SFColorRGBA(0.09411765f, 0.09411765f, 0.0627451f, 1.0f), 6);
        sdi2.abn(0, 0, n4, n5);
        this.arpg.aal(sdi2);
        sdi2.ovy();
        this.arpp = new ktr(sFGuiDarkfall, new SFSize(315, 40), SFPoint.ZERO, sFSize, this.arpq);
        this.aal(this.arpp);
        this.ctrg[0] = this.arpp.cwxv;
        this.ctrg[1] = this.arpp.cwxw;
        this.ctrg[2] = this.arpp.cwxx;
        for (kay object : this.ctrg) {
            this.aal(object);
        }
        this.aal(this.arpp.cwxy);
        Object[] objectArray = new nlg[]{nfb.cxub, nfb.brrx, nfb.brrw};
        for (int i = 0; i < 3; ++i) {
            n = i;
            String string2 = ((nlg)objectArray[i]).fjh();
            int n6 = sFGuiDarkfall.aaa((kbp)sFGuiDarkfall.awyx.bbug.bapz, (String)string2).W + 44;
            this.ctre[i] = new lfp((kbr)sFGuiDarkfall, null, SFPoint.ZERO, new SFSize(n6, 24), SFControlButton$Mode.Click, sFGuiDarkfall.awyx, string2);
            this.ctre[i].pti().aaa(true, new sap(this, n));
            this.ctrf[i] = irh.aas(sFGuiDarkfall);
        }
        String string2 = nfb.cxuc.fjh();
        n = Math.max(110, sFGuiDarkfall.aaa((kbp)sFGuiDarkfall.awyx.bbug.bapz, (String)string2).W + 44);
        this.ctrh = new lfp((kbr)sFGuiDarkfall, null, SFPoint.ZERO, new SFSize(n, 24), SFControlButton$Mode.Click, sFGuiDarkfall.awyx, string2);
        this.ctrh.pti().aaa(true, new saq(this));
        this.ctri = irh.aas(sFGuiDarkfall);
        string2 = nfb.cxue.fjh();
        n = sFGuiDarkfall.aaa((kbp)sFGuiDarkfall.awyx.bbug.bapz, (String)string2).W + 24;
        this.ctrs = new lfp((kbr)sFGuiDarkfall, null, SFPoint.ZERO, new SFSize(n, 24), SFControlButton$Mode.Click, sFGuiDarkfall.awyx, string2);
        this.ctrs.pti().aaa(true, new sar(this));
        this.ctrj = new lfp((kbr)sFGuiDarkfall, null, SFPoint.ZERO, new SFSize(64, 16), SFControlButton$Mode.Click, sFGuiDarkfall.awyx, "");
        this.ctrj.pti().aaa(true, new sas(this));
        this.aal(this.ctrj);
        this.ctrk = irh.aas(sFGuiDarkfall);
        this.aal(this.ctrk);
        this.ctrj.bew(true);
        this.ctrk.bew(true);
        this.yfa();
        this.nin();
        this.nid();
        this.nib();
        this.nia();
        this.niq();
        this.imx();
    }

    public nfo nif() {
        return this.arpq;
    }

    public String nig() {
        return this.arpp.nig();
    }

    public double nih() {
        return this.arpp.nih();
    }

    public void aaa(String string, SFVector2 sFVector2) {
        this.arpp.crq(string);
        if (sFVector2 != null) {
            this.aaj(sFVector2);
        }
    }

    public void aaj(SFVector2 sFVector2) {
        this.arpv = false;
        this.imx();
        SFPoint sFPoint = this.ovw().getCenterPoint();
        this.aaa(sFVector2, sFPoint);
    }

    public void yeu() {
        this.ctsu = true;
        this.arpv = true;
        this.nin();
        this.imx();
    }

    @Override
    public boolean persistentPersist(SFPersistence sFPersistence) {
        boolean bl = false;
        SFPoint sFPoint = this.ovw().getCenterPoint();
        SFVector2 sFVector2 = this.aar(sFPoint);
        SFVector2 sFVector22 = new SFVector2(sFVector2);
        sFVector22.x = sFPersistence.persist("PositionX", sFVector22.x);
        sFVector22.y = sFPersistence.persist("PositionY", sFVector22.y);
        bl |= !sFVector22.equals(sFVector2);
        boolean bl2 = sFPersistence.persist("FollowPlayer", this.arpv);
        boolean bl3 = bl2 != this.arpv;
        this.arpv = bl2;
        if (bl |= bl3) {
            this.aaa(sFVector22, sFPoint);
            this.imx();
        }
        if (this.ctsu && sFPersistence.isReading()) {
            this.ctsu = false;
            this.arpv = true;
            this.nin();
            this.imx();
            bl = true;
        }
        this.arpp.persistentPersist(sFPersistence);
        return bl;
    }

    @Override
    public void cnd() {
        assert (!this.Initialized);
        super.cnd();
        this.bal(true);
        this.Initialized = true;
        if (this.ovj() != null) {
            if (this.arpp.yqd() != null) {
                this.ovj().aal(this.arpp.yqd());
            }
            for (int i = 0; i < 3; ++i) {
                this.ovj().aal(this.ctre[i]);
                this.ovj().aal(this.ctrf[i]);
            }
            this.ovj().aal(this.ctrh);
            this.ovj().aal(this.ctri);
            this.ovj().aal(this.ctrs);
            this.yex();
        }
        this.yev();
    }

    @Override
    public void cne() {
        assert (this.Initialized);
        this.bal(false);
        if (this.arpp.yqd() != null && this.arpp.yqd().ouu()) {
            this.arpp.yqd().ous();
        }
        for (int i = 0; i < 3; ++i) {
            if (this.ctre[i].ouu()) {
                this.ctre[i].ous();
            }
            if (!this.ctrf[i].ouu()) continue;
            this.ctrf[i].ous();
        }
        if (this.ctrh.ouu()) {
            this.ctrh.ous();
        }
        if (this.ctri.ouu()) {
            this.ctri.ous();
        }
        if (this.arpp.cwxz.ouu()) {
            this.arpp.cwxz.ous();
        }
        if (this.ctrs.ouu()) {
            this.ctrs.ous();
        }
        super.cne();
        this.Initialized = false;
    }

    @Override
    public SFSize aad(SFSize sFSize) {
        return sFSize;
    }

    @Override
    public void lzw() {
        assert (this.Initialized);
        super.lzw();
        this.nil();
        this.yfa();
        this.yex();
        if (this.ctru) {
            this.yez();
        }
        this.yev();
        this.ctst.ahm(this.ovt(), this.ovu());
    }

    @Override
    protected int aak(SFDimension sFDimension) {
        int n = super.aak(sFDimension);
        if (this.ctss) {
            n += this.aaf(sFDimension) / 2;
        } else if (this.aaj(sFDimension) < this.aaf(sFDimension)) {
            n = this.aau(sFDimension);
        }
        return n;
    }

    @Override
    protected int aau(SFDimension sFDimension) {
        int n = this.aaf(sFDimension) - this.aaj(sFDimension);
        if (this.ctss || n <= 0) {
            return 0;
        }
        return -(n / 2);
    }

    private void yev() {
        laz laz2 = this.phu();
        if (laz2 instanceof irm) {
            ((irm)laz2).abk(new SFSize(this.ovt(), this.ovu()));
        }
    }

    @Override
    public boolean cww(int n) {
        if (irh.aaj(this.ctrt)) {
            this.ctrv = Math.max(0, this.ctrv + (n > 0 ? -1 : 1));
            this.ctry = true;
            return true;
        }
        if (irh.aaj(this.ctrg[0]) || irh.aaj(this.ctrg[1]) || irh.aaj(this.ctrg[2]) || irh.aaj(this.arpp.cwxy)) {
            return true;
        }
        this.nhr().ante.abg(n, true);
        return true;
    }

    @Override
    protected void nho() {
        assert (this.Initialized);
        super.nho();
        if (this.arpv) {
            this.nin();
        }
        this.nid();
    }

    @Override
    protected void nhp() {
        assert (this.Initialized);
        super.nhp();
        this.nib();
    }

    @Override
    protected void nhq() {
        assert (this.Initialized);
        super.nhq();
        this.nia();
    }

    @Override
    protected boolean nhn() {
        return true;
    }

    @Override
    protected boolean aby(SFComponent sFComponent) {
        return sFComponent == this.ctst || super.aby(sFComponent);
    }

    @Override
    protected void nii() {
        super.nii();
        this.nij();
    }

    @Override
    public void mug() {
        assert (this.Initialized);
        super.mug();
        this.niq();
    }

    @Override
    public void muh() {
        assert (this.Initialized);
        super.muh();
        this.niq();
    }

    @Override
    public void lyq() {
        if (!(this.ctse == null || this.ctse.own() || this.ctsf != null && this.ctsf.own())) {
            this.yew();
        }
        super.lyq();
        SFPoint sFPoint = this.ctro = this.aaa(this.ovk(), SFComponent.class) == this.aroq ? this.ovk() : null;
        if (!this.nhr().paf()) {
            return;
        }
        if (!this.aby(this.aaa(this.ovk(), SFComponent.class))) {
            return;
        }
        jwh jwh2 = this.nhr().ante;
        int n = this.arpp.yqf();
        int n2 = this.arpp.yqe();
        jwh2.adj(jwh2.yoi() > n ? n : n2, true);
    }

    @Override
    public void lxz() {
        super.lxz();
        if (this.ctrr && this.ctrl != null && this.ctrl.own()) {
            this.ctrr = false;
            this.yfa();
            this.ctro = null;
            return;
        }
        SFPoint sFPoint = this.ctro;
        this.ctro = null;
    }

    @Override
    public SFCursor mpq() {
        assert (this.Initialized);
        if (this.arpg.own()) {
            return this.arpg.owc();
        }
        if (this.arpp.own()) {
            return this.arpp.owc();
        }
        if (irh.aaj(this.ctrg[0]) || irh.aaj(this.ctrg[1]) || irh.aaj(this.ctrg[2]) || irh.aaj(this.arpp.cwxy) || irh.aaj(this.ctrt) || irh.aaj(this.ctrl)) {
            return this.axfv.axkn;
        }
        return super.mpq();
    }

    private static boolean aaj(kay kay2) {
        return kay2 != null && kay2.ouu() && !kay2.ovr() && kay2.own();
    }

    @Override
    public void vzf() {
        this.yex();
    }

    private static kvo aas(SFGuiDarkfall sFGuiDarkfall) {
        saf saf2 = new saf((kbr)sFGuiDarkfall, null, SFPoint.ZERO, new SFSize(16, 16), sFGuiDarkfall.awtk.cwei);
        return saf2;
    }

    void aaa(kay kay2, SFComponent sFComponent) {
        if (this.ctse == kay2) {
            this.yew();
            return;
        }
        this.yew();
        this.ctse = kay2;
        this.ctsf = sFComponent;
        kay2.bew(false);
        this.yex();
        this.yfa();
        kay2.ovx();
    }

    private void yew() {
        if (this.ctse != null) {
            this.ctse.bew(true);
        }
        this.ctse = null;
        this.ctsf = null;
    }

    private void yex() {
        int n;
        if (!(this.ovj() instanceof hus) || this.ctre[0] == null) {
            return;
        }
        hus hus2 = (hus)this.ovj();
        kay kay2 = this.arpp.yqd();
        int n2 = hus2.vwv() - 10;
        int n3 = hus2.xyd() + 12;
        int n4 = Math.max(28, hus2.vww());
        int n5 = 0;
        for (n = 0; n < 3; ++n) {
            n5 += this.ctre[n].ovt() + (n > 0 ? 6 : 0);
        }
        n5 += 6 + this.ctrh.ovt() + 6 + this.ctrs.ovt();
        this.ctsg = false;
        n = Math.min(240, n2 - n3);
        if (kay2 != null) {
            kay2.bew(n < 140);
            if (n >= 140) {
                this.arpp.fro(n);
                kay2.ahl(n2 - n, Math.max(0, (n4 - 28) / 2 + 2));
                kay2.ovx();
            }
        }
        int n6 = this.ctsg ? n3 : this.ovn() + this.arpg.ovn() + this.arpg.ovt() + 10;
        int n7 = this.ctsg ? Math.max(0, (n4 - 24) / 2 + 2) : this.ovo() + 6;
        for (int i = 0; i < 3; ++i) {
            lfp lfp2 = this.ctre[i];
            lfp2.ahl(n6, n7);
            lfp2.ovx();
            this.ctrf[i].ahl(n6 + lfp2.ovt() - 16 - 6, n7 + 4);
            this.ctrf[i].ovx();
            int n8 = n6 - this.ovn();
            int n9 = n7 + 24 + 2 - this.ovo();
            this.ctrg[i].ahl(Math.max(0, Math.min(this.ovt() - this.ctrg[i].ovt(), n8)), Math.max(2, n9));
            n6 += lfp2.ovt() + 6;
        }
        this.ctrh.ahl(n6, n7);
        this.ctrh.ovx();
        this.ctri.ahl(n6 + this.ctrh.ovt() - 16 - 6, n7 + 4);
        this.ctri.ovx();
        kay kay3 = this.arpp.cwxy;
        kay3.ahl(Math.max(0, Math.min(this.ovt() - kay3.ovt(), n6 - this.ovn())), Math.max(2, n7 + 24 + 2 - this.ovo()));
        this.ctrs.ahl(n6 += this.ctrh.ovt() + 6, n7);
        this.ctrs.ovx();
    }

    List yey() {
        ArrayList<huc> arrayList = new ArrayList<huc>();
        for (huc huc2 : this.nhs().aogj.olo()) {
            if (huc2 == null || !huc2.aonk) continue;
            arrayList.add(huc2);
        }
        Collections.sort(arrayList, new sag(this));
        return arrayList;
    }

    static String aac(huc huc2) {
        return huc2.mnl() == null ? "" : huc2.mnl().fjh();
    }

    String aiz(List list) {
        StringBuilder stringBuilder = new StringBuilder();
        for (huc huc2 : list) {
            stringBuilder.append(huc2.aonl).append(':').append(irh.aac(huc2)).append(';');
        }
        return stringBuilder.toString();
    }

    void aad(huc huc2) {
        ruj.ada(huc2.aonl, false);
        this.nhs().aad("annotation_remove " + huc2.aonl, null, "");
    }

    void aaa(huc huc2, SFPoint sFPoint) {
        SFVector2 sFVector2 = huc2.mnr();
        if (sFVector2 == null) {
            return;
        }
        this.aroq.aaa(huc2.aonl, irh.aac(huc2), new SFVector3(sFVector2.x, 0.0f, sFVector2.y), new SFPoint(sFPoint.X + 130, sFPoint.Y));
    }

    void yez() {
        lfp lfp2;
        int n;
        int n2;
        if (this.ctrt != null) {
            this.ctrt.ous();
        }
        this.ctrt = null;
        if (!this.ctru || !this.Initialized) {
            return;
        }
        SFGuiDarkfall sFGuiDarkfall = this.nhr();
        List list = this.yey();
        this.ctrw = this.aiz(list);
        int n3 = Math.max(120, this.ovu() - 36 - 16 - 6);
        int n4 = 260;
        this.ctrt = new sah(this, sFGuiDarkfall, null, SFPoint.ZERO, new SFSize(260, n3));
        this.arpp.aac(this.ctrt, 260, n3);
        int n5 = 10;
        this.ctrt.aal(new SFComponentText(sFGuiDarkfall, null, new SFPoint(10, n5), new SFSize(240, 18), new kxa(sFGuiDarkfall.awtk.awit, sjj.cwby, SFComponentText$ALIGNMENT_X.LEFT, SFComponentText$ALIGNMENT_Y.MIDDLE), nfb.cxue.fjh() + "  (" + list.size() + ")"));
        this.arpp.aaa(this.ctrt, 10, n5 += 24, 240, "MarkersAnnotation", nfb.cxui.fjh());
        this.ctrt.aal(new slr(sFGuiDarkfall, null, new SFPoint(10, n5 += 24), 240, false));
        int n6 = 26;
        int n7 = Math.max(1, (n3 - (n5 += 8) - n6 - 20) / 22);
        this.ctrv = Math.max(0, Math.min(this.ctrv, Math.max(0, list.size() - n7)));
        if (list.isEmpty()) {
            this.ctrt.aal(new SFComponentText(sFGuiDarkfall, null, new SFPoint(10, n5), new SFSize(240, 60), new kwz(sFGuiDarkfall.awtk.awin, sjj.cwce, SFComponentText$ALIGNMENT_X.LEFT, SFComponentText$ALIGNMENT_Y.TOP, true), nfb.cxug.fjh()));
        }
        boolean bl = list.size() > n7;
        int n8 = n7;
        if (bl) {
            n2 = 240;
            n = n5;
            int n9 = n7 * 22;
            int n10 = Math.max(16, n9 * n7 / list.size());
            int n11 = (n9 - n10) * this.ctrv / Math.max(1, list.size() - n7);
            sai sai2 = new sai(this, this.nhr(), null, new SFPoint(240, n), new SFSize(10, n9), n11, n8);
            sdi sdi2 = new sdi(this.nhr(), null, sjj.cwbu, 3);
            sdi2.abn(3, 0, 4, n9);
            sai2.aal(sdi2);
            sdi sdi3 = new sdi(this.nhr(), null, sjj.cwby, 3);
            sdi3.abn(2, n11, 6, n10);
            sai2.aal(sdi3);
            this.ctrt.aal(sai2);
        }
        n2 = 230 - (bl ? 14 : 0);
        for (n = this.ctrv; n < list.size() && n < this.ctrv + n7; ++n) {
            huc huc2 = (huc)list.get(n);
            lez lez2 = new lez((kbr)sFGuiDarkfall, null, new SFPoint(10, n5 + 3), new SFSize(18, 16), sFGuiDarkfall.awys, "");
            lez2.bgn(!ruj.flg(huc2.aonl));
            lez2.pti().aaa(true, new saj(this, huc2, lez2));
            this.ctrt.aal(lez2);
            jze cfr_ignored_0 = sFGuiDarkfall.awtk;
            this.ctrt.aal(new sak(this, sFGuiDarkfall, null, new SFPoint(34, n5), new SFSize(n2 - 10 - 24 - 4, 22), new kxa(sFGuiDarkfall.awtk.awin, jze.awkw, SFComponentText$ALIGNMENT_X.LEFT, SFComponentText$ALIGNMENT_Y.MIDDLE), irh.aac(huc2), huc2));
            lft lft2 = new lft((kbr)sFGuiDarkfall, null, new SFPoint(n2, n5 + 1), null, SFControlButton$Mode.Click, sFGuiDarkfall.awyr, sFGuiDarkfall.awtk.awpy);
            lft2.pti().aaa(true, new san(this, huc2));
            this.ctrt.aal(lft2);
            n5 += 22;
        }
        lfp lfp3 = lfp2 = new lfp((kbr)sFGuiDarkfall, null, new SFPoint(10, n3 - 10 - n6), new SFSize(240, n6), SFControlButton$Mode.Click, sFGuiDarkfall.awyx, nfb.cxuf.fjh());
        lfp2.pti().aaa(true, new sao(this, lfp3));
        this.ctrt.aal(lfp2);
        this.ctrt.bew(false);
        this.ctrt.ahl(Math.max(0, this.ovt() - 260 - 6), 36);
        this.aal(this.ctrt);
    }

    void yfa() {
        if (this.ctrj == null) {
            return;
        }
        int n = Math.max(200, this.ovt() - 40);
        int n2 = Math.min(560, n);
        if (this.ctrr && (this.ctrl == null || this.ctrn || this.ctrm == null && this.ctrl.ovt() != n2)) {
            this.ctrn = false;
            if (this.ctrl != null) {
                this.ctrl.ous();
            }
            if (this.ctrm == null) {
                this.ctrl = this.arpp.aay("Map Selection Inspector", n2, 110);
                this.ctrl.aal(new SFComponentText(this.nhr(), null, new SFPoint(14, 0), new SFSize(n2 - 28, 110), new kxa(this.nhr().awtk.awin, sjj.cwce, SFComponentText$ALIGNMENT_X.CENTER, SFComponentText$ALIGNMENT_Y.MIDDLE), nfb.cxud.fjh()));
            } else {
                kdu[] kduArray = this.ctrm.toArray(new kdu[this.ctrm.size()]);
                kbb kbb2 = this.nhr().axbw;
                SFSize sFSize = kba.aaa(this.nhr(), kbb2, null, kduArray, null);
                int n3 = Math.min(n, sFSize.W + 16);
                int n4 = Math.min(Math.max(60, this.ovu() - 16 - 60), sFSize.H + 16);
                this.ctrl = this.arpp.aay("Map Selection Inspector", n3, n4);
                this.ctrl.aal(new kba(this.nhr(), null, new SFPoint(8, 8), sFSize, kbb2, null, kduArray, null));
            }
            this.aal(this.ctrl);
        }
        if (this.ctrl != null) {
            this.ctrl.bew(!this.ctrr);
            this.ctrl.ahl((this.ovt() - this.ctrl.ovt()) / 2, this.ovu() - 6 - this.ctrl.ovu());
        }
        if (this.ctse != null) {
            this.ctse.ovx();
        }
    }

    void imx() {
        this.arpi.bgn(this.arpv);
        this.nil();
    }

    private void nij() {
        this.nil();
    }

    private void nid() {
        this.nil();
    }

    private void nib() {
    }

    private void nia() {
        this.nim();
    }

    private SFVector2 nik() {
        SFVector3 sFVector3 = this.nhs().aofz.obb();
        SFVector2 sFVector2 = new SFVector2(sFVector3.x, sFVector3.z);
        return sFVector2;
    }

    private void nil() {
        boolean bl = false;
        if (this.arpv) {
            bl = true;
        } else {
            SFPoint sFPoint = this.aah(this.nik());
            int n = this.ovw().getCenterPoint().distanceLengthSquared(sFPoint);
            bl = (float)n < this.nhr().annr.anlq;
        }
        this.arph.bga(bl);
    }

    private void nim() {
        this.arpj.bga(this.arpm.stk());
        this.arpl.bga(this.arpm.stl());
    }

    void nin() {
        SFPoint sFPoint = this.ovw().getCenterPoint();
        this.aaa(this.nik(), sFPoint);
    }

    void nio() {
        this.nhr().ante.abg(1, false);
    }

    void nip() {
        this.nhr().ante.abg(-1, false);
    }

    void niq() {
        boolean bl = this.nir();
        this.arpo.bfc(bl);
    }

    boolean nir() {
        if (!this.Initialized) {
            return false;
        }
        if (this.own()) {
            return true;
        }
        if (this.ovj() != null && this.ovj().own()) {
            return true;
        }
        if (this.ctse != null) {
            return true;
        }
        SFComponent sFComponent = this.axfv.ozq();
        return sFComponent != null && this.aaq(sFComponent);
    }

    private void bal(boolean bl) {
        this.arpg.aab(bl, this.arpn);
        this.ctrj.aab(bl, this.arpn);
        for (int i = 0; i < 3; ++i) {
            this.ctre[i].aab(bl, this.arpn);
            this.ctrf[i].aab(bl, this.arpn);
        }
        this.ctrh.aab(bl, this.arpn);
        this.ctri.aab(bl, this.arpn);
        this.ctrs.aab(bl, this.arpn);
        this.nhr().axkj.rym().aaa(bl, this.ctsw);
        this.ctrk.aab(bl, this.arpn);
        this.arph.pti().aaa(bl, this.arpr);
        this.arpi.pti().aaa(bl, this.arpu);
        this.arpj.pti().aaa(bl, this.arps);
        this.arpl.pti().aaa(bl, this.arpt);
    }
}

