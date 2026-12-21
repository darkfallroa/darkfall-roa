// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public class epg
extends lxm {
    public static final int fej = 1;
    public static final int fek = 2;
    public static final int fel = 3;
    public static final int fem = 4;
    private int fen = -1;
    private int feo = -1;
    private int FO = -1;
    private SFGUID kb = null;

    epg() {
        super(18714);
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

    public int VA() {
        return this.FO;
    }

    public void iY(int n2) {
        this.FO = n2;
    }

    public SFGUID el() {
        return this.kb;
    }

    public void r(SFGUID sFGUID) {
        this.kb = sFGUID;
    }
}

