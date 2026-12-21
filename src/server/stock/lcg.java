// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.clientcontrol.persist.SFPersistenceStorableCategory;
import spenefett.gamelogic.framework.clientcontrol.persist.SFPersistenceWorkerType;
import spenefett.util.SFGUID;

public class lcg
extends liu {
    private SFGUID L;
    private String K;
    private SFGUID cRU;
    private SFGUID cRV;
    private SFGUID cRW;
    private SFGUID cRX;
    private SFGUID cRY;
    private kqx elj;
    private ajd ewh;

    public lcg() {
        super(SFPersistenceWorkerType.DELETE_ONE_CLAN);
    }

    @Override
    public void initialize() {
        super.initialize();
        this.elj = (kqx)this.c(new kqx());
        this.ewh = (ajd)this.c(new ajd());
    }

    @Override
    public void cleanUp() {
        this.b(this.elj);
        this.b(this.ewh);
        super.cleanUp();
    }

    @Override
    protected void a(jqk jqk2, boolean bl2) {
        if (!this.ewh.bTB() || !this.elj.bTB()) {
            return;
        }
        if (this.ewh.bTC() || this.elj.bTC()) {
            this.pI("Child error");
        } else {
            this.pI(null);
        }
    }

    @Override
    protected void x() {
    }

    @Override
    protected void y() {
        if (this.L == null) {
            this.pI("ClanGUID not set");
            return;
        }
        if (this.K == null) {
            this.pI("ClanName not set");
            return;
        }
        if (this.cRU == null) {
            this.pI("ClanPersistenceGUID not set");
            return;
        }
        if (!SFPersistenceStorableCategory.isValidPersistenceGUID(this.cRU, SFPersistenceStorableCategory.CLAN)) {
            this.pI("ClanPersistenceGUID is invalid");
            return;
        }
        if (this.cRV == null) {
            this.pI("ClanKOSPersistenceGUID is not set");
            return;
        }
        if (!SFPersistenceStorableCategory.isValidPersistenceGUID(this.cRV, SFPersistenceStorableCategory.CLAN_COMPONENT)) {
            this.pI("ClanKOSPersistenceGUID is invalid");
            return;
        }
        if (this.cRW == null) {
            this.pI("ClanPoliticsPersistenceGUID not set");
            return;
        }
        if (!SFPersistenceStorableCategory.isValidPersistenceGUID(this.cRW, SFPersistenceStorableCategory.CLAN_COMPONENT)) {
            this.pI("ClanPoliticsPersistenceGUID is invalid");
            return;
        }
        if (this.cRX == null) {
            this.pI("ClanPlayerPoliticsPersistenceGUID not set");
            return;
        }
        if (!SFPersistenceStorableCategory.isValidPersistenceGUID(this.cRX, SFPersistenceStorableCategory.CLAN_COMPONENT)) {
            this.pI("ClanPlayerPoliticsPersistenceGUID is invalid");
            return;
        }
        if (this.cRY == null) {
            this.pI("ClanConquestPersistenceGUID not set");
            return;
        }
        if (!SFPersistenceStorableCategory.isValidPersistenceGUID(this.cRY, SFPersistenceStorableCategory.CLAN_CONQUEST)) {
            this.pI("ClanConquestPersistenceGUID is invalid");
            return;
        }
        this.elj.a(false, true, "CALL deleteClan(" + hip.bba + ", " + hip.bbb + ", " + this.L.getGUID() + ", '" + eml.ic(this.K) + "')");
        this.ewh.c(new SFGUID[]{this.cRU, this.cRV, this.cRW, this.cRX, this.cRY});
        this.d(this.elj);
        this.d(this.ewh);
    }

    public SFGUID nu() {
        return this.L;
    }

    public void a(SFGUID sFGUID, String string, SFGUID sFGUID2, SFGUID sFGUID3, SFGUID sFGUID4, SFGUID sFGUID5, SFGUID sFGUID6) {
        if (this.bTA()) {
            dkh.c(5, "SFPersistenceWorkerDeleteOneClan", "setupWorker: Can't setup while working");
            assert (false);
            return;
        }
        this.L = sFGUID;
        this.K = string;
        this.cRU = sFGUID2;
        this.cRV = sFGUID3;
        this.cRW = sFGUID4;
        this.cRX = sFGUID5;
        this.cRY = sFGUID6;
    }
}

