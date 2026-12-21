// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.framework.SFComponent;
import spenefett.input.framework.winmsg.SFKeyModifier;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class igy
extends kay {
    private final ndn aqfe = new igz(this);
    private final ndn aqff = new iha(this);
    private final ndk aqfg;
    private final kxb aqfh;
    private boolean Initialized;
    private final nlg aqfi;

    public igy(SFGuiDarkfall sFGuiDarkfall, String string, SFPoint sFPoint, SFSize sFSize, nlg nlg2, ndk ndk2, kyn kyn2) {
        super(sFGuiDarkfall, string, SFPoint.ZERO, sFGuiDarkfall.ozp().ovl());
        this.aqfi = nlg2;
        this.aqfg = ndk2;
        sFPoint = this.aaa((SFComponent)sFGuiDarkfall.ozp(), sFPoint);
        this.aqfh = new kxb(sFGuiDarkfall, null, sFPoint, sFSize, kyn2, 100);
        this.aqfh.barz.bao(nlg2.fjh());
        this.aal(this.aqfh);
        this.aar(this.aqfh);
    }

    public final String mzq() {
        return this.aqfh.barz.mvl();
    }

    @Override
    public void cnd() {
        assert (!this.Initialized);
        this.Initialized = true;
        super.cnd();
        this.bal(true);
    }

    @Override
    public void cne() {
        assert (this.Initialized);
        this.bal(false);
        super.cne();
        this.Initialized = false;
    }

    @Override
    public void lyq() {
        assert (this.Initialized);
        if (!this.aqfh.ovz()) {
            this.mzs();
            return;
        }
        super.lyq();
    }

    void mzr() {
        this.aqfh.barz.bao(this.aqfi.fjh());
        this.aqfg.observeEvent();
    }

    void mzs() {
        this.aqfg.observeEvent();
    }

    private void bal(boolean bl) {
        this.aaa(bl, this.aqfe, 27, SFKeyModifier.SetOfNone);
        this.aaa(bl, this.aqff, 13, SFKeyModifier.SetOfNone);
    }
}

