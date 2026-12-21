// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.clientcontrol.persist.SFPersistenceStorableCategory;
import spenefett.gamelogic.framework.clientcontrol.persist.SFPersistenceWorkerType;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFGUID;

public class ang
extends amn {
    private SFGUID esz;
    private String fjk;
    private SFGUID fjl;
    private SFGUID fjm;
    private SFGUID fjn;
    private SFGUID fjo;
    private SFGUID fjp;
    private aqh cmce;
    private aqh fir;
    private apt fjq;

    public ang() {
        super(SFPersistenceWorkerType.DELETE_ONE_CLAN);
    }

    @Override
    public void initialize() {
        super.initialize();
        this.cmce = (aqh)this.aaj(new aqh());
        this.fir = (aqh)this.aaj(new aqh());
        this.fjq = (apt)this.aaj(new apt());
    }

    @Override
    public void cleanUp() {
        this.aai(this.cmce);
        this.aai(this.fir);
        this.aai(this.fjq);
        super.cleanUp();
    }

    @Override
    protected void aaa(amt amt2, boolean bl) {
        if (amt2 == this.cmce) {
            if (this.cmce.bme()) {
                nhv.aav(5, "SFPersistenceWorkerDeleteOneClan", "childWorkerCompleted: tombstone for clan " + String.valueOf(this.esz) + " ('" + this.fjk + "') could not be written (" + this.cmce.bmf() + ") -- clan NOT deleted. Is clan_guid_tombstones provisioned in the darkfall database?");
                this.adx("Tombstone write failed: " + this.cmce.bmf());
                return;
            }
            this.wlw();
            return;
        }
        if (!this.fjq.bmd() || !this.fir.bmd()) {
            return;
        }
        if (this.fjq.bme() || this.fir.bme()) {
            this.adx("Child error");
        } else {
            this.adx(null);
        }
    }

    @Override
    protected void bmk() {
    }

    @Override
    protected void bmj() {
        if (this.esz == null) {
            this.adx("ClanGUID not set");
            return;
        }
        if (this.fjk == null) {
            this.adx("ClanName not set");
            return;
        }
        if (this.fjl == null) {
            this.adx("ClanPersistenceGUID not set");
            return;
        }
        if (!SFPersistenceStorableCategory.isValidPersistenceGUID(this.fjl, SFPersistenceStorableCategory.CLAN)) {
            this.adx("ClanPersistenceGUID is invalid");
            return;
        }
        if (this.fjm == null) {
            this.adx("ClanKOSPersistenceGUID is not set");
            return;
        }
        if (!SFPersistenceStorableCategory.isValidPersistenceGUID(this.fjm, SFPersistenceStorableCategory.CLAN_COMPONENT)) {
            this.adx("ClanKOSPersistenceGUID is invalid");
            return;
        }
        if (this.fjn == null) {
            this.adx("ClanPoliticsPersistenceGUID not set");
            return;
        }
        if (!SFPersistenceStorableCategory.isValidPersistenceGUID(this.fjn, SFPersistenceStorableCategory.CLAN_COMPONENT)) {
            this.adx("ClanPoliticsPersistenceGUID is invalid");
            return;
        }
        if (this.fjo == null) {
            this.adx("ClanPlayerPoliticsPersistenceGUID not set");
            return;
        }
        if (!SFPersistenceStorableCategory.isValidPersistenceGUID(this.fjo, SFPersistenceStorableCategory.CLAN_COMPONENT)) {
            this.adx("ClanPlayerPoliticsPersistenceGUID is invalid");
            return;
        }
        if (this.fjp == null) {
            this.adx("ClanConquestPersistenceGUID not set");
            return;
        }
        if (!SFPersistenceStorableCategory.isValidPersistenceGUID(this.fjp, SFPersistenceStorableCategory.CLAN_CONQUEST)) {
            this.adx("ClanConquestPersistenceGUID is invalid");
            return;
        }
        this.cmce.aaa(false, true, "INSERT IGNORE INTO clan_guid_tombstones (GameID, WorldID, ClanGUID, ClanName) VALUES (" + SFDarkfallConfig.abkw + ", " + SFDarkfallConfig.abkx + ", " + this.esz.getGUID() + ", '" + dzm.atb(this.fjk) + "')");
        this.aaa(this.cmce);
    }

    private void wlw() {
        this.fir.aaa(false, true, "CALL deleteClan(" + SFDarkfallConfig.abkw + ", " + SFDarkfallConfig.abkx + ", " + this.esz.getGUID() + ", '" + dzm.atb(this.fjk) + "')");
        this.fjq.aac(new SFGUID[]{this.fjl, this.fjm, this.fjn, this.fjo, this.fjp});
        this.aaa(this.fir);
        this.aaa(this.fjq);
    }

    public SFGUID auz() {
        return this.esz;
    }

    public void aaa(SFGUID sFGUID, String string, SFGUID sFGUID2, SFGUID sFGUID3, SFGUID sFGUID4, SFGUID sFGUID5, SFGUID sFGUID6) {
        if (this.bmc()) {
            nhv.aav(5, "SFPersistenceWorkerDeleteOneClan", "setupWorker: Can't setup while working");
            assert (false);
            return;
        }
        this.esz = sFGUID;
        this.fjk = string;
        this.fjl = sFGUID2;
        this.fjm = sFGUID3;
        this.fjn = sFGUID4;
        this.fjo = sFGUID5;
        this.fjp = sFGUID6;
    }
}

