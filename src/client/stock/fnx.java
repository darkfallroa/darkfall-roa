// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.message.SFMessageBase;

public abstract class fnx
extends SFMessageBase {
    public static final int ahvj = 1;
    public static final int ahvk = 2;
    public static final int ahvl = 4;
    public static final int ahvm = 8;
    public static final int ahvn = 16;
    public static final int ahvo = 32;
    public static final int cqub = 64;
    public static final int cquc = 7;
    public static final int cqud = 896;
    public static final int cque = 10;
    public static final int cquf = 15360;
    public int ahvp = 0;
    public int nhn = -1;

    private fnx() {
        super(9216);
    }

    fnx(int n) {
        super(n);
    }

    public final int hqo() {
        return this.nhn;
    }

    public final void blt(int n) {
        this.nhn = n;
    }

    public final boolean lbt() {
        return (this.ahvp & 1) > 0;
    }

    public final boolean lbu() {
        return (this.ahvp & 2) > 0;
    }

    public final boolean lbv() {
        return (this.ahvp & 4) > 0;
    }

    public final boolean lbw() {
        return (this.ahvp & 8) > 0;
    }

    public final boolean lbx() {
        return (this.ahvp & 0x10) > 0;
    }

    public final boolean lby() {
        return (this.ahvp & 0x20) > 0;
    }
}

