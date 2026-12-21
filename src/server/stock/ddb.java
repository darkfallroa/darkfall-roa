// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public class ddb
extends jnc
implements hbm {
    private int bu = -1;
    private long eoG = 0L;
    private String K = null;
    private SFGUID L = null;
    private boolean cJz = false;

    ddb() {
        super(13828);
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

    @Override
    public void j(int n2) {
        this.bu = n2;
    }

    @Override
    public int ac() {
        return this.bu;
    }

    public long aoL() {
        return this.eoG;
    }

    public void m(long l2) {
        this.eoG = l2;
    }

    public final boolean IM() {
        return this.cJz;
    }

    public final void pX(boolean bl2) {
        this.cJz = bl2;
    }
}

