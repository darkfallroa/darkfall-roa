// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.spenefett.SFApplicationWindow;

public class lhh
implements ndf {
    static final /* synthetic */ boolean bbyp;
    final /* synthetic */ SFApplicationWindow bbyq;

    public lhh(SFApplicationWindow sFApplicationWindow) {
        this.bbyq = sFApplicationWindow;
    }

    public final void aaa(nup nup2) {
        if (nup2.lrj() != 0) {
            if (!bbyp) {
                throw new AssertionError();
            }
            return;
        }
        if (!bbyp && !nup2.qkw().equals(this.bbyq.bbxp)) {
            throw new AssertionError();
        }
        this.bbyq.bgx(nup2.sxm());
    }

    @Override
    public /* synthetic */ void aah(Object object) {
        this.aaa((nup)object);
    }

    static {
        bbyp = !SFApplicationWindow.class.desiredAssertionStatus();
    }
}

