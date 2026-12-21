// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.spenefett.SFApplicationWindow;

public class lhe
implements ndf {
    static final /* synthetic */ boolean bbyk;
    final /* synthetic */ SFApplicationWindow bbyl;

    public lhe(SFApplicationWindow sFApplicationWindow) {
        this.bbyl = sFApplicationWindow;
    }

    public final void aaa(nux nux2) {
        if (nux2.lrj() != 0) {
            if (!bbyk) {
                throw new AssertionError();
            }
            return;
        }
        switch (nux2.qkv()) {
            case 0: {
                this.bbyl.bbxp = nux2.qkw();
                break;
            }
            case 2: {
                if (!bbyk) {
                    throw new AssertionError();
                }
                return;
            }
            case 1: {
                if (!bbyk) {
                    throw new AssertionError();
                }
                return;
            }
            default: {
                if (!bbyk) {
                    throw new AssertionError(nux2.qkv());
                }
                return;
            }
        }
    }

    @Override
    public /* synthetic */ void aah(Object object) {
        this.aaa((nux)object);
    }

    static {
        bbyk = !SFApplicationWindow.class.desiredAssertionStatus();
    }
}

