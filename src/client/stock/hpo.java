// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.SFGuiController;

public class hpo
implements lmh {
    static final /* synthetic */ boolean anng;
    final /* synthetic */ SFGuiController annh;

    public hpo(SFGuiController sFGuiController) {
        this.annh = sFGuiController;
    }

    @Override
    public final void aaa(lml lml2, boolean bl) {
        if (!anng && !this.annh.amkw) {
            throw new AssertionError();
        }
        if (!anng && lml2 != lll.bdbr) {
            throw new AssertionError();
        }
        if (bl) {
            boolean bl2 = !this.annh.anmq;
            this.annh.bba(bl2);
        }
    }

    static {
        anng = !SFGuiController.class.desiredAssertionStatus();
    }
}

