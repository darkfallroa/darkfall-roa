// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.SFGuiManagerDarkfall;

public class rdp
implements ndv {
    static final /* synthetic */ boolean crky;
    final /* synthetic */ SFGuiManagerDarkfall crkz;

    public rdp(SFGuiManagerDarkfall sFGuiManagerDarkfall) {
        this.crkz = sFGuiManagerDarkfall;
    }

    @Override
    public final void aaa(boolean bl, ndf ndf2) {
        if (!crky && !(!bl ? this.crkz.aoiu == ndf2 : this.crkz.aoiu == null)) {
            throw new AssertionError();
        }
        if (!crky && ndf2 == null) {
            throw new AssertionError();
        }
        this.crkz.aoiu = bl ? ndf2 : null;
    }

    static {
        crky = !SFGuiManagerDarkfall.class.desiredAssertionStatus();
    }
}

