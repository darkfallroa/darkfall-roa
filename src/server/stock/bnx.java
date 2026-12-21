// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class bnx
extends ixg {
    public static final boolean cHX = true;
    private boolean cHY = true;

    @Override
    public void a(itp itp2) {
        if (itp2.bJE().getValue() != this.TT()) {
            this.dp(itp2.bJE().getValue());
            this.TS();
        }
    }

    @Override
    public void b(itp itp2) {
        itp2.bJE().pi(this.TT());
    }

    private void TS() {
        fbx fbx2 = this.bhL();
        fbx2.ss(0x100000);
        fbx2.iv(this.TT());
        this.MessageDelegator.a(fbx2);
    }

    public boolean TT() {
        return this.cHY;
    }

    public void dp(boolean bl2) {
        this.cHY = bl2;
    }
}

