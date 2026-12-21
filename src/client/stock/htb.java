// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.SFGuiManagerDarkfall;

public class htb
implements ndf {
    static final /* synthetic */ boolean cgzi;
    final /* synthetic */ SFGuiManagerDarkfall aoke;

    public htb(SFGuiManagerDarkfall sFGuiManagerDarkfall) {
        this.aoke = sFGuiManagerDarkfall;
    }

    public void aaa(fpp fpp2) {
        if (!cgzi && !SFGuiManagerDarkfall.aat(this.aoke)) {
            throw new AssertionError();
        }
        this.aoke.acn(fpp2.ili, fpp2.gpb);
    }

    @Override
    public /* synthetic */ void aah(Object object) {
        this.aaa((fpp)object);
    }

    static {
        cgzi = !SFGuiManagerDarkfall.class.desiredAssertionStatus();
    }
}

