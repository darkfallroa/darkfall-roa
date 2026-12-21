// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.jni.SFJNIUtils;

class ihk
implements hcz {
    static final /* synthetic */ boolean s;
    final /* synthetic */ amh fzL;

    ihk(amh amh2) {
        this.fzL = amh2;
    }

    @Override
    public final void w() {
        if (!s && !amh.a(this.fzL)) {
            throw new AssertionError();
        }
        if (this.fzL.aHE.ceD().getValue()) {
            int n2 = (int)this.fzL.aHE.ceF().getValue();
            SFJNIUtils.lsb.sleep(n2);
        }
        if (amh.b(this.fzL)) {
            amh.c(this.fzL);
            amh.a(this.fzL, false);
        }
    }

    static {
        s = !amh.class.desiredAssertionStatus();
    }
}

