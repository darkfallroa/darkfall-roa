// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedList;
import java.util.List;
import spenefett.gui.darkfall.SFDocumentOptionsGui;
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.darkfall.components.SFHideBackgroundBinding;
import spenefett.gui.framework.SFComponent;
import spenefett.gui.framework.components.SFComponentText;
import spenefett.gui.framework.components.controls.SFControlButton;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFPoint;
import spenefett.util.SFRectangle;
import spenefett.util.SFSize;

public class hus
extends jzp
implements jzw {
    public final hvf aoqk;
    private final SFControlButton aoql;
    private final SFControlButton aoqm;
    final ldd aoqn;
    private final SFControlButton aoqo;
    private final SFControlButton aoqp;
    private final kug aoqq;
    private final SFComponentText aoqr;
    private final ndk aoqs;
    private final ndk aoqt;
    private final ndk aoqu = new hut(this);
    private final ndk aoqv = new huu(this);
    private final ndk aoqw = new huv(this);
    private final ndk aoqx = new huw(this);
    private final ndk aoqy = new hux(this);
    boolean Initialized;
    private nlg ahxs;
    boolean ere = true;
    private kap aoqz;
    private float aora = 1.0f;
    private boolean aorb = true;
    private boolean csff = false;
    private int cjyv = Integer.MAX_VALUE;
    private int cjyw = 0;
    private ndk csfg;
    private SFHideBackgroundBinding csfh;
    private SFColorRGBA csfi;

    public hus(SFGuiDarkfall sFGuiDarkfall, String string, SFPoint sFPoint, SFSize sFSize, hvf hvf2, kea ... keaArray) {
        this(sFGuiDarkfall, string, sFPoint, sFSize, hvf2, true, hus.aaa(keaArray));
    }

    private hus(SFGuiDarkfall sFGuiDarkfall, String string, SFPoint sFPoint, SFSize sFSize, hvf hvf2, boolean bl, List list) {
        this(sFGuiDarkfall, string, sFPoint, sFSize, hvf2, list);
        assert (nfe.bpc((boolean)bl));
        assert (list.size() == 0);
    }

    protected hus(SFGuiDarkfall sFGuiDarkfall, String string, SFPoint sFPoint, SFSize sFSize, hvf hvf2, List list) {
        super((jzh)sFGuiDarkfall, string, sFPoint, sFSize, hvf2.aorp, list);
        nlg nlg2 = null;
        ndk ndk2 = null;
        ndk ndk3 = null;
        boolean bl = false;
        boolean bl2 = false;
        boolean bl3 = false;
        boolean bl4 = false;
        lfv lfv2 = list.iterator();
        while (lfv2.hasNext()) {
            kea kea2 = (kea)lfv2.next();
            if (kea2 instanceof hvc) {
                nlg2 = ((hvc)kea2).aorm;
            } else if (kea2 instanceof huy) {
                ndk2 = ((huy)kea2).aori;
            } else if (kea2 instanceof huz) {
                ndk3 = ((huz)kea2).aorj;
            } else if (kea2 instanceof hva) {
                bl = ((hva)kea2).aork;
            } else if (kea2 instanceof hvb) {
                bl2 = ((hvb)kea2).aorl;
            } else if (kea2 instanceof hvd) {
                bl3 = ((hvd)kea2).aorn;
            } else {
                if (!(kea2 instanceof hve)) continue;
                bl4 = ((hve)kea2).aoro;
            }
            lfv2.remove();
        }
        this.aoqk = hvf2;
        this.ahxs = nlg2;
        this.aoqs = ndk2;
        this.aoqt = ndk3;
        if (nlg2 != null) {
            this.aoqq = new kug(this.axfv, null, SFPoint.ZERO, SFSize.btwg);
            this.aal((SFComponent)this.aoqq);
            this.aoqr = new SFComponentText(this.axfv, null, SFPoint.ZERO, SFSize.btwg, sFGuiDarkfall.awvz, this.ahxs.fjh());
            this.aoqq.aal((SFComponent)this.aoqr);
        } else {
            this.aoqq = null;
            this.aoqr = null;
        }
        if (this.axtn != null) {
            this.aoql = new lft(this.axfv, null, SFPoint.ZERO, null, SFControlButton.Mode.Click, sFGuiDarkfall.awyr, sFGuiDarkfall.awtk.awpy);
            this.aoql.pti().aaa(true, (ndm)this.axtn);
            this.aal((SFComponent)this.aoql);
        } else {
            this.aoql = null;
        }
        if (bl) {
            lfv2 = sFGuiDarkfall.axan;
            if (bl2) {
                lfv2 = sFGuiDarkfall.axao;
            }
            this.aoqm = new lfu(this.axfv, null, SFPoint.ZERO, lfv2.bbvg.btyc, lfv2);
            this.aoqm.pti().aaa(true, (ndm)this.aoqv);
            this.aal((SFComponent)this.aoqm);
            this.aoqm.bgn(this.ere);
        } else {
            this.aoqm = null;
        }
        if (bl3) {
            lfv2 = sFGuiDarkfall.awtk.awqe;
            if (bl4) {
                lfv2 = sFGuiDarkfall.awtk.awqf;
            }
            this.aoqn = new ldd(this.axfv, null, SFPoint.ZERO, lfv2.btyc, sFGuiDarkfall.axaq, (nki)lfv2, 0.3, 1.0, true, (double)this.aora, 0.01, this.aoqu);
            this.aal((SFComponent)this.aoqn);
        } else {
            this.aoqn = null;
        }
        if (this.aoqs != null) {
            this.aoqo = new lft(this.axfv, null, SFPoint.ZERO, null, SFControlButton.Mode.Click, sFGuiDarkfall.awyr, sFGuiDarkfall.awtk.awqr);
            this.aoqo.pti().aaa(true, (ndm)this.aoqs);
            this.aal((SFComponent)this.aoqo);
        } else {
            this.aoqo = null;
        }
        if (this.aoqt != null) {
            this.aoqp = new lft(this.axfv, null, SFPoint.ZERO, null, SFControlButton.Mode.Click, sFGuiDarkfall.awyr, sFGuiDarkfall.awtk.awqc);
            this.aoqp.pti().aaa(true, (ndm)this.aoqt);
            this.aal((SFComponent)this.aoqp);
        } else {
            this.aoqp = null;
        }
    }

    public void mpb() {
        this.aoqm.ovx();
        this.aoqn.ovx();
    }

    public final boolean mpc() {
        return this.ere;
    }

    public final void aan(boolean bl, boolean bl2) {
        if (bl == this.ere) {
            return;
        }
        this.ere = bl;
        if (this.Initialized) {
            this.bbi(bl2);
        }
    }

    public final boolean aah(nlg nlg2) {
        if (nlg2.aal(this.ahxs)) {
            return false;
        }
        this.ahxs = nlg2;
        if (this.aoqr != null) {
            this.aoqr.bdx(this.ahxs.fjh());
        }
        return true;
    }

    public final hvf mpd() {
        return this.aoqk;
    }

    public final void aao(boolean bl, boolean bl2) {
        if (this.aoqz == null) {
            assert (bl);
            return;
        }
        this.aoqz.aau(bl, bl2);
    }

    public final boolean mpe() {
        if (this.aoqz == null) {
            return true;
        }
        return this.aoqz.pck();
    }

    public final float mpf() {
        return this.aora;
    }

    public final boolean asw(float f) {
        if (nfu.abs((float)f, (float)this.aora)) {
            return false;
        }
        this.aora = f;
        this.mpl();
        return true;
    }

    public final boolean aac(SFComponent sFComponent) {
        if (sFComponent == null) {
            return false;
        }
        return sFComponent == this.aoql || sFComponent == this.aoqm || sFComponent == this.aoqn;
    }

    public final void mpg() {
        this.lyt().anuw.aaa((SFComponent)this, this.axfv.ozi());
    }

    public final void lyn() {
    }

    public final void lyo() {
    }

    public final boolean aaa(kay kay2, boolean bl) {
        assert (nfe.ahn((Object[])new Object[]{kay2}));
        if (!bl) {
            SFPoint sFPoint = this.lyt().anuw.otr();
            this.abk(sFPoint);
            koo koo2 = (koo)kay2;
            koo2.aab((lay)((Object)this));
        }
        return true;
    }

    public final void lyp() {
    }

    public void cnd() {
        assert (!this.Initialized);
        super.cnd();
        this.Initialized = true;
        this.bal(true);
        this.bbi(false);
    }

    public void cne() {
        assert (this.Initialized);
        this.aan(true, false);
        this.bal(false);
        super.cne();
        this.Initialized = false;
    }

    protected SFColorRGBA mph() {
        if (this.aoqr != null && this.aoqr.ouu()) {
            if (this.owp()) {
                this.aoqr.aab(this.lyt().awwa);
            } else {
                this.aoqr.aab(this.lyt().awvz);
            }
        }
        return super.mph();
    }

    protected void mpi() {
        super.mpi();
        if (this.ahxs != null) {
            SFRectangle sFRectangle = this.ovw();
            sFRectangle = sFRectangle.newExpanded(-this.aoqk.aorq.X, -this.aoqk.aorq.Y - 3);
            sFRectangle.H = 16;
            this.aoqq.aai(sFRectangle);
            sFRectangle = new SFRectangle(SFPoint.ZERO, sFRectangle.getSize());
            this.aoqr.aai(sFRectangle);
        }
        int n = this.ovt();
        int n2 = 0;
        if (this.aoqk.aorr != null) {
            n -= -this.aoqk.aorr.X;
            n2 -= -this.aoqk.aorr.Y;
        }
        if (this.aorb && this.aoql != null) {
            this.aoql.ahl(n -= this.aoql.ovt(), n2);
            n -= -this.aoqk.aors;
        }
        if (this.aorb && this.aoqm != null) {
            this.aoqm.ahl(n -= this.aoqm.ovt(), n2);
            n -= -this.aoqk.aors;
        }
        if (this.aorb && this.aoqo != null) {
            this.aoqo.ahl(n -= this.aoqo.ovt(), n2);
            n -= -this.aoqk.aors;
        }
        if (this.aorb && this.aoqp != null) {
            this.aoqp.ahl(n -= this.aoqp.ovt(), n2);
            n -= -this.aoqk.aors;
        }
        if (this.aorb && this.aoqn != null) {
            this.aoqn.ahl(n -= this.aoqn.ovt(), n2);
            n -= -this.aoqk.aors;
        }
        this.cjyv = n;
        this.cjyw = 0;
        if (this.aoql != null) {
            this.cjyw = Math.max(this.cjyw, this.aoql.ovo() + this.aoql.ovu());
        }
        if (this.aoqm != null) {
            this.cjyw = Math.max(this.cjyw, this.aoqm.ovo() + this.aoqm.ovu());
        }
        if (this.aoqo != null) {
            this.cjyw = Math.max(this.cjyw, this.aoqo.ovo() + this.aoqo.ovu());
        }
        if (this.aoqp != null) {
            this.cjyw = Math.max(this.cjyw, this.aoqp.ovo() + this.aoqp.ovu());
        }
        if (this.aoqn != null) {
            this.cjyw = Math.max(this.cjyw, this.aoqn.ovo() + this.aoqn.ovu());
        }
        if (this.pcu() != null && this.cjyw > this.pcu().ovo()) {
            SFComponent[] sFComponentArray;
            for (SFComponent sFComponent : sFComponentArray = new SFComponent[]{this.aoqp, this.aoqo, this.aoqn, this.aoqm, this.aoql}) {
                if (sFComponent == null || sFComponent.ovj() != this) continue;
                sFComponent.ovx();
            }
        }
        if (this.pcu() instanceof qzh) {
            ((qzh)this.pcu()).vzf();
        }
    }

    public final int xyd() {
        if (this.aoqr == null || this.aoqq == null) {
            return 0;
        }
        return this.aoqq.ovn() + this.aoqr.ovn() + this.aoqr.pqk();
    }

    public final void aan(ndk ndk2) {
        this.csfg = ndk2;
    }

    public void lzj() {
        super.lzj();
        if (this.csfg != null && this.ovk().Y < Math.max(24, this.cjyw)) {
            this.csfg.observeEvent();
        }
    }

    public final int vwv() {
        return this.cjyv;
    }

    public final int vww() {
        return this.cjyw;
    }

    public final void byi(boolean bl) {
        this.csff = bl;
    }

    public SFRectangle xye() {
        if (!this.csff) {
            return super.xye();
        }
        SFRectangle sFRectangle = this.getClientRect();
        int n = Math.min(sFRectangle.Y, this.ovu() - 1);
        return new SFRectangle(sFRectangle.X, n, Math.max(1, sFRectangle.W), this.ovu() - n);
    }

    public void bbh(boolean bl) {
        this.aorb = bl;
    }

    public void agd(int n, int n2) {
        if (this.aoqp != null) {
            this.aoqp.ahm(n, n2);
        }
        if (this.aoql != null) {
            this.aoql.ahm(n, n2);
        }
        if (this.aoqm != null) {
            this.aoqm.ahm(n, n2);
        }
        if (this.aoqn != null) {
            this.aoqn.ahm(n, n2);
        }
    }

    public void age(int n, int n2) {
        if (this.aoqp != null) {
            this.aoqp.ahl(n, n2);
        }
    }

    public SFPoint uxt() {
        if (this.aoqp == null) {
            return null;
        }
        return this.aoqp.ovm();
    }

    public int jdj() {
        return this.aoql != null ? this.aoql.ovo() : 0;
    }

    public int wjt() {
        return this.aoql != null ? this.aoql.ovu() : 0;
    }

    public SFSize uxu() {
        if (this.aoqp == null) {
            return SFSize.btwg;
        }
        return this.aoqp.ovl();
    }

    public void agf(int n, int n2) {
        if (this.aoql != null) {
            this.aoql.ahl(n, n2);
        }
    }

    public void agg(int n, int n2) {
        if (this.aoqm != null) {
            this.aoqm.ahl(n, n2);
        }
    }

    public void agh(int n, int n2) {
        if (this.aoqm != null) {
            this.aoqn.ahl(n, n2);
        }
    }

    public void lzu() {
        assert (this.Initialized);
        if (this.aoql != null && this.aoql.own()) {
            LinkedList<kdu> linkedList = new LinkedList<kdu>();
            linkedList.add(new kdu(this.lyt().axba, nfb.bqui.fjh()));
            this.axfv.aaa(null, linkedList);
            return;
        }
        if (this.aoqm != null && this.aoqm.own()) {
            LinkedList<kdu> linkedList = new LinkedList<kdu>();
            linkedList.add(new kdu(this.lyt().axba, nfb.bquj.fjh()));
            this.axfv.aaa(null, linkedList);
            return;
        }
        if (this.aoqp != null && this.aoqp.own()) {
            LinkedList<kdu> linkedList = new LinkedList<kdu>();
            linkedList.add(new kdu(this.lyt().axba, nfb.bquk.fjh()));
            this.axfv.aaa(null, linkedList);
            return;
        }
        if (this.aoqn != null && this.aoqn.own()) {
            LinkedList<kdu> linkedList = new LinkedList<kdu>();
            linkedList.add(new kdu(this.lyt().axba, nfb.bqul.fjh()));
            this.axfv.aaa(null, linkedList);
            return;
        }
        super.lzu();
    }

    protected void aaa(boolean bl, SFComponent sFComponent, int n) {
        super.aaa(bl, sFComponent, n);
        if (this.aoqz != null) {
            this.aoqz.aaa(bl, sFComponent);
        }
    }

    protected boolean lzx() {
        if (!super.lzx()) {
            return false;
        }
        if (!this.lyt().anuw.ots()) {
            SFComponent sFComponent = this.lyt().anuw.otn();
            return sFComponent == this;
        }
        return true;
    }

    protected void mpj() {
        if (this.lyt().anuw.ots()) {
            this.lyt().anuw.aaa((SFComponent)this, this.axfv.ozi());
        }
    }

    protected float mpk() {
        return this.lyt().aam(this.ere, this.oti()) * this.aora;
    }

    protected void bbi(boolean bl) {
        assert (this.Initialized);
        boolean bl2 = this.lyt().mgd();
        if (!bl2) {
            if (this.aoqm != null) {
                this.aoqm.bew(true);
            }
            if (this.aoql != null) {
                this.aoql.bew(true);
            }
            if (this.aoqn != null) {
                this.aoqn.bew(true);
            }
            if (this.aoqp != null) {
                this.aoqp.bew(true);
            }
        } else {
            if (this.aoqm != null) {
                this.aoqm.bew(false);
            }
            if (this.aoql != null) {
                this.aoql.bew(false);
            }
            if (this.aoqn != null) {
                this.aoqn.bew(false);
            }
            if (this.aoqp != null) {
                this.aoqp.bew(false);
            }
        }
        if (this.ere) {
            if (this.aoqz != null) {
                this.aoqz.aau(bl2 || this.ere, false);
                this.aoqz.pcf();
                this.aoqz = null;
            }
        } else {
            if (this.aoqz == null) {
                this.aoqz = this.lyt().aaa((lay)((Object)this));
            }
            this.aoqz.aau(bl2 || this.ere, bl);
        }
        if (this.aoqm != null) {
            this.aoqm.bgn(this.ere);
        }
        this.psg();
    }

    protected void mpl() {
        if (this.aoqn != null) {
            this.aoqn.ahs((double)this.aora);
        }
        this.psg();
    }

    private SFGuiDarkfall lyt() {
        return (SFGuiDarkfall)((Object)this.axfv);
    }

    protected static final List aaa(kea[] keaArray) {
        return new ArrayList<kea>(Arrays.asList(keaArray));
    }

    protected static final List aaa(List list, kea ... keaArray) {
        for (kea kea2 : keaArray) {
            list.add(kea2);
        }
        return list;
    }

    public final void aaf(SFDocumentOptionsGui.HideBackgroundWindow hideBackgroundWindow) {
        this.aaa(hideBackgroundWindow, true);
    }

    public final void aaa(SFDocumentOptionsGui.HideBackgroundWindow hideBackgroundWindow, boolean bl) {
        this.csfh = new SFHideBackgroundBinding(this.lyt(), hideBackgroundWindow).abz((SFComponent)this.axtl).aca((SFComponent)(bl ? this.aoqr : null)).aaa((seu)new rvt(this));
    }

    void byj(boolean bl) {
        if (!(this.pcu() instanceof laz)) {
            return;
        }
        kvo kvo2 = ((laz)this.pcu()).psi();
        if (kvo2 == null) {
            return;
        }
        if (this.csfi == null) {
            this.csfi = kvo2.pof();
        }
        kvo2.abw(bl ? new SFColorRGBA(1.0f, 1.0f, 1.0f, 0.0f) : this.csfi);
    }

    public final boolean xyf() {
        return this.csfh != null && this.csfh.ykd();
    }

    public final SFHideBackgroundBinding xyg() {
        return this.csfh;
    }

    protected void byk(boolean bl) {
    }

    private void bal(boolean bl) {
        if (this.csfh != null) {
            this.csfh.bdb(bl);
        }
        this.lyt().anvb.mdd().sqw().aaa(bl, (ndm)this.aoqx);
        this.lyt().anvb.mdo().sqw().aaa(bl, (ndm)this.aoqy);
        this.lyt().anvb.mdp().sqw().aaa(bl, (ndm)this.aoqy);
        this.lyt().mgb().aaa(bl, (ndm)this.aoqw);
    }

    static /* synthetic */ void aaa(hus hus2) {
        hus2.psg();
    }

    public final SFComponentText localChatTitle() {
        return this.aoqr;
    }

    public final void localChatMove() {
        this.mpj();
    }
}

