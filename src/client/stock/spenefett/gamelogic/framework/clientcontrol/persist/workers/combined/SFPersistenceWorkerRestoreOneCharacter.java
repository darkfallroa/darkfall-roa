// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.clientcontrol.persist.workers.combined;

import java.util.HashSet;
import java.util.TreeMap;
import spenefett.gamelogic.darkfall.SFDarkfallConstants;
import spenefett.gamelogic.darkfall.charactercreator.SFCharacterCreatorUtility;
import spenefett.gamelogic.darkfall.charactercreator.SFCharacterCreatorUtility$SFNameCheckResult;
import spenefett.gamelogic.framework.clientcontrol.SFPlayerAccessLevelType;
import spenefett.gamelogic.framework.clientcontrol.persist.SFPersistenceStorableCategory;
import spenefett.gamelogic.framework.clientcontrol.persist.SFPersistenceWorkerType;
import spenefett.gamelogic.framework.clientcontrol.persist.workers.combined.SFPersistenceWorkerCreateCharacterInDB;
import spenefett.gamelogic.framework.clientcontrol.persist.workers.combined.SFPersistenceWorkerRestoreOneCharacter$SFRestoreCharacterStage;
import spenefett.gamelogic.framework.clientcontrol.persist.workers.combined.SFPersistenceWorkerRestoreOneCharacter$SFRestoreMode;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFGUID;

