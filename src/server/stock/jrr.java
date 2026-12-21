// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.clientcontrol.persist.SFPersistenceWorkerType;
import spenefett.gamelogic.framework.clientcontrol.persist.workers.combined.SFPersistenceWorkerCreateCharacterInDB$Stage;

public class jrr
extends liu {
    private String FirstName;
    private String LastName;
    private int Race;
    private int Gender;
    private int gP;
    private int M;
    private kqx elj;
    private SFPersistenceWorkerCreateCharacterInDB$Stage jOG;

    public jrr() {
        super(SFPersistenceWorkerType.CREATE_CHARACTER_IN_DB);
    }

    public final void a(int n2, int n3, String string, String string2, int n4, int n5) {
        if (this.bTA()) {
            dkh.c(5, "SFPersistenceWorkerCreateCharacterInDB", "setupWorker(): Can't setup worker while working");
            assert (false);
            return;
        }
        this.gP = n2;
        this.M = n3;
        this.FirstName = string;
        this.LastName = string2;
        this.Race = n4;
        this.Gender = n5;
    }

    @Override
    public void initialize() {
        super.initialize();
        this.elj = (kqx)this.c(new kqx());
    }

    @Override
    public void cleanUp() {
        this.b(this.elj);
        super.cleanUp();
    }

    @Override
    protected void a(jqk jqk2, boolean bl2) {
        switch (this.jOG) {
            case STAGE_CHECK_FOR_EXISTING: {
                this.bTQ();
                break;
            }
            case STAGE_INSERT: {
                this.bTS();
                break;
            }
            case STAGE_VERIFY_NO_DUPLICATES: {
                this.bTU();
                break;
            }
            case STAGE_CLEANUP: {
                this.bTV();
            }
        }
    }

    @Override
    protected void x() {
        this.jOG = null;
    }

    @Override
    protected void y() {
        if (this.gP <= 0) {
            this.pI("AccountID not set");
            return;
        }
        if (this.M <= 0) {
            this.pI("CharacterID not set");
            return;
        }
        if (this.FirstName == null) {
            this.pI("FirstName not set");
            return;
        }
        if (this.LastName == null) {
            this.pI("LastName not set");
            return;
        }
        if (this.Race <= 0) {
            this.pI("Race not set");
            return;
        }
        if (this.Gender <= 0) {
            this.pI("Gender not set");
            return;
        }
        this.bTP();
    }

    private final void bTP() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SELECT * from login_characters WHERE GameID=");
        stringBuilder.append(hip.bba);
        stringBuilder.append(" AND WorldID=");
        stringBuilder.append(hip.bbb);
        stringBuilder.append(" AND ( (CharacterID=");
        stringBuilder.append(this.M);
        stringBuilder.append(") OR (");
        stringBuilder.append("FirstName='");
        stringBuilder.append(kda.qa(this.FirstName));
        stringBuilder.append("' AND LastName='");
        stringBuilder.append(kda.qa(this.LastName));
        stringBuilder.append("'))");
        this.jOG = SFPersistenceWorkerCreateCharacterInDB$Stage.STAGE_CHECK_FOR_EXISTING;
        this.elj.a(false, true, stringBuilder.toString());
        this.d(this.elj);
    }

    private final void bTQ() {
        if (this.elj.bTC()) {
            this.pI("Error checking for existing character. CharacterID=" + this.M + " Name='" + this.FirstName + " " + this.LastName + "'");
            return;
        }
        if (this.elj.ceJ().getErrorCode() != 0) {
            this.pI("SQL error " + this.elj.ceJ().getErrorCode() + " checking for existing character. CharacterID=" + this.M + " Name='" + this.FirstName + " " + this.LastName + "'");
            return;
        }
        if (this.elj.ceJ().bxb().length > 0) {
            this.pI("Duplicate character ID or name. CharacterID=" + this.M + " Name='" + this.FirstName + " " + this.LastName + "'");
            return;
        }
        this.bTR();
    }

    private final void bTR() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("INSERT INTO login_characters(AccountID, GameID, WorldID, CharacterID, FirstName, LastName, Race, Gender, LastUpdate, Enabled) VALUES(");
        stringBuilder.append(this.gP);
        stringBuilder.append(", ");
        stringBuilder.append(hip.bba);
        stringBuilder.append(", ");
        stringBuilder.append(hip.bbb);
        stringBuilder.append(", ");
        stringBuilder.append(this.M);
        stringBuilder.append(", '");
        stringBuilder.append(kda.qa(this.FirstName));
        stringBuilder.append("', '");
        stringBuilder.append(kda.qa(this.LastName));
        stringBuilder.append("', ");
        stringBuilder.append(this.Race);
        stringBuilder.append(", ");
        stringBuilder.append(this.Gender);
        stringBuilder.append(", NOW(), 1)");
        this.jOG = SFPersistenceWorkerCreateCharacterInDB$Stage.STAGE_INSERT;
        this.elj.a(false, true, stringBuilder.toString());
        this.d(this.elj);
    }

    private final void bTS() {
        if (this.elj.bTC()) {
            this.pI("Error inserting character. CharacterID=" + this.M + " Name='" + this.FirstName + " " + this.LastName + "'");
            return;
        }
        if (this.elj.ceJ().getErrorCode() != 0) {
            this.pI("SQL error " + this.elj.ceJ().getErrorCode() + " inserting character. CharacterID=" + this.M + " Name='" + this.FirstName + " " + this.LastName + "'");
            return;
        }
        this.bTT();
    }

    private final void bTT() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SELECT * from login_characters WHERE GameID=");
        stringBuilder.append(hip.bba);
        stringBuilder.append(" AND WorldID=");
        stringBuilder.append(hip.bbb);
        stringBuilder.append(" AND ( (CharacterID=");
        stringBuilder.append(this.M);
        stringBuilder.append(") OR (");
        stringBuilder.append("FirstName='");
        stringBuilder.append(kda.qa(this.FirstName));
        stringBuilder.append("' AND LastName='");
        stringBuilder.append(kda.qa(this.LastName));
        stringBuilder.append("'))");
        this.jOG = SFPersistenceWorkerCreateCharacterInDB$Stage.STAGE_VERIFY_NO_DUPLICATES;
        this.elj.a(false, true, stringBuilder.toString());
        this.d(this.elj);
    }

    private final void bTU() {
        if (this.elj.bTC()) {
            this.pI("Error verifying no duplicate characters. CharacterID=" + this.M + " Name='" + this.FirstName + " " + this.LastName + "'");
            return;
        }
        if (this.elj.ceJ().getErrorCode() != 0) {
            this.pI("SQL error " + this.elj.ceJ().getErrorCode() + " verifying no duplicate characters. CharacterID=" + this.M + " Name='" + this.FirstName + " " + this.LastName + "'");
            return;
        }
        if (this.elj.ceJ().bxb().length == 0) {
            this.pI("Character was not properly inserted. CharacterID=" + this.M + " Name='" + this.FirstName + " " + this.LastName + "'");
            return;
        }
        if (this.elj.ceJ().bxb().length > 1) {
            dkh.c(5, "SFPersistenceWorkerCreateCharacterInDB", "handleVerifyNoDuplicatesCompleted(): Duplicate character found: CharacterID=" + this.M + " Name='" + this.FirstName + " " + this.LastName + "'");
            this.anu();
            return;
        }
        this.pI(null);
    }

    private final void anu() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("DELETE FROM login_characters WHERE GameID=");
        stringBuilder.append(hip.bba);
        stringBuilder.append(" AND WorldID=");
        stringBuilder.append(hip.bbb);
        stringBuilder.append(" AND CharacterID=");
        stringBuilder.append(this.M);
        stringBuilder.append(" AND FirstName='");
        stringBuilder.append(kda.qa(this.FirstName));
        stringBuilder.append("' AND LastName='");
        stringBuilder.append(kda.qa(this.LastName));
        stringBuilder.append("' AND Race=");
        stringBuilder.append(this.Race);
        stringBuilder.append(" AND Gender=");
        stringBuilder.append(this.Gender);
        stringBuilder.append(" LIMIT 1");
        this.elj.a(false, true, stringBuilder.toString());
        this.d(this.elj);
    }

    private final void bTV() {
        if (this.elj.bTC()) {
            this.pI("Error cleaning up duplicate character. CharacterID=" + this.M + " Name='" + this.FirstName + " " + this.LastName + "'");
            return;
        }
        if (this.elj.ceJ().getErrorCode() != 0) {
            this.pI("SQL error " + this.elj.ceJ().getErrorCode() + " cleaning up duplicate character. CharacterID=" + this.M + " Name='" + this.FirstName + " " + this.LastName + "'");
            return;
        }
        if (this.elj.ceJ().bxc() != 1) {
            this.pI("Duplicate character was not cleaned up. CharacterID=" + this.M + " Name='" + this.FirstName + " " + this.LastName + "'");
            return;
        }
        this.pI("Duplicate character. CharacterID=" + this.M + " Name='" + this.FirstName + " " + this.LastName + "'");
    }
}

