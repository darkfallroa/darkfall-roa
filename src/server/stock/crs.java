// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Set;
import spenefett.gamelogic.framework.clientcontrol.persist.SFPersistenceWorkerType;
import spenefett.gamelogic.message.SFMessageBase;

public class crs
extends liu {
    private final int dXV;
    private final int dXW;
    private irs dXX;
    private avn dXY;
    private avn dXZ;
    private avn dYa;
    private erc dYb;
    private ceb dYc;
    private Set dYd = kvs.cgK();

    public crs(int n2, int n3) {
        super(SFPersistenceWorkerType.GAMELOGIC_SERVER_STARTUP);
        this.dXV = n2;
        this.dXW = n3;
    }

    @Override
    public void initialize() {
        super.initialize();
        this.dXX = (irs)this.c(new irs());
        this.dYc = (ceb)this.c(new ceb());
        this.dXY = (avn)this.c(new avn());
        this.dXZ = (avn)this.c(new avn());
        this.dYa = (avn)this.c(new avn());
    }

    @Override
    public void cleanUp() {
        this.b(this.dXX);
        this.b(this.dYc);
        this.b(this.dXY);
        this.b(this.dXZ);
        this.b(this.dYa);
        super.cleanUp();
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.caC()) {
            case 7177: {
                this.a((erc)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    @Override
    protected void a(jqk jqk2, boolean bl2) {
        if (jqk2 == this.dXX) {
            if (bl2) {
                dkh.c(5, "SFPersistenceWorkerGLStartup", "childWorkerCompleted: LoadAllPSOs failed");
                this.b(false, 0);
                return;
            }
            this.dYd = this.dXX.bIH();
            this.b(true, this.dYd.size());
        } else if (jqk2 == this.dYc) {
            this.b(!bl2, 0);
        } else if (jqk2 == this.dXY || jqk2 == this.dXZ || jqk2 == this.dYa) {
            if (this.dXY.bTA() || this.dXZ.bTA() || this.dYa.bTA()) {
                return;
            }
            boolean bl3 = this.dXY.bTC() || this.dXZ.bTC() || this.dYa.bTC();
            this.b(!bl3, 0);
        } else {
            dkh.c(5, "SFPersistenceWorkerGLStartup", "childWorkerCompleted: Unhandled worker " + jqk2);
            assert (false);
            return;
        }
    }

    @Override
    protected void x() {
    }

    @Override
    protected void y() {
    }

    private final void a(erc erc2) {
        if (this.dYb != null) {
            dkh.c(5, "SFPersistenceWorkerGLStartup", "handlePersistenceManagerStartupPhaseRequest: Got phase request for " + (Object)((Object)erc2.aHv()) + " before " + (Object)((Object)this.dYb.aHv()) + " completed");
            this.pI("Invalid request for " + (Object)((Object)erc2.aHv()) + " while " + (Object)((Object)this.dYb.aHv()) + " is active");
            this.dYb = erc2;
            this.b(false, 0);
            assert (false);
            return;
        }
        this.dYb = erc2;
        switch (this.dYb.aHv()) {
            case STARTUP_PHASE_INITIALIZE: {
                this.b(true, 0);
                break;
            }
            case STARTUP_PHASE_LOAD_ALL_PSO: {
                this.ajc();
                break;
            }
            case STARTUP_PHASE_LOAD_ALL_CLAN_CONQUESTS: {
                this.b(true, 0);
                break;
            }
            case STARTUP_PHASE_LOAD_SPAWNABLE: {
                this.ajd();
                break;
            }
            case STARTUP_PHASE_POST_INIT: {
                this.aje();
                break;
            }
            case STARTUP_PHASE_FINALIZE: {
                this.b(true, 0);
                this.pI(null);
                break;
            }
            default: {
                dkh.c(5, "SFPersistenceWorkerGLStartup", "handlePersistenceManagerStartupPhaseRequest: Unhandled phase " + (Object)((Object)this.dYb.aHv()));
                this.b(false, 0);
                assert (false);
                break;
            }
        }
    }

    private final void b(boolean bl2, int n2) {
        if (this.dYb == null) {
            dkh.c(5, "SFPersistenceWorkerGLStartup", "sendPhaseCompleted: No CurrentPhaseRequestMessage");
            assert (false);
            return;
        }
        kbf kbf2 = (kbf)this.MessageDelegator.a(7178, this.dYb.alC(), this.dYb.cC());
        kbf2.c(this.dYb.aHv());
        kbf2.fm = bl2;
        kbf2.jYl = n2;
        this.MessageDelegator.d(kbf2);
        this.dYb = null;
    }

    private final void ajc() {
        this.dXX.so(this.dXV);
        this.d(this.dXX);
    }

    private final void ajd() {
        this.dXY.gd(1);
        this.dXZ.gd(2);
        this.dYa.gd(3);
        this.d(this.dXY);
        this.d(this.dXZ);
        this.d(this.dYa);
    }

    private final void aje() {
        this.dYc.f(this.dYd);
        this.d(this.dYc);
    }

    public final void a(Set set, Set set2) {
        set.clear();
        set2.clear();
        int n2 = 50000 + this.dXV * 10000;
        int n3 = n2 + 10000;
        for (int i2 = n2; i2 < n3; ++i2) {
            if (this.dYd.contains(bvd.jH(i2))) {
                set.add(i2);
                continue;
            }
            set2.add(i2);
        }
    }
}

