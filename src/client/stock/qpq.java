// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.SFGuiManagerDarkfall;

public class qpq
implements ndv {
    static final /* synthetic */ boolean crkx;
    final /* synthetic */ SFGuiManagerDarkfall chjk;

    public qpq(SFGuiManagerDarkfall sFGuiManagerDarkfall) {
        this.chjk = sFGuiManagerDarkfall;
    }

    @Override
    public final void aaa(boolean bl, ndf ndf2) {
        if (!crkx && ndf2 == null) {
            throw new AssertionError();
        }
        if (!crkx && !(!bl ? this.chjk.aoiv == ndf2 : this.chjk.aoiv == null)) {
            throw new AssertionError();
        }
        this.chjk.aoiv = bl ? ndf2 : null;
        this.chjk.bcar.btqb.aah(fsv.aaa(this.chjk.bcar.btqa, bl));
    }

    static {
        crkx = !SFGuiManagerDarkfall.class.desiredAssertionStatus();
    }
}

