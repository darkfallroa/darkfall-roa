// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class hjr
extends hjk {
    public hjr(SFGuiDarkfall sFGuiDarkfall, String string, SFPoint sFPoint, SFSize sFSize, lcp lcp2, int n, int n2) {
        super(sFGuiDarkfall, string, sFPoint, sFSize, lcp2, n, n2);
    }

    @Override
    protected hzk lym() {
        return this.lyu().aogh;
    }

    @Override
    public void lyn() {
        assert (this.Initialized);
        assert (this.lyt().anuw.otu());
        if (this.ptl()) {
            this.ptq();
        }
    }

    @Override
    public void lyo() {
        this.lyv();
    }

    @Override
    public boolean aaa(kay kay2, boolean bl) {
        if (kay2 instanceof ifm) {
            if (!bl) {
                this.aad(this.lyt().anuw.otp());
                this.afu(this.alhk, this.alhl);
                return false;
            }
        } else {
            if (kay2 instanceof jbe) {
                jbe jbe2 = (jbe)kay2;
                return jbe2.aaa(this, bl);
            }
            return false;
        }
        return true;
    }

    @Override
    public void lyr() {
        this.lzi();
    }

    public void lzi() {
        if (this.lyt().anuw.otn() != this) {
            jym jym2 = this.lyt().ansh;
            if (jym2.mfm()) {
                jym2.mfp();
            }
            jym2.mfo();
            jym2.mfl().ovx();
            jym2.aaf((jrc)this.lyu().aogh.afw(this.alhk, this.alhl));
        }
    }

    @Override
    public void lzj() {
        super.lzj();
        jym jym2 = this.lyt().ansh;
        if (jym2.mfm()) {
            hus hus2 = jym2.mfl();
            hus2.ovx();
        }
    }

    @Override
    public void lys() {
        super.lys();
    }
}

