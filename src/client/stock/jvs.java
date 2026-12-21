// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.framework.SFComponent;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class jvs
extends hpd {
    private final ndk avzw = new jvt(this);
    private hvz avzx;

    public jvs(SFGuiDarkfall sFGuiDarkfall) {
        super(sFGuiDarkfall, null, "ITEMCOUNTER", 311, lll.bddj);
        sFGuiDarkfall.anvb.mdx().sqw().aaa(true, this.avzw);
    }

    @Override
    public void lxh() {
        this.amlx.anvb.mdx().sqw().aaa(false, this.avzw);
        super.lxh();
    }

    @Override
    protected hus mfr() {
        this.avzx = new hvz(this.amlx, null, SFPoint.ZERO, new hpi(this), this.amlx.anvb.mdx().sse());
        SFSize sFSize = this.avzx.ovl();
        SFPoint sFPoint = this.amlx.aae(this.amlx.annr.anfm, sFSize);
        this.avzx.abk(sFPoint);
        return this.avzx;
    }

    void osc() {
        if (this.mfm()) {
            SFComponent sFComponent = this.amlx.anux.oxr();
            SFPoint sFPoint = this.avzx.ovm();
            this.mfp();
            this.mfo();
            this.avzx.abk(sFPoint);
            if (sFComponent != null) {
                sFComponent.owt();
            }
        }
    }
}

