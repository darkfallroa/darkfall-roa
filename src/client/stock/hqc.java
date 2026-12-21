// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.SFGuiDarkfall;

public class hqc
implements ndf {
    static final /* synthetic */ boolean anxi;
    final /* synthetic */ SFGuiDarkfall anxj;

    public hqc(SFGuiDarkfall sFGuiDarkfall) {
        this.anxj = sFGuiDarkfall;
    }

    public void aab(now now2) {
        if (!anxi && !this.anxj.amkw) {
            throw new AssertionError();
        }
        if (now2 instanceof llm) {
            this.anxj.anuj.aai(now2);
        } else if (now2 instanceof lmr) {
            SFGuiDarkfall.anuk.aai(now2);
        }
    }

    @Override
    public /* synthetic */ void aah(Object object) {
        this.aab((now)object);
    }

    static {
        anxi = !SFGuiDarkfall.class.desiredAssertionStatus();
    }
}

