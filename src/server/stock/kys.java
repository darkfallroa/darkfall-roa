// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.clientcontrol.persist.SFPersistenceWorkerType;

public class kys
extends etv {
    private int M = 0;
    private int gP;
    private String ehR;

    public kys() {
        super(SFPersistenceWorkerType.GET_ACCOUNT_INFO);
    }

    public int cB() {
        return this.gP;
    }

    public String getUserName() {
        return this.ehR;
    }

    public int IB() {
        return this.M;
    }

    public void gW(int n2) {
        if (this.bTA()) {
            dkh.c(5, "SFPersistenceWorkerGetAccountInfo", "setCharacterID: Can't set character id while working");
            assert (false);
            return;
        }
        this.M = n2;
    }

    @Override
    protected void x() {
        this.gP = -1;
        this.ehR = null;
    }

    @Override
    protected void y() {
        if (this.M <= 0) {
            this.pI("CharacterID is invalid");
            return;
        }
        String string = "SELECT login_characters.AccountID, login_accounts.Username from login_characters, login_accounts where login_characters.AccountID=login_accounts.AccountID and login_characters.CharacterID=" + this.M + " and login_characters.GameID=" + hip.bba + " and login_characters.WorldID=" + hip.bbb;
        this.a(string, null, true);
    }

    @Override
    protected void a(ckj ckj2, hsy hsy2) {
        if (hsy2.getErrorCode() != 0) {
            this.pI("Error " + hsy2.getErrorCode() + " reading character " + this.M + " account data");
            return;
        }
        if (hsy2.bxb() == null || hsy2.bxb().length == 0) {
            this.pI("Could not find account data for character " + this.M);
            return;
        }
        if (hsy2.bxb().length > 1) {
            this.pI("Multiple account info results for character " + this.M);
            return;
        }
        if (hsy2.bxa() == null || hsy2.bxa().length != 2) {
            this.pI("Invalid number of columns returned in account info results for character " + this.M);
            return;
        }
        czn czn2 = hsy2.bxb()[0].bqM()[0];
        if (czn2.getType() != 0) {
            this.pI("Invalid AccountID field type " + czn2.getType() + " for character " + this.M);
            return;
        }
        if (czn2.amF()) {
            this.pI("AccountID is null for character " + this.M);
            return;
        }
        this.gP = ((cwa)czn2).getValue();
        if (this.gP <= 0) {
            this.pI("AccountID is not valid for character " + this.M);
            return;
        }
        czn2 = hsy2.bxb()[0].bqM()[1];
        if (czn2.getType() != 6) {
            this.pI("Invalid Username field type " + czn2.getType() + " for character " + this.M);
            return;
        }
        if (czn2.amF()) {
            this.pI("Username is null for character " + this.M);
            return;
        }
        this.ehR = ((bak)czn2).getValue();
        this.pI(null);
    }
}

