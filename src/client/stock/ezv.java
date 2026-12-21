// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public class ezv
extends fbh
implements ekp {
    private int nhn = -1;
    private long fyk = 0L;
    private String fjk = null;
    private SFGUID esz = null;
    private boolean drr = false;

    ezv() {
        super(13828);
    }

    public SFGUID auz() {
        return this.esz;
    }

    public void ahp(SFGUID sFGUID) {
        this.esz = sFGUID;
    }

    public String awc() {
        return this.fjk;
    }

    public void acy(String string) {
        this.fjk = string;
    }

    @Override
    public void blt(int n) {
        this.nhn = n;
    }

    @Override
    public int hqo() {
        return this.nhn;
    }

    public long btf() {
        return this.fyk;
    }

    public void aao(long l) {
        this.fyk = l;
    }

    public final boolean kuk() {
        return this.drr;
    }

    public final void awh(boolean bl) {
        this.drr = bl;
    }
}

