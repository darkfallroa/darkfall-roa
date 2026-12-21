// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.message.SFMessageBase;

public abstract class cwg
extends SFMessageBase
implements hbm {
    public int bu = -1;

    private cwg() {
        super(12288);
    }

    cwg(int n2) {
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

