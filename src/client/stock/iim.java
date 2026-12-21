// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.darkfall.SFHudBarLayout;
import spenefett.gui.darkfall.SFHudBarLayout$Slot;
import spenefett.gui.darkfall.managers.SFManagerForCharacter;
import spenefett.gui.framework.SFComponent;
import spenefett.gui.framework.components.controls.SFControlButton$Mode;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFDimension;
import spenefett.util.SFGameTime;
import spenefett.util.SFPoint;
import spenefett.util.SFRectangle;
import spenefett.util.SFSize;

public class iim
extends iif {
    private final kyo aqki;
    final iup aqkj;
    final iuh chbg;
    final iuh chbh;
    final iup aqkm;
    private final kyo ctjj;
    private static final int ctjk = 420;
    private static final int ctjl = 18;
    final iup aqkn;
    final iup aqko;
    final iup aqkp;
    final iup aqkq;
    final kyo aqkr;
    private final iak aqks;
    final kyo aqkt;
    final lfp aqku;
    final iup aqkv;
    final kyo aqkw;
    final kyo aqkx;
    final kyo aqky;
    final kyo aqkz;
    private jdz aqla;
    private jdz aqlb;
    private kvo cihx;
    private int cihy = -1;
    private static final nkh[] cihz = new nkh[]{new nkh(32, 32, "gui/powerbar/powerbar_01.dds"), new nkh(32, 32, "gui/powerbar/powerbar_02.dds"), new nkh(32, 32, "gui/powerbar/powerbar_03.dds"), new nkh(32, 32, "gui/powerbar/powerbar_04.dds")};
    private double aqlc;
    private double aqld;
    private final ndk aqle = new iin(this);
    private final ndk aqlf = new iio(this);
    final ndk aqlg = new iip(this);
    final ndk aqlh = new iiq(this);
    private final ndk ciia = new iir(this);
    private final ndk aqli = new iis(this);
    private final ndk aqlj = new iit(this);
    private final ndk aqlk = new iiu(this);
    private final ndk aqll = new iiv(this);
    private final ndk aqlm = new qth(this);
    private boolean Initialized;
    hus aqln;
    long afzn;
    double aqlo;
    SFGuiDarkfall pxr;

    public iim(SFGuiDarkfall sFGuiDarkfall, String string) {
        super(sFGuiDarkfall, string);
        this.pxr = sFGuiDarkfall;
        this.aaj(0, 0, SFDarkfallConfig.sab(), SFDarkfallConfig.sac());
        SFRectangle sFRectangle = this.ovw();
        this.aqki = new kyo(sFGuiDarkfall, null, sFRectangle.getPointToCenter(sFGuiDarkfall.annr.amsv).newTranslated(sFGuiDarkfall.annr.amsw), sFGuiDarkfall.annr.amsv, sFGuiDarkfall.awvk, "");
        this.aal(this.aqki);
        this.aqkj = new iup(sFGuiDarkfall, null, sFRectangle.getPointToCenter(sFGuiDarkfall.annr.amwo).newTranslated(sFGuiDarkfall.annr.amwn), sFGuiDarkfall.annr.amwo, sFGuiDarkfall.anoj, 0.0, 0.0, 0.0, nly.bube);
        this.aal(this.aqkj);
        this.aqkj.bew(true);
        this.chbg = new iuh(sFGuiDarkfall, null, sFRectangle.getPointToCenter(sFGuiDarkfall.annr.amww).newTranslated(sFGuiDarkfall.annr.amwv), sFGuiDarkfall.annr.amww, sFGuiDarkfall.anol, 0.0f, 0.0f, 0.0f, nly.bube);
        this.aal(this.chbg);
        this.chbg.bew(true);
        this.chbh = new iuh(sFGuiDarkfall, null, sFRectangle.getPointToCenter(sFGuiDarkfall.annr.amww).newTranslated(sFGuiDarkfall.annr.amwv), sFGuiDarkfall.annr.amww, sFGuiDarkfall.anol, 0.0f, 0.0f, 0.0f, nly.bube);
        this.aal(this.chbh);
        this.chbh.bew(true);
        this.aqkm = new iup(sFGuiDarkfall, null, sFRectangle.getPointToCenter(sFGuiDarkfall.annr.amxf).newTranslated(sFGuiDarkfall.annr.amxe), sFGuiDarkfall.annr.amxf, sFGuiDarkfall.anoo, 0.0, 0.0, 0.0, nly.bube);
        this.aal(this.aqkm);
        this.aqkm.bzq(true);
        this.aqkm.bew(true);
        this.ctjj = new kyo(sFGuiDarkfall, null, SFPoint.ZERO, new SFSize(420, 18), sFGuiDarkfall.awva, "");
        this.aal(this.ctjj);
        this.ctjj.bew(true);
        this.aqkr = new kyo(sFGuiDarkfall, null, sFRectangle.getPointToCenter(sFGuiDarkfall.annr.amta).newTranslated(sFGuiDarkfall.annr.amsz), sFGuiDarkfall.annr.amta, sFGuiDarkfall.awva, "");
        this.aal(this.aqkr);
        this.aqkn = new iup(sFGuiDarkfall, null, sFRectangle.getPointToCenter(sFGuiDarkfall.annr.amxf).newTranslated(sFGuiDarkfall.annr.amxe), sFGuiDarkfall.annr.amxf, sFGuiDarkfall.anoo, 0.0, 0.0, 0.0, nly.bube);
        this.aal(this.aqkn);
        this.aqkn.bew(true);
        this.aqko = new iup(sFGuiDarkfall, null, sFRectangle.getPointToCenter(sFGuiDarkfall.annr.amxf).newTranslated(sFGuiDarkfall.annr.amxe), sFGuiDarkfall.annr.amxf, sFGuiDarkfall.anoo, 0.0, 0.0, 0.0, nly.bube);
        this.aal(this.aqko);
        this.aqko.bew(true);
        this.aqkp = new iup(sFGuiDarkfall, null, sFRectangle.getPointToCenter(sFGuiDarkfall.annr.amxf).newTranslated(sFGuiDarkfall.annr.amxe), sFGuiDarkfall.annr.amxf, sFGuiDarkfall.anoo, 0.0, 0.0, 0.0, nly.bube);
        this.aal(this.aqkp);
        this.aqkp.bew(true);
        this.aqkq = new iup(sFGuiDarkfall, null, sFRectangle.getPointToCenter(sFGuiDarkfall.annr.amxf).newTranslated(sFGuiDarkfall.annr.amxe), sFGuiDarkfall.annr.amxf, sFGuiDarkfall.anoo, 0.0, 0.0, 0.0, nly.bube);
        this.aal(this.aqkq);
        this.aqkq.bew(true);
        this.aqks = new iak(sFGuiDarkfall, null);
        this.aqkt = new kyo(sFGuiDarkfall, null, sFRectangle.getPointToCenter(sFGuiDarkfall.annr.amsv).newTranslated(new SFSize(0, -(sFRectangle.H / 2 - 32))), sFGuiDarkfall.annr.amsv, sFGuiDarkfall.awvl, "");
        this.aal(this.aqkt);
        this.aqkt.bew(true);
        this.aqkw = new kyo(sFGuiDarkfall, null, sFRectangle.getPointToCenter(sFGuiDarkfall.annr.amsv).newTranslated(new SFSize(0, -(sFRectangle.H / 2 - 140))), sFGuiDarkfall.annr.amsv, sFGuiDarkfall.awvh, "");
        this.aal(this.aqkw);
        this.aqkw.bew(true);
        this.aqku = new lfp((kbr)sFGuiDarkfall, null, sFRectangle.getPointToCenter(new SFSize(55, 28)).newTranslated(new SFSize(0, -(sFRectangle.H / 2 - 120))), new SFSize(55, 28), SFControlButton$Mode.Click, this.nal().awyx, "Start");
        this.nal().anux.aal(this.aqku);
        this.aqku.bew(true);
        this.aqku.pti().aaa(true, this.aqlk);
        this.aqkv = new iup(sFGuiDarkfall, null, sFRectangle.getPointToCenter(sFGuiDarkfall.annr.amxf).newTranslated(new SFSize(0, -(sFRectangle.H / 2 - 120))), sFGuiDarkfall.annr.amxf, sFGuiDarkfall.anok, 0.0, 0.0, 0.0, nly.bube);
        this.aal(this.aqkv);
        this.aqkv.bew(true);
        this.aqkx = new kyo(sFGuiDarkfall, null, sFRectangle.getPointToCenter(sFGuiDarkfall.annr.amsv).newTranslated(new SFSize(0, -(sFRectangle.H / 2 - 140))), sFGuiDarkfall.annr.amsv, sFGuiDarkfall.awvh, "");
        this.aal(this.aqkx);
        this.aqkx.bew(true);
        this.aqky = new kyo(sFGuiDarkfall, null, sFRectangle.getPointToCenter(sFGuiDarkfall.annr.amsv).newTranslated(new SFSize(0, -(sFRectangle.H / 2 - 140))), sFGuiDarkfall.annr.amsv, sFGuiDarkfall.awvh, "");
        this.aal(this.aqky);
        this.aqky.bew(true);
        this.aqkz = new kyo(sFGuiDarkfall, null, sFRectangle.getPointToCenter(sFGuiDarkfall.annr.amsv).newTranslated(new SFSize(0, -(sFRectangle.H / 2 - 120))), sFGuiDarkfall.annr.amsv, sFGuiDarkfall.awva, "");
        this.aal(this.aqkz);
        this.aqkz.bew(true);
        this.aqla = new jdz(sFGuiDarkfall, null, sFRectangle.getPointToCenter(new SFSize(47, 47)), new SFSize(48, 48), 120.0f, new nkh(480, 480, "gui/circle_progress_spritesheet.dds"), false);
        this.aal(this.aqla);
        this.aqla.stop();
        this.aqlb = new jdz(sFGuiDarkfall, null, sFRectangle.getPointToCenter(new SFSize(47, 47)), sFGuiDarkfall.annr.amsf, 100.0f, sFGuiDarkfall.annr.amsg, false);
        this.aal(this.aqlb);
        this.aqlb.stop();
        this.cihx = new kvo((kbr)sFGuiDarkfall, null, sFRectangle.getPointToCenter(iim.cihz[0].btxx), null, cihz[0]);
        this.aal(this.cihx);
        this.cihx.bew(true);
        this.nal().axkj.rym().aaa(true, this.ciia);
        this.naw();
    }

    @Override
    public void cnd() {
        assert (!this.Initialized);
        super.cnd();
        this.bal(true);
        this.Initialized = true;
    }

    @Override
    public void cne() {
        assert (this.Initialized);
        this.bal(false);
        super.cne();
        this.Initialized = false;
    }

    void nar() {
        double d = this.aqlo - this.nal().axkj.ryj();
        String string = SFGameTime.getFormattedTimeRemainingFromSeconds(d);
        this.aqkz.bdy(string);
        if (d <= 0.0) {
            this.nal().axkj.rym().aaa(false, this.aqlg);
            this.aqkz.bew(true);
        }
    }

    void nas() {
        double d = (this.afzn - System.currentTimeMillis()) / 1000L;
        String string = SFGameTime.getFormattedTimeRemainingFromSeconds(d);
        this.aqkw.bdy(string);
        if (d <= 0.0) {
            this.nal().axkj.rym().aaa(false, this.aqlh);
            this.aqkw.bew(true);
            this.aqku.bew(true);
        }
    }

    void aaa(hjv hjv2) {
        boolean bl = hjv2.aljn != null && hjv2.aljn.mkk().aab(hsa.aoeh);
        boolean bl2 = hjv2.aljo && hjv2.aljp && !bl;
        if (bl2 == (this.aqln != null)) {
            return;
        }
        if (bl2) {
            assert (this.aqln == null);
            hvf hvf2 = this.nal().anoz;
            iaq iaq2 = new iaq(this.nal(), null, hjv2.aljn.mia(), this.aqlm);
            SFSize sFSize = iaq2.ovl();
            sFSize = sFSize.aau(hvf2.aorp.axdw.axud.piq());
            this.aqln = new hus(this.nal(), null, this.axfv.axln.ovw().getPointToCenter(sFSize), sFSize, hvf2, new hvc(hjv2.aljn.mia()), new kec(this.aqll));
            this.aqln.aaz(iaq2);
            this.nal().anux.aal(this.aqln);
        } else {
            assert (this.aqln != null);
            this.aqln.ous();
            this.aqln = null;
        }
    }

    iup nat() {
        if (this.aqln == null) {
            return null;
        }
        iaq iaq2 = (iaq)this.aqln.pcu();
        return iaq2.apjn;
    }

    private void bal(boolean bl) {
        this.nam().aogr.nzz().aaa(bl, this.aqle);
        this.nam().aofr.oae().aaa(bl, this.aqlf);
        this.nam().mld().aaa(bl, this.aqlj);
    }

    public jdz nau() {
        return this.aqla;
    }

    public void aaj(double d, double d2) {
        this.aaa(d, d2, this.pxr.annr.amsh);
    }

    public void aaa(double d, double d2, SFColorRGBA sFColorRGBA) {
        if (this.aqlb == null || d2 <= 0.0) {
            return;
        }
        if (this.nal().anvb.mef().sse()) {
            return;
        }
        boolean bl = this.aqld > 0.0;
        double d3 = bl ? this.aqlc + this.aqld : 0.0;
        double d4 = d + d2;
        if (bl && d4 <= d3) {
            return;
        }
        this.aqlc = d;
        this.aqld = d2;
        this.aqlb.ahe(d2);
        this.aqlb.setStartTime(d);
        this.aqlb.abe(sFColorRGBA != null ? sFColorRGBA : this.pxr.annr.amsh);
        if (!bl) {
            this.nal().axkj.rym().aaa(true, this.aqli);
        }
    }

    void vld() {
        SFManagerForCharacter sFManagerForCharacter = this.nam().aofz;
        int n = (int)sFManagerForCharacter.vlr();
        int n2 = (int)sFManagerForCharacter.vlt();
        int n3 = 0;
        if (n > 0 && n2 > 0 && (n3 = n >= n2 - 1 ? 4 : (n * 3 + n2 - 2) / (n2 - 1)) > 4) {
            n3 = 4;
        }
        if (n3 == this.cihy) {
            return;
        }
        this.cihy = n3;
        if (this.cihx == null) {
            return;
        }
        this.cihx.bew(n3 == 0);
        if (n3 > 0) {
            this.cihx.aag(cihz[n3 - 1]);
        }
    }

    void nav() {
        if (this.aqld <= 0.0) {
            return;
        }
        double d = this.nal().axkj.ryj();
        SFGameTime sFGameTime = new SFGameTime(0.0, d, 0, 0);
        this.aqlb.acq(sFGameTime);
        if (d >= this.aqlc + this.aqld) {
            this.aqld = 0.0;
            this.nal().axkj.rym().aaa(false, this.aqli);
        }
    }

    void bza(boolean bl) {
        String string = "";
        if (bl && SFGuiDarkfall.anuk != null) {
            lmn lmn2 = SFGuiDarkfall.anuk.aaj(lll.bdep);
            String string2 = lmn2 == null ? null : jjo.aaa(lmn2);
            string = string2 == null ? "" : string2;
        }
        this.ctjj.bdy(string.isEmpty() ? "" : nfb.cxnt.fjh().replace("%1", string));
        this.ctjj.bew(string.isEmpty());
        this.ycw();
    }

    private void ycw() {
        if (this.ctjj == null) {
            return;
        }
        this.ctjj.ahl(this.aqkm.ovn() + (this.aqkm.ovt() - 420) / 2, this.aqkm.ovo() + this.aqkm.ovu() + 4);
    }

    private void aaa(SFRectangle sFRectangle, SFHudBarLayout$Slot slot, SFComponent sFComponent) {
        qpv qpv2 = this.nal().cgyh.aae(slot);
        sFComponent.abk(sFRectangle.getPointToCenter(new SFSize(qpv2.ovt(), qpv2.ovu())).newTranslated(new SFSize(qpv2.chae, qpv2.chaf)));
    }

    public void vgi() {
        SFGuiDarkfall sFGuiDarkfall = this.nal();
        SFHudBarLayout sFHudBarLayout = sFGuiDarkfall.cgyh;
        SFSize sFSize = sFGuiDarkfall.axln.ovl();
        for (SFHudBarLayout$Slot sFHudBarLayout$Slot : SFHudBarLayout$Slot.values()) {
            sFHudBarLayout.aaa(sFHudBarLayout$Slot, sFSize.W, sFSize.H);
        }
        this.aaa(sFHudBarLayout.aae(SFHudBarLayout$Slot.CASTING), sFGuiDarkfall.anoj, sFGuiDarkfall.cgyf, new iup[]{this.aqkj});
        this.aaa(sFHudBarLayout.aae(SFHudBarLayout$Slot.ACTION), sFGuiDarkfall.anoo, sFGuiDarkfall.cgyg, new iup[]{this.aqkm, this.aqkn, this.aqko, this.aqkp, this.aqkq});
        this.aaa(sFHudBarLayout.aae(SFHudBarLayout$Slot.STATUS), sFGuiDarkfall.anol, sFGuiDarkfall.cgye, new iuh[]{this.chbg, this.chbh});
        this.naw();
    }

    private static SFColorRGBA aab(SFColorRGBA sFColorRGBA, float f) {
        return new SFColorRGBA(sFColorRGBA.r, sFColorRGBA.g, sFColorRGBA.b, sFColorRGBA.a * f);
    }

    private static iuj aaa(iuj iuj2, float f) {
        if (f >= 1.0f) {
            return iuj2;
        }
        return new iuj(iuj2.ascw, iuj2.ascx, iuj2.ascy, iim.aab(iuj2.ascz, f), iuj2.asda, iim.aab(iuj2.asdb, f));
    }

    private static iur aaa(iur iur2, float f) {
        if (f >= 1.0f) {
            return iur2;
        }
        return new iur(iim.aaa(iur2.asee, f), iim.aab(iur2.asef, f), iim.aab(iur2.aseg, f));
    }

    private void aaa(qpv qpv2, iur iur2, iur iur3, iup[] iupArray) {
        iur2 = iim.aaa(iur2, qpv2.erh);
        iur3 = iim.aaa(iur3, qpv2.erh);
        for (iup iup2 : iupArray) {
            iup2.aaa(qpv2.chai ? SFDimension.VERTICAL : SFDimension.HORIZONTAL, qpv2.chai ? iur3 : iur2);
            iup2.aak(new SFSize(qpv2.ovt(), qpv2.ovu()));
        }
    }

    private void aaa(qpv qpv2, iuj iuj2, iuj iuj3, iuh[] iuhArray) {
        iuj2 = iim.aaa(iuj2, qpv2.erh);
        iuj3 = iim.aaa(iuj3, qpv2.erh);
        for (iuh iuh2 : iuhArray) {
            iuh2.aaa(qpv2.chai ? SFDimension.VERTICAL : SFDimension.HORIZONTAL, qpv2.chai ? iuj3 : iuj2);
            iuh2.aak(new SFSize(qpv2.ovt(), qpv2.ovu()));
        }
    }

    public void naw() {
        SFRectangle sFRectangle = this.ovw();
        int n = -sFRectangle.H / 2;
        this.aqki.abk(sFRectangle.getPointToCenter(this.pxr.annr.amsv).newTranslated(this.pxr.annr.amsw));
        this.aaa(sFRectangle, SFHudBarLayout$Slot.CASTING, this.aqkj);
        this.aaa(sFRectangle, SFHudBarLayout$Slot.STATUS, this.chbg);
        this.aaa(sFRectangle, SFHudBarLayout$Slot.STATUS, this.chbh);
        this.aaa(sFRectangle, SFHudBarLayout$Slot.ACTION, this.aqkm);
        this.ycw();
        this.aaa(sFRectangle, SFHudBarLayout$Slot.ACTION, this.aqkn);
        this.aaa(sFRectangle, SFHudBarLayout$Slot.ACTION, this.aqko);
        this.aaa(sFRectangle, SFHudBarLayout$Slot.ACTION, this.aqkp);
        this.aaa(sFRectangle, SFHudBarLayout$Slot.ACTION, this.aqkq);
        this.aqkr.abk(sFRectangle.getPointToCenter(this.pxr.annr.amta).newTranslated(this.pxr.annr.amsz));
        this.aqkt.abk(sFRectangle.getPointToCenter(this.pxr.annr.amsv).newTranslated(new SFSize(0, n + 100)));
        this.aqku.abk(sFRectangle.getPointToCenter(new SFSize(55, 28)).newTranslated(new SFSize(0, n + 132)));
        this.aqkv.abk(sFRectangle.getPointToCenter(this.pxr.annr.amxf).newTranslated(new SFSize(0, n + 127)));
        this.aqkw.abk(sFRectangle.getPointToCenter(this.pxr.annr.amsv).newTranslated(new SFSize(0, n + 132)));
        this.aqkx.abk(sFRectangle.getPointToCenter(this.pxr.annr.amsv).newTranslated(new SFSize(-60, n + 150)));
        this.aqky.abk(sFRectangle.getPointToCenter(this.pxr.annr.amsv).newTranslated(new SFSize(60, n + 150)));
        this.aqkz.abk(sFRectangle.getPointToCenter(this.pxr.annr.amsv).newTranslated(new SFSize(0, n + 132)));
        this.aqla.abk(sFRectangle.getPointToCenter(new SFSize(47, 47)));
        if (this.aqlb != null) {
            this.aqlb.abk(sFRectangle.getPointToCenter(new SFSize(47, 47)));
        }
        if (this.cihx != null) {
            this.cihx.abk(sFRectangle.getPointToCenter(iim.cihz[0].btxx));
        }
    }
}

