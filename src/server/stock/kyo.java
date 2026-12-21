// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public class kyo
extends dbm
implements hbm {
    public static final int aLz = 0;
    public static final int kPI = 1;
    public static final int kPJ = 2;
    public static final int kPK = 3;
    public static final int kPL = 4;
    private int bu = -1;
    private boolean aYU = false;
    private SFGUID L = null;
    private String K = null;
    private int efa = 0;
    private double gdC = 0.0;

    kyo() {
        super(19972);
    }

    @Override
    public int ac() {
        return this.bu;
    }

    @Override
    public void j(int n2) {
        this.bu = n2;
    }

    public boolean Cv() {
        return this.aYU;
    }

    public void bu(boolean bl2) {
        this.aYU = bl2;
    }

    public SFGUID nu() {
        return this.L;
    }

    public void ai(SFGUID sFGUID) {
        this.L = sFGUID;
    }

    public String oP() {
        return this.K;
    }

    public void bM(String string) {
        this.K = string;
    }

    public final int akV() {
        return this.efa;
    }

    public final void mG(int n2) {
        this.efa = n2;
    }

    public final double ciu() {
        return this.gdC;
    }

    public final void bR(double d2) {
        this.gdC = d2;
    }
}

