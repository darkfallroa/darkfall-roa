// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.clientcontrol.persist.workers.managing;

import java.util.LinkedList;
import spenefett.gamelogic.framework.clientcontrol.persist.SFPersistenceWorkerType;
import spenefett.gamelogic.framework.clientcontrol.persist.workers.managing.SFPersistenceWorkerExportAllCharacters$ExportCharacterStage;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFDarkfallConfig;

public class SFPersistenceWorkerExportAllCharacters
extends amn {
    private SFPersistenceWorkerExportAllCharacters$ExportCharacterStage fpq = null;
    private aqh fph;
    private aqh fpr;
    private boolean agf;
    private LinkedList fps = ner.rzo();
    private aod fpt = null;

    public SFPersistenceWorkerExportAllCharacters() {
        super(SFPersistenceWorkerType.EXPORT_ALL_CHARACTERS);
    }

    @Override
    public void initialize() {
        super.initialize();
        this.fph = (aqh)this.aaj(new aqh());
        this.fpr = (aqh)this.aaj(new aqh());
    }

    @Override
    public void cleanUp() {
        this.aai(this.fph);
        this.aai(this.fpr);
        super.cleanUp();
    }

    @Override
    public String toString() {
        return super.toString() + " Pending " + this.fps.size();
    }

    @Override
    public void aaa(amt amt2, boolean bl) {
        switch (this.fpq.ordinal()) {
            case 0: {
                this.bqj();
                break;
            }
            case 1: {
                this.bql();
            }
        }
    }

    @Override
    public void bmk() {
        this.fps.clear();
        this.fpt = null;
        this.agf = true;
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 7204: {
                this.aac((ghi)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    @Override
    public void bmj() {
        this.bqi();
    }

    private final void bqi() {
        this.fpq = SFPersistenceWorkerExportAllCharacters$ExportCharacterStage.STAGE_COLLECT;
        this.fph.aaa(false, false, "SELECT RowID, SourceCharacterID from export_requests, login_characters WHERE export_requests.GameID=" + SFDarkfallConfig.abkw + " AND export_requests.WorldID=" + SFDarkfallConfig.abkx + " AND login_characters.GameID=" + SFDarkfallConfig.abkw + " AND login_characters.WorldID=" + SFDarkfallConfig.abkx + " AND login_characters.CharacterID = export_requests.SourceCharacterID  AND login_characters.AccountID = export_requests.SourceAccountID  AND export_requests.State=0 ORDER BY export_requests.RowID  LIMIT " + amr.fck);
        this.aaa(this.fph);
    }

    private final void bqj() {
        if (this.fph.bme()) {
            this.adx("Child error");
            return;
        }
        if (this.fph.bta().lrj() != 0) {
            this.adx("Query error:" + this.fph.bta().lrj());
            return;
        }
        for (int i = 0; i < this.fph.bta().sql().length; ++i) {
            int n = ((nom)this.fph.bta().sql()[i].sqn()[0]).getValue();
            int n2 = ((nom)this.fph.bta().sql()[i].sqn()[1]).getValue();
            aod aod2 = new aod();
            aod2.fpv = n;
            aod2.fpw = n2;
            this.fps.add(aod2);
        }
        if (this.fps.isEmpty()) {
            this.adx(null);
            return;
        }
        this.bqk();
    }

    private final void bqk() {
        aod aod2;
        this.fpq = SFPersistenceWorkerExportAllCharacters$ExportCharacterStage.STAGE_EXPORT;
        if (this.fps.isEmpty() && this.fpt == null) {
            this.adx(this.agf ? null : "One or more exports failed");
            return;
        }
        this.fpt = aod2 = (aod)this.fps.pollFirst();
        int n = net.dwk(aod2.fpw);
        ghh ghh2 = (ghh)this.MessageDelegator.aap(7203, this.getGUID(), net.acu(net.tzr, n));
        ghh2.dfe = aod2.fpw;
        this.MessageDelegator.abc(ghh2);
    }

    private final void aac(ghi ghi2) {
        if (ghi2.fte != null) {
            nhv.aav(5, "SFPersistenceWorkerExpireAllCharacters", "handlePersistenceManagerExpireCharacterResponse: Error " + ghi2.fte + " expiring character " + ghi2.dfe);
            this.agf = false;
            this.fpr.aaa(false, true, "UPDATE export_requests set State=2, Message='" + and.aee(ghi2.fte) + "', LastUpdate=NOW() WHERE RowID=" + this.fpt.fpv);
            this.aaa(this.fpr);
        } else {
            this.fpr.aaa(false, true, "UPDATE export_requests set State=1, Message=null, LastUpdate=NOW(), HistoricCharacterID=" + ghi2.fjt + " WHERE RowID=" + this.fpt.fpv);
            this.aaa(this.fpr);
        }
    }

    private final void bql() {
        if (this.fpr.bme()) {
            this.adx("Child error");
            return;
        }
        this.fpt = null;
        this.bqk();
    }
}

