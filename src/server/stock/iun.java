// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.response.SFResponseBase;
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public abstract class iun
extends esw {
    private final int cPO;
    private final drx aZn;
    private boolean jia = false;
    private boolean jib = false;
    private boolean jic = false;
    protected boolean WV = false;
    private SFGUID jid = null;
    private SFGUID jie = null;
    private SFGUID jif = null;
    protected SFVector3 Vt = null;
    protected float MaxVelocity = 0.0f;

    public iun(int n2, drx drx2) {
        assert (n2 > 0);
        assert (drx2 != null);
        this.cPO = n2;
        this.aZn = drx2;
    }

    public final int bKl() {
        return this.cPO;
    }

    public final drx bKm() {
        return this.aZn;
    }

    public final boolean bKn() {
        return this.jia;
    }

    public final boolean bKo() {
        return this.jib;
    }

    public final boolean px() {
        return this.WV;
    }

    public final void kn(SFGUID sFGUID) {
        this.jie = sFGUID;
    }

    public final SFGUID bKp() {
        return this.jif;
    }

    public final void ko(SFGUID sFGUID) {
        this.jif = sFGUID;
    }

    public final void bKq() {
        assert (!this.aZn.isServerObject());
        assert (this.jid == null);
        assert (this.jif != null);
        SFGUID sFGUID = this.bKt();
        assert (sFGUID != null);
        igp igp2 = (igp)this.MessageDelegator.ef(3329);
        igp2.Cn(8);
        igp2.ey(true);
        igp2.i(this.GUID);
        igp2.c(sFGUID);
        igp2.jV(this.bKp());
        this.MessageDelegator.a(igp2);
        this.jid = igp2.getGUID();
    }

    public abstract void jL();

    public final void bKr() {
        assert (!this.aZn.isServerObject());
    }

    public final String bKs() {
        return igl.Cm(this.cPO);
    }

    public final SFGUID bKt() {
        assert (this.aZn != null);
        if (this.aZn.bu() == null) {
            return null;
        }
        return this.aZn.bu().Jr();
    }

    public final boolean bKu() {
        if (this.bKt() == null) {
            return false;
        }
        if (this.jif == null) {
            return false;
        }
        return this.aZn.bu().isReadyToRun();
    }

    @Override
    public void receiveResponse(SFResponseBase sFResponseBase) {
        switch (sFResponseBase.azW()) {
            case 5376: {
                this.a((cdg)sFResponseBase);
                break;
            }
            default: {
                super.receiveResponse(sFResponseBase);
            }
        }
    }

    public abstract void jM();

    protected final void a(cdg cdg2) {
        if (cdg2.gJ().equals(this.jid)) {
            if (cdg2.getResult() != 0) {
                dkh.c(5, "SFController", "handlePhysicsResponse() Attaching controller failed: " + cdg2.getResult());
                dkh.c(5, "SFController", "handlePhysicsResponse() Controller='" + this.bKs() + "'");
                this.jid = null;
                return;
            }
            if (this.jic) {
                this.jid = null;
                this.jic = false;
                return;
            }
            this.jid = null;
            this.jia = true;
            this.WV = true;
            float f2 = this.aZn.iH().LG();
            boolean bl2 = this.aZn.iH().LI().bXZ();
            this.b(f2, bl2);
        } else if (cdg2.gJ().equals(this.jie)) {
            assert (!this.jib);
            assert (cdg2.getResult() == 0);
            this.jif = cdg2.Jr();
            this.jie = null;
            this.jib = true;
        } else {
            dkh.c(5, "SFController", "handlePhysicsResponse() Unknown requestGUID received: " + cdg2.gJ());
            dkh.c(5, "SFController", "handlePhysicsResponse() '" + this.bKs() + "'");
            dkh.c(0, "SFController", "handlePhysicsResponse() GUID=" + this.GUID + " EngineControllerGUID=" + this.jif);
        }
    }

    public void n(SFVector3 sFVector3) {
        dkh.c(5, "SFController", "notifyDirectionVectorChanged() Nothing done in superclass of " + this.getClass().getName());
        assert (false);
    }

    public void atJ() {
        dkh.c(5, "SFController", "notifyDoubleJumpTriggered() Nothing done in superclass of " + this.getClass().getName());
        assert (false);
    }

    public void a(ldt[] ldtArray) {
        dkh.c(5, "SFController", "notifyFlyingStatesChanged() Nothing done in superclass of " + this.getClass().getName());
        assert (false);
    }

    public void o(SFVector3 sFVector3) {
        dkh.c(5, "SFController", "notifyImpulse() Nothing done in superclass of " + this.getClass().getName());
        assert (false);
    }

    public void jg() {
        dkh.c(5, "SFController", "notifyJumpSkillTriggered() Nothing done in superclass of " + this.getClass().getName());
        assert (false);
    }

    public final void b(float f2, boolean bl2) {
        this.MaxVelocity = f2;
        if (!this.WV) {
            return;
        }
        SFGUID sFGUID = this.bKt();
        assert (sFGUID != null);
        igp igp2 = (igp)this.MessageDelegator.ef(3329);
        igp2.iQR = 2;
        igp2.ada = this.GUID;
        igp2.bT = sFGUID;
        igp2.iQS = this.MaxVelocity;
        this.MessageDelegator.a(igp2);
    }

    public void oC(int n2) {
        dkh.c(5, "SFController", "notifySideStepTriggered() Nothing done in superclass of " + this.getClass().getName());
        assert (false);
    }

    public final void bu(SFVector3 sFVector3) {
        this.Vt = sFVector3;
    }
}

