// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.SFGuiManagerDarkfall;

public class hsq
implements ndf {
    static final /* synthetic */ boolean cgzf;
    final /* synthetic */ SFGuiManagerDarkfall aojl;

    public hsq(SFGuiManagerDarkfall sFGuiManagerDarkfall) {
        this.aojl = sFGuiManagerDarkfall;
    }

    public void aaa(fzj fzj2) {
        if (!cgzf && !SFGuiManagerDarkfall.aan(this.aojl)) {
            throw new AssertionError();
        }
        if (this.aojl.aofz == null) {
            return;
        }
        this.aojl.aofz.aumr.mml();
        this.aojl.aofz.aums.mml();
        this.aojl.aofz.aumv.mml();
        this.aojl.aofz.aumw.mml();
    }

    @Override
    public /* synthetic */ void aah(Object object) {
        this.aaa((fzj)object);
    }

    static {
        cgzf = !SFGuiManagerDarkfall.class.desiredAssertionStatus();
    }
}

