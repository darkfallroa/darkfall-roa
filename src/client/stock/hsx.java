// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.SFGuiManagerDarkfall;

public class hsx
implements ndf {
    static final /* synthetic */ boolean aojw;

    public hsx(SFGuiManagerDarkfall sFGuiManagerDarkfall) {
    }

    public void aaa(ftb ftb2) {
        if (!aojw && !nfe.ahn(ftb2)) {
            throw new AssertionError();
        }
    }

    @Override
    public /* synthetic */ void aah(Object object) {
        this.aaa((ftb)object);
    }

    static {
        aojw = !SFGuiManagerDarkfall.class.desiredAssertionStatus();
    }
}

