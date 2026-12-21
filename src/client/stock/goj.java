// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.message.SFMessageBase;

public abstract class goj
extends SFMessageBase
implements ekp {
    public int nhn = -1;

    private goj() {
        super(6144);
    }

    goj(int n) {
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

