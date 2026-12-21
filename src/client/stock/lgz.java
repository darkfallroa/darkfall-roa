// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.spenefett.SFApplicationWindow;
import spenefett.gui.spenefett.SFApplicationWindow$WindowState;
import spenefett.util.SFRectangle;

public class lgz
implements ndf {
    static final /* synthetic */ boolean bbyc;
    final /* synthetic */ SFApplicationWindow bbyd;

    public lgz(SFApplicationWindow sFApplicationWindow) {
        this.bbyd = sFApplicationWindow;
    }

    public final void aaa(nuw nuw2) {
        SFRectangle sFRectangle;
        if (!bbyc && this.bbyd.bbxq == null) {
            throw new AssertionError();
        }
        if (!bbyc && !nuw2.qkw().equals(this.bbyd.bbxp)) {
            throw new AssertionError();
        }
        if (nuw2.lrj() != 0) {
            if (!bbyc) {
                throw new AssertionError();
            }
            return;
        }
        boolean bl = false;
        if (this.bbyd.bbxq != SFApplicationWindow$WindowState.MINIMIZED) {
            sFRectangle = new SFRectangle(nuw2.sxr(), nuw2.sxs(), nuw2.mwa(), nuw2.mwb());
            this.bbyd.bbww.copyFrom(sFRectangle);
            bl = true;
        }
        if (this.bbyd.bbxq != SFApplicationWindow$WindowState.MINIMIZED) {
            sFRectangle = new SFRectangle(nuw2.sxu(), nuw2.sxv(), nuw2.riv(), nuw2.riu());
            this.bbyd.bbwv.copyFrom(sFRectangle);
            bl = true;
        }
        if (bl) {
            this.bbyd.pwy();
        }
    }

    @Override
    public /* synthetic */ void aah(Object object) {
        this.aaa((nuw)object);
    }

    static {
        bbyc = !SFApplicationWindow.class.desiredAssertionStatus();
    }
}

