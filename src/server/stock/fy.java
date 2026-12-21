// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public class fy
extends izh {
    private int EffectType;
    private SFVector3 SourcePosition;
    private double Duration = -2.0;
    private SFGUID kk;
    private SFGUID kl;
    private final boolean km;
    private int kn = 0;

    public fy() {
        this.ObjectType = 46;
        this.km = hip.iep;
    }

    @Override
    public void initialize() {
        if (this.Initialized) {
            dkh.c(5, this.getClass().getName(), "initialize() : Already Initialized." + this.toString());
            assert (false);
            return;
        }
        this.eq();
        if (hip.iep) {
            this.ObjectDescriptionFilename = "gizmos\\gizmo_ambienteffect_01.xml";
            this.Rotation = new jei();
            super.initialize();
            this.ObjectDescriptionFilename = lut.N(this.EffectType);
            if (hip.iep) {
                // empty if block
            }
        }
        if (!this.km) {
            this.MessageDelegator.bv(this.GUID);
        }
        this.Initialized = true;
    }

    private void eq() {
        if (this.EffectType <= 0) {
            return;
        }
        assert (this.EffectType > 0);
        SFGUID sFGUID = null;
        sFGUID = bvd.cZb != null ? bvd.cZb : bvd.cZc;
        gmp gmp2 = (gmp)this.MessageDelegator.a(13057, this.GUID, sFGUID);
        gmp2.setDuration(this.Duration);
        gmp2.setTargetPosition(this.Position);
        gmp2.setTargetObjectGUID(this.kk);
        int n2 = 8;
        if (this.SourcePosition != null) {
            gmp2.setSourcePosition(this.SourcePosition);
            n2 |= 2;
        }
        gmp2.wC(n2);
        gmp2.setSpecialEffectType(this.EffectType);
        gmp2.ku(this.km);
        this.MessageDelegator.w(gmp2);
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        if (sFMessageBase.caC() == 13059) {
            this.kl = ((ecw)sFMessageBase).kl;
            if (this.kn > 0 && this.km) {
                this.er();
                --this.kn;
            }
        } else {
            super.receiveMessage(sFMessageBase);
        }
    }

    @Override
    protected void a(enl enl2) {
        if (enl2.aEZ() == 32 || enl2.aEZ() == 33) {
            dkh.c(5, this.getClass().getName(), "handleObjectMoveMessage() : Axis alignment not supported.");
            return;
        }
        if (enl2.getPosition().isZero() && enl2.getRotation().bPb().isZero()) {
            dkh.c(0, this.getClass().getName(), "handleObjectMoveMessage() : POS && ROT IS ZERO FOR OBJECT [" + this.ObjectDescriptionFilename + "] \n\n");
            return;
        }
        if (this.ServerObject) {
            bog bog2 = (bog)this.MessageDelegator.ef(1025);
            bog2.i(this.GUID);
            bog2.c(this.ckF);
            bog2.cIB = enl2.aEZ();
            bog2.cIC = enl2.getPosition().x;
            bog2.cID = enl2.getPosition().y;
            bog2.cIE = enl2.getPosition().z;
            bog2.cym = enl2.getRotation().x;
            bog2.cyn = enl2.getRotation().y;
            bog2.cyo = enl2.getRotation().z;
            bog2.cIF = enl2.getRotation().jxk;
            dkh.c(0, this.getClass().getName(), "handleObjectMoveMessage() : (Server) Obj[" + this.ObjectDescriptionFilename + "].  Sending Req. TickNr[" + this.CurrentTime.TickCount + "], Type=" + enl2.aEZ() + ", GUID=" + this.GUID + ", Got from Message: Position=" + enl2.getPosition() + " and Rotation=" + enl2.getRotation());
            this.MessageDelegator.a(bog2);
            this.er();
            return;
        }
    }

    @Override
    protected void a(bdj bdj2) {
        this.er();
        super.a(bdj2);
        this.eq();
    }

    @Override
    protected void a(dit dit2) {
        this.er();
        super.a(dit2);
        this.eq();
    }

    @Override
    public void cleanUp() {
        assert (!this.CleanedUp) : "Already cleaned up!";
        dkh.c(0, this.getClass().getSimpleName(), "cleanUp() : Removing GUID = " + this.GUID);
        this.er();
        if (hip.iep) {
            dyu dyu2 = (dyu)this.MessageDelegator.ef(1026);
            dyu2.i(this.GUID);
            dyu2.eE(dyu.aMk);
            dyu2.c(this.GUID);
            this.MessageDelegator.a(dyu2);
        }
        this.CleanedUp = true;
    }

    private void er() {
        if (this.km) {
            if (this.kl != null) {
                cvu cvu2 = (cvu)this.MessageDelegator.a(13058, this.GUID, bvd.cZb);
                cvu2.eer = 1;
                cvu2.kl = this.kl;
                this.MessageDelegator.w(cvu2);
                this.kl = null;
            } else {
                ++this.kn;
                dkh.c(5, this.getClass().getName(), "removeSpecialEffect() : special effect not successfully removed because special effect guid was not available");
            }
        }
    }

    @Override
    public void a(lzg lzg2) {
        super.a(lzg2);
        fy fy2 = (fy)lzg2;
        fy2.ab(this.EffectType);
        fy2.setDuration(this.Duration);
        fy2.setSourcePosition(this.SourcePosition);
        fy2.s(this.kk);
    }

    @Override
    public String toString() {
        return "SFSpecialEffectStarterLogic. GUID  " + this.GUID + ", EffectType = " + this.EffectType;
    }

    public final double getDuration() {
        return this.Duration;
    }

    public final void setDuration(double d2) {
        this.Duration = d2;
    }

    public final int es() {
        return this.EffectType;
    }

    public final void ab(int n2) {
        this.EffectType = n2;
    }

    public final SFVector3 getSourcePosition() {
        return this.SourcePosition;
    }

    public final void setSourcePosition(SFVector3 sFVector3) {
        this.SourcePosition = sFVector3;
    }

    public SFGUID et() {
        return this.kk;
    }

    public void s(SFGUID sFGUID) {
        this.kk = sFGUID;
    }
}

