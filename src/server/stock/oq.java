// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.message.SFMessageBase;

public class oq
extends SFMessageBase
implements hbm {
    public int bu = -1;

    private oq() {
        super(26624);
    }

    protected oq(int n2) {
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

