// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public class fcn
extends fbh {
    private int nhn = -1;
    private SFGUID esz = null;

    fcn() {
        super(13841);
    }

    public SFGUID auz() {
        return this.esz;
    }

    public void ahp(SFGUID sFGUID) {
        this.esz = sFGUID;
    }

    public void blt(int n) {
        this.nhn = n;
    }

    public int hqo() {
        return this.nhn;
    }
}

