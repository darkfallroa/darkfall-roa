// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public class jwh
extends aeq {
    public static final int jTc = 1;
    public static final int pE = 2;
    private int jTd = 0;
    private SFGUID wp = null;
    private SFVector3 jTe = null;

    jwh() {
        this.cd(2057);
    }

    public int bVs() {
        return this.jTd;
    }

    public void FW(int n2) {
        this.jTd = n2;
    }

    public SFGUID Tg() {
        return this.wp;
    }

    public void fg(SFGUID sFGUID) {
        this.wp = sFGUID;
    }

    public SFVector3 bVt() {
        return this.jTe;
    }

    public void cK(SFVector3 sFVector3) {
        this.jTe = sFVector3;
    }
}

