// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.LinkedList;
import java.util.Map;
import java.util.Set;
import spenefett.gamelogic.framework.clientcontrol.persist.SFPersistenceWorkerType;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFDarkfallConfig;

public class apc
extends amn {
    private amo dji;
    private LinkedList ftw;
    private Map ftx;
    private boolean agf;
    private int fty = 0;
    private aqh ftz;
    private Set fua = ner.rzl();

    public apc() {
        super(SFPersistenceWorkerType.RESTORE_ALL_CHARACTERS);
    }

    @Override
    public void initialize() {
        super.initialize();
        this.dji = (amo)this.bmh();
        this.ftz = (aqh)this.aaj(new aqh());
    }

    @Override
    public void cleanUp() {
        this.aai(this.ftz);
        super.cleanUp();
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 7206: {
                this.aaa((gip)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    @Override
    protected void aaa(amt amt2, boolean bl) {
        if (amt2 == this.ftz) {
            if (bl) {
                this.adx("Error scanning restore_requests: " + amt2.bmf());
                return;
            }
            this.bry();
        } else {
            this.aaa((aqh)amt2);
        }
    }

    @Override
    protected void bmk() {
        this.ftw = null;
        this.ftx = null;
        this.agf = true;
    }

    @Override
    protected void bmj() {
        this.ftz.aaa(false, false, "SELECT HistoricID, FirstName, LastName FROM restore_requests WHERE GameID=" + SFDarkfallConfig.abkw + " AND WorldID=" + SFDarkfallConfig.abkx + " AND State=0 ORDER BY LastUpdate  LIMIT " + amr.fco);
        this.aaa((amt)this.ftz);
        this.fty = this.dji.ble();
    }

    private final void bry() {
        noo noo2 = this.ftz.bta();
        if (noo2.lrj() > 0) {
            this.adx("Error code " + this.ftz.bta().lrj() + " from restore_requests query");
            return;
        }
        if (noo2.sql().length == 0) {
            this.adx(null);
            return;
        }
        this.ftw = ner.rzo();
        this.ftx = ner.rzt();
        for (int i = 0; i < noo2.sql().length; ++i) {
            apd apd2 = new apd();
            apd2.fjt = ((nom)noo2.sql()[i].sqn()[0]).getValue();
            apd2.FirstName = ((noq)noo2.sql()[i].sqn()[1]).exk();
            apd2.LastName = ((noq)noo2.sql()[i].sqn()[2]).exk();
            this.ftw.add(apd2);
        }
        if (this.ftw.isEmpty()) {
            this.adx(null);
            return;
        }
        this.brz();
    }

    private final void brz() {
        while (this.ftx.size() < 30) {
            if (this.ftw.isEmpty()) {
                return;
            }
            int n = this.bsb();
            apd apd2 = (apd)this.ftw.pollFirst();
            gio gio2 = (gio)this.MessageDelegator.aap(7205, this.getGUID(), net.acu(net.tzr, n));
            gio2.fjt = apd2.fjt;
            gio2.FirstName = apd2.FirstName;
            gio2.LastName = apd2.LastName;
            this.MessageDelegator.abc(gio2);
            this.ftx.put(apd2.fjt, apd2);
        }
    }

    private final void aaa(gip gip2) {
        apd apd2 = (apd)this.ftx.remove(gip2.fjt);
        if (apd2 == null) {
            nhv.aav(5, "SFPersistenceWorkerRestoreAllCharacters", "handlePersistenceManagerRestoreCharacterResponse(): No Pending restore for " + gip2.fjt);
            this.agf = false;
            assert (false);
        } else if (gip2.fte != null) {
            nhv.aav(5, "SFPersistenceWorkerRestoreAllCharacters", "handlePersistenceManagerRestoreCharacterResponse(): Error restoring " + apd2.fjt + " Name '" + apd2.FirstName + " " + apd2.LastName + "' on node " + gip2.aej().getNodeID() + ": " + gip2.fte);
            this.agf = false;
            aqh aqh2 = (aqh)this.aaj(new aqh());
            aqh2.aaa(false, true, "UPDATE restore_requests set State=2, Message='" + and.aee(gip2.fte) + "', LastUpdate=NOW() WHERE GameID=" + SFDarkfallConfig.abkw + " AND WorldID=" + SFDarkfallConfig.abkx + " AND HistoricID=" + gip2.fjt);
            this.fua.add(aqh2);
            this.aaa((amt)aqh2);
        } else {
            nhv.aav(3, "SFPersistenceWorkerRestoreAllCharacters", "handlePersistenceManagerRestoreCharacterResponse(): Restored " + apd2.fjt + " Name '" + apd2.FirstName + " " + apd2.LastName + "' with new character ID " + gip2.dfe);
            aqh aqh3 = (aqh)this.aaj(new aqh());
            aqh3.aaa(false, true, "UPDATE restore_requests set State=1, Message=null, LastUpdate=NOW() WHERE GameID=" + SFDarkfallConfig.abkw + " AND WorldID=" + SFDarkfallConfig.abkx + " AND HistoricID=" + gip2.fjt);
            this.fua.add(aqh3);
            this.aaa((amt)aqh3);
        }
        if (!this.ftw.isEmpty()) {
            this.brz();
        }
        this.bsa();
    }

    private final void aaa(aqh aqh2) {
        if (aqh2.bme()) {
            nhv.aav(5, "SFPersistenceWorkerRestoreAllCharacters", "handleUpdateRestoreRequestsCompleted(): " + aqh2.bmf());
            this.agf = false;
        }
        this.fua.remove(aqh2);
        this.aai(aqh2);
        this.bsa();
    }

    private void bsa() {
        if (this.ftw.isEmpty() && this.ftx.isEmpty() && this.fua.isEmpty()) {
            this.adx(this.agf ? null : "One or more failed restores");
        }
    }

    private int bsb() {
        if (this.dji.ais(this.fty) == null) {
            this.fty = this.dji.blo()[0].fgj.NodeID;
            return this.fty;
        }
        int n = this.fty++;
        return n;
    }
}

