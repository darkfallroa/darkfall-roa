// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.framework.SFScrollMode;
import spenefett.util.SFDimension;
import spenefett.util.SFDirection1D;

final class kki
implements ndk,
ndn {
    final SFDimension ayvo;
    final SFScrollMode ayvp;
    final SFDirection1D ayvq;
    static final /* synthetic */ boolean ayvr;
    final /* synthetic */ kkd ayvs;

    public kki(kkd kkd2, SFDimension sFDimension, SFScrollMode sFScrollMode, SFDirection1D sFDirection1D) {
        this.ayvs = kkd2;
        this.ayvo = sFDimension;
        this.ayvp = sFScrollMode;
        this.ayvq = sFDirection1D;
    }

    @Override
    public final void observeEvent() {
        if (!ayvr && !this.ayvs.Initialized) {
            throw new AssertionError();
        }
        this.ayvs.aaa(this.ayvo, this.ayvp, this.ayvq, 1);
    }

    @Override
    public final boolean lwu() {
        if (!ayvr && !this.ayvs.Initialized) {
            throw new AssertionError();
        }
        this.ayvs.aaa(this.ayvo, this.ayvp, this.ayvq, 1);
        return true;
    }

    static {
        ayvr = !kkd.class.desiredAssertionStatus();
    }
}

