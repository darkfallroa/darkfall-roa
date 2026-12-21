// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.SFGuiManagerDarkfall;

public class hss
implements ndf {
    static final /* synthetic */ boolean crkr;
    final /* synthetic */ SFGuiManagerDarkfall aojo;

    public hss(SFGuiManagerDarkfall sFGuiManagerDarkfall) {
        this.aojo = sFGuiManagerDarkfall;
    }

    public void aaa(fsw fsw2) {
        if (!crkr && !SFGuiManagerDarkfall.aap(this.aojo)) {
            throw new AssertionError();
        }
        if (this.aojo.aoiv != null) {
            this.aojo.aoiv.aah(fsw2.aidh);
        }
    }

    @Override
    public /* synthetic */ void aah(Object object) {
        this.aaa((fsw)object);
    }

    static {
        crkr = !SFGuiManagerDarkfall.class.desiredAssertionStatus();
    }
}

