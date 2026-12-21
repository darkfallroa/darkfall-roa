// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public class ezo
extends fbh
implements ekp {
    private int nhn = -1;
    private String fjk = null;
    private SFGUID agmu = null;
    public boolean agmv = true;

    ezo() {
        super(13831);
    }

    @Override
    public void blt(int n) {
        this.nhn = n;
    }

    @Override
    public int hqo() {
        return this.nhn;
    }

    public SFGUID kuh() {
        return this.agmu;
    }

    public void bgr(SFGUID sFGUID) {
        this.agmu = sFGUID;
    }

    public String awc() {
        return this.fjk;
    }

    public void acy(String string) {
        this.fjk = string;
    }
}

