// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.specialeffect.SFSpecialEffectConstants;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFGUID;

public class ckx
extends ckw {
    private SFGUID hjp = null;
    private SFGUID pwn = null;
    private boolean pwo = false;

    public ckx() {
        super(false);
    }

    public void cleanUp() {
        LocalArrowVisual.removed(this);
        assert (this.pwj != null);
        super.cleanUp();
        if (this.hjp != null) {
            this.apv(this.hjp);
        }
    }

    public void initialize() {
        super.initialize();
        if (LocalArrowVisual.replaces(this)) {
            return;
        }
        assert (this.pwj != null);
        if (!this.pwj.bet(3)) {
            nhv.aav((int)5, (String)"SFMissileObjectClient", (String)("initialize() Missile '" + this.pwj.getName() + "' needs neither a specialeffect nore a resource."));
            assert (false);
            this.selfDestruct();
            return;
        }
        int n = this.pwj.ghq();
        assert (n > 0);
        this.pwh |= 2;
        this.pwh |= 4;
        this.hjp = this.MessageDelegator.azx(net.bpfw);
        this.aac(n, this.hjp, true);
    }

    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 11033: {
                gze gze2 = (gze)sFMessageBase;
                this.aac(gze2.ajzz);
                break;
            }
            case 13059: {
                this.aab((gse)sFMessageBase);
                break;
            }
            case 1027: {
                this.handleObjectRemoveMessage((gdg)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    protected void handleObjectRemoveMessage(gdg gdg2) {
        if (!gdg2.aej().equals((Object)net.bowd)) {
            nhv.aav((int)5, (String)"SFMissileObjectClient", (String)("handleObjectRemoveMessage() Object " + String.valueOf(gdg2.aej()) + " wanted to remove missile " + String.valueOf(this.GUID)));
            return;
        }
        this.pwo = true;
        if (this.pwk || this.pwi != null || SFDarkfallConfig.saf()) {
            this.anl(true);
        }
    }

    protected void aaa(mty mty2) {
        assert (this.pwj.ghi());
        if (!mty2.rqa() && !mty2.rqb()) {
            nhv.aav((int)5, (String)"SFMissileObjectClient", (String)"handlePhysicsVelocityAutoTimerResponse() Wrong flags in request. HasHit=false && MaxDistanceTravelled=false.");
        }
        this.anl(false);
    }

    protected void aaa(mtz mtz2) {
        if (mtz2.kph() != 0) {
            nhv.aav((int)5, (String)"SFMissileObjectClient", (String)("handleTimerResponse() AutoTimer could not be created: " + mtz2.kph()));
            this.anl(true);
            return;
        }
        this.pwi = mtz2.gau();
        if (this.pwo) {
            this.anl(true);
        }
    }

    protected void aaa(mua mua2) {
        assert (!this.pwj.ghi());
        if (!mua2.rqa() && !mua2.rqb()) {
            nhv.aav((int)5, (String)"SFMissileObjectClient", (String)"handleVelocityAutoTimerResponse() Wrong flags in request. HasHit=false && MaxDistanceTravelled=false.");
        }
        this.anl(false);
    }

    private void anl(boolean bl) {
        if (this.pwi != null) {
            if (this.pwj.ghi()) {
                this.gic();
            } else {
                this.gid();
            }
        }
        if (this.hjp != null) {
            this.apv(this.hjp);
            this.hjp = null;
        }
        if (bl) {
            this.selfDestruct();
        }
    }

    private void aaa(asq asq2) {
        switch (asq2.dhv) {
            case 10: {
                this.cljb = ((asn)asq2).Value;
                break;
            }
            case 1: {
                this.bev(((asn)asq2).Value);
                break;
            }
            case 2: {
                this.aec(((asw)asq2).czi);
                break;
            }
            case 3: {
                this.aaq(((ass)asq2).gnn);
                break;
            }
            case 4: {
                this.aei(((asj)asq2).glp);
                break;
            }
            case 5: {
                this.aed(((asw)asq2).czi);
                break;
            }
            case 6: {
                this.aiq(((ask)asq2).cxp);
                break;
            }
            case 7: {
                this.air(((ask)asq2).cxp);
                break;
            }
            case 8: {
                this.ais(((ask)asq2).cxp);
                break;
            }
            case 9: {
                this.aaj(((asl)asq2).glq);
                break;
            }
            default: {
                nhv.aav((int)5, (String)"SFMissileObjectClient", (String)("handlePropertyUpdate() Invalid PropertyUpdate received: " + asq2.getClass().getName()));
                assert (false);
                break;
            }
        }
    }

    private void aab(gse gse2) {
        if (gse2.MainObjectGUID == null) {
            String string = SFSpecialEffectConstants.cch((int)this.pwj.ghq());
            nhv.aav((int)5, (String)"SFMissileObjectClient", (String)("handleSpecialEffectGUIDMessage() MainObjectGUID is null for specialeffect '" + string + "'"));
            return;
        }
        this.pwn = gse2.MainObjectGUID;
        if (this.pwo) {
            assert (this.hjp != null);
            assert (this.pwn != null);
            this.anl(true);
            return;
        }
        if (this.pwj.ghi()) {
            this.avk(this.pwn);
        } else {
            this.createVelocityAutoTimer(this.pwn);
        }
    }

    private void aac(asq[] asqArray) {
        if (asqArray == null) {
            nhv.aav((int)5, (String)"SFMissileObjectClient", (String)("handleSubscriptionEvent() PropertyUpdates is null for object " + String.valueOf(this.GUID)));
            return;
        }
        int n = asqArray.length;
        for (int i = 0; i < n; ++i) {
            this.aaa(asqArray[i]);
        }
    }

    private void apv(SFGUID sFGUID) {
        assert (sFGUID != null);
        gsm gsm2 = (gsm)this.MessageDelegator.aap(13058, this.GUID, net.bpfw);
        gsm2.ajtn = 1;
        gsm2.hjp = sFGUID;
        this.MessageDelegator.abd((SFMessageBase)gsm2);
    }
}

