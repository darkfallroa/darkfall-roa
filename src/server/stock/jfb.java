// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;

public class jfb
extends yc {
    private SFGUID kl = null;
    private SFGUID jxs = null;
    private boolean jxt = false;

    public jfb() {
        super(false);
    }

    @Override
    public void cleanUp() {
        assert (this.XF != null);
        super.cleanUp();
        if (this.kl != null) {
            this.is(this.kl);
        }
    }

    @Override
    public void initialize() {
        super.initialize();
        assert (this.XF != null);
        if (!this.XF.eB(3)) {
            dkh.c(5, "SFMissileObjectClient", "initialize() Missile '" + this.XF.getName() + "' needs neither a specialeffect nore a resource.");
            assert (false);
            this.selfDestruct();
            return;
        }
        int n2 = this.XF.Ay();
        assert (n2 > 0);
        this.XD |= 2;
        this.XD |= 4;
        this.kl = this.MessageDelegator.bk(bvd.cZb);
        this.a(n2, this.kl, true);
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.caC()) {
            case 11033: {
                brv brv2 = (brv)sFMessageBase;
                this.a(brv2.Li);
                break;
            }
            case 13059: {
                this.b((ecw)sFMessageBase);
                break;
            }
            case 1027: {
                this.handleObjectRemoveMessage((aon)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    @Override
    protected void handleObjectRemoveMessage(aon aon2) {
        if (!aon2.cC().equals(bvd.cUM)) {
            dkh.c(5, "SFMissileObjectClient", "handleObjectRemoveMessage() Object " + aon2.cC() + " wanted to remove missile " + this.GUID);
            return;
        }
        this.jxt = true;
        if (this.XG || this.XE != null || hip.bqy()) {
            this.mT(true);
        }
    }

    @Override
    protected void a(ecr ecr2) {
        assert (this.XF.At());
        if (!ecr2.Ar() && !ecr2.As()) {
            dkh.c(5, "SFMissileObjectClient", "handlePhysicsVelocityAutoTimerResponse() Wrong flags in request. HasHit=false && MaxDistanceTravelled=false.");
        }
        this.mT(false);
    }

    @Override
    protected void a(om om2) {
        if (om2.getResult() != 0) {
            dkh.c(5, "SFMissileObjectClient", "handleTimerResponse() AutoTimer could not be created: " + om2.getResult());
            this.mT(true);
            return;
        }
        this.XE = om2.Jr();
        if (this.jxt) {
            this.mT(true);
        }
    }

    @Override
    protected void a(anr anr2) {
        assert (!this.XF.At());
        if (!anr2.Ar() && !anr2.As()) {
            dkh.c(5, "SFMissileObjectClient", "handleVelocityAutoTimerResponse() Wrong flags in request. HasHit=false && MaxDistanceTravelled=false.");
        }
        this.mT(false);
    }

    private void mT(boolean bl2) {
        if (this.XE != null) {
            if (this.XF.At()) {
                this.qi();
            } else {
                this.qj();
            }
        }
        if (this.kl != null) {
            this.is(this.kl);
            this.kl = null;
        }
        if (bl2) {
            this.selfDestruct();
        }
    }

    private void b(enm enm2) {
        switch (enm2.tj) {
            case 1: {
                this.cB(((kyx)enm2).Value);
                break;
            }
            case 2: {
                this.setPosition(((gne)enm2).blw);
                break;
            }
            case 3: {
                this.setRotation(((bhw)enm2).ctt);
                break;
            }
            case 4: {
                this.t(((fm)enm2).iX);
                break;
            }
            case 5: {
                this.setStartDirection(((gne)enm2).blw);
                break;
            }
            case 6: {
                this.p(((fmq)enm2).ake);
                break;
            }
            case 7: {
                this.setPower(((fmq)enm2).ake);
                break;
            }
            case 8: {
                this.t(((fmq)enm2).ake);
                break;
            }
            case 9: {
                this.a(((ddq)enm2).eoO);
                break;
            }
            default: {
                dkh.c(5, "SFMissileObjectClient", "handlePropertyUpdate() Invalid PropertyUpdate received: " + enm2.getClass().getName());
                assert (false);
                break;
            }
        }
    }

    private void b(ecw ecw2) {
        if (ecw2.MainObjectGUID == null) {
            String string = lut.N(this.XF.Ay());
            dkh.c(5, "SFMissileObjectClient", "handleSpecialEffectGUIDMessage() MainObjectGUID is null for specialeffect '" + string + "'");
            return;
        }
        this.jxs = ecw2.MainObjectGUID;
        if (this.jxt) {
            assert (this.kl != null);
            assert (this.jxs != null);
            this.mT(true);
            return;
        }
        if (this.XF.At()) {
            this.ax(this.jxs);
        } else {
            this.createVelocityAutoTimer(this.jxs);
        }
    }

    private void a(enm[] enmArray) {
        if (enmArray == null) {
            dkh.c(5, "SFMissileObjectClient", "handleSubscriptionEvent() PropertyUpdates is null for object " + this.GUID);
            return;
        }
        int n2 = enmArray.length;
        for (int i2 = 0; i2 < n2; ++i2) {
            this.b(enmArray[i2]);
        }
    }

    private void is(SFGUID sFGUID) {
        assert (sFGUID != null);
        cvu cvu2 = (cvu)this.MessageDelegator.a(13058, this.GUID, bvd.cZb);
        cvu2.eer = 1;
        cvu2.kl = sFGUID;
        this.MessageDelegator.w(cvu2);
    }
}

