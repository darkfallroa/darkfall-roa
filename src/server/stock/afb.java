// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.clan.SFClanMemberOperations;
import spenefett.util.SFGUID;

public class afb
extends jnc
implements hbm {
    private int bu = -1;
    private SFGUID Uk = null;
    private SFGUID kc = null;
    private int O = -1;
    private int aoC = SFClanMemberOperations.NO_OPERATION.ordinal();

    afb() {
        super(13836);
    }

    @Override
    public void j(int n2) {
        this.bu = n2;
    }

    @Override
    public int ac() {
        return this.bu;
    }

    public int uT() {
        return this.O;
    }

    public void dD(int n2) {
        this.O = n2;
    }

    public SFGUID oy() {
        return this.Uk;
    }

    public void as(SFGUID sFGUID) {
        this.Uk = sFGUID;
    }

    public SFGUID eg() {
        return this.kc;
    }

    public void q(SFGUID sFGUID) {
        this.kc = sFGUID;
    }

    public int uU() {
        return this.aoC;
    }

    public void dE(int n2) {
        this.aoC = n2;
    }
}

