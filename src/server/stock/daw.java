// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.HashSet;
import java.util.TreeMap;
import spenefett.gamelogic.darkfall.charactercreator.SFCharacterCreatorUtility$SFNameCheckResult;
import spenefett.gamelogic.framework.clientcontrol.SFPlayerAccessLevelType;
import spenefett.gamelogic.framework.clientcontrol.persist.SFPersistenceStorableCategory;
import spenefett.gamelogic.framework.clientcontrol.persist.SFPersistenceWorkerType;
import spenefett.gamelogic.framework.clientcontrol.persist.workers.combined.SFPersistenceWorkerRestoreOneCharacter$SFRestoreCharacterStage;
import spenefett.gamelogic.framework.clientcontrol.persist.workers.combined.SFPersistenceWorkerRestoreOneCharacter$SFRestoreMode;
import spenefett.util.SFGUID;

public class daw
extends liu {
    private int KM = 0;
    private String FirstName;
    private String LastName;
    private String aHn;
    private SFPersistenceWorkerRestoreOneCharacter$SFRestoreMode ele;
    private String elf = null;
    private int M = 0;
    private SFPersistenceWorkerRestoreOneCharacter$SFRestoreCharacterStage elg;
    private int gP;
    private int Race;
    private int Gender;
    private hhr elh;
    private jrr eli;
    private kqx elj;
    private kbw elk;
    private kta ell;
    private HashSet elm = null;

    public daw() {
        super(SFPersistenceWorkerType.RESTORE_ONE_CHARACTER);
    }

    @Override
    public void initialize() {
        super.initialize();
        this.elh = (hhr)this.c(new hhr());
        this.eli = (jrr)this.c(new jrr());
        this.elj = (kqx)this.c(new kqx());
        this.elk = (kbw)this.c(new kbw());
        this.ell = (kta)this.c(new kta());
    }

    @Override
    public void cleanUp() {
        this.b(this.eli);
        this.b(this.elj);
        this.b(this.elk);
        this.b(this.ell);
        this.b(this.elh);
        super.cleanUp();
    }

    public void e(int n2, String string, String string2) {
        if (this.bTA()) {
            dkh.c(5, "SFPersistenceWorkerRestoreOneCharacter", "setupWorker: Can't setup worker while working");
            assert (false);
            return;
        }
        this.KM = n2;
        this.FirstName = string;
        this.LastName = string2;
        this.aHn = null;
        this.ele = SFPersistenceWorkerRestoreOneCharacter$SFRestoreMode.MODE_RESTORE;
    }

    public void n(String string, int n2) {
        if (this.bTA()) {
            dkh.c(5, "SFPersistenceWorkerRestoreOneCharacter", "setupWorker: Can't setup worker while working");
            assert (false);
            return;
        }
        this.aHn = string;
        this.KM = n2;
        this.FirstName = null;
        this.LastName = null;
        this.ele = SFPersistenceWorkerRestoreOneCharacter$SFRestoreMode.MODE_IMPORT;
    }

    @Override
    protected void a(jqk jqk2, boolean bl2) {
        switch (this.elg) {
            case READ_SQL_DATA: {
                this.anj();
                break;
            }
            case CREATE_CHARACTER_IN_DB: {
                this.anl();
                break;
            }
            case STORE_PERSISTENT_DATA: {
                this.ann();
                break;
            }
            case STORE_MEDITATION: {
                this.cvI();
                break;
            }
            case RESTORE_HISTORIC_DATA: {
                this.anp();
                break;
            }
            case LOAD_PSO: {
                this.anr();
                break;
            }
            case UPDATE_SQL_DATA: {
                this.ant();
                break;
            }
            case CLEANUP: {
                this.f(jqk2);
            }
        }
    }

    @Override
    protected void x() {
        this.M = 0;
        this.elg = null;
        this.gP = 0;
        this.Race = 0;
        this.Gender = 0;
    }

    @Override
    protected void y() {
        this.elg = SFPersistenceWorkerRestoreOneCharacter$SFRestoreCharacterStage.INIT;
        if (this.KM <= 0) {
            this.gm("HistoricID is not set");
            return;
        }
        if (this.ele == SFPersistenceWorkerRestoreOneCharacter$SFRestoreMode.MODE_IMPORT) {
            if (this.aHn == null) {
                this.gm("SourceServer is not set");
                return;
            }
        } else {
            if (this.FirstName == null) {
                this.gm("FirstName is not set");
                return;
            }
            if (this.LastName == null) {
                this.gm("LastName is not set");
                return;
            }
            SFCharacterCreatorUtility$SFNameCheckResult sFCharacterCreatorUtility$SFNameCheckResult = ehz.a(this.FirstName, this.LastName, SFPlayerAccessLevelType.PLAYER, null);
            if (sFCharacterCreatorUtility$SFNameCheckResult != SFCharacterCreatorUtility$SFNameCheckResult.NameOK) {
                this.gm("Name is invalid: " + (Object)((Object)sFCharacterCreatorUtility$SFNameCheckResult));
                return;
            }
        }
        this.ani();
    }

    private final void ani() {
        this.elg = SFPersistenceWorkerRestoreOneCharacter$SFRestoreCharacterStage.READ_SQL_DATA;
        if (this.ele == SFPersistenceWorkerRestoreOneCharacter$SFRestoreMode.MODE_RESTORE) {
            TreeMap treeMap = kvs.cgJ();
            treeMap.put("CharacterID", "" + this.KM);
            TreeMap treeMap2 = kvs.cgJ();
            treeMap2.put("FirstName", "" + this.FirstName);
            treeMap2.put("LastName", "" + this.LastName);
            this.elh.a("historic_characters", treeMap, treeMap2, false);
        } else {
            TreeMap treeMap = kvs.cgJ();
            treeMap.put("SourceHistoricID", "" + this.KM);
            treeMap.put("SourceServer", "'" + kda.qa(this.aHn) + "'");
            this.elh.a("import_requests", treeMap, null, true);
        }
        this.d(this.elh);
    }

    private final void anj() {
        if (this.elh.bTC()) {
            if (this.ele == SFPersistenceWorkerRestoreOneCharacter$SFRestoreMode.MODE_RESTORE) {
                this.gm("Could not read historic_characters for " + this.KM);
            } else {
                this.gm("Could not read import_requests for " + this.aHn + "/" + this.KM);
            }
            return;
        }
        this.gP = 0;
        this.FirstName = this.elh.bpZ().us();
        this.LastName = this.elh.bpZ().ut();
        try {
            this.gP = this.ele == SFPersistenceWorkerRestoreOneCharacter$SFRestoreMode.MODE_RESTORE ? Integer.parseInt((String)this.elh.bpY().get("AccountID")) : Integer.parseInt((String)this.elh.bpY().get("TargetAccountID"));
        }
        catch (NumberFormatException numberFormatException) {
            // empty catch block
        }
        if (this.gP == 0) {
            this.gm("No or invalid AccountID for " + this.KM);
            return;
        }
        this.Race = igs.Cv(this.elh.bpZ().bQU());
        this.Gender = igs.Cu(this.elh.bpZ().bQU());
        this.ank();
    }

    private final void ank() {
        this.elg = SFPersistenceWorkerRestoreOneCharacter$SFRestoreCharacterStage.CREATE_CHARACTER_IN_DB;
        this.M = ((jwk)this.bTF()).bVy();
        if (this.M == 0) {
            this.gm("No more available character IDs");
            return;
        }
        this.eli.a(this.gP, this.M, this.FirstName, this.LastName, this.Race, this.Gender);
        this.d(this.eli);
    }

    private final void anl() {
        if (this.eli.bTC()) {
            this.gm("Could not create character in DB for " + this.KM + ": " + this.eli.bTD());
            return;
        }
        this.anm();
    }

    private final void anm() {
        this.elg = SFPersistenceWorkerRestoreOneCharacter$SFRestoreCharacterStage.STORE_PERSISTENT_DATA;
        this.elh.bjE().M = this.M;
        this.elh.bjE().kx = false;
        this.elk.a(new dox[]{this.elh.bpZ(), this.elh.bjE(), this.elh.bqa(), this.elh.bjF()}, new SFGUID[]{SFPersistenceStorableCategory.PERSISTENT_SESSION_OBJECT.getPersistenceGUID(this.M), SFPersistenceStorableCategory.CHARACTER.getPersistenceGUID(this.M), SFPersistenceStorableCategory.TITLES.getPersistenceGUID(this.M), SFPersistenceStorableCategory.SKILL_EXTENSIONS.getPersistenceGUID(this.M)});
        this.d(this.elk);
    }

    private final void ann() {
        if (this.elk.bTC()) {
            this.gm("Error storing persistent data for " + this.KM);
            return;
        }
        this.clE();
    }

    private final void clE() {
        if (this.ele == SFPersistenceWorkerRestoreOneCharacter$SFRestoreMode.MODE_RESTORE) {
            this.elg = SFPersistenceWorkerRestoreOneCharacter$SFRestoreCharacterStage.STORE_MEDITATION;
            this.elj.a(false, true, "INSERT INTO meditation_player VALUES(" + hip.bba + ", " + hip.bbb + ", " + this.M + ", " + this.elh.cvQ() + ", " + "'" + kda.qa(this.elh.cvP()) + "', " + (this.elh.cvS() ? "1" : "0") + ", " + (this.elh.cvR() ? "1" : "0") + ")");
            this.d(this.elj);
        } else {
            this.ano();
        }
    }

    private final void cvI() {
        if (this.elj.bTC()) {
            this.gm("Error restoring meditation data for " + this.KM + " CharacterID " + this.M + ": " + this.elj.bTD());
            return;
        }
        this.ano();
    }

    private final void ano() {
        if (this.ele == SFPersistenceWorkerRestoreOneCharacter$SFRestoreMode.MODE_RESTORE) {
            this.elg = SFPersistenceWorkerRestoreOneCharacter$SFRestoreCharacterStage.RESTORE_HISTORIC_DATA;
            this.elj.a(false, true, "call restoreHistoricID(" + hip.bba + "," + hip.bbb + "," + this.KM + "," + this.M + ")");
            this.d(this.elj);
        } else {
            this.anq();
        }
    }

    private final void anp() {
        if (this.elj.bTC()) {
            this.gm("Error restoring historic data for " + this.KM + " CharacterID " + this.M + ": " + this.elj.bTD());
            return;
        }
        this.anq();
    }

    private final void anq() {
        this.elg = SFPersistenceWorkerRestoreOneCharacter$SFRestoreCharacterStage.LOAD_PSO;
        this.ell.gW(this.M);
        this.d(this.ell);
    }

    private final void anr() {
        if (this.ell.bTC()) {
            this.gm("Could not load PSO: " + this.ell.bTD());
            return;
        }
        jis jis2 = this.ell.cga();
        jkq jkq2 = (jkq)this.MessageDelegator.a(7685, this.GUID, jis2.getGUID());
        jkq2.jHP = false;
        jkq2.aYU = true;
        this.MessageDelegator.w(jkq2);
        this.ans();
    }

    private final void ans() {
        this.elg = SFPersistenceWorkerRestoreOneCharacter$SFRestoreCharacterStage.UPDATE_SQL_DATA;
        if (this.ele == SFPersistenceWorkerRestoreOneCharacter$SFRestoreMode.MODE_RESTORE) {
            this.elj.a(false, true, "UPDATE historic_characters set LastUpdate=NOW(), RestoredCharacterID=" + this.M + " WHERE GameID=" + hip.bba + " AND WorldID=" + hip.bbb + " AND CharacterID=" + this.KM);
        } else {
            this.elj.a(false, true, "UPDATE import_requests set State=1, LastUpdate=NOW(), Message=null, RestoredCharacterID=" + this.M + " WHERE GameID=" + hip.bba + " AND WorldID=" + hip.bbb + " AND SourceHistoricID=" + this.KM + " AND SourceServer='" + kda.qa(this.aHn) + "'");
        }
        this.d(this.elj);
    }

    private final void ant() {
        if (this.elj.bTC()) {
            if (this.ele == SFPersistenceWorkerRestoreOneCharacter$SFRestoreMode.MODE_RESTORE) {
                dkh.c(5, "SFPersistenceWorkerRestoreOneCharacter", "handleUpdateSQLDataCompleted(): Could not update historic_characters for " + this.KM);
            } else {
                dkh.c(5, "SFPersistenceWorkerRestoreOneCharacter", "handleUpdateSQLDataCompleted(): Could not update import_requests for " + this.KM);
            }
        }
        this.pI(null);
    }

    private final void anu() {
        Object object;
        int n2 = this.elg.ordinal();
        this.elg = SFPersistenceWorkerRestoreOneCharacter$SFRestoreCharacterStage.CLEANUP;
        this.elm = (HashSet)kvs.cgA();
        if (n2 > SFPersistenceWorkerRestoreOneCharacter$SFRestoreCharacterStage.CREATE_CHARACTER_IN_DB.ordinal()) {
            dkh.c(5, "SFPersistenceWorkerRestoreOneCharacter", "startCleanup(): Removing " + this.M + " from login_characters");
            object = (kqx)this.c(new kqx());
            ((kqx)object).a(false, true, "DELETE FROM login_characters where GameID=" + hip.bba + " AND WorldID=" + hip.bbb + " AND CharacterID=" + this.M + " AND FirstName='" + kda.qa(this.FirstName) + "'" + " AND LastName='" + kda.qa(this.LastName) + "'" + " AND Race=" + this.Race + " AND Gender=" + this.Gender + " LIMIT 1");
            this.elm.add(object);
            this.d((jqk)object);
        }
        if (n2 >= SFPersistenceWorkerRestoreOneCharacter$SFRestoreCharacterStage.STORE_PERSISTENT_DATA.ordinal()) {
            dkh.c(5, "SFPersistenceWorkerRestoreOneCharacter", "startCleanup(): Removing " + this.M + " persistent objects");
            object = (ajd)this.c(new ajd());
            ((ajd)object).c(new SFGUID[]{SFPersistenceStorableCategory.PERSISTENT_SESSION_OBJECT.getPersistenceGUID(this.M), SFPersistenceStorableCategory.CHARACTER.getPersistenceGUID(this.M), SFPersistenceStorableCategory.TITLES.getPersistenceGUID(this.M), SFPersistenceStorableCategory.SKILL_EXTENSIONS.getPersistenceGUID(this.M)});
            this.elm.add(object);
            this.d((jqk)object);
        }
        if (n2 >= SFPersistenceWorkerRestoreOneCharacter$SFRestoreCharacterStage.STORE_MEDITATION.ordinal()) {
            dkh.c(5, "SFPersistenceWorkerRestoreOneCharacter", "startCleanup(): Removing " + this.M + " from meditation_player");
            object = (kqx)this.c(new kqx());
            ((kqx)object).a(false, true, "DELETE FROM meditation_player where GameID=" + hip.bba + " AND WorldID=" + hip.bbb + " AND CharacterID=" + this.M + " LIMIT 1");
            this.elm.add(object);
            this.d((jqk)object);
        }
        if (n2 >= SFPersistenceWorkerRestoreOneCharacter$SFRestoreCharacterStage.LOAD_PSO.ordinal()) {
            dkh.c(5, "SFPersistenceWorkerRestoreOneCharacter", "startCleanup(): Removing " + this.M + " PSO");
            object = bvd.jH(this.M);
            if (this.MessageDelegator.aKm().bkz().br((SFGUID)object) != null) {
                this.MessageDelegator.aKm().bkz().bv((SFGUID)object);
                this.MessageDelegator.aKm().bkz().bw(((SFGUID)object).getOSGUID());
            }
        }
        if (this.ele == SFPersistenceWorkerRestoreOneCharacter$SFRestoreMode.MODE_IMPORT) {
            object = (kqx)this.c(new kqx());
            ((kqx)object).a(false, true, "UPDATE import_requests set State=2, LastUpdate=NOW(), Message='" + kda.qa(this.elf) + "'" + " WHERE GameID=" + hip.bba + " AND WorldID=" + hip.bbb + " AND SourceServer='" + kda.qa(this.aHn) + "'" + " AND SourceHistoricID=" + this.KM);
            this.elm.add(object);
            this.d((jqk)object);
        }
        if (this.elm.isEmpty()) {
            this.pI(this.elf);
        }
    }

    private final void f(jqk jqk2) {
        this.elm.remove(jqk2);
        if (this.elm.isEmpty()) {
            this.pI(this.elf);
        }
    }

    private final void gm(String string) {
        dkh.c(5, "SFPersistenceWorkerRestoreOneCharacter", "restoreFailed(): " + string);
        this.elf = string;
        this.anu();
    }

    public int anv() {
        return this.KM;
    }

    public int IB() {
        return this.M;
    }

    public String anw() {
        return this.aHn;
    }

    public SFPersistenceWorkerRestoreOneCharacter$SFRestoreMode anx() {
        return this.ele;
    }
}

