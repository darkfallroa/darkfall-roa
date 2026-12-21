// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.darkfall.SFWindowHotbar;
import spenefett.gui.framework.SFWindowFrameless$ParameterButtonPlacement;
import spenefett.gui.framework.SFWindowFrameless$ParameterButtonPlacement$Mode;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFPoint;
import spenefett.util.SFRectangle;
import spenefett.util.SFSize;

public class jyl
extends hox {
    private static final SFSize awfg = new SFSize(320, 150);
    private static final int ckvm = 8;
    private rbi ckvn;

    public jyl(SFGuiDarkfall sFGuiDarkfall) {
        super(sFGuiDarkfall, null, "VOICEVICINITY", 311, lll.bddn);
    }

    @Override
    protected kel mfg() {
        SFSize sFSize = awfg;
        SFPoint sFPoint = new SFPoint(0, sje.abg(this.amkp) + 8);
        SFPoint sFPoint2 = this.amkp.aae(sFPoint, sFSize);
        kek kek2 = new kek(nkh.btxu, SFColorRGBA.COLORSHIFT_NEUTRAL, new SFPoint(-8, 0), this.amkp.awtk.awqu, this.amkp.awtk.awqy);
        kel kel2 = new kel(this.amkp, null, sFPoint2, sFSize, kek2, new rbm(true), new SFWindowFrameless$ParameterButtonPlacement(SFWindowFrameless$ParameterButtonPlacement$Mode.INSIDE, null), new kej(new hpc(this)), new ket(true), new kew(true), new kei(true));
        jbb jbb2 = new jbb(this.amkp, null, SFPoint.ZERO, sFSize);
        jbb2.aal(new rbj(this));
        jbb2.aaa(kel2);
        kel2.aba(jbb2);
        return kel2;
    }

    private int wce() {
        SFRectangle sFRectangle;
        SFWindowHotbar sFWindowHotbar = this.amkp.anse.avxp;
        if (sFWindowHotbar != null && (sFRectangle = sFWindowHotbar.ovv()) != null && sFRectangle.H > 0) {
            return sFRectangle.Y + sFRectangle.H;
        }
        return this.amkp.annr.anfl.Y + ihr.aqhp.H + ihr.aqhq.H * jnv.avca.H;
    }

    void wcf() {
        if (this.ckvn == null) {
            this.ckvn = new rbi(this.amkp);
        }
        this.ckvn.mfn();
    }
}

