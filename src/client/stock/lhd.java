// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.spenefett.SFApplicationWindow;
import spenefett.gui.spenefett.SFApplicationWindow$WindowState;
import spenefett.util.SFRectangle;

public class lhd
implements ndf {
    static final /* synthetic */ boolean bbyi;
    final /* synthetic */ SFApplicationWindow bbyj;

    public lhd(SFApplicationWindow sFApplicationWindow) {
        this.bbyj = sFApplicationWindow;
    }

    public final void aaa(nuv nuv2) {
        Object object;
        if (!bbyi && nuv2.lrj() != 0) {
            throw new AssertionError();
        }
        boolean bl = false;
        int n = nuv2.sxp();
        if ((n & 0x20) != 0) {
            this.bbyj.bgx(nuv2.sxm());
        }
        if ((n & 0x80) != 0) {
            this.bbyj.dja(nuv2.getCursorType());
        }
        if ((n & 0x40) != 0) {
            this.bbyj.bgy(nuv2.sxo());
        }
        if ((n & 8) != 0) {
            this.bbyj.bgz(nuv2.sxt());
        }
        if ((n & 1) != 0) {
            object = this.bbyj.djb(nuv2.hcv());
            this.bbyj.aaa((SFApplicationWindow$WindowState)((Object)object));
        }
        if ((n & 0x10) != 0) {
            // empty if block
        }
        if ((n & 4) != 0) {
            object = new SFRectangle(nuv2.sxr(), nuv2.sxs(), nuv2.mwa(), nuv2.mwb());
            if (this.bbyj.bbxq != SFApplicationWindow$WindowState.MINIMIZED) {
                this.bbyj.bbww.copyFrom((SFRectangle)object);
                bl = true;
            }
        }
        if ((n & 2) != 0) {
            object = new SFRectangle(nuv2.sxu(), nuv2.sxv(), nuv2.riv(), nuv2.riu());
            if (this.bbyj.bbxq != SFApplicationWindow$WindowState.MINIMIZED) {
                this.bbyj.bbwv.copyFrom((SFRectangle)object);
                bl = true;
            }
        }
        if (bl) {
            this.bbyj.pwy();
        }
    }

    @Override
    public /* synthetic */ void aah(Object object) {
        this.aaa((nuv)object);
    }

    static {
        bbyi = !SFApplicationWindow.class.desiredAssertionStatus();
    }
}

