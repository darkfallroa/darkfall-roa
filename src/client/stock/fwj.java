// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.message.SFMessageBase;

public abstract class fwj
extends SFMessageBase
implements ekp {
    public int nhn = -1;

    private fwj() {
        super(7936);
    }

    fwj(int n) {
        super(n);
    }

    @Override
    public final int hqo() {
        return this.nhn;
    }

    @Override
    public final void blt(int n) {
        this.nhn = n;
    }
}

