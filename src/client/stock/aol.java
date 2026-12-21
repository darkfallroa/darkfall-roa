// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.clientcontrol.persist.SFPersistenceWorkerType;
import spenefett.gamelogic.message.SFMessageBase;

public class aol
extends amn {
    private final int frl;
    private final int frm;
    private giq frn;
    private boolean fqd;
    private apf fro;
    private apg frp;
    private aph frq;
    private apk frr;
    private api frs;
    private anx frt;

    public aol(int n, int n2) {
        super(SFPersistenceWorkerType.GAMELOGIC_SERVER_SAVE_ALL);
        this.frl = n;
        this.frm = n2;
    }

    @Override
    public void initialize() {
        super.initialize();
        this.fro = (apf)this.aaj(new apf(this.frl));
        this.frp = (apg)this.aaj(new apg());
        this.frq = (aph)this.aaj(new aph());
        this.frr = (apk)this.aaj(new apk());
        this.frs = (api)this.aaj(new api());
        this.frt = (anx)this.aaj(new anx());
    }

    @Override
    public void cleanUp() {
        this.aai(this.fro);
        this.aai(this.frp);
        this.aai(this.frq);
        this.aai(this.frr);
        this.aai(this.frs);
        this.aai(this.frt);
        super.cleanUp();
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 7187: {
                this.aab((giq)sFMessageBase);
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
            this.fqd = true;
        }
        this.aaa(!bl, 0);
    }

    @Override
    protected void bmk() {
        this.frn = null;
        this.fqd = false;
    }

    @Override
    protected void bmj() {
    }

    private final void aab(giq giq2) {
        if (this.frn != null) {
            nhv.aav(5, "SFPersistenceWorkerGLSaveAll", "handlePersistenceManagerSaveAllPhaseRequest: Got phase request for " + String.valueOf((Object)giq2.lis()) + " before " + String.valueOf((Object)this.frn.lis()) + " completed");
            this.adx("Invalid request for " + String.valueOf((Object)giq2.lis()) + " while " + String.valueOf((Object)this.frn.lis()) + " is active");
            this.frn = giq2;
            this.aaa(false, 0);
            assert (false);
            return;
        }
        this.frn = giq2;
        switch (this.frn.lis()) {
            case SAVEALL_PHASE_INITIALIZE: {
                this.aaa(true, 0);
                break;
            }
            case SAVEALL_PHASE_PSO: {
                this.aaa(this.fro);
                break;
            }
            case SAVEALL_PHASE_CLAN: {
                this.aaa(this.frq);
                break;
            }
            case SAVEALL_PHASE_CITY: {
                this.aaa(this.frp);
                break;
            }
            case SAVEALL_PHASE_PLAYER_VILLAGE: {
                this.aaa(this.frr);
                break;
            }
            case SAVEALL_PHASE_FORTRESS: {
                this.aaa(this.frs);
                break;
            }
            case SAVEALL_PHASE_SPAWNABLE: {
                if (nju.cjmg) {
                    this.aaa(true, 0);
                    break;
                }
                this.aaa(this.frt);
                break;
            }
            case SAVEALL_PHASE_FINALIZE: {
                this.aaa(true, 0);
                this.adx(this.fqd ? "Deferred Error" : null);
                break;
            }
            default: {
                nhv.aav(5, "SFPersistenceWorkerGLSaveAll", "handlePersistenceManagerSaveAllPhaseRequest: Unhandled phase " + String.valueOf((Object)this.frn.lis()));
                this.aaa(false, 0);
                this.fqd = true;
                assert (false);
                break;
            }
        }
    }

    private final void aaa(boolean bl, int n) {
        if (this.frn == null) {
            nhv.aav(5, "SFPersistenceWorkerGLSaveAll", "sendPhaseCompleted: No CurrentPhaseRequestMessage");
            assert (false);
            return;
        }
        gir gir2 = (gir)this.MessageDelegator.aap(7188, this.frn.ess(), this.frn.aej());
        gir2.aac(this.frn.lis());
        gir2.agf = bl;
        gir2.ajeq = n;
        this.MessageDelegator.abc(gir2);
        this.frn = null;
    }
}

