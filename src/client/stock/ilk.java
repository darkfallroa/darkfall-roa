// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Objects;
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.darkfall.SFGuiManagerDarkfall;
import spenefett.gui.darkfall.components.SFComponentInventory;
import spenefett.gui.framework.components.SFComponentText;
import spenefett.gui.framework.components.controls.SFControlButton$Mode;
import spenefett.util.SFDimension;
import spenefett.util.SFGUID;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class ilk
extends kub {
    private final SFGUID aquk;
    private final kuh aqul;
    private final kvo aqum;
    private final kvo aqun;
    private final SFComponentInventory aquo;
    private final kuh aqup;
    private final SFComponentText aquq;
    private final SFComponentText aqur;
    private final SFComponentText aqus;
    private final lfp aqut;
    private final ndk aquu = new ill(this);
    private final ndk aquv = new ilm(this);
    private boolean Initialized;

    public ilk(SFGuiDarkfall sFGuiDarkfall, String string, SFPoint sFPoint, SFSize sFSize, SFGUID sFGUID) {
        super(sFGuiDarkfall, string, sFPoint, sFSize, new SFSize(1, 5), new SFPoint(0, 2));
        assert (sFGUID != null);
        this.aquk = sFGUID;
        this.aac(SFDimension.HORIZONTAL, 0, 350);
        Objects.requireNonNull(sFGuiDarkfall.annr);
        this.aac(SFDimension.VERTICAL, 0, 40);
        this.aac(SFDimension.VERTICAL, 1, 4);
        this.aac(SFDimension.VERTICAL, 2, 300);
        this.aac(SFDimension.VERTICAL, 3, 4);
        Objects.requireNonNull(sFGuiDarkfall.annr);
        this.aac(SFDimension.VERTICAL, 4, 40);
        this.aqul = new kuh(this.axfv, null, SFPoint.ZERO, SFSize.btwg, sFGuiDarkfall.axar);
        this.aac(0, 0, this.aqul);
        SFPoint sFPoint2 = new SFPoint(10, 10);
        Objects.requireNonNull(sFGuiDarkfall.annr);
        this.aquq = new SFComponentText(this.axfv, null, sFPoint2, new SFSize(250, 40 - 20), sFGuiDarkfall.awvu, nfb.bqmr.fjh());
        this.aqul.aal(this.aquq);
        this.aqum = new kvo(this.axfv, null, SFPoint.ZERO, SFSize.btwg, sFGuiDarkfall.annr.amrg);
        this.aac(1, 0, this.aqum);
        this.aquo = new SFComponentInventory(sFGuiDarkfall, null, SFPoint.ZERO, SFSize.btwg, sFGuiDarkfall.axby, this.ncq().aofx.okg(), null);
        this.aac(2, 0, this.aquo);
        this.aar(this.aquo);
        this.aqun = new kvo(this.axfv, null, SFPoint.ZERO, SFSize.btwg, sFGuiDarkfall.annr.amrg);
        this.aac(3, 0, this.aqun);
        this.aqup = new kuh(this.axfv, null, SFPoint.ZERO, SFSize.btwg, sFGuiDarkfall.axar);
        this.aac(4, 0, this.aqup);
        this.aqur = new SFComponentText(this.axfv, null, new SFPoint(10, 10), new SFSize(148, 32), sFGuiDarkfall.awub, nfb.bqms.fjh());
        this.aqup.aal(this.aqur);
        this.aqus = new SFComponentText(this.axfv, null, new SFPoint(140, 2), new SFSize(66, 32), sFGuiDarkfall.awwc, nfb.bqlm.fjh());
        this.aqup.aal(this.aqus);
        this.aqut = new lfp(this.axfv, null, new SFPoint(338, 4), new SFSize(120, 32), SFControlButton$Mode.Click, sFGuiDarkfall.awyx, nfb.bqmt.fjh());
        this.aqut.pti().aaa(true, this.aquu);
        this.aqup.aal(this.aqut);
    }

    @Override
    public void cnd() {
        assert (!this.Initialized);
        super.cnd();
        this.Initialized = true;
        this.bal(true);
        this.imx();
    }

    @Override
    public void cne() {
        assert (this.Initialized);
        this.bal(false);
        this.Initialized = false;
        super.cne();
    }

    protected final SFGuiDarkfall ncp() {
        return (SFGuiDarkfall)this.axfv;
    }

    protected final SFGuiManagerDarkfall ncq() {
        return this.ncp().mfz();
    }

    private float nba() {
        float f = 0.0f;
        for (hrv hrv2 : this.ncq().aofx.okg().mmo()) {
            hsc hsc2 = (hsc)hrv2;
            afu afu2 = hsc2.adb(1552);
            if (afu2 == null) continue;
            float f2 = afu2.aom();
            f += f2;
        }
        return f;
    }

    void ncr() {
        this.ncq().aofz.bkf(this.aquk);
    }

    void imx() {
        float f = this.nba();
        nlv nlv2 = new nlv(f);
        this.aqus.bdx(((nlg)nlv2).fjh());
        this.aqut.bga(nfu.abs(f, 0.0f));
    }

    private void bal(boolean bl) {
        this.ncq().aofx.okg().mma().aaa(bl, this.aquv);
    }
}

