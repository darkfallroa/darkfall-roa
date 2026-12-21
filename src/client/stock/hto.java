// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.SFGuiManagerDarkfall;

public class hto
implements ndf {
    static final /* synthetic */ boolean aokz;
    final /* synthetic */ SFGuiManagerDarkfall aola;

    public hto(SFGuiManagerDarkfall sFGuiManagerDarkfall) {
        this.aola = sFGuiManagerDarkfall;
    }

    public void aaa(fpq fpq2) {
        if (!aokz && !SFGuiManagerDarkfall.aai(this.aola)) {
            throw new AssertionError();
        }
        if (this.aola.aoio == null) {
            return;
        }
        this.aola.aoio.baz(fpq2.ahxn);
    }

    @Override
    public /* synthetic */ void aah(Object object) {
        this.aaa((fpq)object);
    }

    static {
        aokz = !SFGuiManagerDarkfall.class.desiredAssertionStatus();
    }
}

