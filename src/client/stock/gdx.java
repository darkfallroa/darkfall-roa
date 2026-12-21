// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.message.SFMessageBase;

public abstract class gdx
extends SFMessageBase
implements ekp {
    public int nhn = -1;

    private gdx() {
        super(5632);
    }

    gdx(int n) {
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

