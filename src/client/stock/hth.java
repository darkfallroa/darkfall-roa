// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.SFGuiManagerDarkfall;

public class hth
implements lmh {
    static final /* synthetic */ boolean crkw;
    final /* synthetic */ SFGuiManagerDarkfall aokn;

    public hth(SFGuiManagerDarkfall sFGuiManagerDarkfall) {
        this.aokn = sFGuiManagerDarkfall;
    }

    @Override
    public final void aaa(lml lml2, boolean bl) {
        if (!crkw && !SFGuiManagerDarkfall.aax(this.aokn)) {
            throw new AssertionError();
        }
        if (!crkw && lml2 != lll.bdby) {
            throw new AssertionError();
        }
        if (bl) {
            this.aokn.aofj.say();
        }
    }

    static {
        crkw = !SFGuiManagerDarkfall.class.desiredAssertionStatus();
    }
}

