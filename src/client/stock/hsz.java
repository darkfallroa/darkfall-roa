// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.SFGuiManagerDarkfall;

public class hsz
implements ndf {
    static final /* synthetic */ boolean aoka;
    final /* synthetic */ SFGuiManagerDarkfall aokb;

    public hsz(SFGuiManagerDarkfall sFGuiManagerDarkfall) {
        this.aokb = sFGuiManagerDarkfall;
    }

    public void aab(fuy fuy2) {
        if (!aoka && !SFGuiManagerDarkfall.aar(this.aokb)) {
            throw new AssertionError();
        }
    }

    @Override
    public /* synthetic */ void aah(Object object) {
        this.aab((fuy)object);
    }

    static {
        aoka = !SFGuiManagerDarkfall.class.desiredAssertionStatus();
    }
}

