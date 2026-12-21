// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.clientcontrol.persist.workers.combined;

import spenefett.gamelogic.framework.clientcontrol.persist.SFPersistenceWorkerType;
import spenefett.gamelogic.framework.clientcontrol.persist.workers.combined.SFPersistenceWorkerCreateCharacterInDB$Stage;
import spenefett.util.SFDarkfallConfig;

public class SFPersistenceWorkerCreateCharacterInDB
extends amn {
    private String FirstName;
    private String LastName;
    private int Race;
    private int Gender;
    private int aol;
    private int dfe;
    private aqh fir;
    private SFPersistenceWorkerCreateCharacterInDB$Stage fjh;

    public SFPersistenceWorkerCreateCharacterInDB() {
        super(SFPersistenceWorkerType.CREATE_CHARACTER_IN_DB);
    }

    public final void aaa(int n, int n2, String string, String string2, int n3, int n4) {
        if (this.bmc()) {
            nhv.aav(5, "SFPersistenceWorkerCreateCharacterInDB", "setupWorker(): Can't setup worker while working");
            assert (false);
            return;
        }
        this.aol = n;
        this.dfe = n2;
        this.FirstName = string;
        this.LastName = string2;
        this.Race = n3;
        this.Gender = n4;
    }

    @Override
    public void initialize() {
        super.initialize();
        this.fir = (aqh)this.aaj(new aqh());
    }

    @Override
    public void cleanUp() {
        this.aai(this.fir);
        super.cleanUp();
    }

    @Override
    public void aaa(amt amt2, boolean bl) {
        switch (this.fjh.ordinal()) {
            case 0: {
                this.bnb();
                break;
            }
            case 1: {
                this.bnd();
                break;
            }
            case 2: {
                this.bnf();
                break;
            }
            case 3: {
                this.bnh();
                break;
            }
            case 4: {
                this.bnj();
                break;
            }
            case 5: {
                this.bnl();
            }
        }
    }

    @Override
    public void bmk() {
        this.fjh = null;
    }

    @Override
    public void bmj() {
        if (this.aol <= 0) {
            this.adx("AccountID not set");
            return;
        }
        if (this.dfe <= 0) {
            this.adx("CharacterID not set");
            return;
        }
        if (this.FirstName == null) {
            this.adx("FirstName not set");
            return;
        }
        if (this.LastName == null) {
            this.adx("LastName not set");
            return;
        }
        if (this.Race <= 0) {
            this.adx("Race not set");
            return;
        }
        if (this.Gender <= 0) {
            this.adx("Gender not set");
            return;
        }
        this.bna();
    }

    private final void bna() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SELECT * from login_characters WHERE GameID=");
        stringBuilder.append(SFDarkfallConfig.abkw);
        stringBuilder.append(" AND WorldID=");
        stringBuilder.append(SFDarkfallConfig.abkx);
        stringBuilder.append(" AND ( (CharacterID=");
        stringBuilder.append(this.dfe);
        stringBuilder.append(") OR (");
        stringBuilder.append("FirstName='");
        stringBuilder.append(and.aee(this.FirstName));
        stringBuilder.append("' AND LastName='");
        stringBuilder.append(and.aee(this.LastName));
        stringBuilder.append("'))");
        this.fjh = SFPersistenceWorkerCreateCharacterInDB$Stage.STAGE_CHECK_FOR_EXISTING;
        this.fir.aaa(false, true, stringBuilder.toString());
        this.aaa(this.fir);
    }

    private final void bnb() {
        if (this.fir.bme()) {
            this.adx("Error checking for existing character. CharacterID=" + this.dfe + " Name='" + this.FirstName + " " + this.LastName + "'");
            return;
        }
        if (this.fir.bta().lrj() != 0) {
            this.adx("SQL error " + this.fir.bta().lrj() + " checking for existing character. CharacterID=" + this.dfe + " Name='" + this.FirstName + " " + this.LastName + "'");
            return;
        }
        if (this.fir.bta().sql().length > 0) {
            this.adx("Duplicate character ID or name. CharacterID=" + this.dfe + " Name='" + this.FirstName + " " + this.LastName + "'");
            return;
        }
        this.bnc();
    }

    private final void bnc() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("UPDATE login_character_state set State=3, Time_Change_State=NOW() WHERE GameID=");
        stringBuilder.append(SFDarkfallConfig.abkw);
        stringBuilder.append(" AND WorldID=");
        stringBuilder.append(SFDarkfallConfig.abkx);
        stringBuilder.append(" AND CharacterID=");
        stringBuilder.append(this.dfe);
        stringBuilder.append(";");
        this.fjh = SFPersistenceWorkerCreateCharacterInDB$Stage.STAGE_UPDATE_CHARACTER_STATE;
        this.fir.aaa(false, true, stringBuilder.toString());
        this.aaa(this.fir);
    }

    private final void bnd() {
        if (this.fir.bme()) {
            this.adx("Error updating character state. CharacterID=" + this.dfe + " Name='" + this.FirstName + " " + this.LastName + "'");
            return;
        }
        if (this.fir.bta().lrj() != 0) {
            this.adx("SQL error " + this.fir.bta().lrj() + " updating character state. CharacterID=" + this.dfe + " Name='" + this.FirstName + " " + this.LastName + "'");
            return;
        }
        this.bne();
    }

    private final void bne() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("INSERT INTO login_characters(AccountID, GameID, WorldID, CharacterID, FirstName, LastName, Race, Gender, LastUpdate, Enabled) VALUES(");
        stringBuilder.append(this.aol);
        stringBuilder.append(", ");
        stringBuilder.append(SFDarkfallConfig.abkw);
        stringBuilder.append(", ");
        stringBuilder.append(SFDarkfallConfig.abkx);
        stringBuilder.append(", ");
        stringBuilder.append(this.dfe);
        stringBuilder.append(", '");
        stringBuilder.append(and.aee(this.FirstName));
        stringBuilder.append("', '");
        stringBuilder.append(and.aee(this.LastName));
        stringBuilder.append("', ");
        stringBuilder.append(this.Race);
        stringBuilder.append(", ");
        stringBuilder.append(this.Gender);
        stringBuilder.append(", NOW(), 1)");
        this.fjh = SFPersistenceWorkerCreateCharacterInDB$Stage.STAGE_INSERT;
        this.fir.aaa(false, true, stringBuilder.toString());
        this.aaa(this.fir);
    }

    private final void bnf() {
        if (this.fir.bme()) {
            this.adx("Error inserting character. CharacterID=" + this.dfe + " Name='" + this.FirstName + " " + this.LastName + "'");
            return;
        }
        if (this.fir.bta().lrj() != 0) {
            this.adx("SQL error " + this.fir.bta().lrj() + " inserting character. CharacterID=" + this.dfe + " Name='" + this.FirstName + " " + this.LastName + "'");
            return;
        }
        this.bng();
    }

    private final void bng() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SELECT * from login_characters WHERE GameID=");
        stringBuilder.append(SFDarkfallConfig.abkw);
        stringBuilder.append(" AND WorldID=");
        stringBuilder.append(SFDarkfallConfig.abkx);
        stringBuilder.append(" AND ( (CharacterID=");
        stringBuilder.append(this.dfe);
        stringBuilder.append(") OR (");
        stringBuilder.append("FirstName='");
        stringBuilder.append(and.aee(this.FirstName));
        stringBuilder.append("' AND LastName='");
        stringBuilder.append(and.aee(this.LastName));
        stringBuilder.append("'))");
        this.fjh = SFPersistenceWorkerCreateCharacterInDB$Stage.STAGE_VERIFY_NO_DUPLICATES;
        this.fir.aaa(false, true, stringBuilder.toString());
        this.aaa(this.fir);
    }

    private final void bnh() {
        if (this.fir.bme()) {
            this.adx("Error verifying no duplicate characters. CharacterID=" + this.dfe + " Name='" + this.FirstName + " " + this.LastName + "'");
            return;
        }
        if (this.fir.bta().lrj() != 0) {
            this.adx("SQL error " + this.fir.bta().lrj() + " verifying no duplicate characters. CharacterID=" + this.dfe + " Name='" + this.FirstName + " " + this.LastName + "'");
            return;
        }
        if (this.fir.bta().sql().length == 0) {
            this.adx("Character was not properly inserted. CharacterID=" + this.dfe + " Name='" + this.FirstName + " " + this.LastName + "'");
            return;
        }
        if (this.fir.bta().sql().length > 1) {
            nhv.aav(5, "SFPersistenceWorkerCreateCharacterInDB", "handleVerifyNoDuplicatesCompleted(): Duplicate character found: CharacterID=" + this.dfe + " Name='" + this.FirstName + " " + this.LastName + "'");
            this.bnk();
            return;
        }
        this.bni();
    }

    private final void bni() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("UPDATE accounts.reservedname ");
        stringBuilder.append("SET accounts.reservedname.Consumed = 1 ");
        stringBuilder.append("WHERE LOWER(accounts.reservedname.FirstName) = LOWER('");
        stringBuilder.append(and.aee(this.FirstName));
        stringBuilder.append("') AND LOWER(accounts.reservedname.LastName) = LOWER('");
        stringBuilder.append(and.aee(this.LastName));
        stringBuilder.append("')");
        this.fjh = SFPersistenceWorkerCreateCharacterInDB$Stage.STAGE_UPDATE_RESERVED_NAME;
        this.fir.aaa(true, true, stringBuilder.toString());
        this.aaa(this.fir);
    }

    private final void bnj() {
        if (this.fir.bme()) {
            this.adx("Error updating the accounts.reservedname table for  Name='" + this.FirstName + " " + this.LastName + "'");
            return;
        }
        this.adx(null);
    }

    private final void bnk() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("DELETE FROM login_characters WHERE GameID=");
        stringBuilder.append(SFDarkfallConfig.abkw);
        stringBuilder.append(" AND WorldID=");
        stringBuilder.append(SFDarkfallConfig.abkx);
        stringBuilder.append(" AND CharacterID=");
        stringBuilder.append(this.dfe);
        stringBuilder.append(" AND FirstName='");
        stringBuilder.append(and.aee(this.FirstName));
        stringBuilder.append("' AND LastName='");
        stringBuilder.append(and.aee(this.LastName));
        stringBuilder.append("' AND Race=");
        stringBuilder.append(this.Race);
        stringBuilder.append(" AND Gender=");
        stringBuilder.append(this.Gender);
        stringBuilder.append(" LIMIT 1");
        this.fjh = SFPersistenceWorkerCreateCharacterInDB$Stage.STAGE_CLEANUP;
        this.fir.aaa(false, true, stringBuilder.toString());
        this.aaa(this.fir);
    }

    private final void bnl() {
        if (this.fir.bme()) {
            this.adx("Error cleaning up duplicate character. CharacterID=" + this.dfe + " Name='" + this.FirstName + " " + this.LastName + "'");
            return;
        }
        if (this.fir.bta().lrj() != 0) {
            this.adx("SQL error " + this.fir.bta().lrj() + " cleaning up duplicate character. CharacterID=" + this.dfe + " Name='" + this.FirstName + " " + this.LastName + "'");
            return;
        }
        if (this.fir.bta().sqm() != 1) {
            this.adx("Duplicate character was not cleaned up. CharacterID=" + this.dfe + " Name='" + this.FirstName + " " + this.LastName + "'");
            return;
        }
        this.adx("Duplicate character. CharacterID=" + this.dfe + " Name='" + this.FirstName + " " + this.LastName + "'");
    }
}

