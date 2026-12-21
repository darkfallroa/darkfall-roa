// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.message.SFMessageBase;

public class ggt
extends SFMessageBase
implements ekp {
    private int nhn = -1;

    @Override
    public int hqo() {
        return this.nhn;
    }

    @Override
    public void blt(int n) {
        this.nhn = n;
    }

    private ggt() {
        super(27904);
    }

    ggt(int n) {
        super(n);
    }
}

