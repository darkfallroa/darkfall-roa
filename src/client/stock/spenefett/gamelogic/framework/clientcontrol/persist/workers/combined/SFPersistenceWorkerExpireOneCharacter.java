// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.clientcontrol.persist.workers.combined;

import java.util.Map;
import spenefett.gamelogic.framework.clientcontrol.persist.SFPersistenceStorableCategory;
import spenefett.gamelogic.framework.clientcontrol.persist.SFPersistenceWorkerType;
import spenefett.gamelogic.framework.clientcontrol.persist.workers.combined.SFPersistenceWorkerExpireOneCharacter$SFExpireCharacterStage;
import spenefett.gamelogic.framework.object.SFObject;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFGUID;

public class SFPersistenceWorkerExpireOneCharacter
extends amn {
    private int dfe = -1;
    private aqh fir;
    private anf fjs;
    private apt fjq;
    private ant foa;
    private int fjt;
    private String fju;
    private SFPersistenceWorkerExpireOneCharacter$SFExpireCharacterStage fjv;
    private SFGUID dbz;
    private aiq aop;
    private boolean cmcf;
    private mbe fit;
    private mcj fiu;
    private mcw fiv;
    private mcv fiw;

    public SFPersistenceWorkerExpireOneCharacter() {
        super(SFPersistenceWorkerType.EXPIRE_ONE_CHARACTER);
    }

    @Override
    public void initialize() {
        super.initialize();
        this.fir = (aqh)this.aaj(new aqh());
        this.fjs = (anf)this.aaj(new anf());
        this.fjq = (apt)this.aaj(new apt());
        this.foa = (ant)this.aaj(new ant());
    }

    @Override
    public void cleanUp() {
        this.aai(this.fir);
        this.aai(this.fjs);
        this.aai(this.fjq);
        this.aai(this.foa);
        super.cleanUp();
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 7202: {
                this.aaa((gin)sFMessageBase);
                break;
            }
            case 11103: {
                this.aaa((gvn)sFMessageBase);
            }
        }
    }

    public void aiv(int n) {
        if (this.bmc()) {
            nhv.aav(5, "SFPersistenceWorkerExpireOneCharacter", "setCharacterID: Can't set character ID while working");
            assert (false);
            return;
        }
        this.dfe = n;
    }

    @Override
    public void aaa(amt amt2, boolean bl) {
        switch (this.fjv.ordinal()) {
            case 0: {
                this.wly();
                break;
            }
            case 2: {
                this.bnp();
                break;
            }
            case 3: {
                this.bnr();
                break;
            }
            case 5: {
                this.bnu();
                break;
            }
            case 6: {
                this.bnw();
            }
        }
    }

    @Override
    public void bmk() {
        this.aop = null;
        this.cmcf = false;
        this.fjt = 0;
        this.fjv = null;
        this.dbz = null;
        this.fit = null;
        this.fiu = null;
        this.fiv = null;
        this.fiw = null;
        this.fju = null;
    }

    @Override
    public void adx(String string) {
        if (string != null && this.cmcf && this.aop != null && this.MessageDelegator.kbw().kbs().aad(this.aop.getGUID()) == this.aop) {
            nhv.aav(3, "SFPersistenceWorkerExpireOneCharacter", "workCompleted() expiry of character " + this.dfe + " failed; releasing the PSO it loaded on demand.");
            this.aop.pri();
        }
        super.adx(string);
    }

    @Override
    public void bmj() {
        if (this.dfe <= 0) {
            this.adx("CharacterID not set");
            return;
        }
        this.dbz = net.dwn(this.dfe);
        if (this.dbz == null) {
            this.adx("Invalid CharacterID " + this.dfe);
            return;
        }
        SFObject sFObject = this.MessageDelegator.kbw().kbs().aad(this.dbz);
        if (sFObject == null) {
            this.wlx();
            return;
        }
        if (!(sFObject instanceof aiq)) {
            this.adx("Object with guid " + String.valueOf(this.dbz) + " is not a PSO: " + String.valueOf(sFObject));
            return;
        }
        this.aop = (aiq)sFObject;
        if (!this.aop.aww()) {
            this.adx("Character " + this.dfe + " is not logged out");
            return;
        }
        this.bnn();
    }

    private final void wlx() {
        this.fjv = SFPersistenceWorkerExpireOneCharacter$SFExpireCharacterStage.LOAD_PSO;
        this.foa.aiv(this.dfe);
        this.aaa(this.foa);
    }

    private final void wly() {
        if (this.foa.bme()) {
            this.adx("PSO for character " + this.dfe + " does not exist");
            return;
        }
        SFObject sFObject = this.MessageDelegator.kbw().kbs().aad(this.dbz);
        if (sFObject != null) {
            if (!(sFObject instanceof aiq)) {
                this.adx("Object with guid " + String.valueOf(this.dbz) + " is not a PSO: " + String.valueOf(sFObject));
                return;
            }
            this.aop = (aiq)sFObject;
            if (!this.aop.aww()) {
                this.adx("Character " + this.dfe + " is not logged out");
                return;
            }
            nhv.aav(3, "SFPersistenceWorkerExpireOneCharacter", "handleLoadPSOCompleted() character " + this.dfe + " became resident during the expiry load; using the resident PSO.");
            this.bnn();
            return;
        }
        this.aop = this.foa.bon();
        if (this.aop == null) {
            this.adx("PSO for character " + this.dfe + " does not exist");
            return;
        }
        this.cmcf = true;
        gpw gpw2 = (gpw)this.MessageDelegator.aap(7685, this.GUID, this.aop.getGUID());
        gpw2.ajof = false;
        gpw2.afsd = true;
        this.MessageDelegator.abd(gpw2);
        nhv.aav(3, "SFPersistenceWorkerExpireOneCharacter", "handleLoadPSOCompleted() materialised released character " + this.dfe + " on demand for expiry (PSO_ALL_RESTORED).");
        if (!this.aop.getGUID().equals(this.dbz)) {
            this.adx("PSO for character " + this.dfe + " loaded as " + String.valueOf(this.aop.getGUID()) + " but expiry targets " + String.valueOf(this.dbz) + " - expiry must run on the character's range node");
            return;
        }
        this.bnn();
    }

    private void bnn() {
        this.fjv = SFPersistenceWorkerExpireOneCharacter$SFExpireCharacterStage.RESERVE_HISTORIC_ID;
        gim gim2 = (gim)this.MessageDelegator.aap(7201, this.getGUID(), net.acu(net.tzr, 101));
        this.MessageDelegator.abc(gim2);
    }

    private void aaa(gin gin2) {
        assert (this.fjv == SFPersistenceWorkerExpireOneCharacter$SFExpireCharacterStage.RESERVE_HISTORIC_ID);
        if (gin2.fjt == 0) {
            this.adx("Could not reserve historic ID for character " + this.dfe);
            return;
        }
        this.fjt = gin2.fjt;
        this.bno();
    }

    private final void bno() {
        this.fjv = SFPersistenceWorkerExpireOneCharacter$SFExpireCharacterStage.CREATE_SQL_DATA;
        this.fjs.aae(this.dfe, false);
        this.aaa(this.fjs);
    }

    private final void bnp() {
        if (this.fjs.bme()) {
            this.adx("Could not create SQL data for CharacterID " + this.dfe + " HistoricID " + this.fjt);
            return;
        }
        this.bnq();
    }

    private final void bnq() {
        this.fjv = SFPersistenceWorkerExpireOneCharacter$SFExpireCharacterStage.STORE_SQL_DATA;
        Map map2 = this.fjs.bmz();
        map2.put("CharacterID", "" + this.fjt);
        map2.put("PreviousCharacterID", "" + this.dfe);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("INSERT INTO historic_characters(");
        boolean bl = true;
        for (String string : map2.keySet()) {
            if (!bl) {
                stringBuilder.append(", ");
            }
            stringBuilder.append(string);
            bl = false;
        }
        stringBuilder.append(") VALUES(");
        bl = true;
        for (String string : map2.values()) {
            if (!bl) {
                stringBuilder.append(", ");
            }
            stringBuilder.append(string);
            bl = false;
        }
        stringBuilder.append(")");
        String string = stringBuilder.toString();
        this.fir.aaa(false, true, string);
        this.aaa(this.fir);
    }

    private final void bnr() {
        if (this.fir.bme()) {
            this.adx("Could not store historic data for HistoricID " + this.fjt + " CharacterID " + this.dfe);
            return;
        }
        if (this.fir.bta().lrj() != 0) {
            this.adx("SQL error " + this.fir.bta().lrj() + " storing historic data for HistoricID " + this.fjt + " CharacterID " + this.dfe);
            return;
        }
        this.bns();
    }

    private final void bns() {
        this.fjv = SFPersistenceWorkerExpireOneCharacter$SFExpireCharacterStage.CLEANUP_PSO;
        gvm gvm2 = (gvm)this.MessageDelegator.aap(11102, this.getGUID(), this.dbz);
        gvm2.fjt = this.fjt;
        this.MessageDelegator.abc(gvm2);
    }

    private void aaa(gvn gvn2) {
        assert (this.fjv == SFPersistenceWorkerExpireOneCharacter$SFExpireCharacterStage.CLEANUP_PSO);
        if (gvn2.aixi != 0) {
            this.adx("PSO Cleanup for character " + this.dfe + " Historic ID " + this.fjt + " failed: " + gvn2.aixi);
            return;
        }
        this.MessageDelegator.kbw().kbs().aoi(this.dbz);
        this.bnt();
    }

    private void bnt() {
        this.fjv = SFPersistenceWorkerExpireOneCharacter$SFExpireCharacterStage.CLEANUP_DATABASE;
        this.fir.aaa(false, true, "call expireCharacter(" + SFDarkfallConfig.abkw + "," + SFDarkfallConfig.abkx + "," + this.dfe + "," + this.fjt + ")");
        this.aaa(this.fir);
    }

    private void bnu() {
        if (this.fir.bme()) {
            nhv.aav(5, "SFPersistenceWorkerExpireOneCharacter", "handleCleanupDatabaseCompleted(): Error cleaning up database: " + this.fir.bmf());
            this.fju = "Error cleaning up database for character " + this.dfe + ":" + this.fir.bmf();
        }
        this.bnv();
    }

    private final void bnv() {
        this.fjv = SFPersistenceWorkerExpireOneCharacter$SFExpireCharacterStage.REMOVE_PERSISTENT_OBJECTS;
        this.fjq.aac(new SFGUID[]{SFPersistenceStorableCategory.PERSISTENT_SESSION_OBJECT.getPersistenceGUID(this.dfe), SFPersistenceStorableCategory.CHARACTER.getPersistenceGUID(this.dfe), SFPersistenceStorableCategory.SKILL_EXTENSIONS.getPersistenceGUID(this.dfe), SFPersistenceStorableCategory.TITLES.getPersistenceGUID(this.dfe)});
        this.aaa(this.fjq);
    }

    private final void bnw() {
        if (this.fjq.bme()) {
            nhv.aav(5, "SFPersistenceWorkerExpireOneCharacter", "handleRemovePersistentObjectsCompleted(): Error removing persistent objects for character " + this.dfe);
            this.fju = this.fju == null ? "Error removing persistent objects for character " + this.dfe : this.fju + ", Error removing persistent objects for character " + this.dfe;
        }
        if (this.fju == null) {
            gvu gvu2 = (gvu)this.MessageDelegator.aap(11113, this.getGUID(), net.acu(net.tzr, 101));
            gvu2.dbz = this.dbz;
            this.MessageDelegator.abc(gvu2);
        }
        this.adx(this.fju);
    }

    public int bnx() {
        return this.dfe;
    }

    public int bny() {
        return this.fjt;
    }
}

