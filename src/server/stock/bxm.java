// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.message.SFMessageBase;

public class bxm
extends SFMessageBase
implements hbm {
    private int bu = -1;

    bxm() {
        super(17920);
    }

    bxm(int n2) {
        super(n2);
    }

    @Override
    public int ac() {
        return this.bu;
    }

    @Override
    public void j(int n2) {
        this.bu = n2;
    }
}

