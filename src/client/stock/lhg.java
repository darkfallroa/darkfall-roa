// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.spenefett.SFApplicationWindow;

public class lhg
implements ndf {
    static final /* synthetic */ boolean bbyn;
    final /* synthetic */ SFApplicationWindow bbyo;

    public lhg(SFApplicationWindow sFApplicationWindow) {
        this.bbyo = sFApplicationWindow;
    }

    public final void aaa(nuo nuo2) {
        if (nuo2.lrj() != 0) {
            if (!bbyn) {
                throw new AssertionError();
            }
            return;
        }
        if (!bbyn && !nuo2.qkw().equals(this.bbyo.bbxp)) {
            throw new AssertionError();
        }
        this.bbyo.bbxb.say();
    }

    @Override
    public /* synthetic */ void aah(Object object) {
        this.aaa((nuo)object);
    }

    static {
        bbyn = !SFApplicationWindow.class.desiredAssertionStatus();
    }
}

