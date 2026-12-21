// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.SFGuiManagerDarkfall;

public class hsm
implements ndf {
    static final /* synthetic */ boolean aojf;
    final /* synthetic */ SFGuiManagerDarkfall aojg;

    public hsm(SFGuiManagerDarkfall sFGuiManagerDarkfall) {
        this.aojg = sFGuiManagerDarkfall;
    }

    public void aaa(fpx fpx2) {
        if (!aojf && !SFGuiManagerDarkfall.aal(this.aojg)) {
            throw new AssertionError();
        }
        String string = fpx2.ahxy;
        if (!aojf && string == null) {
            throw new AssertionError();
        }
        this.aojg.ahxy = string;
        this.aojg.aofl.say();
        this.aojg.ahxy = null;
    }

    @Override
    public /* synthetic */ void aah(Object object) {
        this.aaa((fpx)object);
    }

    static {
        aojf = !SFGuiManagerDarkfall.class.desiredAssertionStatus();
    }
}

