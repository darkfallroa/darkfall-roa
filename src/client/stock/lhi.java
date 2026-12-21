// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.spenefett.SFApplicationWindow;

public class lhi
implements ndf {
    static final /* synthetic */ boolean bbyr;
    final /* synthetic */ SFApplicationWindow bbys;

    public lhi(SFApplicationWindow sFApplicationWindow) {
        this.bbys = sFApplicationWindow;
    }

    public final void aaa(nur nur2) {
        if (nur2.lrj() != 0) {
            if (!bbyr) {
                throw new AssertionError();
            }
            return;
        }
        if (!bbyr && !nur2.qkw().equals(this.bbys.bbxp)) {
            throw new AssertionError();
        }
        this.bbys.dja(nur2.getCursorType());
    }

    @Override
    public /* synthetic */ void aah(Object object) {
        this.aaa((nur)object);
    }

    static {
        bbyr = !SFApplicationWindow.class.desiredAssertionStatus();
    }
}

