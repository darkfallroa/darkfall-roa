// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.message.SFMessageBase;

public class cvm
extends SFMessageBase
implements hbm {
    public int bu;

    private cvm() {
        super(26880);
    }

    protected cvm(int n2) {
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

