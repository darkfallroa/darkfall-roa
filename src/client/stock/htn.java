// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.SFGuiManagerDarkfall;
import spenefett.gui.darkfall.SFGuiManagerDarkfall$OBSERVER_SOURCE;

public class htn
implements ndf {
    static final /* synthetic */ boolean aokx;
    final /* synthetic */ SFGuiManagerDarkfall aoky;

    public htn(SFGuiManagerDarkfall sFGuiManagerDarkfall) {
        this.aoky = sFGuiManagerDarkfall;
    }

    public void aab(ges ges2) {
        if (!aokx && !SFGuiManagerDarkfall.aah(this.aoky)) {
            throw new AssertionError();
        }
        int n = ges2.pnz;
        SFGuiManagerDarkfall$OBSERVER_SOURCE sFGuiManagerDarkfall$OBSERVER_SOURCE = (SFGuiManagerDarkfall$OBSERVER_SOURCE)((Object)SFGuiManagerDarkfall$OBSERVER_SOURCE.ListOfValue.get(n));
        this.aoky.aaa(sFGuiManagerDarkfall$OBSERVER_SOURCE, ges2.aej());
    }

    @Override
    public /* synthetic */ void aah(Object object) {
        this.aab((ges)object);
    }

    static {
        aokx = !SFGuiManagerDarkfall.class.desiredAssertionStatus();
    }
}

