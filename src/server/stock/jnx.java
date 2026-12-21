// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class jnx
extends ckl
implements hbm {
    private int bu = -1;
    private guh[] jMj = null;
    private int jMk = -1;
    private mp[] jMl = null;

    jnx() {
        super(8451);
    }

    @Override
    public int ac() {
        return this.bu;
    }

    @Override
    public void j(int n2) {
        this.bu = n2;
    }

    public guh[] bSM() {
        return this.jMj;
    }

    public void a(guh[] guhArray) {
        this.jMj = guhArray;
    }

    public int bSN() {
        return this.jMk;
    }

    public void FC(int n2) {
        this.jMk = n2;
    }

    public mp[] bSO() {
        return this.jMl;
    }

    public void a(mp[] mpArray) {
        this.jMl = mpArray;
    }
}

