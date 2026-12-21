// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.SFGuiManagerDarkfall;

public class hsj
implements ndf {
    static final /* synthetic */ boolean cgzc;
    final /* synthetic */ SFGuiManagerDarkfall aoja;

    public hsj(SFGuiManagerDarkfall sFGuiManagerDarkfall) {
        this.aoja = sFGuiManagerDarkfall;
    }

    public void aac(gko gko2) {
        if (!cgzc && !nfe.ahn(gko2)) {
            throw new AssertionError();
        }
        if (!cgzc && !SFGuiManagerDarkfall.aaj(this.aoja)) {
            throw new AssertionError();
        }
        if (this.aoja.aofs.aad(gko2)) {
            return;
        }
        if (this.aoja.aofv.aae(gko2)) {
            return;
        }
        if (this.aoja.aofq.aag(gko2)) {
            return;
        }
        if (this.aoja.aoft.aaf(gko2)) {
            return;
        }
    }

    @Override
    public /* synthetic */ void aah(Object object) {
        this.aac((gko)object);
    }

    static {
        cgzc = !SFGuiManagerDarkfall.class.desiredAssertionStatus();
    }
}

