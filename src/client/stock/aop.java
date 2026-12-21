// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.LinkedList;
import java.util.Map;
import spenefett.gamelogic.framework.clientcontrol.persist.SFPersistenceWorkerType;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFDarkfallConfig;

public class aop
extends amn {
    private amo dji;
    private LinkedList fsh;
    private Map fsi;
    private boolean agf;
    private aqh fsj;
    private int def = 1;

    public aop() {
        super(SFPersistenceWorkerType.IMPORT_ALL_CHARACTERS);
    }

    @Override
    public void initialize() {
        super.initialize();
        this.dji = (amo)this.bmh();
        this.fsj = (aqh)this.aaj(new aqh());
    }

    @Override
    public void cleanUp() {
        this.aai(this.fsj);
        super.cleanUp();
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 7212: {
                this.aaa((ghq)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    @Override
    protected void aaa(amt amt2, boolean bl) {
        if (amt2 == this.fsj) {
            if (bl) {
                this.adx("Error scanning import_requests: " + amt2.bmf());
                return;
            }
            this.brj();
        }
    }

    @Override
    protected void bmk() {
        this.fsh = null;
        this.fsi = null;
        this.agf = true;
    }

    @Override
    protected void bmj() {
        this.fsj.aaa(false, false, "SELECT SourceServer, SourceHistoricID FROM import_requests WHERE GameID=" + SFDarkfallConfig.abkw + " AND WorldID=" + SFDarkfallConfig.abkx + " AND State=0 ORDER BY LastUpdate  LIMIT " + amr.fcm);
        this.aaa(this.fsj);
    }

    private final void brj() {
        noo noo2 = this.fsj.bta();
        if (noo2.lrj() > 0) {
            this.adx("Error code " + this.fsj.bta().lrj() + " from import_requests query");
            return;
        }
        if (noo2.sql().length == 0) {
            this.adx(null);
            return;
        }
        this.fsh = ner.rzo();
        this.fsi = ner.rzt();
        for (int i = 0; i < noo2.sql().length; ++i) {
            aoq aoq2 = new aoq();
            aoq2.fnu = ((noq)noo2.sql()[i].sqn()[0]).exk();
            aoq2.fsl = ((nom)noo2.sql()[i].sqn()[1]).getValue();
            this.fsh.add(aoq2);
        }
        if (this.fsh.isEmpty()) {
            this.adx(null);
            return;
        }
        this.brk();
    }

    private final void brk() {
        if (this.fsh.isEmpty()) {
            return;
        }
        int n = this.dji.ble();
        aoq aoq2 = (aoq)this.fsh.pollFirst();
        ghp ghp2 = (ghp)this.MessageDelegator.aap(7211, this.getGUID(), net.acu(net.tzr, n));
        ghp2.nhn = this.def;
        ghp2.fnu = aoq2.fnu;
        ghp2.fsl = aoq2.fsl;
        this.MessageDelegator.abc(ghp2);
        this.fsi.put(this.def, aoq2);
        ++this.def;
    }

    private final void aaa(ghq ghq2) {
        aoq aoq2 = (aoq)this.fsi.remove(ghq2.nhn);
        if (aoq2 == null) {
            nhv.aav(5, "SFPersistenceWorkerImportAllCharacters", "handlePersistenceManagerImportCharacterResponse(): No Pending import for " + ghq2.nhn);
            this.agf = false;
            assert (false);
        } else if (ghq2.fte != null) {
            nhv.aav(5, "SFPersistenceWorkerImportAllCharacters", "handlePersistenceManagerImportCharacterResponse(): Error importing " + aoq2.fnu + "/" + aoq2.fsl + "': " + ghq2.fte);
            this.agf = false;
        } else {
            nhv.aav(3, "SFPersistenceWorkerImportAllCharacters", "handlePersistenceManagerImportCharacterResponse(): Imported " + aoq2.fnu + "/" + aoq2.fsl);
        }
        if (!this.fsh.isEmpty()) {
            this.brk();
            return;
        }
        this.adx(this.agf ? null : "One or more imports failed");
    }
}

