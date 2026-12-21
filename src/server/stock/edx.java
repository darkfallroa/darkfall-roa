// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFDimension;

class edx
implements hcz {
    static final /* synthetic */ boolean s;
    final /* synthetic */ lyh fgf;

    edx(lyh lyh2) {
        this.fgf = lyh2;
    }

    @Override
    public final void w() {
        if (!s && !lyh.a(this.fgf)) {
            throw new AssertionError();
        }
        lyh.a(this.fgf, SFDimension.VERTICAL);
    }

    static {
        s = !lyh.class.desiredAssertionStatus();
    }
}

