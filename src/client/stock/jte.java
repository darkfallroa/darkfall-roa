// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.framework.SFWindowFrameless$ParameterButtonPlacement;
import spenefett.gui.framework.SFWindowFrameless$ParameterButtonPlacement$Mode;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class jte
extends hox {
    private final nlg avvg;
    private final nlg avvh;
    private final kuw[] avvi;
    private final kuw avvj;
    private final ndk avvk;
    kuw avvl;
    kup cvxz;

    public jte(SFGuiDarkfall sFGuiDarkfall, String string, nlg nlg2, nlg nlg3, kuw[] kuwArray, kuw kuw2, ndk ndk2) {
        super(sFGuiDarkfall, null, "GENERIC_CONFIRMATION_" + string, 308, null);
        this.avvg = nlg2;
        this.avvh = nlg3;
        this.avvi = kuwArray;
        this.avvj = kuw2;
        this.avvk = ndk2;
    }

    public final kuw orj() {
        return this.avvl;
    }

    @Override
    protected kel mfg() {
        assert (!this.mfc());
        this.avvl = null;
        SFSize sFSize = jte.aaa(this.amkp, this.avvg, this.avvh, this.avvi);
        SFPoint sFPoint = new SFPoint(this.amkp.axln.ovw().getPointToCenter((SFSize)sFSize).X, 60);
        kek kek2 = new kek(nkh.btxu, SFColorRGBA.COLORSHIFT_NEUTRAL, new SFPoint(-8, 0), this.amkp.awtk.awqu, this.amkp.awtk.awqy);
        kel kel2 = new kel(this.amkp, null, sFPoint, sFSize, kek2, new sjl(this.amkp.axcr), new SFWindowFrameless$ParameterButtonPlacement(SFWindowFrameless$ParameterButtonPlacement$Mode.INSIDE, null));
        kup kup2 = new kup(this.amkp, null, SFPoint.ZERO, this.amkp.axcl, this.avvg.fjh(), this.avvh.fjh(), this.avvi, null, false, this, this.avvi[0], this.avvj, new jtf(this, kel2), this.amkp.awtk.awtc);
        kel2.aba(kup2);
        this.cvxz = kup2;
        return kel2;
    }

    @Override
    protected void bax(boolean bl) {
        if (!bl) {
            this.avvk.observeEvent();
        }
        super.bax(bl);
    }

    private static SFSize aaa(SFGuiDarkfall sFGuiDarkfall, nlg nlg2, nlg nlg3, kuw[] kuwArray) {
        SFSize sFSize = kup.aaa(sFGuiDarkfall, nlg2.fjh(), nlg3.fjh(), sFGuiDarkfall.axcl, kuwArray, null, sFGuiDarkfall.awtk.awtc);
        sFSize = sFSize.ajy(8, 41);
        return sFSize;
    }
}

