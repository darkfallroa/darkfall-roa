// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.darkfall.components.SFEnchantRecipeCatalog;
import spenefett.gui.framework.colors.SFColorFactory;
import spenefett.gui.framework.colors.SFColorFactory$Color;
import spenefett.gui.framework.components.SFComponentText;
import spenefett.gui.framework.components.SFComponentText$ALIGNMENT_X;
import spenefett.gui.framework.components.SFComponentText$ALIGNMENT_Y;
import spenefett.gui.framework.components.controls.SFControlButton$Mode;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class kkl
extends kay {
    private final kvt aywa;
    kqi aywb;
    protected lev aqdc;
    private kvo aywc;
    private kyo aywd;
    private kay aywe;
    private leg aywf;
    private SFComponentText aywg;
    private SFComponentText aywh;
    private static final int aywi = 270;
    private final boolean aywj;
    private final boolean aywk;
    private let aywl;
    private lev aywm;
    private izh aywn;
    private lfp aywo;
    private final nky aywp = new nky();
    private final ndk aywq = new kkm(this);
    private final ndk aywr = new kkn(this);
    private final ndk ayws = new kko(this);

    void pic() {
        if (this.aywn == null || this.aywb == null) {
            return;
        }
        izm izm2 = (izm)this.aywn.prk();
        if (izm2 == null || izm2.nqx() || izm2.aswd == null) {
            return;
        }
        this.aywb.acp(SFEnchantRecipeCatalog.aab(izm2.aswd));
    }

    void pid() {
        String string = this.aywl != null ? this.aywl.pvj().mvl() : "";
        SFEnchantRecipeCatalog.aaa(this.aywp, string);
        if (this.aywn != null) {
            this.aywn.nqs();
        }
    }

    public kkl(SFGuiDarkfall sFGuiDarkfall, String string, SFSize sFSize, htr htr2, int[] nArray, kvt kvt2) {
        this(sFGuiDarkfall, string, sFSize, htr2, nArray, kvt2, false, false);
    }

    public kkl(SFGuiDarkfall sFGuiDarkfall, String string, SFSize sFSize, htr htr2, int[] nArray, kvt kvt2, boolean bl, boolean bl2) {
        super(sFGuiDarkfall, string, SFPoint.ZERO, sFSize);
        this.aywa = kvt2;
        this.aywj = bl;
        this.aywk = bl2;
        this.abo(SFColorFactory$Color.OFF_BLACK.getColor());
        this.aqdc = new lev((kbr)sFGuiDarkfall, null, new SFPoint(0, 0), this.oxx(), sFGuiDarkfall.axad);
        this.aal(this.aqdc);
        this.aywe = new kay(sFGuiDarkfall, null, SFPoint.ZERO, new SFSize(this.oxx().W, 36));
        this.aal(this.aywe);
        this.aywe.aaa(sFGuiDarkfall.awyn);
        this.aywe.abo(SFColorFactory$Color.OFF_BLACK.getColor());
        this.aywf = new leg(sFGuiDarkfall, null, new SFPoint(0, 5), new SFSize(80, 31), sFGuiDarkfall.axbz, 1.0, 1000.0, 1.0, 0, 1.0);
        this.aywf.ddu(this.aywe.ovt() - this.aywf.ovt());
        this.aywe.aal(this.aywf);
        this.aywg = new SFComponentText(this.axfv, null, new SFPoint(this.aywf.ovn() - 280, 2), new SFSize(275, this.aywf.ovu()), sFGuiDarkfall.awwc, "Quick grab amount");
        this.aal(this.aywg);
        this.aywh = new SFComponentText(this.axfv, null, new SFPoint(10, 5), new SFSize(this.ovt() - (this.aywg.ovt() + this.aywf.ovt()), this.aywf.ovu()), sFGuiDarkfall.awvu, "Bank /");
        this.aal(this.aywh);
        this.aqdc.ddv(this.aywe.ovu());
        this.aqdc.ddx(this.aqdc.ovu() - this.aywe.ovu());
        if (bl) {
            this.aqdc.ddu(270);
            this.aqdc.ddw(this.oxx().W - 270);
        }
        this.aywb = new kqi(sFGuiDarkfall, null, new SFPoint(1, 1), this.aqdc.ovl().aav(new SFSize(30, 10)), htr2, nArray, this.aywf.pvh(), this, bl2);
        this.aqdc.pvk().ouf().aaa(this.aywb);
        if (bl) {
            this.aak(sFGuiDarkfall);
        }
        if (!bl2 && sFGuiDarkfall.mfz().aofz.bas()) {
            this.aywc = new kvo((kbr)sFGuiDarkfall, null, SFPoint.ZERO, sFSize, sFGuiDarkfall.annr.awhl);
            this.aywc.abw(SFColorFactory.aab(0.2f, 0.2f, 0.2f, 0.8f));
            this.aal(this.aywc);
            kyp kyp2 = new kyp(sFGuiDarkfall.awtk.awiu, SFColorFactory$Color.ALERT.getColor(), jze.awkw.newShiftedBy(sFGuiDarkfall.awtk.awnm), SFComponentText$ALIGNMENT_X.CENTER, SFComponentText$ALIGNMENT_Y.MIDDLE, true, sFGuiDarkfall.awtk.awni);
            this.aywd = new kyo(this.axfv, null, SFPoint.ZERO, new SFSize(300, this.aywf.ovu()), kyp2, "Premium Account Required!");
            this.aal(this.aywd);
            SFPoint sFPoint = this.getClientRect().getPointToCenter(this.aywd.ovl());
            this.aywd.abk(sFPoint);
            this.aywd.aaa(new SFColorRGBA(25, 25, 25, 255), sFGuiDarkfall.annr.awhl);
        }
    }

    @Override
    public void cnd() {
        super.cnd();
        this.ahp(true);
    }

    @Override
    public void cne() {
        this.ahp(false);
        super.cne();
    }

    @Override
    public void lzw() {
        super.lzw();
        if (this.aywe != null) {
            this.aywe.ddw(this.oxx().W);
            this.aywf.ddu(this.aywe.ovt() - this.aywf.ovt());
            this.aywf.ovx();
            this.aywg.ddu(this.aywf.ovn() - this.aywg.ovt() - 10);
            this.aywg.ovx();
            this.aywh.ddw(this.ovt() - (this.aywg.ovt() + this.aywf.ovt()));
        }
        this.aqdc.aak(this.oxx());
        this.aqdc.ddx(this.aqdc.ovu() - this.aywe.ovu());
        if (this.aywj) {
            this.aqdc.ddu(270);
            this.aqdc.ddw(this.oxx().W - 270);
            this.aywb.ddw(this.oxx().W - 270 - 30);
            if (this.aywm != null) {
                this.aywm.ddx(this.oxx().H - this.aywm.ovo() - 4);
            }
        } else {
            this.aywb.ddw(this.oxx().W - 30);
        }
        if (this.aywc != null) {
            this.aywc.aak(this.oxx());
            this.aywc.ovx();
        }
        if (this.aywd != null) {
            SFPoint sFPoint = this.getClientRect().getPointToCenter(this.aywd.ovl());
            this.aywd.abk(sFPoint);
            this.aywd.ovx();
        }
    }

    @Override
    public boolean cww(int n) {
        if (this.aqdc.own()) {
            int n2 = Math.abs(n) * this.axfv.pac() * 10;
            int n3 = n2 * n;
            this.aywb.ddv(this.aywb.ovo() + n3);
        }
        return super.cww(n);
    }

    public void bdi(String string) {
        this.aywh.bdx(string);
    }

    private void aak(SFGuiDarkfall sFGuiDarkfall) {
        int n = this.aywe.ovu() + 4;
        this.aywl = new let(sFGuiDarkfall, null, new SFPoint(4, n), new SFSize(258, 22), sFGuiDarkfall.axag, 40);
        this.aal(this.aywl);
        this.aywo = new lfp((kbr)sFGuiDarkfall, null, new SFPoint(4, n += 26), new SFSize(258, 22), SFControlButton$Mode.Click, sFGuiDarkfall.awyx, "Show all materials");
        this.aal(this.aywo);
        this.aywm = new lev((kbr)sFGuiDarkfall, null, new SFPoint(4, n += 26), new SFSize(258, this.oxx().H - n - 4), sFGuiDarkfall.axad);
        this.aal(this.aywm);
        SFEnchantRecipeCatalog.aaa(this.aywp, null);
        this.aywn = new izh(sFGuiDarkfall, null, SFPoint.ZERO, SFSize.btwg, this.aywp);
        this.aywm.pvk().ouf().aaa(this.aywn);
        this.aywn.nqs();
    }

    private void ahp(boolean bl) {
        if (this.aywj && this.aywn != null) {
            this.aywn.bavg.pbq().aaa(bl, this.aywq);
            this.aywl.pvj().mvk().aaa(bl, this.aywr);
            this.aywo.pti().aaa(bl, this.ayws);
        }
    }
}

