// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gui.darkfall;

import java.util.LinkedList;
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.darkfall.SFGuiItemClass;
import spenefett.gui.darkfall.SFGuiManagerDarkfall;
import spenefett.gui.darkfall.SFWindowHotbar$StateEnum;
import spenefett.gui.framework.SFComponent;
import spenefett.gui.framework.components.controls.SFControlButton;
import spenefett.gui.framework.components.controls.SFControlButton$Mode;
import spenefett.util.SFCursor;
import spenefett.util.SFDimension;
import spenefett.util.SFPersistence;
import spenefett.util.SFPoint;
import spenefett.util.SFRectangle;
import spenefett.util.SFSize;

public class SFWindowHotbar
extends hus
implements ndu {
    private final SFGuiDarkfall aoti;
    private final kug aotj;
    private final kvo aotk;
    private final SFControlButton aotl;
    private final SFControlButton aotm;
    private final lft aotn;
    private final lft aoto;
    private final kay ascs;
    private final ihr aotq;
    private final nra aotr;
    private final nra aots;
    private final ihv aott;
    private boolean csfk;
    public final nqn aotu = new nqn(SFWindowHotbar$StateEnum.class);
    public final nqm aotv = this.aotu.ssx();
    private final nqm aotw = this.aotu.ssx();
    public static int aotx = 1;
    private static final int csfl = 2;
    private static final int csfm = 155;
    private static final int csfn = 7;
    private static final int csfo = Integer.MIN_VALUE;
    private static final int csfp = 4;
    private static final int csfq = -2;
    private final boolean csfr;
    private final sex csfs;
    private final ndk aotz = new hvo(this);
    private final ndk aoua = new hvr(this);
    private final ndk aoub = new hvs(this);
    private final ndk aouc = new hvt(this);
    private final ndk aoud = new hvu(this);
    private final ndk aoue = new hvv(this);
    private final ndk aoug = new hvw(this);
    private final ndk aouh = new hvx(this);
    private final ndk aoui = new hvy(this);
    private final lmh aouj = new hvp(this);
    public boolean Initialized;
    private kcz aouk;
    private int csft = Integer.MIN_VALUE;

    public SFWindowHotbar(SFGuiDarkfall sFGuiDarkfall, String string, SFPoint sFPoint, ndk ndk2) {
        this(sFGuiDarkfall, string, sFPoint, sFGuiDarkfall.crii.xuw(), ndk2);
    }

    private SFWindowHotbar(SFGuiDarkfall sFGuiDarkfall, String string, SFPoint sFPoint, boolean bl, ndk ndk2) {
        this(sFGuiDarkfall, string, sFPoint, bl, bl ? sFGuiDarkfall.crhu : sFGuiDarkfall.anpv, ndk2);
    }

    private SFWindowHotbar(SFGuiDarkfall sFGuiDarkfall, String string, SFPoint sFPoint, boolean bl, hvf hvf2, ndk ndk2) {
        super(sFGuiDarkfall, string, sFPoint, SFWindowHotbar.aaa(bl, SFWindowHotbar.aac(sFGuiDarkfall, bl), hvf2), hvf2, new jzq(true));
        assert (sFGuiDarkfall.annr.amrt.btyc.H == sFGuiDarkfall.annr.amru.btyc.H);
        this.aoti = sFGuiDarkfall;
        this.csfr = bl;
        this.csfs = SFWindowHotbar.byn(bl);
        this.aotr = sFGuiDarkfall.mfz().aogg.avcm;
        this.aots = sFGuiDarkfall.mfz().aogg.avco;
        this.aotw.aaa(SFWindowHotbar$StateEnum.ExpandedRight);
        this.aotv.aaa(SFWindowHotbar$StateEnum.Collapsed);
        this.aott = new ihv(sFGuiDarkfall, null, SFPoint.ZERO, bl);
        this.aal(this.aott);
        this.ascs = new kay(sFGuiDarkfall, null, SFPoint.ZERO, SFSize.btwg);
        this.aaz(this.ascs);
        this.aotq = new ihr(sFGuiDarkfall, null, new SFPoint(0, 25), jnv.avca.W, jnv.avca.H, true, ihr.aqhp, ihr.aqhq, true, bl);
        this.ascs.aal(this.aotq);
        nkh nkh2 = bl ? sFGuiDarkfall.annr.crgv : sFGuiDarkfall.annr.amsb;
        this.aotj = new kug(this.axfv, null, new SFPoint(7, this.pcz().axud.pin() + ihr.aqhp.H), nkh2.btxx);
        this.aal(this.aotj);
        this.aotk = new kvo(this.axfv, null, SFPoint.ZERO, null, nkh2);
        this.aotj.aal(this.aotk);
        this.aotl = new lft(this.axfv, null, new SFPoint(0, 2), null, SFControlButton$Mode.Click, sFGuiDarkfall.awyr, bl ? sFGuiDarkfall.annr.crgm : sFGuiDarkfall.annr.amrt);
        this.aal(this.aotl);
        this.aotm = new lft(this.axfv, null, new SFPoint(27, 2), null, SFControlButton$Mode.Click, sFGuiDarkfall.awyr, bl ? sFGuiDarkfall.annr.crgn : sFGuiDarkfall.annr.amru);
        this.aal(this.aotm);
        this.aotn = new lft((kbr)sFGuiDarkfall, null, new SFPoint(0, this.ovu() - 155), null, SFControlButton$Mode.Click, sFGuiDarkfall.awyr, bl ? sFGuiDarkfall.annr.crgo : sFGuiDarkfall.annr.amrv);
        this.aal(this.aotn);
        this.aoto = new lft((kbr)sFGuiDarkfall, null, new SFPoint(39, this.ovu() - 155), null, SFControlButton$Mode.Click, sFGuiDarkfall.awyr, bl ? sFGuiDarkfall.annr.crgp : sFGuiDarkfall.annr.amrw);
        this.aal(this.aoto);
    }

    public SFPoint abj(SFSize sFSize) {
        SFPoint sFPoint = this.aoti.anux.aaa((SFComponent)this, SFPoint.ZERO);
        SFRectangle sFRectangle = this.xyi();
        int n = sFPoint.Y + sFRectangle.Y;
        SFRectangle sFRectangle2 = this.lyt().anse.yob();
        SFSize sFSize2 = this.aoti.anux.ovl();
        if (sFRectangle2 == null) {
            sFRectangle2 = new SFRectangle(sFPoint.X + sFRectangle.X + sFRectangle.W / 2 - 8, sFPoint.Y + sFRectangle.Y + sFRectangle.H - 8, 16, 16);
        }
        int[] nArray = sgu.aad(sFRectangle2.X + sFRectangle2.W / 2, n - 4, sFRectangle2.Y + sFRectangle2.H, sFSize.W, sFSize.H, sFSize2.W, sFSize2.H, -2);
        return new SFPoint(nArray[0], nArray[1]);
    }

    public SFPoint xyh() {
        SFRectangle sFRectangle = this.xyi();
        return this.aoti.anux.aaa((SFComponent)this, new SFPoint(sFRectangle.X + sFRectangle.W / 2, sFRectangle.Y + sFRectangle.H / 2));
    }

    public void bym(boolean bl) {
        this.aott.byz(bl);
    }

    private SFRectangle xyi() {
        SFRectangle sFRectangle = this.aott.ycu();
        SFPoint sFPoint = this.aott.ovm();
        return new SFRectangle(sFPoint.X + sFRectangle.X, sFPoint.Y + sFRectangle.Y, sFRectangle.W, sFRectangle.H);
    }

    public int xyj() {
        kkv kkv2 = this.aoqk.aorp.axdw.axud;
        int n = this.csfr ? this.ovu() - kkv2.pin() - kkv2.pip() : this.ovt() - kkv2.pim() - kkv2.pio();
        int n2 = n / ihr.aqhq.W;
        return Math.max(1, Math.min(jnv.avca.W, n2));
    }

    public static void aaa(SFGuiDarkfall sFGuiDarkfall, boolean bl, int n) {
        n = Math.max(1, Math.min(jnv.avca.W, n));
        if (bl) {
            sFGuiDarkfall.crii.flh(n);
        } else {
            aotx = n;
        }
    }

    public void mpp() {
        this.aotq.mzy();
    }

    public void aag(SFGuiItemClass sFGuiItemClass) {
        this.aotq.aag(sFGuiItemClass);
    }

    public void fnb(int n) {
        this.aotq.fnb(n);
    }

    private static final SFSize aaa(boolean bl, int n, hvf hvf2) {
        kkv kkv2 = hvf2.aorp.axdw.axud;
        return SFWindowHotbar.byn(bl).aab(n, kkv2.pim(), kkv2.pin(), kkv2.pio(), kkv2.pip());
    }

    private static sex byn(boolean bl) {
        return new sex(bl, jnv.avca.W, jnv.avca.H, ihr.aqhp, ihr.aqhq);
    }

    private static int aac(SFGuiDarkfall sFGuiDarkfall, boolean bl) {
        return bl ? sFGuiDarkfall.crii.xux() : aotx;
    }

    public int xyk() {
        return SFWindowHotbar.aac(this.lyt(), this.csfr);
    }

    public void fnc(int n) {
        if (this.csfr) {
            this.lyt().crii.flh(n);
        } else {
            aotx = n;
        }
    }

    @Override
    public final boolean persistentPersist(SFPersistence sFPersistence) {
        boolean bl = false;
        boolean bl2 = sFPersistence.persist("State", this.aotv);
        bl |= bl2;
        bl |= sFPersistence.persist("PreviousState", this.aotw);
        if (sFPersistence.isReading()) {
            bl |= this.xyn();
        }
        if (bl) {
            this.imx();
        }
        return bl;
    }

    @Override
    public void cnd() {
        assert (!this.Initialized);
        this.Initialized = true;
        super.cnd();
        this.bat(true);
        this.imx();
        this.aotj.ovx();
        this.aotl.ovx();
        this.aotm.ovx();
    }

    @Override
    public void cne() {
        assert (this.Initialized);
        this.bat(false);
        super.cne();
        this.Initialized = false;
    }

    @Override
    public SFCursor mpq() {
        assert (this.Initialized);
        SFPoint sFPoint = this.ovk();
        SFComponent sFComponent = this.aaa(sFPoint, SFComponent.class);
        if (sFComponent != null) {
            int n;
            if (this.aac(sFComponent)) {
                return sFComponent.owc();
            }
            if (sFComponent == this.aotl) {
                return sFComponent.owc();
            }
            if (sFComponent == this.aotm) {
                return sFComponent.owc();
            }
            if (sFComponent == this.aotn) {
                return sFComponent.owc();
            }
            if (sFComponent == this.aoto) {
                return sFComponent.owc();
            }
            SFDimension sFDimension = this.csfr ? SFDimension.HORIZONTAL : SFDimension.VERTICAL;
            int n2 = this.aotl.aae(sFDimension);
            int n3 = n2 + this.aotl.ovl().aaf(sFDimension);
            int n4 = n = this.csfr ? sFPoint.X : sFPoint.Y;
            if (n >= n2 && n < n3) {
                return this.axfv.axla;
            }
            if (sFComponent == this.ascs) {
                return sFComponent.owc();
            }
            return this.axfv.axla;
        }
        return super.mpq();
    }

    @Override
    public void lyq() {
        assert (this.Initialized);
        if (this.xym().contains(this.ovk())) {
            this.mpg();
            return;
        }
        super.lyq();
    }

    @Override
    public void lzj() {
        super.lzj();
        SFPoint sFPoint = this.ovk();
        if (!this.xym().contains(sFPoint) && !this.aab((SFComponent)this.aott, sFPoint)) {
            return;
        }
        this.xyl();
    }

    public void xyl() {
        String string = (this.lyt().anse.yny() ? nfb.cxpi : nfb.cxph).fjh();
        this.axfv.aaa(new String[]{string, nfb.bqte.fjh()}, new ndk[]{new hvq(this), new rvu(this)});
    }

    private SFRectangle xym() {
        SFRectangle sFRectangle = new SFRectangle();
        if (this.csfr) {
            sFRectangle.X = this.aotl.aae(SFDimension.HORIZONTAL);
            sFRectangle.Y = this.aotm.aae(SFDimension.VERTICAL) + this.aotm.ovu();
            sFRectangle.W = this.aotl.ovt();
            sFRectangle.H = this.aotl.aae(SFDimension.VERTICAL) - sFRectangle.Y;
        } else {
            sFRectangle.X = this.aotl.aae(SFDimension.HORIZONTAL) + this.aotl.ovt();
            sFRectangle.Y = this.aotl.aae(SFDimension.VERTICAL);
            sFRectangle.W = this.aotm.aae(SFDimension.HORIZONTAL) - sFRectangle.X;
            sFRectangle.H = this.aotl.ovu();
        }
        return sFRectangle;
    }

    @Override
    public void lzu() {
        assert (this.Initialized);
        SFPoint sFPoint = this.ovk();
        if (this.aab((SFComponent)this.aotl, sFPoint)) {
            nlg nlg2;
            nlg nlg3;
            LinkedList<kdu> linkedList = new LinkedList<kdu>();
            linkedList.add(new kdu(this.lyt().axba, nfb.bquo.fjh()));
            lmi lmi2 = lll.bdcb;
            this.lyt();
            lmn lmn2 = SFGuiDarkfall.anuk.aaj(lmi2);
            if (lmn2 != null) {
                nlg3 = lmn2.qgx();
                nlg2 = nfb.brcd.aad(nlg3);
                linkedList.add(new kdu(this.lyt().axba, nlg2.fjh()));
            }
            lmi2 = lll.bdbz;
            this.lyt();
            lmn2 = SFGuiDarkfall.anuk.aaj(lmi2);
            if (lmn2 != null) {
                nlg3 = lmn2.qgx();
                nlg2 = nfb.brce.aad(nlg3);
                linkedList.add(new kdu(this.lyt().axba, nlg2.fjh()));
            }
            this.axfv.aaa(null, linkedList);
            return;
        }
        if (this.aab((SFComponent)this.aotm, sFPoint)) {
            nlg nlg4;
            nlg nlg5;
            LinkedList<kdu> linkedList = new LinkedList<kdu>();
            linkedList.add(new kdu(this.lyt().axba, nfb.bqup.fjh()));
            lmi lmi3 = lll.bdcc;
            this.lyt();
            lmn lmn3 = SFGuiDarkfall.anuk.aaj(lmi3);
            if (lmn3 != null) {
                nlg5 = lmn3.qgx();
                nlg4 = nfb.brcd.aad(nlg5);
                linkedList.add(new kdu(this.lyt().axba, nlg4.fjh()));
            }
            lmi3 = lll.bdbz;
            this.lyt();
            lmn3 = SFGuiDarkfall.anuk.aaj(lmi3);
            if (lmn3 != null) {
                nlg5 = lmn3.qgx();
                nlg4 = nfb.brce.aad(nlg5);
                linkedList.add(new kdu(this.lyt().axba, nlg4.fjh()));
            }
            this.axfv.aaa(null, linkedList);
            return;
        }
        super.lzu();
    }

    @Override
    public void mpr() {
        super.mpr();
        this.mpu();
    }

    @Override
    public void mps() {
        super.mps();
        this.csft = Integer.MIN_VALUE;
        this.ovj().aaa((SFComponent)this, (float)this.axfv.ozj());
        this.aouk = null;
        this.imx();
    }

    @Override
    public void lzw() {
        super.lzw();
        if (this.csfr && this.csft != Integer.MIN_VALUE) {
            this.ahl(this.ovm().X, this.csft - this.ovu());
        }
        this.imx();
    }

    @Override
    public boolean agi(int n, int n2) {
        if (!super.agi(n, n2)) {
            return false;
        }
        SFRectangle sFRectangle = this.getClientRect();
        if (this.csfr ? n < sFRectangle.X + sFRectangle.W + 2 : n2 < sFRectangle.X + sFRectangle.H + 2) {
            return true;
        }
        n = this.aott.aaa((SFComponent)this, SFDimension.HORIZONTAL, n);
        n2 = this.aott.aaa((SFComponent)this, SFDimension.VERTICAL, n2);
        return this.aott.ahn(n, n2);
    }

    public void imx() {
        boolean bl = this.mpv() != SFWindowHotbar$StateEnum.Collapsed;
        hpj hpj2 = this.lyt().annr;
        int n = this.xyk();
        if (n > 1) {
            this.aotn.aaa(this.csfr ? hpj2.crgo : hpj2.amrv);
        } else {
            this.aotn.aaa(this.csfr ? hpj2.crgq : hpj2.amrx);
        }
        if (n < 10) {
            this.aoto.aaa(this.csfr ? hpj2.crgp : hpj2.amrw);
        } else {
            this.aoto.aaa(this.csfr ? hpj2.crgr : hpj2.amry);
        }
        int n2 = this.csfr ? this.pcy().H : this.pcy().W;
        SFPoint sFPoint = this.csfs.art(this.aotr.sti(), n2);
        this.aotq.aaa(sFPoint, bl ? 0.0f : (float)this.lyt().ozj());
        this.aab(this.aotl, 0, 2);
        this.aab(this.aotm, this.xyo() - this.abq((SFComponent)this.aotm).W, 2);
        this.aab(this.aotn, 0, this.xyp() - 155);
        this.aab(this.aoto, this.xyo() - this.abq((SFComponent)this.aoto).W, this.xyp() - 155);
        if (this.csfr) {
            this.aotj.ahl(this.pcz().axud.pim() + ihr.aqhp.H - 1, this.ovu() - this.pcz().axud.pip() - ihr.aqhq.W - 2);
        }
        this.mpu();
    }

    public void aaa(SFWindowHotbar$StateEnum sFWindowHotbar$StateEnum, boolean bl) {
        if (sFWindowHotbar$StateEnum == this.aotv.sss()) {
            return;
        }
        this.aotw.aaa(this.aotv);
        boolean bl2 = this.aotv.aaa(sFWindowHotbar$StateEnum);
        assert (bl2);
        this.bbj(bl);
    }

    private void bbj(boolean bl) {
        float f = bl ? (float)this.axfv.ozj() : 0.0f;
        SFSize sFSize = SFWindowHotbar.aaa(this.csfr, this.xyk(), this.aoqk);
        if (this.csfr && this.csft == Integer.MIN_VALUE) {
            this.csft = this.ovm().Y + this.ovu();
        }
        if (this.aouk == null) {
            this.aouk = new kcz(this.axfv.axkj, this);
        }
        this.aouk.aab(sFSize, f);
        this.imx();
    }

    private boolean xyn() {
        SFSize sFSize;
        if (!this.csfr) {
            for (int i = 1; i <= jnv.avca.W; ++i) {
                if (!SFWindowHotbar.aaa(false, i, this.aoqk).aaw(this.ovl())) continue;
                return false;
            }
        }
        if ((sFSize = SFWindowHotbar.aaa(this.csfr, this.xyk(), this.aoqk)).aaw(this.ovl())) {
            return false;
        }
        this.aak(sFSize);
        return true;
    }

    private void aab(SFComponent sFComponent, int n, int n2) {
        SFSize sFSize = this.abq(sFComponent);
        SFRectangle sFRectangle = sex.aaa(this.csfr, this.xyo(), n, n2, sFSize.W, sFSize.H);
        sFComponent.ahl(sFRectangle.X, sFRectangle.Y);
    }

    private SFSize abq(SFComponent sFComponent) {
        return sex.aab(this.csfr, sFComponent.ovt(), sFComponent.ovu());
    }

    private int xyo() {
        return this.csfr ? this.ovu() : this.ovt();
    }

    private int xyp() {
        return this.csfr ? this.ovt() : this.ovu();
    }

    public SFGuiDarkfall lyt() {
        return (SFGuiDarkfall)this.axfv;
    }

    protected SFGuiManagerDarkfall lyu() {
        return this.lyt().mfz();
    }

    public void cxx(int n) {
        assert (n == 1 || n == -1);
        int n2 = this.aotr.sti();
        if ((n2 += n) < 0) {
            n2 = jnv.avca.W - 1;
        } else if (n2 >= jnv.avca.W) {
            n2 = 0;
        }
        this.aotr.eag(n2);
    }

    private void mpu() {
        kkv kkv2 = this.aoqk.aorp.axdw.axud;
        int n = this.csfr ? kkv2.pio() : kkv2.pip();
        this.aab(this.aott, 0, this.xyp() - n);
        if (this.Initialized) {
            this.lyt().anse.aaa(this);
        }
    }

    @Override
    public void owz() {
        super.owz();
        if (this.Initialized && !this.csfk) {
            this.csfk = true;
            try {
                this.lyt().anse.aaa(this);
            }
            finally {
                this.csfk = false;
            }
        }
    }

    private SFWindowHotbar$StateEnum mpv() {
        if (this.aouk != null && this.aotw.sss() != SFWindowHotbar$StateEnum.Collapsed) {
            return (SFWindowHotbar$StateEnum)this.aotw.sss();
        }
        return (SFWindowHotbar$StateEnum)this.aotv.sss();
    }

    public void mpw() {
        if (!this.lyt().mgd() && this.lyt().anvb.mdv().sse()) {
            this.aaa(SFWindowHotbar$StateEnum.Collapsed, true);
        }
    }

    public void mpx() {
        SFWindowHotbar$StateEnum sFWindowHotbar$StateEnum;
        if (this.aotv.sss() == SFWindowHotbar$StateEnum.Collapsed) {
            sFWindowHotbar$StateEnum = this.aotw.sss() != SFWindowHotbar$StateEnum.Collapsed ? (SFWindowHotbar$StateEnum)this.aotw.sss() : SFWindowHotbar$StateEnum.ExpandedRight;
            this.fnc(10);
        } else {
            sFWindowHotbar$StateEnum = SFWindowHotbar$StateEnum.Collapsed;
            this.fnc(1);
        }
        this.aaa(sFWindowHotbar$StateEnum, true);
    }

    private void bat(boolean bl) {
        this.aotr.sqw().aaa(bl, this.aoug);
        this.aots.sqw().aaa(bl, this.aouh);
        this.aotn.pti().aaa(bl, this.aotz);
        this.aoto.pti().aaa(bl, this.aoua);
        this.aotl.pti().aaa(bl, this.aoud);
        this.aotm.pti().aaa(bl, this.aoue);
        this.lyt().mgb().aaa(bl, this.aoui);
        this.lyu().bcat.aaa(bl, lll.bddw, this.aouj);
    }
}

