// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Set;
import spenefett.gamelogic.framework.clientcontrol.persist.SFPersistenceSaveAllPhase;
import spenefett.gamelogic.framework.clientcontrol.persist.SFPersistenceWorkerType;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;

public class aoe
extends amn {
    private final amx[] fpx;
    private Set fpy = null;
    private Set fpz = null;
    private SFPersistenceSaveAllPhase fqa = null;
    private apl fqb;
    private apj fqc;
    private boolean fqd;

    public aoe(amx[] amxArray) {
        super(SFPersistenceWorkerType.GAMELOGIC_DISTRIBUTOR_SAVE_ALL);
        this.fpx = amxArray;
    }

    @Override
    public void initialize() {
        super.initialize();
        this.fqb = (apl)this.aaj(new apl());
        this.fqc = (apj)this.aaj(new apj());
    }

    @Override
    public void cleanUp() {
        this.aai(this.fqb);
        this.aai(this.fqc);
        super.cleanUp();
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 7188: {
                this.aaa((gir)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    @Override
    protected void aaa(amt amt2, boolean bl) {
        if (bl) {
            this.adx("Child Error");
            return;
        }
        if (amt2 != this.fqb && amt2 != this.fqc) {
            nhv.aav(5, "SFPersistenceWorkerGLDSaveAll", "childWorkerCompleted: Unhandled worker " + String.valueOf(amt2));
            this.adx("Internal error");
            assert (false);
            return;
        }
        this.bqq();
        this.bqp();
    }

    @Override
    protected void bmk() {
        this.fqa = null;
        this.fpy = ner.rzu();
        this.fpz = ner.rzu();
        this.fqd = false;
    }

    @Override
    protected void bmj() {
        this.aaa(SFPersistenceSaveAllPhase.SAVEALL_PHASE_INITIALIZE);
    }

    @Override
    public String toString() {
        Object object = super.toString();
        if (this.fqa == null) {
            object = (String)object + " Phase null";
        } else {
            object = (String)object + " Phase " + String.valueOf((Object)this.fqa) + " PendingNodes ";
            if (this.fpy != null && !this.fpy.isEmpty()) {
                boolean bl = true;
                for (Integer n : this.fpy) {
                    if (!bl) {
                        object = (String)object + ",";
                    }
                    bl = false;
                    object = (String)object + n;
                }
            } else {
                object = (String)object + " none";
            }
        }
        return object;
    }

    private final void aaa(SFPersistenceSaveAllPhase sFPersistenceSaveAllPhase) {
        assert (this.fqa == null);
        assert (this.bmc());
        this.fpz.clear();
        assert (this.fpy.isEmpty());
        this.fqa = sFPersistenceSaveAllPhase;
        switch (this.fqa) {
            case SAVEALL_PHASE_INITIALIZE: 
            case SAVEALL_PHASE_PSO: 
            case SAVEALL_PHASE_CLAN: 
            case SAVEALL_PHASE_CITY: 
            case SAVEALL_PHASE_PLAYER_VILLAGE: 
            case SAVEALL_PHASE_FORTRESS: 
            case SAVEALL_PHASE_SPAWNABLE: 
            case SAVEALL_PHASE_FINALIZE: {
                this.aab(this.fqa);
                break;
            }
            case SAVEALL_PHASE_GLOBALLOOT: {
                this.bqn();
                break;
            }
            case SAVEALL_PHASE_OBELISKS: {
                this.bqo();
                break;
            }
            default: {
                nhv.aav(5, "SFPersistenceWorkerGLDSaveAll", "startPhase: Unhandled phase " + String.valueOf((Object)this.fqa));
                assert (false);
                break;
            }
        }
    }

    private void bqn() {
        this.aaa(this.fqb);
    }

    private void bqo() {
        this.aaa(this.fqc);
    }

    private final void aab(SFPersistenceSaveAllPhase sFPersistenceSaveAllPhase) {
        for (amx amx2 : this.fpx) {
            giq giq2 = (giq)this.MessageDelegator.aap(7187, this.GUID, new SFGUID(amx2.fgj.NodeID, net.tzr.getObjectSpaceGUID(), net.tzr.getObjectGUID()));
            giq2.aac(this.fqa);
            this.MessageDelegator.abc(giq2);
            this.fpy.add(amx2.fgj.NodeID);
        }
    }

    private final void aaa(gir gir2) {
        if (!this.bmc()) {
            nhv.aav(5, "SFPersistenceWorkerGLDSaveAll", "handlePersistenceManagerSaveAllPhaseResponse: Got response while not loading: " + String.valueOf(gir2));
            assert (false);
            return;
        }
        if (gir2.lis() != this.fqa) {
            nhv.aav(5, "SFPersistenceWorkerGLDSaveAll", "handlePersistenceManagerSaveAllPhaseResponse: Got response for incorrect phase: " + String.valueOf(gir2) + " - My phase is " + String.valueOf((Object)this.fqa));
            assert (false);
            return;
        }
        if (!this.fpy.remove(gir2.aej().getNodeID())) {
            nhv.aav(5, "SFPersistenceWorkerGLDSaveAll", "handlePersistenceManagerSaveAllPhaseResponse: Got response from unexpected node: " + String.valueOf(gir2));
            assert (false);
            return;
        }
        if (!gir2.agf) {
            nhv.aav(5, "SFPersistenceWorkerGLDSaveAll", "handlePersistenceManagerSaveAllPhaseResponse: Node " + gir2.aej().getNodeID() + " failed phase " + String.valueOf((Object)gir2.lis()));
            this.fpz.add(gir2.aej().getNodeID());
        } else {
            this.aax(gir2.aej().getNodeID(), gir2.ajeq);
        }
        if (!this.fpy.isEmpty()) {
            return;
        }
        if (!this.fpz.isEmpty()) {
            nhv.aav(5, "SFPersistenceWorkerGLDSaveAll", "handlePersistenceManagerSaveAllPhaseResponse: Phase " + String.valueOf((Object)this.fqa) + " failed.");
            Object object = "";
            for (Integer n : this.fpz) {
                if (((String)object).isEmpty()) {
                    object = (String)object + n;
                    continue;
                }
                object = (String)object + ", " + n;
            }
            nhv.aav(5, "SFPersistenceWorkerGLDSaveAll", "handlePersistenceManagerSaveAllPhaseResponse: The following nodes reported an error: " + (String)object);
            this.fqd = true;
        }
        this.bqq();
        this.bqp();
    }

    private final void bqp() {
        int n = this.fqa.ordinal() + 1;
        this.fqa = null;
        if (n >= SFPersistenceSaveAllPhase.VALUES.length) {
            if (this.fqd) {
                nhv.aav(5, "SFPersistenceWorkerGLDSaveAll", "startNextPhase: Save All failed");
                this.adx("ERROR SAVING");
            } else {
                nhv.aav(3, "SFPersistenceWorkerGLDSaveAll", "startNextPhase: Save All completed");
                this.adx(null);
            }
        } else {
            this.aaa(SFPersistenceSaveAllPhase.VALUES[n]);
        }
    }

    private final void aax(int n, int n2) {
        int n3 = this.aja(n);
        switch (this.fqa) {
            default: 
        }
    }

    private final int aja(int n) {
        for (int i = 0; i < this.fpx.length; ++i) {
            if (this.fpx[i].fgj.NodeID != n) continue;
            return i;
        }
        assert (false);
        return -1;
    }

    private final void bqq() {
    }
}

