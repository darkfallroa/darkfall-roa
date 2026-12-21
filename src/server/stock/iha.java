// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.SFGuiManagerDarkfall$OBSERVER_SOURCE;

class iha
implements aps {
    static final /* synthetic */ boolean s;
    final /* synthetic */ amh fzL;

    iha(amh amh2) {
        this.fzL = amh2;
    }

    public void b(ghz ghz2) {
        if (!s && !amh.j(this.fzL)) {
            throw new AssertionError();
        }
        int n2 = ghz2.iW;
        SFGuiManagerDarkfall$OBSERVER_SOURCE sFGuiManagerDarkfall$OBSERVER_SOURCE = (SFGuiManagerDarkfall$OBSERVER_SOURCE)((Object)SFGuiManagerDarkfall$OBSERVER_SOURCE.ListOfValue.get(n2));
        this.fzL.a(sFGuiManagerDarkfall$OBSERVER_SOURCE, ghz2.cC());
    }

    static {
        s = !amh.class.desiredAssertionStatus();
    }
}

