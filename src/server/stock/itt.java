// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.LinkedList;
import java.util.Map;
import java.util.Set;
import spenefett.gamelogic.framework.clientcontrol.persist.SFPersistenceWorkerType;
import spenefett.gamelogic.message.SFMessageBase;

public class itt
extends liu {
    private jao fFl;
    private LinkedList jha;
    private Map jhb;
    private boolean fm;
    private int jhc = 0;
    private kqx jhd;
    private Set jhe = kvs.cgA();

    public itt() {
        super(SFPersistenceWorkerType.RESTORE_ALL_CHARACTERS);
    }

    @Override
    public void initialize() {
        super.initialize();
        this.fFl = (jao)this.bTF();
        this.jhd = (kqx)this.c(new kqx());
    }

    @Override
    public void cleanUp() {
        this.b(this.jhd);
        super.cleanUp();
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.caC()) {
            case 7206: {
                this.a((ps)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    @Override
    protected void a(jqk jqk2, boolean bl2) {
        if (jqk2 == this.jhd) {
            if (bl2) {
                this.pI("Error scanning restore_requests: " + jqk2.bTD());
                return;
            }
            this.bJH();
        } else {
            this.a((kqx)jqk2);
        }
    }

    @Override
    protected void x() {
        this.jha = null;
        this.jhb = null;
        this.fm = true;
    }

    @Override
    protected void y() {
        this.jhd.a(false, false, "SELECT HistoricID, FirstName, LastName FROM restore_requests WHERE GameID=" + hip.bba + " AND WorldID=" + hip.bbb + " AND State=0" + " ORDER BY LastUpdate " + " LIMIT " + kit.ktr);
        this.d(this.jhd);
        this.jhc = this.fFl.bNO();
    }

    private final void bJH() {
        hsy hsy2 = this.jhd.ceJ();
        if (hsy2.getErrorCode() > 0) {
            this.pI("Error code " + this.jhd.ceJ().getErrorCode() + " from restore_requests query");
            return;
        }
        if (hsy2.bxb().length == 0) {
            this.pI(null);
            return;
        }
        this.jha = kvs.cgD();
        this.jhb = kvs.cgJ();
        for (int i2 = 0; i2 < hsy2.bxb().length; ++i2) {
            gua gua2 = new gua(null);
            gua2.KM = ((cwa)hsy2.bxb()[i2].bqM()[0]).getValue();
            gua2.FirstName = ((bak)hsy2.bxb()[i2].bqM()[1]).getValue();
            gua2.LastName = ((bak)hsy2.bxb()[i2].bqM()[2]).getValue();
            this.jha.add(gua2);
        }
        if (this.jha.isEmpty()) {
            this.pI(null);
            return;
        }
        this.bJI();
    }

    private final void bJI() {
        while (this.jhb.size() < 30) {
            if (this.jha.isEmpty()) {
                return;
            }
            int n2 = this.Ua();
            gua gua2 = (gua)this.jha.pollFirst();
            eak eak2 = (eak)this.MessageDelegator.a(7205, this.getGUID(), bvd.i(bvd.cEh, n2));
            eak2.KM = gua2.KM;
            eak2.FirstName = gua2.FirstName;
            eak2.LastName = gua2.LastName;
            this.MessageDelegator.d(eak2);
            this.jhb.put(gua2.KM, gua2);
        }
    }

    private final void a(ps ps2) {
        gua gua2 = (gua)this.jhb.remove(ps2.KM);
        if (gua2 == null) {
            dkh.c(5, "SFPersistenceWorkerRestoreAllCharacters", "handlePersistenceManagerRestoreCharacterResponse(): No Pending restore for " + ps2.KM);
            this.fm = false;
            assert (false);
        } else if (ps2.ml != null) {
            dkh.c(5, "SFPersistenceWorkerRestoreAllCharacters", "handlePersistenceManagerRestoreCharacterResponse(): Error restoring " + gua2.KM + " Name '" + gua2.FirstName + " " + gua2.LastName + "' on node " + ps2.cC().getNodeID() + ": " + ps2.ml);
            this.fm = false;
            kqx kqx2 = (kqx)this.c(new kqx());
            kqx2.a(false, true, "UPDATE restore_requests set State=2, Message='" + kda.qa(ps2.ml) + "', LastUpdate=NOW()" + " WHERE GameID=" + hip.bba + " AND WorldID=" + hip.bbb + " AND HistoricID=" + ps2.KM);
            this.jhe.add(kqx2);
            this.d(kqx2);
        } else {
            dkh.c(3, "SFPersistenceWorkerRestoreAllCharacters", "handlePersistenceManagerRestoreCharacterResponse(): Restored " + gua2.KM + " Name '" + gua2.FirstName + " " + gua2.LastName + "' with new character ID " + ps2.M);
            kqx kqx3 = (kqx)this.c(new kqx());
            kqx3.a(false, true, "UPDATE restore_requests set State=1, Message=null, LastUpdate=NOW() WHERE GameID=" + hip.bba + " AND WorldID=" + hip.bbb + " AND HistoricID=" + ps2.KM);
            this.jhe.add(kqx3);
            this.d(kqx3);
        }
        if (!this.jha.isEmpty()) {
            this.bJI();
        }
        this.bJJ();
    }

    private final void a(kqx kqx2) {
        if (kqx2.bTC()) {
            dkh.c(5, "SFPersistenceWorkerRestoreAllCharacters", "handleUpdateRestoreRequestsCompleted(): " + kqx2.bTD());
            this.fm = false;
        }
        this.jhe.remove(kqx2);
        this.b(kqx2);
        this.bJJ();
    }

    private void bJJ() {
        if (this.jha.isEmpty() && this.jhb.isEmpty() && this.jhe.isEmpty()) {
            this.pI(this.fm ? null : "One or more failed restores");
        }
    }

    private int Ua() {
        if (this.fFl.EI(this.jhc) == null) {
            this.jhc = this.fFl.bNV()[0].iIX.NodeID;
            return this.jhc;
        }
        int n2 = this.jhc++;
        return n2;
    }
}

