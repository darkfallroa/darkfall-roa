// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.LinkedList;
import spenefett.gamelogic.framework.clientcontrol.persist.SFPersistenceWorkerType;
import spenefett.gamelogic.framework.clientcontrol.persist.workers.managing.SFPersistenceWorkerExportAllCharacters$ExportCharacterStage;
import spenefett.gamelogic.message.SFMessageBase;

public class can
extends liu {
    private SFPersistenceWorkerExportAllCharacters$ExportCharacterStage dvw = null;
    private kqx dvx;
    private kqx dvy;
    private boolean fm;
    private LinkedList dvz = kvs.cgD();
    private ekx dvA = null;

    public can() {
        super(SFPersistenceWorkerType.EXPORT_ALL_CHARACTERS);
    }

    @Override
    public void initialize() {
        super.initialize();
        this.dvx = (kqx)this.c(new kqx());
        this.dvy = (kqx)this.c(new kqx());
    }

    @Override
    public void cleanUp() {
        this.b(this.dvx);
        this.b(this.dvy);
        super.cleanUp();
    }

    @Override
    public String toString() {
        return super.toString() + " Pending " + this.dvz.size();
    }

    @Override
    protected void a(jqk jqk2, boolean bl2) {
        switch (this.dvw) {
            case STAGE_COLLECT: {
                this.aaO();
                break;
            }
            case STAGE_EXPORT: {
                this.aaQ();
            }
        }
    }

    @Override
    protected void x() {
        this.dvz.clear();
        this.dvA = null;
        this.fm = true;
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.caC()) {
            case 7204: {
                this.a((kgw)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    @Override
    protected void y() {
        this.aaN();
    }

    private final void aaN() {
        this.dvw = SFPersistenceWorkerExportAllCharacters$ExportCharacterStage.STAGE_COLLECT;
        this.dvx.a(false, false, "SELECT RowID, SourceCharacterID from export_requests, login_characters WHERE export_requests.GameID=" + hip.bba + " AND export_requests.WorldID=" + hip.bbb + " AND login_characters.GameID=" + hip.bba + " AND login_characters.WorldID=" + hip.bbb + " AND login_characters.CharacterID = export_requests.SourceCharacterID " + " AND login_characters.AccountID = export_requests.SourceAccountID " + " AND export_requests.State=0" + " ORDER BY export_requests.RowID " + " LIMIT " + kit.ktn);
        this.d(this.dvx);
    }

    private final void aaO() {
        if (this.dvx.bTC()) {
            this.pI("Child error");
            return;
        }
        if (this.dvx.ceJ().getErrorCode() != 0) {
            this.pI("Query error:" + this.dvx.ceJ().getErrorCode());
            return;
        }
        for (int i2 = 0; i2 < this.dvx.ceJ().bxb().length; ++i2) {
            int n2 = ((cwa)this.dvx.ceJ().bxb()[i2].bqM()[0]).getValue();
            int n3 = ((cwa)this.dvx.ceJ().bxb()[i2].bqM()[1]).getValue();
            ekx ekx2 = new ekx(null);
            ekx2.fqB = n2;
            ekx2.mj = n3;
            this.dvz.add(ekx2);
        }
        if (this.dvz.isEmpty()) {
            this.pI(null);
            return;
        }
        this.aaP();
    }

    private final void aaP() {
        ekx ekx2;
        this.dvw = SFPersistenceWorkerExportAllCharacters$ExportCharacterStage.STAGE_EXPORT;
        if (this.dvz.isEmpty() && this.dvA == null) {
            this.pI(this.fm ? null : "One or more exports failed");
            return;
        }
        this.dvA = ekx2 = (ekx)this.dvz.pollFirst();
        int n2 = bvd.jE(ekx2.mj);
        ein ein2 = (ein)this.MessageDelegator.a(7203, this.getGUID(), bvd.i(bvd.cEh, n2));
        ein2.M = ekx2.mj;
        this.MessageDelegator.d(ein2);
    }

    private final void a(kgw kgw2) {
        if (kgw2.ml != null) {
            dkh.c(5, "SFPersistenceWorkerExpireAllCharacters", "handlePersistenceManagerExpireCharacterResponse: Error " + kgw2.ml + " expiring character " + kgw2.M);
            this.fm = false;
            this.dvy.a(false, true, "UPDATE export_requests set State=2, Message='" + kda.qa(kgw2.ml) + "', LastUpdate=NOW() WHERE RowID=" + this.dvA.fqB);
            this.d(this.dvy);
        } else {
            this.dvy.a(false, true, "UPDATE export_requests set State=1, Message=null, LastUpdate=NOW(), HistoricCharacterID=" + kgw2.KM + " WHERE RowID=" + this.dvA.fqB);
            this.d(this.dvy);
        }
    }

    private final void aaQ() {
        if (this.dvy.bTC()) {
            this.pI("Child error");
            return;
        }
        this.dvA = null;
        this.aaP();
    }
}

