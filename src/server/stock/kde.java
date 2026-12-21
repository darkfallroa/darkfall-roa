// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.response.SFResponseBase;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;
import spenefett.util.SFVector3;

public class kde
extends esw {
    protected int cPO = 0;
    private boolean cFI = false;
    private gcu kkD = null;
    private SFGUID jif = null;
    private boolean jia = false;
    private SFGUID kkE = null;
    protected boolean jib = false;
    protected float MaxVelocity = 0.0f;

    public kde(gcu gcu2) {
        assert (gcu2 != null);
        this.kkD = gcu2;
        this.Active = false;
    }

    public void v(SFVector3 sFVector3, jei jei2) {
    }

    public SFGUID aBn() {
        assert (null != this.kkD);
        if (null == this.kkD.bu()) {
            return null;
        }
        return this.kkD.bu().Jr();
    }

    protected boolean bKo() {
        return this.jib;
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

    public void n(SFVector3 sFVector3) {
        assert (false);
    }

    public void o(SFVector3 sFVector3) {
    }

    public void bKq() {
        assert (!this.kkD.isServerObject());
        assert (this.aBn() != null);
        assert (this.bKp() != null);
        igp igp2 = (igp)this.kkD.getMessageDelegator().ef(3329);
        igp2.Cn(8);
        igp2.ey(true);
        igp2.i(this.getGUID());
        igp2.c(this.aBn());
        igp2.jV(this.bKp());
        this.kkD.getMessageDelegator().a(igp2);
        this.kkE = igp2.getGUID();
    }

    public void bKr() {
        assert (!this.kkD.isServerObject());
        assert (this.aBn() != null);
        assert (this.bKp() != null);
    }

    protected void a(cdg cdg2) {
        if (cdg2.gJ().equals(this.kkE)) {
            assert (cdg2.getResult() == 0);
            this.kkE = null;
            this.jia = true;
            this.cFI = true;
        } else {
            dkh.c(5, "SFObjectController", "handlePhysicsResponse() Unknown requestGUID received. This is probably because it was done in several steps: " + cdg2.gJ());
            dkh.c(5, "SFObjectController", "handlePhysicsResponse() " + this.getClass().getSimpleName());
        }
    }

    public void K(float f2) {
        this.MaxVelocity = f2;
        if (this.px()) {
            assert (null != this.aBn());
            igp igp2 = (igp)this.MessageDelegator.ef(3329);
            igp2.Cn(2);
            igp2.i(this.getGUID());
            igp2.c(this.aBn());
            igp2.hV(this.MaxVelocity);
            this.MessageDelegator.a(igp2);
        } else {
            dkh.c(0, "notifyMaxVelocityChanged", "controller not ready!");
        }
    }

    public final int bKl() {
        return this.cPO;
    }

    public final String bKs() {
        return igl.Cm(this.cPO);
    }

    public void doTick(SFGameTime sFGameTime) {
    }

    public boolean px() {
        return this.cFI;
    }

    public void nx(boolean bl2) {
        this.cFI = bl2;
    }

    public gcu bXg() {
        return this.kkD;
    }

    public void t(gcu gcu2) {
        this.kkD = gcu2;
    }

    public boolean bKn() {
        return this.jia;
    }

    public void ny(boolean bl2) {
        this.jia = bl2;
    }

    public SFGUID bKp() {
        return this.jif;
    }

    public void ko(SFGUID sFGUID) {
        this.jif = sFGUID;
    }

    public float getMaxVelocity() {
        return this.MaxVelocity;
    }

    public void setMaxVelocity(float f2) {
        this.MaxVelocity = f2;
    }
}

