// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.LinkedList;
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.darkfall.SFGuiItemClass;
import spenefett.gui.darkfall.managers.HotbarEntry;
import spenefett.gui.framework.components.controls.SFControlButton;
import spenefett.gui.framework.components.controls.SFControlButton$Mode;
import spenefett.util.SFPoint;
import spenefett.util.SFRectangle;

public class iia
extends ihr {
    HotbarEntry alws;
    jup aqjd;
    private SFControlButton aqje;
    private SFControlButton almt;
    private final ndk aqjf = new iib(this);
    private final ndk aqjg = new iic(this);
    public final ndk aqjh = new iid(this);
    public final ndk aqji = new iie(this);

    public iia(SFGuiDarkfall sFGuiDarkfall, String string, SFPoint sFPoint, HotbarEntry hotbarEntry, jup jup2, int n, boolean bl) {
        this(sFGuiDarkfall, string, sFPoint, hotbarEntry, jup2, n, bl, false);
    }

    public iia(SFGuiDarkfall sFGuiDarkfall, String string, SFPoint sFPoint, HotbarEntry hotbarEntry, jup jup2, int n, boolean bl, boolean bl2) {
        super(sFGuiDarkfall, string, new SFPoint(sFPoint.X - iia.aqhp.W, sFPoint.Y - iia.aqhp.H), hotbarEntry.nyn().size() + n, 1, bl, aqhp, aqhq, false, bl2);
        kay kay2;
        int n2;
        this.aqjd = jup2;
        this.alws = hotbarEntry;
        int n3 = this.alws.nyn().size();
        for (n2 = 0; n2 < n3; ++n2) {
            kay2 = new hjq(sFGuiDarkfall, null, SFPoint.ZERO, ihr.aqhq, sFGuiDarkfall.awyr, 0, n2, this);
            this.aal(kay2);
            this.aae(1, n2 + 1, kay2);
        }
        if (!(jup2 instanceof jus) && this.aqhs != null) {
            this.aqhs.ahl(iia.aqhp.W, 20);
        }
        n2 = 30;
        kay2 = new kay(this.axfv, null, this.abm(this.csfs.ykg().W - n2, 16, 16, 32), this.aqy(16, 32));
        this.almt = new lft(this.axfv, null, SFPoint.ZERO, null, SFControlButton$Mode.Click, this.mzz().awyr, this.mzz().annr.anik);
        this.aqje = new lft(this.axfv, null, new SFPoint(-1, this.almt.ovo() + this.almt.ovu()), null, SFControlButton$Mode.Click, this.mzz().awyr, this.mzz().annr.anil);
        if (bl2) {
            SFRectangle sFRectangle = sex.aaa(true, 16, this.aqje.ovn(), this.aqje.ovo(), 16, 16);
            this.aqje.ahl(sFRectangle.X, sFRectangle.Y);
        }
        if (jup2 instanceof jus) {
            this.aal(kay2);
            kay2.aal(this.aqje);
            kay2.aal(this.almt);
        }
    }

    protected hjq aab(SFGuiItemClass sFGuiItemClass, int n, int n2) {
        return sFGuiItemClass == null ? null : new hjq(this.mzz(), null, SFPoint.ZERO, aqhq, this.mzz().awyr, n, n2, this);
    }

    @Override
    public hrv afv(int n, int n2) {
        if (n2 > -1 && this.alws.nyn().size() > n2) {
            return (hrv)this.alws.nyn().get(n2);
        }
        return null;
    }

    @Override
    public SFGuiItemClass afx(int n, int n2) {
        if (n2 > -1 && this.alws.nzo().size() > n2) {
            return (SFGuiItemClass)this.alws.nzo().get(n2);
        }
        return null;
    }

    public int aaj(hrv hrv2) {
        return this.alws.nyn().indexOf(hrv2);
    }

    public HotbarEntry ycv() {
        return this.alws;
    }

    @Override
    public void ycs() {
        if (this.ctjb == null) {
            return;
        }
        if (!(this.aqjd instanceof jus) || !this.aag(this.alws)) {
            this.ctjb.bzt(false);
            return;
        }
        this.ctjb.acx(this.aqv(1, 1 + this.alws.nyn().size()));
        this.ctjb.bzt(true);
        this.aam(this.ctjb);
    }

    @Override
    public void cnd() {
        super.cnd();
        this.ycs();
    }

    @Override
    protected void nad() {
        int n = this.alws.nzi();
        if (n > -1 && n < this.alws.nyn().size()) {
            this.aqhv.abk(this.aqv(0, n + 1));
        }
    }

    public void ago(int n, int n2) {
        this.alws.dbw(n2);
    }

    void nai() {
        this.aqjd.aaf(this.alws);
    }

    @Override
    public void lzu() {
        LinkedList<kdu> linkedList = new LinkedList<kdu>();
        nkh nkh2 = null;
        if (this.almt.ovz()) {
            linkedList.add(new kdu(this.mzz().axbn, nfb.bquv.fjh()));
            linkedList.add(new kdu(this.mzz().axbq, nfb.bquw.fjh()));
            this.axfv.aaa(nkh2, linkedList);
        } else if (this.aqje.ovz()) {
            linkedList.add(new kdu(this.mzz().axbn, nfb.bqux.fjh()));
            linkedList.add(new kdu(this.mzz().axbq, nfb.bquy.fjh()));
            this.axfv.aaa(nkh2, linkedList);
        } else {
            super.lzu();
        }
    }

    @Override
    protected void aae(int n, int n2, int n3, int n4) {
        this.alws.aha(n2, n4);
        this.nac();
        if (n2 == 0 || n4 == 0) {
            this.naa().aogg.mtu();
        }
    }

    @Override
    protected void aaa(int n, int n2, hrv hrv2) {
        this.alws.aaa(n2, hrv2);
    }

    @Override
    protected HotbarEntry aqz(int n, int n2) {
        return this.alws;
    }

    @Override
    protected void bal(boolean bl) {
        this.alws.nyr().aaa(bl, this.aqjf);
        this.alws.nys().aaa(bl, this.aqjg);
        this.aqje.pti().aaa(bl, this.aqjh);
        this.almt.pti().aaa(bl, this.aqji);
    }

    public void naj() {
        this.aqjh.observeEvent();
    }

    @Override
    public boolean aaa(hjp hjp2, boolean bl) {
        assert (this.mzz().anuw.otp() == this);
        SFPoint sFPoint = this.ovk();
        SFPoint sFPoint2 = this.aal(sFPoint);
        if (sFPoint2 != null) {
            if (!bl) {
                hjp2.aad(this);
                hjp2.abk(this.mzz().anuw.otq());
                this.aae(sFPoint2.Y, sFPoint2.X, hjp2.alhk, hjp2.alhl);
            }
            return true;
        }
        return false;
    }

    public jup nak() {
        return this.aqjd;
    }

    @Override
    public boolean aab(iot iot2, boolean bl) {
        if (this.aqjd.mfm() && this.alws.aas(iot2.aric)) {
            this.aqjd.mfp();
        }
        return super.aab(iot2, bl);
    }

    @Override
    public void lxz() {
    }

    @Override
    public void lyr() {
        kay kay2;
        if (this.aqjd instanceof jus) {
            return;
        }
        SFPoint sFPoint = this.ovk();
        SFPoint sFPoint2 = this.aal(sFPoint);
        if (sFPoint2 != null && (kay2 = (kay)this.aaa(this.ovk(), kay.class)) != null && kay2 instanceof hjq) {
            kay2.owf();
            return;
        }
        this.aqjd.aab(null, -1);
    }

    @Override
    protected /* synthetic */ hjp aaa(SFGuiItemClass sFGuiItemClass, int n, int n2) {
        return this.aab(sFGuiItemClass, n, n2);
    }
}

