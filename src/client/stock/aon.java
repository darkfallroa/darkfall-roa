// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Set;
import spenefett.gamelogic.framework.clientcontrol.persist.SFPersistenceWorkerType;
import spenefett.gamelogic.message.SFMessageBase;

public class aon
extends amn {
    private final int frw;
    private final int frx;
    private aoz fry;
    private anv frz;
    private anv fsa;
    private anv fsb;
    private gje fsc;
    private apv fsd;
    private rek cmcn;
    private Set fse = ner.rzu();

    public aon(int n, int n2) {
        super(SFPersistenceWorkerType.GAMELOGIC_SERVER_STARTUP);
        this.frw = n;
        this.frx = n2;
    }

    @Override
    public void initialize() {
        super.initialize();
        this.fry = (aoz)this.aaj(new aoz());
        this.fsd = (apv)this.aaj(new apv());
        this.cmcn = (rek)this.aaj(new rek());
        this.frz = (anv)this.aaj(new anv());
        this.fsa = (anv)this.aaj(new anv());
        this.fsb = (anv)this.aaj(new anv());
    }

    @Override
    public void cleanUp() {
        this.aai(this.fry);
        this.aai(this.fsd);
        this.aai(this.cmcn);
        this.aai(this.frz);
        this.aai(this.fsa);
        this.aai(this.fsb);
        super.cleanUp();
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 7177: {
                this.aab((gje)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    @Override
    protected void aaa(amt amt2, boolean bl) {
        if (amt2 == this.fry) {
            if (bl) {
                nhv.aav(5, "SFPersistenceWorkerGLStartup", "childWorkerCompleted: LoadAllPSOs failed");
                this.aab(false, 0);
                return;
            }
            this.fse = this.fry.brv();
            this.aab(true, this.fse.size());
        } else if (amt2 == this.fsd || amt2 == this.cmcn) {
            if (this.fsd.bmc() || this.cmcn.bmc()) {
                return;
            }
            boolean bl2 = this.fsd.bme() || this.cmcn.bme();
            this.aab(!bl2, 0);
        } else if (amt2 == this.frz || amt2 == this.fsa || amt2 == this.fsb) {
            if (this.frz.bmc() || this.fsa.bmc() || this.fsb.bmc()) {
                return;
            }
            boolean bl3 = this.frz.bme() || this.fsa.bme() || this.fsb.bme();
            this.aab(!bl3, 0);
        } else {
            nhv.aav(5, "SFPersistenceWorkerGLStartup", "childWorkerCompleted: Unhandled worker " + String.valueOf(amt2));
            assert (false);
            return;
        }
    }

    @Override
    protected void bmk() {
    }

    @Override
    protected void bmj() {
    }

    private final void aab(gje gje2) {
        if (this.fsc != null) {
            nhv.aav(5, "SFPersistenceWorkerGLStartup", "handlePersistenceManagerStartupPhaseRequest: Got phase request for " + String.valueOf((Object)gje2.lit()) + " before " + String.valueOf((Object)this.fsc.lit()) + " completed");
            this.adx("Invalid request for " + String.valueOf((Object)gje2.lit()) + " while " + String.valueOf((Object)this.fsc.lit()) + " is active");
            this.fsc = gje2;
            this.aab(false, 0);
            assert (false);
            return;
        }
        this.fsc = gje2;
        switch (this.fsc.lit()) {
            case STARTUP_PHASE_INITIALIZE: {
                this.aab(true, 0);
                break;
            }
            case STARTUP_PHASE_LOAD_ALL_PSO: {
                this.brg();
                break;
            }
            case STARTUP_PHASE_LOAD_ALL_CLAN_CONQUESTS: {
                this.aab(true, 0);
                break;
            }
            case STARTUP_PHASE_LOAD_SPAWNABLE: {
                this.brh();
                break;
            }
            case STARTUP_PHASE_POST_INIT: {
                this.bri();
                break;
            }
            case STARTUP_PHASE_FINALIZE: {
                this.aab(true, 0);
                this.adx(null);
                break;
            }
            default: {
                nhv.aav(5, "SFPersistenceWorkerGLStartup", "handlePersistenceManagerStartupPhaseRequest: Unhandled phase " + String.valueOf((Object)this.fsc.lit()));
                this.aab(false, 0);
                assert (false);
                break;
            }
        }
    }

    private final void aab(boolean bl, int n) {
        if (this.fsc == null) {
            nhv.aav(5, "SFPersistenceWorkerGLStartup", "sendPhaseCompleted: No CurrentPhaseRequestMessage");
            assert (false);
            return;
        }
        gjf gjf2 = (gjf)this.MessageDelegator.aap(7178, this.fsc.ess(), this.fsc.aej());
        gjf2.aac(this.fsc.lit());
        gjf2.agf = bl;
        gjf2.ajfb = n;
        this.MessageDelegator.abc(gjf2);
        this.fsc = null;
    }

    private final void brg() {
        this.fry.ajc(this.frw);
        this.aaa(this.fry);
    }

    private final void brh() {
        if (nju.cjmg) {
            nhv.aav(3, "SFPersistenceWorkerGLStartup", "startPhaseLoadSpawnable: Instance node - spawnables are not loaded here.");
            this.aab(true, 0);
            return;
        }
        this.frz.aiz(1);
        this.fsa.aiz(2);
        this.fsb.aiz(3);
        this.aaa(this.frz);
        this.aaa(this.fsa);
        this.aaa(this.fsb);
    }

    public final void wmb() {
        if (this.cmcn != null) {
            this.cmcn.wmc();
        }
    }

    private final void bri() {
        this.fsd.aao(this.fse);
        this.aaa(this.fsd);
        this.cmcn.ajc(this.frw);
        this.aaa(this.cmcn);
    }

    public final void aaa(Set set2, Set set3) {
        set2.clear();
        set3.clear();
        int n = 50000 + this.frw * 10000;
        int n2 = n + 10000;
        for (int i = n; i < n2; ++i) {
            if (this.fse.contains(net.dwn(i))) {
                set2.add(i);
                continue;
            }
            set3.add(i);
        }
    }
}

