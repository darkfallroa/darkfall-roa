// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.darkfall.SFWindowHotbar;
import spenefett.gui.framework.SFWindowFrameless$ParameterButtonPlacement;
import spenefett.gui.framework.SFWindowFrameless$ParameterButtonPlacement$Mode;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFPersistence;
import spenefett.util.SFPoint;
import spenefett.util.SFRectangle;
import spenefett.util.SFSize;

public class sje
extends hox {
    public static final int cwac = 8;
    private static final int cwad = 0;
    private boolean cwae = false;
    private boolean cwaf = false;

    public sje(SFGuiDarkfall sFGuiDarkfall) {
        super(sFGuiDarkfall, null, "WEAPONBAR", 319, lll.cxcz);
    }

    public void yok() {
        if (!this.cwae) {
            this.cwaf = true;
        }
        if (this.mfc()) {
            this.baw(false);
        }
    }

    @Override
    protected void bax(boolean bl) {
        super.bax(bl);
        if (this.amkp.anse != null) {
            this.amkp.anse.yoa();
        }
    }

    @Override
    protected boolean aac(SFPersistence sFPersistence) {
        boolean bl = super.aac(sFPersistence);
        if (sFPersistence.isReading()) {
            this.cwae = true;
            if (this.cwaf) {
                this.cwaf = false;
                if (this.mfc()) {
                    this.baw(false);
                }
            }
        }
        return bl;
    }

    @Override
    protected kel mfg() {
        SFSize sFSize = sei.fpq(40);
        SFPoint sFPoint = new SFPoint(0, sje.abh(this.amkp) + 8);
        SFPoint sFPoint2 = this.amkp.aae(sFPoint, sFSize);
        kek kek2 = new kek(nkh.btxu, SFColorRGBA.COLORSHIFT_NEUTRAL, new SFPoint(-8, 0), this.amkp.awtk.awqu, this.amkp.awtk.awqy);
        kel kel2 = new kel(this.amkp, null, sFPoint2, sFSize, kek2, new rbm(true), new SFWindowFrameless$ParameterButtonPlacement(SFWindowFrameless$ParameterButtonPlacement$Mode.INSIDE, null), new rbn(sje.fqw(28), sje.fqw(64), this.amkp.cksj), new kej(new hpc(this)), new ket(true), new kew(true), new kei(true));
        kel2.aba(new sei(this.amkp, null, SFPoint.ZERO));
        SFRectangle sFRectangle = kel2.getClientRect();
        SFSize sFSize2 = kel2.ovl();
        kel2.aak(new SFSize(sFSize.W + Math.max(0, sFSize2.W - sFRectangle.W), sFSize.H + Math.max(0, sFSize2.H - sFRectangle.H)));
        return kel2;
    }

    private static SFSize fqw(int n) {
        SFSize sFSize = sei.fpq(n);
        return new SFSize(sFSize.W, sFSize.H + 0);
    }

    public static int abg(SFGuiDarkfall sFGuiDarkfall) {
        return sje.abh(sFGuiDarkfall) + 8 + sje.fqw((int)40).H;
    }

    public static int abh(SFGuiDarkfall sFGuiDarkfall) {
        SFRectangle sFRectangle;
        SFWindowHotbar sFWindowHotbar;
        SFWindowHotbar sFWindowHotbar2 = sFWindowHotbar = sFGuiDarkfall.anse != null ? sFGuiDarkfall.anse.avxp : null;
        if (sFWindowHotbar != null && (sFRectangle = sFWindowHotbar.ovv()) != null && sFRectangle.H > 0) {
            return sFRectangle.Y + sFRectangle.H;
        }
        return sFGuiDarkfall.annr.anfl.Y + ihr.aqhp.H + ihr.aqhq.H * jnv.avca.H;
    }
}

