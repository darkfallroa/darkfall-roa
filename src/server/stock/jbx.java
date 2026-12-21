// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.clan.politics.SFClanPlayerBindManagementOperationType;
import spenefett.util.SFGUID;

public class jbx
extends jnc
implements hbm {
    public int bu = -1;
    public SFGUID Uk = null;
    public SFGUID kc = null;
    public int juE = SFClanPlayerBindManagementOperationType.NO_OPERATION.ordinal();

    jbx() {
        super(13865);
    }

    @Override
    public int ac() {
        return this.bu;
    }

    @Override
    public void j(int n2) {
        this.bu = n2;
    }

    public int bOk() {
        return this.juE;
    }

    public void EL(int n2) {
        this.juE = n2;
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
}