public class SFPersistenceWorkerRestoreOneCharacter
extends amn {
    private int fjt = 0;
    private String FirstName;
    private String LastName;
    private String fnu;
    private SFPersistenceWorkerRestoreOneCharacter$SFRestoreMode fnv;
    private String fnw = null;
    private int dfe = 0;
    private SFPersistenceWorkerRestoreOneCharacter$SFRestoreCharacterStage fnx;
    private int aol;
    private int Race;
    private int Gender;
    private ane fny;
    private SFPersistenceWorkerCreateCharacterInDB fnz;
    private aqh fir;
    private aqp fni;
    private ant foa;
    private HashSet fob = null;

    public SFPersistenceWorkerRestoreOneCharacter() {
        super(SFPersistenceWorkerType.RESTORE_ONE_CHARACTER);
    }

    @Override
    public void initialize() {
        super.initialize();
        this.fny = (ane)this.aaj(new ane());
        this.fnz = (SFPersistenceWorkerCreateCharacterInDB)this.aaj(new SFPersistenceWorkerCreateCharacterInDB());
        this.fir = (aqh)this.aaj(new aqh());
        this.fni = (aqp)this.aaj(new aqp());
        this.foa = (ant)this.aaj(new ant());
    }

    @Override
    public void cleanUp() {
        this.aai(this.fnz);
        this.aai(this.fir);
        this.aai(this.fni);
        this.aai(this.foa);
        this.aai(this.fny);
        super.cleanUp();
    }

    public void aaf(int n, String string, String string2) {
        if (this.bmc()) {
            nhv.aav(5, "SFPersistenceWorkerRestoreOneCharacter", "setupWorker: Can't setup worker while working");
            assert (false);
            return;
        }
        this.fjt = n;
        this.FirstName = string;
        this.LastName = string2;
        this.fnu = null;
        this.fnv = SFPersistenceWorkerRestoreOneCharacter$SFRestoreMode.MODE_RESTORE;
    }

    public void aad(String string, int n) {
        if (this.bmc()) {
            nhv.aav(5, "SFPersistenceWorkerRestoreOneCharacter", "setupWorker: Can't setup worker while working");
            assert (false);
            return;
        }
        this.fnu = string;
        this.fjt = n;
        this.FirstName = null;
        this.LastName = null;
        this.fnv = SFPersistenceWorkerRestoreOneCharacter$SFRestoreMode.MODE_IMPORT;
    }

    @Override
    public void aaa(amt amt2, boolean bl) {
        switch (this.fnx.ordinal()) {
            case 1: {
                this.bpl();
                break;
            }
            case 2: {
                this.bpn();
                break;
            }
            case 3: {
                this.bpp();
                break;
            }
            case 4: {
                this.bpr();
                break;
            }
            case 5: {
                this.bpt();
                break;
            }
            case 6: {
                this.bpv();
                break;
            }
            case 7: {
                this.bpx();
                break;
            }
            case 8: {
                this.aal(amt2);
            }
        }
    }

    @Override
    public void bmk() {
        this.dfe = 0;
        this.fnx = null;
        this.aol = 0;
        this.Race = 0;
        this.Gender = 0;
    }

    @Override
    public void bmj() {
        this.fnx = SFPersistenceWorkerRestoreOneCharacter$SFRestoreCharacterStage.INIT;
        if (this.fjt <= 0) {
            this.aek("HistoricID is not set");
            return;
        }
        if (this.fnv == SFPersistenceWorkerRestoreOneCharacter$SFRestoreMode.MODE_IMPORT) {
            if (this.fnu == null) {
                this.aek("SourceServer is not set");
                return;
            }
        } else {
            if (this.FirstName == null) {
                this.aek("FirstName is not set");
                return;
            }
            if (this.LastName == null) {
                this.aek("LastName is not set");
                return;
            }
            SFCharacterCreatorUtility$SFNameCheckResult sFCharacterCreatorUtility$SFNameCheckResult = SFCharacterCreatorUtility.aaa(this.FirstName, this.LastName, SFPlayerAccessLevelType.PLAYER, null);
            if (sFCharacterCreatorUtility$SFNameCheckResult == SFCharacterCreatorUtility$SFNameCheckResult.InvalidCharacters) {
                this.FirstName = SFCharacterCreatorUtility.abl(this.FirstName);
                this.LastName = SFCharacterCreatorUtility.abl(this.LastName);
                sFCharacterCreatorUtility$SFNameCheckResult = SFCharacterCreatorUtility.aaa(this.FirstName, this.LastName, SFPlayerAccessLevelType.PLAYER, null);
            }
            if (sFCharacterCreatorUtility$SFNameCheckResult != SFCharacterCreatorUtility$SFNameCheckResult.NameOK) {
                this.aek("Name is invalid: " + String.valueOf((Object)sFCharacterCreatorUtility$SFNameCheckResult));
                return;
            }
        }
        this.bpk();
    }

    private final void bpk() {
        this.fnx = SFPersistenceWorkerRestoreOneCharacter$SFRestoreCharacterStage.READ_SQL_DATA;
        if (this.fnv == SFPersistenceWorkerRestoreOneCharacter$SFRestoreMode.MODE_RESTORE) {
            TreeMap treeMap = ner.rzt();
            treeMap.put("CharacterID", "" + this.fjt);
            TreeMap treeMap2 = ner.rzt();
            treeMap2.put("FirstName", this.FirstName);
            treeMap2.put("LastName", this.LastName);
            this.fny.aaa("historic_characters", treeMap, treeMap2, false);
        } else {
            TreeMap treeMap = ner.rzt();
            treeMap.put("SourceHistoricID", "" + this.fjt);
            treeMap.put("SourceServer", "'" + and.aee(this.fnu) + "'");
            this.fny.aaa("import_requests", treeMap, null, true);
        }
        this.aaa(this.fny);
    }

    private final void bpl() {
        if (this.fny.bme()) {
            if (this.fnv == SFPersistenceWorkerRestoreOneCharacter$SFRestoreMode.MODE_RESTORE) {
                this.aek("Could not read historic_characters for " + this.fjt);
            } else {
                this.aek("Could not read import_requests for " + this.fnu + "/" + this.fjt);
            }
            return;
        }
        this.aol = 0;
        this.FirstName = this.fny.bmr().avw();
        this.LastName = this.fny.bmr().avy();
        try {
            this.aol = this.fnv == SFPersistenceWorkerRestoreOneCharacter$SFRestoreMode.MODE_RESTORE ? Integer.parseInt((String)this.fny.bmo().get("AccountID")) : Integer.parseInt((String)this.fny.bmo().get("TargetAccountID"));
        }
        catch (NumberFormatException numberFormatException) {
            // empty catch block
        }
        if (this.aol == 0) {
            this.aek("No or invalid AccountID for " + this.fjt);
            return;
        }
        this.Race = SFDarkfallConstants.aar(this.fny.bmr().axs());
        this.Gender = SFDarkfallConstants.aaq(this.fny.bmr().axs());
        this.bpm();
    }

    private final void bpm() {
        this.fnx = SFPersistenceWorkerRestoreOneCharacter$SFRestoreCharacterStage.CREATE_CHARACTER_IN_DB;
        this.dfe = ((amp)this.bmh()).blw();
        if (this.dfe == 0) {
            this.aek("No more available character IDs");
            return;
        }
        this.fnz.aaa(this.aol, this.dfe, this.FirstName, this.LastName, this.Race, this.Gender);
        this.aaa(this.fnz);
    }

    private final void bpn() {
        if (this.fnz.bme()) {
            this.aek("Could not create character in DB for " + this.fjt + ": " + this.fnz.bmf());
            return;
        }
        this.bpo();
    }

    private final void bpo() {
        this.fnx = SFPersistenceWorkerRestoreOneCharacter$SFRestoreCharacterStage.STORE_PERSISTENT_DATA;
        this.fny.bmp().dfe = this.dfe;
        this.fny.bmp().bjbb = false;
        this.fni.aaa(new mbb[]{this.fny.bmr(), this.fny.bmp(), this.fny.bms(), this.fny.bmq()}, new SFGUID[]{SFPersistenceStorableCategory.PERSISTENT_SESSION_OBJECT.getPersistenceGUID(this.dfe), SFPersistenceStorableCategory.CHARACTER.getPersistenceGUID(this.dfe), SFPersistenceStorableCategory.TITLES.getPersistenceGUID(this.dfe), SFPersistenceStorableCategory.SKILL_EXTENSIONS.getPersistenceGUID(this.dfe)});
        this.aaa(this.fni);
    }

    private final void bpp() {
        if (this.fni.bme()) {
            this.aek("Error storing persistent data for " + this.fjt);
            return;
        }
        this.bpq();
    }

    private final void bpq() {
        if (this.fnv == SFPersistenceWorkerRestoreOneCharacter$SFRestoreMode.MODE_RESTORE) {
            this.fnx = SFPersistenceWorkerRestoreOneCharacter$SFRestoreCharacterStage.STORE_MEDITATION;
            this.fir.aaa(false, true, "INSERT INTO meditation_player VALUES(" + SFDarkfallConfig.abkw + ", " + SFDarkfallConfig.abkx + ", " + this.dfe + ", " + this.fny.bmv() + ", '" + and.aee(this.fny.bmu()) + "', " + (this.fny.bmx() ? "1" : "0") + ", " + (this.fny.bmw() ? "1" : "0") + ")");
            this.aaa(this.fir);
        } else {
            this.bps();
        }
    }

    private final void bpr() {
        if (this.fir.bme()) {
            this.aek("Error restoring meditation data for " + this.fjt + " CharacterID " + this.dfe + ": " + this.fir.bmf());
            return;
        }
        this.bps();
    }

    private final void bps() {
        if (this.fnv == SFPersistenceWorkerRestoreOneCharacter$SFRestoreMode.MODE_RESTORE) {
            this.fnx = SFPersistenceWorkerRestoreOneCharacter$SFRestoreCharacterStage.RESTORE_HISTORIC_DATA;
            this.fir.aaa(false, true, "call restoreHistoricID(" + SFDarkfallConfig.abkw + "," + SFDarkfallConfig.abkx + "," + this.fjt + "," + this.dfe + ")");
            this.aaa(this.fir);
        } else {
            this.bpu();
        }
    }

    private final void bpt() {
        if (this.fir.bme()) {
            this.aek("Error restoring historic data for " + this.fjt + " CharacterID " + this.dfe + ": " + this.fir.bmf());
            return;
        }
        this.bpu();
    }

    private final void bpu() {
        this.fnx = SFPersistenceWorkerRestoreOneCharacter$SFRestoreCharacterStage.LOAD_PSO;
        this.foa.aiv(this.dfe);
        this.aaa(this.foa);
    }

    private final void bpv() {
        if (this.foa.bme()) {
            this.aek("Could not load PSO: " + this.foa.bmf());
            return;
        }
        aiq aiq2 = this.foa.bon();
        gpw gpw2 = (gpw)this.MessageDelegator.aap(7685, this.GUID, aiq2.getGUID());
        gpw2.ajof = false;
        gpw2.afsd = true;
        gpw2.dfe = this.dfe;
        gpw2.fjt = this.fjt;
        this.MessageDelegator.abd(gpw2);
        this.bpw();
    }

    private final void bpw() {
        this.fnx = SFPersistenceWorkerRestoreOneCharacter$SFRestoreCharacterStage.UPDATE_SQL_DATA;
        if (this.fnv == SFPersistenceWorkerRestoreOneCharacter$SFRestoreMode.MODE_RESTORE) {
            this.fir.aaa(false, true, "UPDATE historic_characters set LastUpdate=NOW(), RestoredCharacterID=" + this.dfe + " WHERE GameID=" + SFDarkfallConfig.abkw + " AND WorldID=" + SFDarkfallConfig.abkx + " AND CharacterID=" + this.fjt);
        } else {
            this.fir.aaa(false, true, "UPDATE import_requests set State=1, LastUpdate=NOW(), Message=null, RestoredCharacterID=" + this.dfe + " WHERE GameID=" + SFDarkfallConfig.abkw + " AND WorldID=" + SFDarkfallConfig.abkx + " AND SourceHistoricID=" + this.fjt + " AND SourceServer='" + and.aee(this.fnu) + "'");
        }
        this.aaa(this.fir);
    }

    private final void bpx() {
        if (this.fir.bme()) {
            if (this.fnv == SFPersistenceWorkerRestoreOneCharacter$SFRestoreMode.MODE_RESTORE) {
                nhv.aav(5, "SFPersistenceWorkerRestoreOneCharacter", "handleUpdateSQLDataCompleted(): Could not update historic_characters for " + this.fjt);
            } else {
                nhv.aav(5, "SFPersistenceWorkerRestoreOneCharacter", "handleUpdateSQLDataCompleted(): Could not update import_requests for " + this.fjt);
            }
        }
        this.adx(null);
    }

    private final void bpy() {
        Object object;
        int n = this.fnx.ordinal();
        this.fnx = SFPersistenceWorkerRestoreOneCharacter$SFRestoreCharacterStage.CLEANUP;
        this.fob = (HashSet)ner.rzl();
        if (n > SFPersistenceWorkerRestoreOneCharacter$SFRestoreCharacterStage.CREATE_CHARACTER_IN_DB.ordinal()) {
            nhv.aav(5, "SFPersistenceWorkerRestoreOneCharacter", "startCleanup(): Removing " + this.dfe + " from login_characters");
            object = (aqh)this.aaj(new aqh());
            ((aqh)object).aaa(false, true, "DELETE FROM login_characters where GameID=" + SFDarkfallConfig.abkw + " AND WorldID=" + SFDarkfallConfig.abkx + " AND CharacterID=" + this.dfe + " AND FirstName='" + and.aee(this.FirstName) + "' AND LastName='" + and.aee(this.LastName) + "' AND Race=" + this.Race + " AND Gender=" + this.Gender + " LIMIT 1");
            this.fob.add(object);
            this.aaa((amt)object);
        }
        if (n >= SFPersistenceWorkerRestoreOneCharacter$SFRestoreCharacterStage.STORE_PERSISTENT_DATA.ordinal()) {
            nhv.aav(5, "SFPersistenceWorkerRestoreOneCharacter", "startCleanup(): Removing " + this.dfe + " persistent objects");
            object = (apt)this.aaj(new apt());
            ((apt)object).aac(new SFGUID[]{SFPersistenceStorableCategory.PERSISTENT_SESSION_OBJECT.getPersistenceGUID(this.dfe), SFPersistenceStorableCategory.CHARACTER.getPersistenceGUID(this.dfe), SFPersistenceStorableCategory.TITLES.getPersistenceGUID(this.dfe), SFPersistenceStorableCategory.SKILL_EXTENSIONS.getPersistenceGUID(this.dfe)});
            this.fob.add(object);
            this.aaa((amt)object);
        }
        if (n >= SFPersistenceWorkerRestoreOneCharacter$SFRestoreCharacterStage.STORE_MEDITATION.ordinal()) {
            nhv.aav(5, "SFPersistenceWorkerRestoreOneCharacter", "startCleanup(): Removing " + this.dfe + " from meditation_player");
            object = (aqh)this.aaj(new aqh());
            ((aqh)object).aaa(false, true, "DELETE FROM meditation_player where GameID=" + SFDarkfallConfig.abkw + " AND WorldID=" + SFDarkfallConfig.abkx + " AND CharacterID=" + this.dfe + " LIMIT 1");
            this.fob.add(object);
            this.aaa((amt)object);
        }
        if (n >= SFPersistenceWorkerRestoreOneCharacter$SFRestoreCharacterStage.LOAD_PSO.ordinal()) {
            nhv.aav(5, "SFPersistenceWorkerRestoreOneCharacter", "startCleanup(): Removing " + this.dfe + " PSO");
            object = net.dwn(this.dfe);
            if (this.MessageDelegator.kbw().kbs().aad((SFGUID)object) != null) {
                this.MessageDelegator.kbw().kbs().aoi((SFGUID)object);
                this.MessageDelegator.kbw().kbs().bep(((SFGUID)object).getOSGUID());
            }
        }
        if (this.fnv == SFPersistenceWorkerRestoreOneCharacter$SFRestoreMode.MODE_IMPORT) {
            object = (aqh)this.aaj(new aqh());
            ((aqh)object).aaa(false, true, "UPDATE import_requests set State=2, LastUpdate=NOW(), Message='" + and.aee(this.fnw) + "' WHERE GameID=" + SFDarkfallConfig.abkw + " AND WorldID=" + SFDarkfallConfig.abkx + " AND SourceServer='" + and.aee(this.fnu) + "' AND SourceHistoricID=" + this.fjt);
            this.fob.add(object);
            this.aaa((amt)object);
        }
        if (this.fob.isEmpty()) {
            this.adx(this.fnw);
        }
    }

    private final void aal(amt amt2) {
        this.fob.remove(amt2);
        if (this.fob.isEmpty()) {
            this.adx(this.fnw);
        }
    }

    private final void aek(String string) {
        nhv.aav(5, "SFPersistenceWorkerRestoreOneCharacter", "restoreFailed(): " + string);
        this.fnw = string;
        this.bpy();
    }

    public int bny() {
        return this.fjt;
    }

    public int bnx() {
        return this.dfe;
    }

    public String bpz() {
        return this.fnu;
    }

    public SFPersistenceWorkerRestoreOneCharacter$SFRestoreMode bqa() {
        return this.fnv;
    }
}

