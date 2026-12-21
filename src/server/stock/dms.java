// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Map;
import spenefett.gamelogic.framework.clientcontrol.persist.SFPersistenceStorableCategory;
import spenefett.gamelogic.framework.clientcontrol.persist.SFPersistenceWorkerType;
import spenefett.gamelogic.framework.clientcontrol.persist.workers.combined.SFPersistenceWorkerExpireOneCharacter$SFExpireCharacterStage;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;

public class dms
extends liu {
    private int M = -1;
    private kqx elj;
    private kwv ewg;
    private ajd ewh;
    private int KM;
    private String ewi;
    private SFPersistenceWorkerExpireOneCharacter$SFExpireCharacterStage ewj;
    private SFGUID kT;
    private jis gT;
    private gf ewk;
    private iyj ewl;
    private kro ewm;
    private jgq ewn;

    public dms() {
        super(SFPersistenceWorkerType.EXPIRE_ONE_CHARACTER);
    }

    @Override
    public void initialize() {
        super.initialize();
        this.elj = (kqx)this.c(new kqx());
        this.ewg = (kwv)this.c(new kwv());
        this.ewh = (ajd)this.c(new ajd());
    }

    @Override
    public void cleanUp() {
        this.b(this.elj);
        this.b(this.ewg);
        this.b(this.ewh);
        super.cleanUp();
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.caC()) {
            case 7202: {
                this.a((iaj)sFMessageBase);
                break;
            }
            case 11103: {
                this.a((jr)sFMessageBase);
            }
        }
    }

    public void gW(int n2) {
        if (this.bTA()) {
            dkh.c(5, "SFPersistenceWorkerExpireOneCharacter", "setCharacterID: Can't set character ID while working");
            assert (false);
            return;
        }
        this.M = n2;
    }

    @Override
    protected void a(jqk jqk2, boolean bl2) {
        switch (this.ewj) {
            case CREATE_SQL_DATA: {
                this.arr();
                break;
            }
            case STORE_SQL_DATA: {
                this.art();
                break;
            }
            case CLEANUP_DATABASE: {
                this.arw();
                break;
            }
            case REMOVE_PERSISTENT_OBJECTS: {
                this.ary();
            }
        }
    }

    @Override
    protected void x() {
        this.gT = null;
        this.KM = 0;
        this.ewj = null;
        this.kT = null;
        this.ewk = null;
        this.ewl = null;
        this.ewm = null;
        this.ewn = null;
        this.ewi = null;
    }

    @Override
    protected void y() {
        if (this.M <= 0) {
            this.pI("CharacterID not set");
            return;
        }
        this.kT = bvd.jH(this.M);
        if (this.kT == null) {
            this.pI("Invalid CharacterID " + this.M);
            return;
        }
        kof kof2 = this.MessageDelegator.aKm().bkz().br(this.kT);
        if (kof2 == null) {
            this.pI("PSO for character " + this.M + " does not exist");
            return;
        }
        if (!(kof2 instanceof jis)) {
            this.pI("Object with guid " + this.kT + " is not a PSO: " + kof2);
            return;
        }
        this.gT = (jis)kof2;
        if (!this.gT.bQL()) {
            this.pI("Character " + this.M + " is not logged out");
            return;
        }
        this.arp();
    }

    private void arp() {
        this.ewj = SFPersistenceWorkerExpireOneCharacter$SFExpireCharacterStage.RESERVE_HISTORIC_ID;
        qd qd2 = (qd)this.MessageDelegator.a(7201, this.getGUID(), bvd.i(bvd.cEh, 101));
        this.MessageDelegator.d(qd2);
    }

    private void a(iaj iaj2) {
        assert (this.ewj == SFPersistenceWorkerExpireOneCharacter$SFExpireCharacterStage.RESERVE_HISTORIC_ID);
        if (iaj2.KM == 0) {
            this.pI("Could not reserve historic ID for character " + this.M);
            return;
        }
        this.KM = iaj2.KM;
        this.arq();
    }

    private final void arq() {
        this.ewj = SFPersistenceWorkerExpireOneCharacter$SFExpireCharacterStage.CREATE_SQL_DATA;
        this.ewg.Q(this.M, false);
        this.d(this.ewg);
    }

    private final void arr() {
        if (this.ewg.bTC()) {
            this.pI("Could not create SQL data for CharacterID " + this.M + " HistoricID " + this.KM);
            return;
        }
        this.ars();
    }

    private final void ars() {
        this.ewj = SFPersistenceWorkerExpireOneCharacter$SFExpireCharacterStage.STORE_SQL_DATA;
        Map map2 = this.ewg.chX();
        map2.put("CharacterID", "" + this.KM);
        map2.put("PreviousCharacterID", "" + this.M);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("INSERT INTO historic_characters(");
        boolean bl2 = true;
        for (String string : map2.keySet()) {
            if (!bl2) {
                stringBuilder.append(", ");
            }
            stringBuilder.append(string);
            bl2 = false;
        }
        stringBuilder.append(") VALUES(");
        bl2 = true;
        for (String string : map2.values()) {
            if (!bl2) {
                stringBuilder.append(", ");
            }
            stringBuilder.append(string);
            bl2 = false;
        }
        stringBuilder.append(")");
        String string = stringBuilder.toString();
        this.elj.a(false, true, string);
        this.d(this.elj);
    }

    private final void art() {
        if (this.elj.bTC()) {
            this.pI("Could not store historic data for HistoricID " + this.KM + " CharacterID " + this.M);
            return;
        }
        if (this.elj.ceJ().getErrorCode() != 0) {
            this.pI("SQL error " + this.elj.ceJ().getErrorCode() + " storing historic data for HistoricID " + this.KM + " CharacterID " + this.M);
            return;
        }
        this.aru();
    }

    private final void aru() {
        this.ewj = SFPersistenceWorkerExpireOneCharacter$SFExpireCharacterStage.CLEANUP_PSO;
        dfs dfs2 = (dfs)this.MessageDelegator.a(11102, this.getGUID(), this.kT);
        this.MessageDelegator.d(dfs2);
    }

    private void a(jr jr2) {
        assert (this.ewj == SFPersistenceWorkerExpireOneCharacter$SFExpireCharacterStage.CLEANUP_PSO);
        if (jr2.pq != 0) {
            this.pI("PSO Cleanup for character " + this.M + " Historic ID " + this.KM + " failed: " + jr2.pq);
            return;
        }
        this.MessageDelegator.aKm().bkz().bv(this.kT);
        this.arv();
    }

    private void arv() {
        this.ewj = SFPersistenceWorkerExpireOneCharacter$SFExpireCharacterStage.CLEANUP_DATABASE;
        this.elj.a(false, true, "call expireCharacter(" + hip.bba + "," + hip.bbb + "," + this.M + "," + this.KM + ")");
        this.d(this.elj);
    }

    private void arw() {
        if (this.elj.bTC()) {
            dkh.c(5, "SFPersistenceWorkerExpireOneCharacter", "handleCleanupDatabaseCompleted(): Error cleaning up database: " + this.elj.bTD());
            this.ewi = "Error cleaning up database for character " + this.M + ":" + this.elj.bTD();
        }
        this.arx();
    }

    private final void arx() {
        this.ewj = SFPersistenceWorkerExpireOneCharacter$SFExpireCharacterStage.REMOVE_PERSISTENT_OBJECTS;
        this.ewh.c(new SFGUID[]{SFPersistenceStorableCategory.PERSISTENT_SESSION_OBJECT.getPersistenceGUID(this.M), SFPersistenceStorableCategory.CHARACTER.getPersistenceGUID(this.M), SFPersistenceStorableCategory.SKILL_EXTENSIONS.getPersistenceGUID(this.M), SFPersistenceStorableCategory.TITLES.getPersistenceGUID(this.M)});
        this.d(this.ewh);
    }

    private final void ary() {
        if (this.ewh.bTC()) {
            dkh.c(5, "SFPersistenceWorkerExpireOneCharacter", "handleRemovePersistentObjectsCompleted(): Error removing persistent objects for character " + this.M);
            this.ewi = this.ewi == null ? "Error removing persistent objects for character " + this.M : this.ewi + ", Error removing persistent objects for character " + this.M;
        }
        if (this.ewi == null) {
            hmq hmq2 = (hmq)this.MessageDelegator.a(11113, this.getGUID(), bvd.i(bvd.cEh, 101));
            hmq2.kT = this.kT;
            this.MessageDelegator.d(hmq2);
        }
        this.pI(this.ewi);
    }

    public int IB() {
        return this.M;
    }

    public int anv() {
        return this.KM;
    }
}

