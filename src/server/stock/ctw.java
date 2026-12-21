// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Map;
import spenefett.response.SFResponseBase;

public class ctw
extends gjg {
    private boolean aDh = false;
    private boolean dZO = true;
    private boolean dZP = false;
    private float apK = 10.0f;
    private float apL = 4.0f;
    private float apO;
    private float apP;
    private float apQ;
    private boolean dZQ = false;
    private boolean dZR = false;
    private boolean dZS = false;
    private Map aDg = kvs.cgz();

    public ctw(bdf bdf2) {
        super(bdf2);
    }

    public void bg(boolean bl2) {
        this.aDh = bl2;
    }

    public void eQ(boolean bl2) {
        this.dZO = bl2;
    }

    public void eR(boolean bl2) {
        this.dZP = bl2;
    }

    public void dM(float f2) {
        this.apO = f2;
        this.dZQ = true;
    }

    public void dN(float f2) {
        this.apP = f2;
        this.dZR = true;
    }

    public void dO(float f2) {
        this.apQ = f2;
        this.dZS = true;
    }

    public void dP(float f2) {
        this.apK = f2;
    }

    public void dQ(float f2) {
        this.apL = f2;
    }

    @Override
    public final void xQ() {
        assert (this.nH != null);
        assert (this.nH.Jr() != null);
        assert (this.hpH != null);
        igp igp2 = (igp)this.MessageDelegator.ef(3329);
        igp2.Cn(8);
        igp2.i(this.GUID);
        igp2.c(this.nH.Jr());
        igp2.jV(this.hpH);
        this.MessageDelegator.a(igp2);
    }

    @Override
    public final void xR() {
        assert (this.nH != null);
        assert (this.nH.Jr() != null);
        assert (this.hpH == null);
        afq afq2 = (afq)this.MessageDelegator.ef(3341);
        afq2.awP = true;
        afq2.ada = this.GUID;
        afq2.bT = this.nH.Jr();
        afq2.Type = 961;
        if (this.dZQ) {
            afq2.Type |= 0x400;
            afq2.apO = this.apO;
        }
        if (this.dZR) {
            afq2.Type |= 0x800;
            afq2.apP = this.apP;
        }
        if (this.dZS) {
            afq2.Type |= 0x1000;
            afq2.apQ = this.apQ;
        }
        afq2.V = true;
        afq2.apF = this.aDh;
        afq2.apM = this.dZO;
        afq2.apN = this.dZP;
        afq2.apK = this.apK;
        afq2.apL = this.apL;
        this.MessageDelegator.a(afq2);
        this.aDg.put(afq2.getGUID(), afq2);
    }

    @Override
    public final void xS() {
        assert (this.nH != null);
        assert (this.nH.Jr() != null);
        assert (this.hpH != null);
    }

    @Override
    public final void receiveResponse(SFResponseBase sFResponseBase) {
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

    @Override
    public final void xT() {
        assert (this.nH != null);
        assert (this.hpH != null);
        afq afq2 = (afq)this.MessageDelegator.ef(3341);
        afq2.i(this.GUID);
        afq2.Type = 2;
        afq2.c(this.hpH);
        this.MessageDelegator.a(afq2);
        this.hpH = null;
    }

    @Override
    public final void f(mq mq2) {
        assert (this.nH != null);
        assert (mq2 != null);
        if (this.hpH == null) {
            return;
        }
        gag gag2 = (gag)this.MessageDelegator.ef(3349);
        gag2.i(this.GUID);
        gag2.c(this.hpH);
        gag2.vS = mq2.vS;
        gag2.apG = mq2.jI();
        gag2.Rotation = mq2.jJ();
        gag2.apH = mq2.vT;
        this.MessageDelegator.a(gag2);
    }

    @Override
    public final void g(mq mq2) {
        Object object;
        assert (this.nH != null);
        assert (mq2 != null);
        if (this.hpH == null) {
            return;
        }
        if (hip.bqA()) {
            object = mq2.jI();
            ((eog)object).x = (int)((float)((eog)object).x + 65536.0f);
            mq2 = new mq(mq2.vS, (eog)object, mq2.jJ(), mq2.vT);
        }
        object = (afq)this.MessageDelegator.ef(3341);
        ((jad)object).i(this.GUID);
        ((afq)object).Type = 8;
        ((zc)object).c(this.hpH);
        ((afq)object).vS = mq2.vS;
        ((afq)object).apG = mq2.jI();
        ((afq)object).Rotation = mq2.jJ();
        ((afq)object).apH = mq2.vT;
        this.MessageDelegator.a((jad)object);
    }

    private void a(cdg cdg2) {
        jad jad2 = (jad)this.aDg.remove(cdg2.gJ());
        if (jad2 == null) {
            dkh.c(5, "SFAnimationStreamControllerManager", "handlePhysicsResponse() Could not find request " + cdg2.gJ());
            return;
        }
        if (cdg2.getResult() != 0) {
            if (this.hpH == null) {
                dkh.c(5, "SFAnimationStreamControllerManager", "handlePhysicsResponse() StreamController could not be created: " + cdg2.getResult());
            }
            dkh.c(5, "SFAnimationStreamControllerManager", "handlePhysicsResponse() Something went wrong. ErrorCode=" + cdg2.getResult());
            return;
        }
        switch (jad2.getRequestType()) {
            case 3341: {
                if (this.hpH != null) {
                    dkh.c(5, "SFAnimationStreamControllerManager", "handlePhysicsResponse() StreamControllerGUID is already set.");
                    return;
                }
                this.hpH = cdg2.Jr();
                this.xQ();
                break;
            }
            default: {
                dkh.c(5, "SFAnimationStreamControllerManager", "handlePhysicsResponse() Unhandled physicsresponse with RequestType=" + jad2.getRequestType());
                dkh.c(5, "SFAnimationStreamControllerManager", "handlePhysicsResponse() GUID=" + this.GUID + " MeshObject=" + this.nH.getGUID());
                return;
            }
        }
    }
}

