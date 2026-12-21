// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.message.SFMessageBase;

public abstract class akb
extends SFMessageBase {
    public static final int aDS = 1;
    public static final int aDT = 2;
    private int aDU = 0;

    akb() {
        super(5888);
    }

    akb(int n2) {
        super(n2);
    }

    public int xX() {
        return this.aDU;
    }

    public void ea(int n2) {
        this.aDU = n2;
    }
}

