// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public class iay
extends jnc
implements hbm {
    private int bu = -1;
    private SFGUID kc = null;
    private int iIq = -1;
    private SFGUID L = null;
    private String K = null;

    iay() {
        super(13838);
    }

    @Override
    public int ac() {
        return this.bu;
    }

    @Override
    public void j(int n2) {
        this.bu = n2;
    }

    public SFGUID nu() {
        return this.L;
    }

    public void ai(SFGUID sFGUID) {
        this.L = sFGUID;
    }

    public int bAI() {
        return this.iIq;
    }

    public void BD(int n2) {
        this.iIq = n2;
    }

    public SFGUID eg() {
        return this.kc;
    }

    public void q(SFGUID sFGUID) {
        this.kc = sFGUID;
    }

    public String oP() {
        return this.K;
    }

    public void bM(String string) {
        this.K = string;
    }
}

