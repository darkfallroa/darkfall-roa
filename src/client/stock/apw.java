// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.clientcontrol.persist.SFPersistenceWorkerType;
import spenefett.util.SFDarkfallConfig;

public class apw
extends amu {
    private int dfe = 0;
    private int aol;
    private String duf;

    public apw() {
        super(SFPersistenceWorkerType.GET_ACCOUNT_INFO);
    }

    public int aei() {
        return this.aol;
    }

    public String azv() {
        return this.duf;
    }

    public int bnx() {
        return this.dfe;
    }

    public void aiv(int n) {
        if (this.bmc()) {
            nhv.aav(5, "SFPersistenceWorkerGetAccountInfo", "setCharacterID: Can't set character id while working");
            assert (false);
            return;
        }
        this.dfe = n;
    }

    @Override
    protected void bmk() {
        this.aol = -1;
        this.duf = null;
    }

    @Override
    protected void bmj() {
        if (this.dfe <= 0) {
            this.adx("CharacterID is invalid");
            return;
        }
        String string = "SELECT login_characters.AccountID, login_accounts.Username from login_characters, login_accounts where login_characters.AccountID=login_accounts.AccountID and login_characters.CharacterID=" + this.dfe + " and login_characters.GameID=" + SFDarkfallConfig.abkw + " and login_characters.WorldID=" + SFDarkfallConfig.abkx;
        this.aaa(string, null, true);
    }

    @Override
    protected void aaa(amw amw2, noo noo2) {
        if (noo2.lrj() != 0) {
            this.adx("Error " + noo2.lrj() + " reading character " + this.dfe + " account data");
            return;
        }
        if (noo2.sql() == null || noo2.sql().length == 0) {
            this.adx("Could not find account data for character " + this.dfe);
            return;
        }
        if (noo2.sql().length > 1) {
            this.adx("Multiple account info results for character " + this.dfe);
            return;
        }
        if (noo2.sqk() == null || noo2.sqk().length != 2) {
            this.adx("Invalid number of columns returned in account info results for character " + this.dfe);
            return;
        }
        noj noj2 = noo2.sql()[0].sqn()[0];
        if (noj2.getType() != 0) {
            this.adx("Invalid AccountID field type " + noj2.getType() + " for character " + this.dfe);
            return;
        }
        if (noj2.sqi()) {
            this.adx("AccountID is null for character " + this.dfe);
            return;
        }
        this.aol = ((nom)noj2).getValue();
        if (this.aol <= 0) {
            this.adx("AccountID is not valid for character " + this.dfe);
            return;
        }
        noj2 = noo2.sql()[0].sqn()[1];
        if (noj2.getType() != 6) {
            this.adx("Invalid Username field type " + noj2.getType() + " for character " + this.dfe);
            return;
        }
        if (noj2.sqi()) {
            this.adx("Username is null for character " + this.dfe);
            return;
        }
        this.duf = ((noq)noj2).exk();
        this.adx(null);
    }
}

