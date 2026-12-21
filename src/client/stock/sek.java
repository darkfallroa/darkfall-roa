// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.LinkedList;
import java.util.List;
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.darkfall.SFGuiItemClass;
import spenefett.gui.darkfall.SFWindowHotbar;
import spenefett.gui.framework.SFComponent;
import spenefett.gui.framework.components.SFComponentText;
import spenefett.gui.framework.components.SFComponentText$ALIGNMENT_X;
import spenefett.gui.framework.components.SFComponentText$ALIGNMENT_Y;
import spenefett.gui.framework.components.controls.SFControlButton$Mode;
import spenefett.util.SFCursor;
import spenefett.util.SFPoint;
import spenefett.util.SFRectangle;
import spenefett.util.SFSize;

public class sek
extends lay
implements jzv {
    private static final int cvah = 23;
    private static final int cvai = 16;
    private static final int cvaj = 8;
    private static final float cvak = 0.5625f;
    private static final int cval = 36;
    private static final int cvam = 50;
    private static final int cvan = 25;
    private static final int cvao = 31;
    private static final int cvap = 66;
    final SFGuiDarkfall cvaq;
    private final boolean cvar;
    private final kvo cvas;
    private final kvo cvat;
    private final SFComponentText cvau;
    private final lft cvav;
    private final ndk cvaw = new sel(this);
    private final ndk cvax = new sem(this);
    private final ndk cvay = new sen(this);

    public sek(SFGuiDarkfall sFGuiDarkfall, boolean bl) {
        super(sFGuiDarkfall, null, SFPoint.ZERO, new SFSize(50, 66));
        this.cvaq = sFGuiDarkfall;
        this.cvar = bl;
        this.cvas = this.ace(25, 1.0f);
        this.cvat = this.acf(25, 1.0f);
        this.cvau = new SFComponentText(sFGuiDarkfall, null, new SFPoint(5, 38), new SFSize(40, 12), new kxa(sFGuiDarkfall.awtk.awim, sjj.cwcc, SFComponentText$ALIGNMENT_X.CENTER, SFComponentText$ALIGNMENT_Y.MIDDLE), "");
        this.aal(this.cvau);
        this.cvav = this.aaa(17, 48, sFGuiDarkfall.annr.crgm);
        this.yka();
    }

    private kvo ace(int n, float f) {
        int n2 = Math.round(23.0f * f);
        kvo kvo2 = new kvo((kbr)this.cvaq, null, new SFPoint(n - n2, 31 - n2), new SFSize(2 * n2, 2 * n2), nkh.btxu);
        kvo2.abi(f, f);
        this.aal(kvo2);
        return kvo2;
    }

    private kvo acf(int n, float f) {
        int n2 = Math.round(36.0f * f);
        kvo kvo2 = new kvo((kbr)this.cvaq, null, new SFPoint(n - n2 / 2, 31 - n2 / 2), new SFSize(n2, n2), nkh.btxu);
        this.aal(kvo2);
        return kvo2;
    }

    private lft aaa(int n, int n2, nki nki2) {
        lft lft2 = new lft((kbr)this.cvaq, null, new SFPoint(n, n2), null, SFControlButton$Mode.Click, this.cvaq.awyr, nki2);
        this.aal(lft2);
        return lft2;
    }

    public void acz(SFPoint sFPoint) {
        this.ahl(sFPoint.X - 25, sFPoint.Y - 31);
    }

    public void bzw(boolean bl) {
        this.cvav.bew(!bl);
    }

    public SFRectangle yjz() {
        SFPoint sFPoint = this.cvaq.anux.aaa((SFComponent)this, this.cvav.ovm());
        return new SFRectangle(sFPoint.X, sFPoint.Y, this.cvav.ovt(), this.cvav.ovu());
    }

    void imx() {
        jqw jqw2 = this.nse();
        int n = jqw2.ymx();
        sek.aaa(this.cvat, jqw2.agj(0, n));
        this.cvau.bdx(jbe.fpo(n));
    }

    private static void aaa(kvo kvo2, SFGuiItemClass sFGuiItemClass) {
        if (sFGuiItemClass == null) {
            kvo2.aag(nkh.btxu);
            return;
        }
        kvo2.aag(sFGuiItemClass.fja());
        kvo2.abi(0.5625f, 0.5625f);
    }

    void yka() {
        boolean bl = this.cvaq.mfz().aofz.oep();
        nkh nkh2 = this.cvar ? (bl ? this.cvaq.annr.crgt : this.cvaq.annr.crgs) : (bl ? this.cvaq.annr.amrs : this.cvaq.annr.amrr);
        this.cvas.aag(nkh2);
    }

    private boolean ada(SFPoint sFPoint) {
        return sek.aaa(sFPoint, 25, 23);
    }

    private static boolean aaa(SFPoint sFPoint, int n, int n2) {
        int n3 = sFPoint.X - n;
        int n4 = sFPoint.Y - 31;
        return n3 * n3 + n4 * n4 <= n2 * n2;
    }

    @Override
    public boolean agi(int n, int n2) {
        if (!super.agi(n, n2)) {
            return false;
        }
        SFPoint sFPoint = new SFPoint(n, n2);
        if (this.ada(sFPoint)) {
            return true;
        }
        return this.adb(sFPoint);
    }

    private boolean adb(SFPoint sFPoint) {
        return !this.cvav.ovr() && this.aab((SFComponent)this.cvav, sFPoint);
    }

    @Override
    public void lyq() {
        super.lyq();
        if (!this.adb(this.ovk())) {
            this.cvaq.anse.mfl().mpg();
        }
    }

    @Override
    public void lzj() {
        SFWindowHotbar sFWindowHotbar;
        super.lzj();
        if (!this.adb(this.ovk()) && (sFWindowHotbar = this.cvaq.anse.ynv()) != null) {
            sFWindowHotbar.xyl();
        }
    }

    @Override
    public SFCursor mpq() {
        return this.adb(this.ovk()) ? super.mpq() : this.axfv.axla;
    }

    @Override
    public void lzu() {
        SFPoint sFPoint = this.ovk();
        LinkedList<kdu> linkedList = new LinkedList<kdu>();
        if (this.aab((SFComponent)this.cvav, sFPoint)) {
            linkedList.add(new kdu(this.cvaq.axba, this.cvaq.crii.xuy() ? nfb.cxpg.fjh() : nfb.cxpf.fjh()));
        } else if (this.ada(sFPoint)) {
            this.aje(linkedList);
        }
        if (linkedList.isEmpty()) {
            super.lzu();
            return;
        }
        this.cvaq.aaa(null, linkedList);
    }

    private void aje(List list) {
        int n = this.nse().ymx();
        hrv hrv2 = this.nse().afv(0, n);
        if (hrv2 != null) {
            list.add(new kdu(this.cvaq.axbo, hrv2.mia().fjh()));
        }
        list.add(new kdu(this.cvaq.axba, nfb.cxpj.fjh().replace("%1", String.valueOf(n + 1))));
        String string = jbe.fpo(n);
        if (string.length() > 0) {
            list.add(new kdu(this.cvaq.axba, string));
        }
        if (hrv2 == null) {
            list.add(new kdu(this.cvaq.axbq, nfb.cxpk.fjh()));
        }
    }

    @Override
    public boolean aab(SFComponent sFComponent) {
        return sFComponent instanceof iot && this.ada(this.ovk());
    }

    @Override
    public void mot() {
    }

    @Override
    public void mou() {
    }

    public boolean aab(iot iot2, boolean bl) {
        if (!this.ada(this.ovk()) || !jbe.aaa(this.cvaq, iot2)) {
            return false;
        }
        if (bl) {
            return true;
        }
        jqw jqw2 = this.nse();
        jqw2.aac(0, jqw2.ymx(), iot2.aric);
        return false;
    }

    @Override
    public void cnd() {
        super.cnd();
        this.bal(true);
        this.imx();
    }

    @Override
    public void cne() {
        this.bal(false);
        super.cne();
    }

    private jqw nse() {
        return this.cvaq.mfz().aogh;
    }

    private void bal(boolean bl) {
        this.nse().avoz.sqw().aaa(bl, this.cvaw);
        this.nse().oph().aaa(bl, this.cvaw);
        this.nse().opj().aaa(bl, this.cvaw);
        this.cvaq.mfz().aofz.oea().aaa(bl, this.cvax);
        this.cvav.pti().aaa(bl, this.cvay);
    }
}

