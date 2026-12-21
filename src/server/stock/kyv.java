// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.LinkedList;
import java.util.Map;
import spenefett.gamelogic.framework.clientcontrol.persist.SFPersistenceWorkerType;
import spenefett.gamelogic.message.SFMessageBase;

public class kyv
extends liu {
    private jao fFl;
    private LinkedList kQi;
    private Map kQj;
    private boolean fm;
    private kqx kQk;
    private int dyK = 1;

    public kyv() {
        super(SFPersistenceWorkerType.IMPORT_ALL_CHARACTERS);
    }

    @Override
    public void initialize() {
        super.initialize();
        this.fFl = (jao)this.bTF();
        this.kQk = (kqx)this.c(new kqx());
    }

    @Override
    public void cleanUp() {
        this.b(this.kQk);
        super.cleanUp();
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.caC()) {
            case 7212: {
                this.a((alt)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    @Override
    protected void a(jqk jqk2, boolean bl2) {
        if (jqk2 == this.kQk) {
            if (bl2) {
                this.pI("Error scanning import_requests: " + jqk2.bTD());
                return;
            }
            this.bJH();
        }
    }

    @Override
    protected void x() {
        this.kQi = null;
        this.kQj = null;
        this.fm = true;
    }

    @Override
    protected void y() {
        this.kQk.a(false, false, "SELECT SourceServer, SourceHistoricID FROM import_requests WHERE GameID=" + hip.bba + " AND WorldID=" + hip.bbb + " AND State=0" + " ORDER BY LastUpdate " + " LIMIT " + kit.ktp);
        this.d(this.kQk);
    }

    private final void bJH() {
        hsy hsy2 = this.kQk.ceJ();
        if (hsy2.getErrorCode() > 0) {
            this.pI("Error code " + this.kQk.ceJ().getErrorCode() + " from import_requests query");
            return;
        }
        if (hsy2.bxb().length == 0) {
            this.pI(null);
            return;
        }
        this.kQi = kvs.cgD();
        this.kQj = kvs.cgJ();
        for (int i2 = 0; i2 < hsy2.bxb().length; ++i2) {
            ekj ekj2 = new ekj(null);
            ekj2.aHn = ((bak)hsy2.bxb()[i2].bqM()[0]).getValue();
            ekj2.aHo = ((cwa)hsy2.bxb()[i2].bqM()[1]).getValue();
            this.kQi.add(ekj2);
        }
        if (this.kQi.isEmpty()) {
            this.pI(null);
            return;
        }
        this.ciH();
    }

    private final void ciH() {
        if (this.kQi.isEmpty()) {
            return;
        }
        int n2 = this.fFl.bNO();
        ekj ekj2 = (ekj)this.kQi.pollFirst();
        efp efp2 = (efp)this.MessageDelegator.a(7211, this.getGUID(), bvd.i(bvd.cEh, n2));
        efp2.bu = this.dyK;
        efp2.aHn = ekj2.aHn;
        efp2.aHo = ekj2.aHo;
        this.MessageDelegator.d(efp2);
        this.kQj.put(this.dyK, ekj2);
        ++this.dyK;
    }

    private final void a(alt alt2) {
        ekj ekj2 = (ekj)this.kQj.remove(alt2.bu);
        if (ekj2 == null) {
            dkh.c(5, "SFPersistenceWorkerImportAllCharacters", "handlePersistenceManagerImportCharacterResponse(): No Pending import for " + alt2.bu);
            this.fm = false;
            assert (false);
        } else if (alt2.ml != null) {
            dkh.c(5, "SFPersistenceWorkerImportAllCharacters", "handlePersistenceManagerImportCharacterResponse(): Error importing " + ekj2.aHn + "/" + ekj2.aHo + "': " + alt2.ml);
            this.fm = false;
        } else {
            dkh.c(3, "SFPersistenceWorkerImportAllCharacters", "handlePersistenceManagerImportCharacterResponse(): Imported " + ekj2.aHn + "/" + ekj2.aHo);
        }
        if (!this.kQi.isEmpty()) {
            this.ciH();
            return;
        }
        this.pI(this.fm ? null : "One or more imports failed");
    }
}

