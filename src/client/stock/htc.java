// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.SFGuiManagerDarkfall;

public class htc
implements ndf {
    static final /* synthetic */ boolean chjg;
    final /* synthetic */ SFGuiManagerDarkfall cgzj;

    public htc(SFGuiManagerDarkfall sFGuiManagerDarkfall) {
        this.cgzj = sFGuiManagerDarkfall;
    }

    public void aaa(fpw fpw2) {
        if (!chjg && !SFGuiManagerDarkfall.aau(this.cgzj)) {
            throw new AssertionError();
        }
        this.cgzj.acm(fpw2.ili, fpw2.gpb);
    }

    @Override
    public /* synthetic */ void aah(Object object) {
        this.aaa((fpw)object);
    }

    static {
        chjg = !SFGuiManagerDarkfall.class.desiredAssertionStatus();
    }
}

