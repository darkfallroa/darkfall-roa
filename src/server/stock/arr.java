// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.message.SFMessageBase;

public abstract class arr
extends SFMessageBase {
    public static final int aYM = 1;
    public static final int aYN = 2;
    public static final int aYO = 4;
    public static final int aYP = 8;
    public static final int aYQ = 16;
    public static final int aYR = 32;
    public int aYS = 0;
    public int bu = -1;

    private arr() {
        super(9216);
    }

    arr(int n2) {
        super(n2);
    }

    public final int ac() {
        return this.bu;
    }

    public final void j(int n2) {
        this.bu = n2;
    }

    public final boolean Cn() {
        return (this.aYS & 1) > 0;
    }

    public final boolean Co() {
        return (this.aYS & 2) > 0;
    }

    public final boolean Cp() {
        return (this.aYS & 4) > 0;
    }

    public final boolean Cq() {
        return (this.aYS & 8) > 0;
    }

    public final boolean Cr() {
        return (this.aYS & 0x10) > 0;
    }

    public final boolean Cs() {
        return (this.aYS & 0x20) > 0;
    }
}

