// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public class ecj
extends lxm
implements hbm {
    public static final int fej = 1;
    public static final int fek = 2;
    public static final int fel = 3;
    public static final int fem = 4;
    private int bu = -1;
    private int fen = -1;
    private int feo = -1;
    private int FO = -1;
    private int fep = 0;
    private SFGUID bia = null;
    private SFGUID L = null;
    private int ani = -1;

    ecj() {
        super(18690);
    }

    @Override
    public int ac() {
        return this.bu;
    }

    @Override
    public void j(int n2) {
        this.bu = n2;
    }

    public int aAi() {
        return this.fen;
    }

    public void pR(int n2) {
        this.fen = n2;
    }

    public int aAj() {
        return this.feo;
    }

    public void pS(int n2) {
        this.feo = n2;
    }

    public int uB() {
        return this.ani;
    }

    public void dt(int n2) {
        this.ani = n2;
    }

    public SFGUID nu() {
        return this.L;
    }

    public void ai(SFGUID sFGUID) {
        this.L = sFGUID;
    }

    public SFGUID EC() {
        return this.bia;
    }

    public void bY(SFGUID sFGUID) {
        this.bia = sFGUID;
    }

    public int VA() {
        return this.FO;
    }

    public void iY(int n2) {
        this.FO = n2;
    }

    public int aAk() {
        return this.fep;
    }

    public void pT(int n2) {
        this.fep = n2;
    }
}

