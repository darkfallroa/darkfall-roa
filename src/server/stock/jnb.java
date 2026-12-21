// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.physicalobject.useableobject.SFGunTank$SFGunTankType;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.resource.response.SFResourceResponseBase;
import spenefett.response.SFResponseBase;
import spenefett.util.SFGUID;

public class jnb
extends mp {
    protected hsd jKO = null;
    protected double jKP = 0.0;
    protected kud jKQ = null;
    private boolean jKR = false;
    private static final int jKS = 0;
    private static final int jKT = 1;
    private int jKU = 0;
    private int jKV = 0;
    private int iSl = 0;
    private SFGunTank$SFGunTankType jKW;
    private lbu jKX = null;

    public jnb(boolean bl2) {
        super(bl2);
        this.ObjectType = 93;
        this.jKQ = bl2 ? new get(this) : new dgj(this);
        this.jKX = new lbu(this);
        this.jKW = SFGunTank$SFGunTankType.NONE;
    }

    private void bSx() {
        if (this.jKW != SFGunTank$SFGunTankType.NONE) {
            return;
        }
        if (ResourceTree == null) {
            return;
        }
        this.jKW = ResourceTree.isDescendant(this.br(), lft.lcZ) ? SFGunTank$SFGunTankType.FUN : SFGunTank$SFGunTankType.WAR;
    }

    @Override
    public final bga iH() {
        return this.jKQ;
    }

    @Override
    public final boolean bbd() {
        this.bSx();
        return this.jKW == SFGunTank$SFGunTankType.FUN;
    }

    @Override
    public final boolean bbe() {
        this.bSx();
        return this.jKW == SFGunTank$SFGunTankType.WAR;
    }

    public final kud bSy() {
        return this.jKQ;
    }

    public hsd bSz() {
        return this.jKO;
    }

    public void a(hsd hsd2) {
        this.jKO = hsd2;
    }

    public float LL() {
        if (this.jKO == null) {
            return 0.0f;
        }
        return this.jKO.bvs();
    }

    public void b(keb keb2, boolean bl2) {
    }

    @Override
    public void initialize() {
        if (!this.Initialized) {
            super.initialize();
            this.jKQ.setGUID(this.MessageDelegator.DT());
            this.MessageDelegator.a(this.jKQ);
            this.Initialized = true;
        }
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.caC()) {
            case 1042: {
                this.a((byb)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    @Override
    public void receiveResourceResponse(SFResourceResponseBase sFResourceResponseBase) {
        switch (sFResourceResponseBase.aFn()) {
            default: 
        }
        super.receiveResourceResponse(sFResourceResponseBase);
    }

    @Override
    public void receiveResponse(SFResponseBase sFResponseBase) {
        super.receiveResponse(sFResponseBase);
    }

    @Override
    public void setScheduledForRemoval() {
        super.setScheduledForRemoval();
        this.jKQ.setActive(false);
        this.MessageDelegator.bv(this.jKQ.getGUID());
    }

    @Override
    protected void f(gcu gcu2) {
        super.f(gcu2);
        jnb jnb2 = (jnb)gcu2;
        if (this.jKQ != null) {
            this.jKQ.b(jnb2.bSy());
        }
    }

    public final void b(float f2, float f3, int n2) {
        assert (!this.ServerObject);
        assert (f2 > 0.0f);
        assert (f3 > 0.0f);
        assert (n2 > 0);
        assert (this.jKX != null);
        byb byb2 = (byb)this.MessageDelegator.a(1042, this.GUID, this.iR());
        byb2.dfc = f2;
        byb2.dfd = f3;
        byb2.brT = n2;
        this.MessageDelegator.w(byb2);
        this.jKX.a(f2, f3, n2);
    }

    public final void a(float f2, float f3, int[] nArray) {
        assert (!this.ServerObject);
        assert (f2 > 0.0f);
        assert (f3 > 0.0f);
        assert (nArray != null);
        assert (nArray.length > 0);
        assert (this.jKX != null);
        if (nArray.length == 0) {
            return;
        }
        byb byb2 = (byb)this.MessageDelegator.a(1042, this.GUID, this.iR());
        byb2.dfc = f2;
        byb2.dfd = f3;
        byb2.brU = nArray;
        this.MessageDelegator.w(byb2);
    }

    private void a(byb byb2) {
        assert (this.ServerObject);
        if (this.bu() == null) {
            return;
        }
        if (byb2.dfc <= 0.0f) {
            return;
        }
        if (byb2.dfd <= 0.0f) {
            return;
        }
        float f2 = 0.0f;
        float f3 = this.aup().q(352);
        float f4 = this.aup().ps(352);
        if (byb2.brT > 0) {
            this.jKX.a(byb2.dfc, byb2.dfd, byb2.brT);
        } else {
            assert (byb2.brU != null);
            assert (byb2.brU.length > 0);
            this.jKX.a(byb2.dfc, byb2.dfd, byb2.brU);
            float f5 = this.jKX.a(byb2.dfc, byb2.dfd, byb2.brU, f3, f4);
            if (f5 > 0.0f) {
                f5 = -f5;
                int n2 = 352;
                int n3 = mk.uq;
                int n4 = arc.aQQ;
                this.a(n2, n3, this.br(), n4, f5, null);
            }
        }
    }

    private void gK(int n2) {
        assert (n2 > 0);
        SFGUID sFGUID = bvd.cZb;
        Object var3_3 = null;
        if (this.ServerObject) {
            sFGUID = bvd.cZc;
        }
        gmp gmp2 = (gmp)this.MessageDelegator.a(13057, this.GUID, sFGUID);
        gmp2.SpecialEffectType = lut.lxJ;
        gmp2.TargetObjectGUID = this.bu().getGUID();
        gmp2.TargetPosition = this.bu().getPosition();
        gmp2.IgnoreSubscriberGUID = var3_3;
        this.MessageDelegator.w(gmp2);
    }
}

