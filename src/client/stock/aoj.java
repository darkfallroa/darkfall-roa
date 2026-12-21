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

public class aoj
extends amn {
    private amx[] fpx;
    private final amo fqx;
    private Set fpy = ner.rzu();
    private Set fpz = ner.rzu();
    private SFPersistenceStartupPhase fqy = null;
    private aor fqz;
    private aov fra;
    private aot frb;
    private aos frc;
    private aou frd;
    private apa fre;
    private aox frf;
    private aow frg;
    private aoy frh;
    private apx fri;

    public aoj(amx[] amxArray, amo amo2) {
        super(SFPersistenceWorkerType.GAMELOGIC_DISTRIBUTOR_STARTUP);
        this.fpx = amxArray;
        this.fqx = amo2;
    }

    @Override
    public void initialize() {
        super.initialize();
        this.fqz = (aor)this.aaj(new aor());
        this.fra = (aov)this.aaj(new aov());
        this.frb = (aot)this.aaj(new aot());
        this.frc = (aos)this.aaj(new aos(this.fpx));
        this.frd = (aou)this.aaj(new aou());
        this.fre = (apa)this.aaj(new apa(this.fpx));
        this.frf = (aox)this.aaj(new aox());
        this.frg = (aow)this.aaj(new aow(this.fpx));
        this.frh = (aoy)this.aaj(new aoy());
        this.fri = (apx)this.aaj(new apx());
    }

    @Override
    public void cleanUp() {
        this.aai(this.fqz);
        this.aai(this.fra);
        this.aai(this.frb);
        this.aai(this.frc);
        this.aai(this.frd);
        this.aai(this.fre);
        this.aai(this.frf);
        this.aai(this.frg);
        this.aai(this.frh);
        this.aai(this.fri);
        super.cleanUp();
    }

    @Override
    protected void aaa(amt amt2, boolean bl) {
        if (bl) {
            this.adx("Child Error");
        } else if (amt2 == this.fri) {
            this.fqx.aaa(this.fri.bsi(), this.fri.bsj());
            SFPersistenceStorableCategory sFPersistenceStorableCategory = null;
            for (int i = 0; i < amr.fdn.length; ++i) {
                if (this.fri.bsi() != amr.fdn[i] || i + 1 >= amr.fdn.length) continue;
                sFPersistenceStorableCategory = amr.fdn[i + 1];
                break;
            }
            if (sFPersistenceStorableCategory == null) {
                this.brf();
                this.bre();
            } else {
                this.fri.aae(sFPersistenceStorableCategory);
                this.aaa(this.fri);
            }
        } else if (amt2 == this.fqz) {
            this.brf();
            this.bre();
        } else if (amt2 == this.fra) {
            this.brf();
            this.bre();
        } else if (amt2 == this.frb) {
            this.brf();
            this.bre();
        } else if (amt2 == this.frc) {
            this.brf();
            this.bre();
        } else if (amt2 == this.frd) {
            this.brf();
            this.bre();
        } else if (amt2 == this.fre) {
            this.brf();
            this.bre();
        } else if (amt2 == this.frf) {
            this.brf();
            this.bre();
        } else if (amt2 == this.frg) {
            this.brf();
            this.bre();
        } else if (amt2 == this.frh) {
            this.brf();
            this.bre();
        } else {
            nhv.aav(5, "SFPersistenceWorkerGLDStartup", "childWorkerCompleted: Unhandled worker " + String.valueOf(amt2));
            this.adx("Child Error");
        }
    }

    @Override
    public String toString() {
        String string = super.toString() + " Phase " + String.valueOf((Object)this.fqy);
        if (!this.fpy.isEmpty()) {
            boolean bl = true;
            for (Integer n : this.fpy) {
                if (bl) {
                    bl = false;
                    string = string + " Waiting for node " + n;
                    continue;
                }
                string = string + ", " + n;
            }
        }
        return string;
    }

    @Override
    protected void bmk() {
    }

    @Override
    protected void bmj() {
        this.aaa(SFPersistenceStartupPhase.STARTUP_PHASE_INITIALIZE);
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 7178: {
                this.aaa((gjf)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    private final void aaa(SFPersistenceStartupPhase sFPersistenceStartupPhase) {
        assert (this.fqy == null);
        assert (this.bmc());
        assert (this.fpy.isEmpty());
        this.fqy = sFPersistenceStartupPhase;
        switch (this.fqy) {
            case STARTUP_PHASE_INITIALIZE: {
                this.aab(this.fqy);
                break;
            }
            case STARTUP_PHASE_RETRIEVE_GUID_RANGES_GLD: {
                this.brd();
                break;
            }
            case STARTUP_PHASE_LOAD_ALL_PSO: {
                this.aab(this.fqy);
                break;
            }
            case STARTUP_PHASE_LOAD_ALL_ALLIANCES: {
                this.fqz.aad(this.fqx.aaa(SFPersistenceStorableCategory.ALLIANCE));
                this.aaa(this.fqz);
                return;
            }
            case STARTUP_PHASE_LOAD_ALL_CLANS: {
                this.fra.aah(this.fqx.aaa(SFPersistenceStorableCategory.CLAN));
                this.aaa(this.fra);
                break;
            }
            case STARTUP_PHASE_LOAD_ALL_CLAN_COMPONENTS: {
                this.frb.aaf(this.fqx.aaa(SFPersistenceStorableCategory.CLAN_COMPONENT));
                this.aaa(this.frb);
                break;
            }
            case STARTUP_PHASE_LOAD_ALL_CITIES: {
                this.frc.aae(this.fqx.aaa(SFPersistenceStorableCategory.CITY));
                this.aaa(this.frc);
                break;
            }
            case STARTUP_PHASE_LOAD_ALL_CLAN_CONQUESTS: {
                this.frd.aag(this.fqx.aaa(SFPersistenceStorableCategory.CLAN_CONQUEST));
                this.aaa(this.frd);
                break;
            }
            case STARTUP_PHASE_LOAD_LOCALSTORAGE: {
                this.frf.aaj(this.fqx.aaa(SFPersistenceStorableCategory.LOCAL_STORAGE));
                this.aaa(this.frf);
                break;
            }
            case STARTUP_PHASE_LOAD_VILLAGES: {
                this.fre.aal(this.fqx.aaa(SFPersistenceStorableCategory.PLAYER_VILLAGE));
                this.aaa(this.fre);
                break;
            }
            case STARTUP_PHASE_LOAD_FORTRESS: {
                this.frg.aai(this.fqx.aaa(SFPersistenceStorableCategory.FORTRESS));
                this.aaa(this.frg);
                break;
            }
            case STARTUP_PHASE_LOAD_SPAWNABLE: {
                this.aab(this.fqy);
                break;
            }
            case STARTUP_PHASE_LOAD_OBELISKS: {
                this.frh.aak(this.fqx.aaa(SFPersistenceStorableCategory.OBELISK));
                this.aaa(this.frh);
                break;
            }
            case STARTUP_PHASE_POST_INIT: {
                this.aab(this.fqy);
                break;
            }
            case STARTUP_PHASE_FINALIZE: {
                this.aab(this.fqy);
                break;
            }
            default: {
                nhv.aav(5, "SFPersistenceWorkerGLDStartup", "startPhase: Unhandled phase " + String.valueOf((Object)this.fqy));
                assert (false);
                break;
            }
        }
    }

    private final void aab(SFPersistenceStartupPhase sFPersistenceStartupPhase) {
        for (amx amx2 : this.fpx) {
            gje gje2 = (gje)this.MessageDelegator.aap(7177, this.GUID, new SFGUID(amx2.fgj.NodeID, net.tzr.getObjectSpaceGUID(), net.tzr.getObjectGUID()));
            gje2.aac(this.fqy);
            this.MessageDelegator.abc(gje2);
            this.fpy.add(amx2.fgj.NodeID);
        }
    }

    private final void brd() {
        this.fri.aae(amr.fdn[0]);
        this.aaa(this.fri);
    }

    private final void aaa(gjf gjf2) {
        if (!this.bmc()) {
            nhv.aav(5, "SFPersistenceWorkerGLDStartup", "handlePersistenceManagerStartupPhaseResponse: Got response while not loading: " + String.valueOf(gjf2));
            assert (false);
            return;
        }
        if (gjf2.lit() != this.fqy) {
            nhv.aav(5, "SFPersistenceWorkerGLDStartup", "handlePersistenceManagerStartupPhaseResponse: Got response for incorrect phase: " + String.valueOf(gjf2) + " - My phase is " + String.valueOf((Object)this.fqy));
            assert (false);
            return;
        }
        if (!this.fpy.remove(gjf2.aej().getNodeID())) {
            nhv.aav(5, "SFPersistenceWorkerGLDStartup", "handlePersistenceManagerStartupPhaseResponse: Got response from unexpected node: " + String.valueOf(gjf2));
            assert (false);
            return;
        }
        if (!gjf2.agf) {
            nhv.aav(5, "SFPersistenceWorkerGLDStartup", "handlePersistenceManagerStartupPhaseResponse: Node " + gjf2.aej().getNodeID() + " failed phase " + String.valueOf((Object)gjf2.lit()));
            this.fpz.add(gjf2.aej().getNodeID());
        } else {
            this.aay(gjf2.aej().getNodeID(), gjf2.ajfb);
        }
        if (!this.fpy.isEmpty()) {
            return;
        }
        if (!this.fpz.isEmpty()) {
            nhv.aav(5, "SFPersistenceWorkerGLDStartup", "handlePersistenceManagerStartupPhaseResponse: Phase " + String.valueOf((Object)this.fqy) + " failed.");
            Object object = "";
            for (Integer n : this.fpz) {
                if (((String)object).isEmpty()) {
                    object = (String)object + n;
                    continue;
                }
                object = (String)object + ", " + n;
            }
            nhv.aav(5, "SFPersistenceWorkerGLDStartup", "handlePersistenceManagerStartupPhaseResponse: The following nodes reported an error: " + (String)object);
            this.adx("Persistence startup failed in phase " + String.valueOf((Object)this.fqy));
        }
        this.brf();
        this.bre();
    }

    private final void bre() {
        int n = this.fqy.ordinal() + 1;
        this.fqy = null;
        if (n >= SFPersistenceStartupPhase.VALUES.length) {
            nhv.aav(3, "SFPersistenceWorkerGLDStartup", "startNextPhase: Startup completed");
            this.adx(null);
        } else {
            this.aaa(SFPersistenceStartupPhase.VALUES[n]);
        }
    }

    private final void aay(int n, int n2) {
        int n3 = this.ajb(n);
        switch (this.fqy) {
            case STARTUP_PHASE_LOAD_ALL_PSO: {
                this.fpx[n3].fgk = n2;
            }
        }
    }

    private final int ajb(int n) {
        for (int i = 0; i < this.fpx.length; ++i) {
            if (this.fpx[i].fgj.NodeID != n) continue;
            return i;
        }
        assert (false);
        return -1;
    }

    private final void brf() {
    }
}

