// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.SFGuiManagerDarkfall;

public class htd
implements ndf {
    static final /* synthetic */ boolean crku;
    final /* synthetic */ SFGuiManagerDarkfall chjh;

    public htd(SFGuiManagerDarkfall sFGuiManagerDarkfall) {
        this.chjh = sFGuiManagerDarkfall;
    }

    public void aaa(fqd fqd2) {
        if (!crku && !SFGuiManagerDarkfall.aav(this.chjh)) {
            throw new AssertionError();
        }
        this.chjh.aab(fqd2.ili, fqd2.gpb, fqd2.Position);
    }

    @Override
    public /* synthetic */ void aah(Object object) {
        this.aaa((fqd)object);
    }

    static {
        crku = !SFGuiManagerDarkfall.class.desiredAssertionStatus();
    }
}

