// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.spenefett.SFApplicationWindow;

public class lgy
implements ndf {
    static final /* synthetic */ boolean bbya;
    final /* synthetic */ SFApplicationWindow bbyb;

    public lgy(SFApplicationWindow sFApplicationWindow) {
        this.bbyb = sFApplicationWindow;
    }

    public final void aaa(nuu nuu2) {
        if (!bbya && nuu2.lrj() != 0) {
            throw new AssertionError();
        }
        if (!bbya && !nuu2.qkw().equals(this.bbyb.bbxp)) {
            throw new AssertionError();
        }
        this.bbyb.bgz(nuu2.sxq());
    }

    @Override
    public /* synthetic */ void aah(Object object) {
        this.aaa((nuu)object);
    }

    static {
        bbya = !SFApplicationWindow.class.desiredAssertionStatus();
    }
}

