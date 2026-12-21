// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public class epq
extends ept
implements ekp {
    private int nhn = -1;
    public int[] jni = null;
    public SFGUID afsz = null;

    epq() {
        super(21509);
    }

    @Override
    public int hqo() {
        return this.nhn;
    }

    @Override
    public void blt(int n) {
        this.nhn = n;
    }

    public SFGUID kqv() {
        return this.afsz;
    }

    public void bgi(SFGUID sFGUID) {
        this.afsz = sFGUID;
    }
}

