// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.message.SFMessageBase;

public abstract class flw
extends SFMessageBase {
    public static final int ahrw = 1;
    public static final int ahrx = 2;
    private int ahry = 0;

    flw() {
        super(5888);
    }

    flw(int n) {
        super(n);
    }

    public int lbk() {
        return this.ahry;
    }

    public void coe(int n) {
        this.ahry = n;
    }
}

