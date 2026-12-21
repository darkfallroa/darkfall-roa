// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.SFGuiController;

public class hpl
implements ndf {
    static final /* synthetic */ boolean annb;
    final /* synthetic */ SFGuiController annc;

    public hpl(SFGuiController sFGuiController) {
        this.annc = sFGuiController;
    }

    public void aaa(ftf ftf2) {
        if (!annb && !this.annc.amkw) {
            throw new AssertionError();
        }
        this.annc.anmt = ftf2.aieb;
        this.annc.anmu = ftf2.aiec;
        this.annc.mfv();
    }

    @Override
    public /* synthetic */ void aah(Object object) {
        this.aaa((ftf)object);
    }

    static {
        annb = !SFGuiController.class.desiredAssertionStatus();
    }
}

