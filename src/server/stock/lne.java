// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.windowresponse.SFWindowResponse;

class lne
implements aps {
    static final /* synthetic */ boolean s;
    final /* synthetic */ blq hqn;

    lne(blq blq2) {
        this.hqn = blq2;
    }

    public final void a(SFWindowResponse sFWindowResponse) {
        if (sFWindowResponse.getErrorCode() != 0) {
            if (!s) {
                throw new AssertionError();
            }
            return;
        }
    }

    static {
        s = !blq.class.desiredAssertionStatus();
    }
}

