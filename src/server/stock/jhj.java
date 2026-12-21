// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Set;
import spenefett.gamelogic.framework.clientcontrol.persist.SFPersistenceSaveAllPhase;
import spenefett.gamelogic.framework.clientcontrol.persist.SFPersistenceWorkerType;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;

public class jhj
extends liu {
    private final ibt[] gu;
    private Set gw = null;
    private Set gx = null;
    private SFPersistenceSaveAllPhase jzG = null;
    private ju jzH;
    private boolean jzI;

    public jhj(ibt[] ibtArray) {
        super(SFPersistenceWorkerType.GAMELOGIC_DISTRIBUTOR_SAVE_ALL);
        this.gu = ibtArray;
    }

    @Override
    public void initialize() {
        super.initialize();
        this.jzH = (ju)this.c(new ju());
    }

    @Override
    public void cleanUp() {
        this.b(this.jzH);
        super.cleanUp();
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.caC()) {
            case 7188: {
                this.a((fde)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    @Override
    protected void a(jqk jqk2, boolean bl2) {
        if (bl2) {
            this.pI("Child Error");
            return;
        }
        if (jqk2 != this.jzH) {
            dkh.c(5, "SFPersistenceWorkerGLDSaveAll", "childWorkerCompleted: Unhandled worker " + jqk2);
            this.pI("Internal error");
            assert (false);
            return;
        }
        this.cA();
        this.cz();
    }

    @Override
    protected void x() {
        this.jzG = null;
        this.gw = kvs.cgK();
        this.gx = kvs.cgK();
        this.jzI = false;
    }

    @Override
    protected void y() {
        this.b(SFPersistenceSaveAllPhase.SAVEALL_PHASE_INITIALIZE);
    }

    @Override
    public String toString() {
        String string = super.toString();
        if (this.jzG == null) {
            string = string + " Phase null";
        } else {
            string = string + " Phase " + (Object)((Object)this.jzG) + " PendingNodes ";
            if (this.gw != null && !this.gw.isEmpty()) {
                boolean bl2 = true;
                for (Integer n2 : this.gw) {
                    if (!bl2) {
                        string = string + ",";
                    }
                    bl2 = false;
                    string = string + n2;
                }
            } else {
                string = string + " none";
            }
        }
        return string;
    }

    private final void b(SFPersistenceSaveAllPhase sFPersistenceSaveAllPhase) {
        assert (this.jzG == null);
        assert (this.bTA());
        this.gx.clear();
        assert (this.gw.isEmpty());
        this.jzG = sFPersistenceSaveAllPhase;
        switch (this.jzG) {
            case SAVEALL_PHASE_INITIALIZE: 
            case SAVEALL_PHASE_PSO: 
            case SAVEALL_PHASE_CLAN: 
            case SAVEALL_PHASE_CITY: 
            case SAVEALL_PHASE_PLAYER_VILLAGE: 
            case SAVEALL_PHASE_FORTRESS: 
            case SAVEALL_PHASE_SPAWNABLE: 
            case SAVEALL_PHASE_FINALIZE: {
                this.c(this.jzG);
                break;
            }
            case SAVEALL_PHASE_GLOBALLOOT: {
                this.bPT();
                break;
            }
            default: {
                dkh.c(5, "SFPersistenceWorkerGLDSaveAll", "startPhase: Unhandled phase " + (Object)((Object)this.jzG));
                assert (false);
                break;
            }
        }
    }

    private void bPT() {
        this.d(this.jzH);
    }

    private final void c(SFPersistenceSaveAllPhase sFPersistenceSaveAllPhase) {
        for (ibt ibt2 : this.gu) {
            ktj ktj2 = (ktj)this.MessageDelegator.a(7187, this.GUID, new SFGUID(ibt2.iIX.NodeID, bvd.cEh.getObjectSpaceGUID(), bvd.cEh.getObjectGUID()));
            ktj2.a(this.jzG);
            this.MessageDelegator.d(ktj2);
            this.gw.add(ibt2.iIX.NodeID);
        }
    }

    private final void a(fde fde2) {
        if (!this.bTA()) {
            dkh.c(5, "SFPersistenceWorkerGLDSaveAll", "handlePersistenceManagerSaveAllPhaseResponse: Got response while not loading: " + fde2);
            assert (false);
            return;
        }
        if (fde2.aNi() != this.jzG) {
            dkh.c(5, "SFPersistenceWorkerGLDSaveAll", "handlePersistenceManagerSaveAllPhaseResponse: Got response for incorrect phase: " + fde2 + " - My phase is " + (Object)((Object)this.jzG));
            assert (false);
            return;
        }
        if (!this.gw.remove(fde2.cC().getNodeID())) {
            dkh.c(5, "SFPersistenceWorkerGLDSaveAll", "handlePersistenceManagerSaveAllPhaseResponse: Got response from unexpected node: " + fde2);
            assert (false);
            return;
        }
        if (!fde2.fm) {
            dkh.c(5, "SFPersistenceWorkerGLDSaveAll", "handlePersistenceManagerSaveAllPhaseResponse: Node " + fde2.cC().getNodeID() + " failed phase " + (Object)((Object)fde2.aNi()));
            this.gx.add(fde2.cC().getNodeID());
        } else {
            this.d(fde2.cC().getNodeID(), fde2.fXn);
        }
        if (!this.gw.isEmpty()) {
            return;
        }
        if (!this.gx.isEmpty()) {
            dkh.c(5, "SFPersistenceWorkerGLDSaveAll", "handlePersistenceManagerSaveAllPhaseResponse: Phase " + (Object)((Object)this.jzG) + " failed.");
            String string = "";
            for (Integer n2 : this.gx) {
                if (string.isEmpty()) {
                    string = string + n2;
                    continue;
                }
                string = string + ", " + n2;
            }
            dkh.c(5, "SFPersistenceWorkerGLDSaveAll", "handlePersistenceManagerSaveAllPhaseResponse: The following nodes reported an error: " + string);
            this.jzI = true;
        }
        this.cA();
        this.cz();
    }

    private final void cz() {
        int n2 = this.jzG.ordinal() + 1;
        this.jzG = null;
        if (n2 >= SFPersistenceSaveAllPhase.VALUES.length) {
            if (this.jzI) {
                dkh.c(5, "SFPersistenceWorkerGLDSaveAll", "startNextPhase: Save All failed");
                this.pI("ERROR SAVING");
            } else {
                dkh.c(3, "SFPersistenceWorkerGLDSaveAll", "startNextPhase: Save All completed");
                this.pI(null);
            }
        } else {
            this.b(SFPersistenceSaveAllPhase.VALUES[n2]);
        }
    }

    private final void d(int n2, int n3) {
        int n4 = this.J(n2);
        switch (this.jzG) {
            default: 
        }
    }

    private final int J(int n2) {
        for (int i2 = 0; i2 < this.gu.length; ++i2) {
            if (this.gu[i2].iIX.NodeID != n2) continue;
            return i2;
        }
        assert (false);
        return -1;
    }

    private final void cA() {
    }
}

