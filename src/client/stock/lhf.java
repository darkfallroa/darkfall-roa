// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.spenefett.SFApplicationWindow;
import spenefett.windowresponse.SFWindowResponse;

public class lhf
implements ndf {
    static final /* synthetic */ boolean bbym;

    public lhf(SFApplicationWindow sFApplicationWindow) {
    }

    public final void aaa(SFWindowResponse sFWindowResponse) {
        if (sFWindowResponse.lrj() != 0) {
            if (!bbym) {
                throw new AssertionError();
            }
            return;
        }
    }

    @Override
    public /* synthetic */ void aah(Object object) {
        this.aaa((SFWindowResponse)object);
    }

    static {
        bbym = !SFApplicationWindow.class.desiredAssertionStatus();
    }
}

