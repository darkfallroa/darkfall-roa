// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public class bgv
extends jnc
implements hbm {
    private int bu = -1;
    private String K = null;
    private SFGUID crA = null;
    public boolean crB = true;

    bgv() {
        super(13831);
    }

    @Override
    public void j(int n2) {
        this.bu = n2;
    }

    @Override
    public int ac() {
        return this.bu;
    }

    public SFGUID Ma() {
        return this.crA;
    }

    public void cO(SFGUID sFGUID) {
        this.crA = sFGUID;
    }

    public String oP() {
        return this.K;
    }

    public void bM(String string) {
        this.K = string;
    }
}

