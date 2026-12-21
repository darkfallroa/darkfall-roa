// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Set;
import spenefett.gamelogic.framework.clientcontrol.persist.SFPersistenceStartupPhase;
import spenefett.gamelogic.framework.clientcontrol.persist.SFPersistenceStorableCategory;
import spenefett.gamelogic.framework.clientcontrol.persist.SFPersistenceWorkerType;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;

public class dz
extends liu {
    private ibt[] gu;
    private final jao gv;
    private Set gw = kvs.cgK();
    private Set gx = kvs.cgK();
    private SFPersistenceStartupPhase gy = null;
    private gyx gz;
    private lqz gA;
    private ksy gB;
    private al gC;
    private dwj gD;
    private kfy gE;
    private xu gF;
    private hfp gG;

    public dz(ibt[] ibtArray, jao jao2) {
        super(SFPersistenceWorkerType.GAMELOGIC_DISTRIBUTOR_STARTUP);
        this.gu = ibtArray;
        this.gv = jao2;
    }

    @Override
    public void initialize() {
        super.initialize();
        this.gz = (gyx)this.c(new gyx());
        this.gA = (lqz)this.c(new lqz());
        this.gB = (ksy)this.c(new ksy(this.gu));
        this.gC = (al)this.c(new al());
        this.gD = (dwj)this.c(new dwj(this.gu));
        this.gE = (kfy)this.c(new kfy());
        this.gF = (xu)this.c(new xu(this.gu));
        this.gG = (hfp)this.c(new hfp());
    }

    @Override
    public void cleanUp() {
        this.b(this.gz);
        this.b(this.gA);
        this.b(this.gB);
        this.b(this.gC);
        this.b(this.gD);
        this.b(this.gE);
        this.b(this.gF);
        this.b(this.gG);
        super.cleanUp();
    }

    @Override
    protected void a(jqk jqk2, boolean bl2) {
        if (bl2) {
            this.pI("Child Error");
        } else if (jqk2 == this.gG) {
            this.gv.a(this.gG.p(), this.gG.aLJ());
            SFPersistenceStorableCategory sFPersistenceStorableCategory = null;
            for (int i2 = 0; i2 < kit.ktM.length; ++i2) {
                if (this.gG.p() != kit.ktM[i2] || i2 + 1 >= kit.ktM.length) continue;
                sFPersistenceStorableCategory = kit.ktM[i2 + 1];
                break;
            }
            if (sFPersistenceStorableCategory == null) {
                this.cA();
                this.cz();
            } else {
                this.gG.a(sFPersistenceStorableCategory);
                this.d(this.gG);
            }
        } else if (jqk2 == this.gz) {
            this.cA();
            this.cz();
        } else if (jqk2 == this.gA) {
            this.cA();
            this.cz();
        } else if (jqk2 == this.gB) {
            this.cA();
            this.cz();
        } else if (jqk2 == this.gC) {
            this.cA();
            this.cz();
        } else if (jqk2 == this.gD) {
            this.cA();
            this.cz();
        } else if (jqk2 == this.gE) {
            this.cA();
            this.cz();
        } else if (jqk2 == this.gF) {
            this.cA();
            this.cz();
        } else {
            dkh.c(5, "SFPersistenceWorkerGLDStartup", "childWorkerCompleted: Unhandled worker " + jqk2);
            this.pI("Child Error");
        }
    }

    @Override
    public String toString() {
        String string = super.toString() + " Phase " + (Object)((Object)this.gy);
        if (!this.gw.isEmpty()) {
            boolean bl2 = true;
            for (Integer n2 : this.gw) {
                if (bl2) {
                    bl2 = false;
                    string = string + " Waiting for node " + n2;
                    continue;
                }
                string = string + ", " + n2;
            }
        }
        return string;
    }

    @Override
    protected void x() {
    }

    @Override
    protected void y() {
        this.a(SFPersistenceStartupPhase.STARTUP_PHASE_INITIALIZE);
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.caC()) {
            case 7178: {
                this.a((kbf)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    private final void a(SFPersistenceStartupPhase sFPersistenceStartupPhase) {
        assert (this.gy == null);
        assert (this.bTA());
        assert (this.gw.isEmpty());
        this.gy = sFPersistenceStartupPhase;
        switch (this.gy) {
            case STARTUP_PHASE_INITIALIZE: {
                this.b(this.gy);
                break;
            }
            case STARTUP_PHASE_RETRIEVE_GUID_RANGES_GLD: {
                this.cy();
                break;
            }
            case STARTUP_PHASE_LOAD_ALL_PSO: {
                this.b(this.gy);
                break;
            }
            case STARTUP_PHASE_LOAD_ALL_CLANS: {
                this.gz.m(this.gv.e(SFPersistenceStorableCategory.CLAN));
                this.d(this.gz);
                break;
            }
            case STARTUP_PHASE_LOAD_ALL_CLAN_COMPONENTS: {
                this.gA.r(this.gv.e(SFPersistenceStorableCategory.CLAN_COMPONENT));
                this.d(this.gA);
                break;
            }
            case STARTUP_PHASE_LOAD_ALL_CITIES: {
                this.gB.p(this.gv.e(SFPersistenceStorableCategory.CITY));
                this.d(this.gB);
                break;
            }
            case STARTUP_PHASE_LOAD_ALL_CLAN_CONQUESTS: {
                this.gC.a(this.gv.e(SFPersistenceStorableCategory.CLAN_CONQUEST));
                this.d(this.gC);
                break;
            }
            case STARTUP_PHASE_LOAD_LOCALSTORAGE: {
                this.gE.o(this.gv.e(SFPersistenceStorableCategory.LOCAL_STORAGE));
                this.d(this.gE);
                break;
            }
            case STARTUP_PHASE_LOAD_VILLAGES: {
                this.gD.g(this.gv.e(SFPersistenceStorableCategory.PLAYER_VILLAGE));
                this.d(this.gD);
                break;
            }
            case STARTUP_PHASE_LOAD_FORTRESS: {
                this.gF.b(this.gv.e(SFPersistenceStorableCategory.FORTRESS));
                this.d(this.gF);
                break;
            }
            case STARTUP_PHASE_LOAD_SPAWNABLE: {
                this.b(this.gy);
                break;
            }
            case STARTUP_PHASE_POST_INIT: {
                this.b(this.gy);
                break;
            }
            case STARTUP_PHASE_FINALIZE: {
                this.b(this.gy);
                break;
            }
            default: {
                dkh.c(5, "SFPersistenceWorkerGLDStartup", "startPhase: Unhandled phase " + (Object)((Object)this.gy));
                assert (false);
                break;
            }
        }
    }

    private final void b(SFPersistenceStartupPhase sFPersistenceStartupPhase) {
        for (ibt ibt2 : this.gu) {
            erc erc2 = (erc)this.MessageDelegator.a(7177, this.GUID, new SFGUID(ibt2.iIX.NodeID, bvd.cEh.getObjectSpaceGUID(), bvd.cEh.getObjectGUID()));
            erc2.c(this.gy);
            this.MessageDelegator.d(erc2);
            this.gw.add(ibt2.iIX.NodeID);
        }
    }

    private final void cy() {
        this.gG.a(kit.ktM[0]);
        this.d(this.gG);
    }

    private final void a(kbf kbf2) {
        if (!this.bTA()) {
            dkh.c(5, "SFPersistenceWorkerGLDStartup", "handlePersistenceManagerStartupPhaseResponse: Got response while not loading: " + kbf2);
            assert (false);
            return;
        }
        if (kbf2.aHv() != this.gy) {
            dkh.c(5, "SFPersistenceWorkerGLDStartup", "handlePersistenceManagerStartupPhaseResponse: Got response for incorrect phase: " + kbf2 + " - My phase is " + (Object)((Object)this.gy));
            assert (false);
            return;
        }
        if (!this.gw.remove(kbf2.cC().getNodeID())) {
            dkh.c(5, "SFPersistenceWorkerGLDStartup", "handlePersistenceManagerStartupPhaseResponse: Got response from unexpected node: " + kbf2);
            assert (false);
            return;
        }
        if (!kbf2.fm) {
            dkh.c(5, "SFPersistenceWorkerGLDStartup", "handlePersistenceManagerStartupPhaseResponse: Node " + kbf2.cC().getNodeID() + " failed phase " + (Object)((Object)kbf2.aHv()));
            this.gx.add(kbf2.cC().getNodeID());
        } else {
            this.d(kbf2.cC().getNodeID(), kbf2.jYl);
        }
        if (!this.gw.isEmpty()) {
            return;
        }
        if (!this.gx.isEmpty()) {
            dkh.c(5, "SFPersistenceWorkerGLDStartup", "handlePersistenceManagerStartupPhaseResponse: Phase " + (Object)((Object)this.gy) + " failed.");
            String string = "";
            for (Integer n2 : this.gx) {
                if (string.isEmpty()) {
                    string = string + n2;
                    continue;
                }
                string = string + ", " + n2;
            }
            dkh.c(5, "SFPersistenceWorkerGLDStartup", "handlePersistenceManagerStartupPhaseResponse: The following nodes reported an error: " + string);
            this.pI("Persistence startup failed in phase " + (Object)((Object)this.gy));
        }
        this.cA();
        this.cz();
    }

    private final void cz() {
        int n2 = this.gy.ordinal() + 1;
        this.gy = null;
        if (n2 >= SFPersistenceStartupPhase.VALUES.length) {
            dkh.c(3, "SFPersistenceWorkerGLDStartup", "startNextPhase: Startup completed");
            this.pI(null);
        } else {
            this.a(SFPersistenceStartupPhase.VALUES[n2]);
        }
    }

    private final void d(int n2, int n3) {
        int n4 = this.J(n2);
        switch (this.gy) {
            case STARTUP_PHASE_LOAD_ALL_PSO: {
                this.gu[n4].iIY = n3;
            }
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

