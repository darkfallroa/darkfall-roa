// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.message.SFMessageBase;

public abstract class cqd
extends SFMessageBase
implements hbm {
    public int bu = -1;

    private cqd() {
        super(5632);
    }

    cqd(int n2) {
        super(n2);
    }

    @Override
    public final int ac() {
        return this.bu;
    }

    @Override
    public final void j(int n2) {
        this.bu = n2;
    }
}

