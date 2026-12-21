// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public class glh
extends glk
implements ekp {
    public int nhn = -1;
    public cwl ajhb = null;
    public SFGUID yvw = null;

    glh() {
        super(23042);
    }

    @Override
    public int hqo() {
        return this.nhn;
    }

    @Override
    public void blt(int n) {
        this.nhn = n;
    }

    public cwl ljp() {
        return this.ajhb;
    }

    public void aaa(cwl cwl2) {
        this.ajhb = cwl2;
    }

    public SFGUID ljq() {
        return this.yvw;
    }

    public void bih(SFGUID sFGUID) {
        this.yvw = sFGUID;
    }
}

