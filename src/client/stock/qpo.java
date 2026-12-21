// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.util.SFPersistentStore$Direction;

public class qpo
implements ndk {
    final /* synthetic */ SFGuiDarkfall ckkj;

    public qpo(SFGuiDarkfall sFGuiDarkfall) {
        this.ckkj = sFGuiDarkfall;
    }

    @Override
    public final void observeEvent() {
        if (this.ckkj.criu < 0.0 || this.ckkj.axkj.ryj() - this.ckkj.criu < 1.0) {
            return;
        }
        if (!this.ckkj.amkw) {
            this.ckkj.axkj.rym().aaa(false, this.ckkj.criw);
            this.ckkj.criu = -1.0;
            return;
        }
        this.ckkj.axkj.rym().aaa(false, this.ckkj.criw);
        this.ckkj.criu = -1.0;
        this.ckkj.aad(SFPersistentStore$Direction.OUTPUT);
    }
}

