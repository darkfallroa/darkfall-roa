// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.SFGuiManagerDarkfall;

public class hsr
implements ndf {
    static final /* synthetic */ boolean chjd;
    final /* synthetic */ SFGuiManagerDarkfall aojn;

    public hsr(SFGuiManagerDarkfall sFGuiManagerDarkfall) {
        this.aojn = sFGuiManagerDarkfall;
    }

    public void aab(fwc fwc2) {
        if (!chjd && !SFGuiManagerDarkfall.aao(this.aojn)) {
            throw new AssertionError();
        }
        if (!fwc2.aigw) {
            // empty if block
        }
        if (fwc2.rjq == 32) {
            this.aojn.aofz.aumv.mml();
            return;
        }
        this.aojn.aaa(fwc2.aigw, fwc2.rjq, fwc2.nhn, fwc2, fwc2.ahxo, fwc2.zbe, fwc2.aiip, fwc2.zbf);
    }

    @Override
    public /* synthetic */ void aah(Object object) {
        this.aab((fwc)object);
    }

    static {
        chjd = !SFGuiManagerDarkfall.class.desiredAssertionStatus();
    }
}

