// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.message.SFMessageBase;

public abstract class gnk
extends SFMessageBase {
    public int RelationType = 0;

    private gnk() {
        super(768);
    }

    gnk(int n) {
        super(n);
    }

    public final int llq() {
        return dyv.cgp(this.RelationType);
    }
}

