// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.spenefett.SFApplicationWindow;

public class lhj
implements ndf {
    static final /* synthetic */ boolean bbyt;
    final /* synthetic */ SFApplicationWindow bbyu;

    public lhj(SFApplicationWindow sFApplicationWindow) {
        this.bbyu = sFApplicationWindow;
    }

    public final void aaa(nus nus2) {
        if (nus2.lrj() != 0) {
            if (!bbyt) {
                throw new AssertionError();
            }
            return;
        }
        if (!bbyt && !nus2.qkw().equals(this.bbyu.bbxp)) {
            throw new AssertionError();
        }
        this.bbyu.bgy(nus2.sxo());
    }

    @Override
    public /* synthetic */ void aah(Object object) {
        this.aaa((nus)object);
    }

    static {
        bbyt = !SFApplicationWindow.class.desiredAssertionStatus();
    }
}

