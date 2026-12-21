// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.spenefett.SFApplicationWindow;
import spenefett.gui.spenefett.SFApplicationWindow$WindowState;

public class lha
implements ndf {
    static final /* synthetic */ boolean bbye;
    final /* synthetic */ SFApplicationWindow bbyf;

    public lha(SFApplicationWindow sFApplicationWindow) {
        this.bbyf = sFApplicationWindow;
    }

    public final void aaa(nuy nuy2) {
        if (nuy2.lrj() != 0) {
            if (!bbye) {
                throw new AssertionError();
            }
            return;
        }
        if (!bbye && !nuy2.qkw().equals(this.bbyf.bbxp)) {
            throw new AssertionError();
        }
        SFApplicationWindow$WindowState sFApplicationWindow$WindowState = this.bbyf.djb(nuy2.hcv());
        this.bbyf.aaa(sFApplicationWindow$WindowState);
    }

    @Override
    public /* synthetic */ void aah(Object object) {
        this.aaa((nuy)object);
    }

    static {
        bbye = !SFApplicationWindow.class.desiredAssertionStatus();
    }
}

