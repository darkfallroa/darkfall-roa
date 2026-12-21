// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.message.SFMessageBase;

public abstract class blv
extends SFMessageBase {
    public int RelationType = 0;

    private blv() {
        super(768);
    }

    blv(int n2) {
        super(n2);
    }

    public final int rI() {
        return hnt.zT(this.RelationType);
    }
}

