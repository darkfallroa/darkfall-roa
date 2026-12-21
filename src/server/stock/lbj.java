// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.clientcontrol.persist.SFPersistenceWorkerType;
import spenefett.gamelogic.message.SFMessageBase;

public class lbj
extends liu {
    private final int dXV;
    private final int dXW;
    private ktj kUe;
    private boolean jzI;
    private iol kUf;
    private lvk kUg;
    private kvw kUh;
    private efd kUi;
    private abx kUj;
    private iot kUk;

    public lbj(int n2, int n3) {
        super(SFPersistenceWorkerType.GAMELOGIC_SERVER_SAVE_ALL);
        this.dXV = n2;
        this.dXW = n3;
    }

    @Override
    public void initialize() {
        super.initialize();
        this.kUf = (iol)this.c(new iol(this.dXV));
        this.kUg = (lvk)this.c(new lvk());
        this.kUh = (kvw)this.c(new kvw());
        this.kUi = (efd)this.c(new efd());
        this.kUj = (abx)this.c(new abx());
        this.kUk = (iot)this.c(new iot());
    }

    @Override
    public void cleanUp() {
        this.b(this.kUf);
        this.b(this.kUg);
        this.b(this.kUh);
        this.b(this.kUi);
        this.b(this.kUj);
        this.b(this.kUk);
        super.cleanUp();
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.caC()) {
            case 7187: {
                this.a((ktj)sFMessageBase);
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
            this.jzI = true;
        }
        this.b(!bl2, 0);
    }

    @Override
    protected void x() {
        this.kUe = null;
        this.jzI = false;
    }

    @Override
    protected void y() {
    }

    private final void a(ktj ktj2) {
        if (this.kUe != null) {
            dkh.c(5, "SFPersistenceWorkerGLSaveAll", "handlePersistenceManagerSaveAllPhaseRequest: Got phase request for " + (Object)((Object)ktj2.aNi()) + " before " + (Object)((Object)this.kUe.aNi()) + " completed");
            this.pI("Invalid request for " + (Object)((Object)ktj2.aNi()) + " while " + (Object)((Object)this.kUe.aNi()) + " is active");
            this.kUe = ktj2;
            this.b(false, 0);
            assert (false);
            return;
        }
        this.kUe = ktj2;
        switch (this.kUe.aNi()) {
            case SAVEALL_PHASE_INITIALIZE: {
                this.b(true, 0);
                break;
            }
            case SAVEALL_PHASE_PSO: {
                this.d(this.kUf);
                break;
            }
            case SAVEALL_PHASE_CLAN: {
                this.d(this.kUh);
                break;
            }
            case SAVEALL_PHASE_CITY: {
                this.d(this.kUg);
                break;
            }
            case SAVEALL_PHASE_PLAYER_VILLAGE: {
                this.d(this.kUi);
                break;
            }
            case SAVEALL_PHASE_FORTRESS: {
                this.d(this.kUj);
                break;
            }
            case SAVEALL_PHASE_SPAWNABLE: {
                this.d(this.kUk);
                break;
            }
            case SAVEALL_PHASE_FINALIZE: {
                this.b(true, 0);
                this.pI(this.jzI ? "Deferred Error" : null);
                break;
            }
            default: {
                dkh.c(5, "SFPersistenceWorkerGLSaveAll", "handlePersistenceManagerSaveAllPhaseRequest: Unhandled phase " + (Object)((Object)this.kUe.aNi()));
                this.b(false, 0);
                this.jzI = true;
                assert (false);
                break;
            }
        }
    }

    private final void b(boolean bl2, int n2) {
        if (this.kUe == null) {
            dkh.c(5, "SFPersistenceWorkerGLSaveAll", "sendPhaseCompleted: No CurrentPhaseRequestMessage");
            assert (false);
            return;
        }
        fde fde2 = (fde)this.MessageDelegator.a(7188, this.kUe.alC(), this.kUe.cC());
        fde2.a(this.kUe.aNi());
        fde2.fm = bl2;
        fde2.fXn = n2;
        this.MessageDelegator.d(fde2);
        this.kUe = null;
    }
}

