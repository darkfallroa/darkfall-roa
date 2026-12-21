// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.response.SFResponseBase;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;
import spenefett.util.SFVector3;

public class lnn
extends esw
implements lct {
    private final ger jsc;
    private final bjq lor;
    private static final double hRg = 15.0;
    private static final SFVector3 bnO = new SFVector3(0.0, -1.0, 0.0);
    private static final float eS = 2000.0f;
    private SFGUID los;
    private int lot = -1;
    private double lou = 0.0;
    private double hRk = 0.0;
    private dho hRl = null;
    private lkj lov = null;
    private static final boolean low = false;

    public lnn(ger ger2, bjq bjq2) {
        this.jsc = ger2;
        this.lor = bjq2;
        this.lou = -this.lor.Ox();
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        this.cnL();
    }

    public boolean cnI() {
        if (!this.cnJ()) {
            return false;
        }
        if (this.los == null) {
            return false;
        }
        this.mO(this.los);
        this.los = null;
        return true;
    }

    private boolean cnJ() {
        if (this.los != null) {
            return true;
        }
        return this.lov != null;
    }

    private boolean cnK() {
        return this.hRl != null;
    }

    private void cnL() {
        if (this.cnJ()) {
            if (this.lou + (double)this.lor.Ow() < this.MessageDelegator.yx().TotalTime && this.los != null) {
                this.mO(this.los);
                this.los = null;
            }
        } else if (!this.cnK() && this.lou + (double)this.lor.Ox() < this.MessageDelegator.yx().TotalTime && this.hRk + 15.0 < this.MessageDelegator.yx().TotalTime) {
            this.hRk = this.MessageDelegator.yx().TotalTime;
            this.bnL();
        }
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.caC()) {
            case 25346: {
                this.c((dh)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    @Override
    public void receiveResponse(SFResponseBase sFResponseBase) {
        switch (sFResponseBase.azW()) {
            case 4866: {
                this.handleLineContainmentResponse((bpi)sFResponseBase);
                break;
            }
            default: {
                super.receiveResponse(sFResponseBase);
            }
        }
    }

    private void c(dh dh2) {
        assert (this.lov != null);
        assert (this.los == null);
        assert (dh2.bS() != null);
        this.los = dh2.bS();
        this.lou = this.MessageDelegator.yx().TotalTime;
        this.lov = null;
        this.jsc.a(this.los, this);
    }

    private void mO(SFGUID sFGUID) {
        assert (sFGUID != null);
        SFGUID sFGUID2 = null;
        sFGUID2 = hip.bqA() ? bvd.cWP : bvd.i(bvd.cWP, this.lot);
        kdc kdc2 = (kdc)this.MessageDelegator.a(25347, this.getGUID(), sFGUID2);
        kdc2.aQ(false);
        kdc2.k(sFGUID);
        this.MessageDelegator.w(kdc2);
        this.jsc.b(sFGUID, this);
    }

    private SFVector3 bnK() {
        float f2 = hip.idR.x;
        float f3 = hip.idR.z;
        float f4 = izc.lerp(-f2, f2, (float)Math.random());
        float f5 = izc.lerp(-f3, f3, (float)Math.random());
        return new SFVector3(f4, 1000.0f, f5);
    }

    private void bnL() {
        SFVector3 sFVector3 = this.bnK();
        dho dho2 = (dho)this.MessageDelegator.ef(2818);
        dho2.fk(true);
        dho2.fl(false);
        dho2.ada = this.GUID;
        dho2.hdj = 0;
        dho2.nR(1);
        dho2.nS(2);
        dho2.r(sFVector3);
        dho2.Y(bnO);
        dho2.setLength(2000.0f);
        this.MessageDelegator.a(dho2);
        this.hRl = dho2;
    }

    private void handleLineContainmentResponse(bpi bpi2) {
        assert (this.hRl != null);
        this.hRl = null;
        if (bpi2.ResourceTypes == null) {
            return;
        }
        if (bpi2.ResourceTypes.length <= 0) {
            return;
        }
        if (bpi2.ResourceTypes.length != 1) {
            // empty if block
        }
        if (bpi2.ResourceTypes[0] != lft.laB && bpi2.ResourceTypes[0] != lft.lbo && bpi2.ResourceTypes[0] != lft.laC) {
            return;
        }
        assert (bpi2.cKs[0] != null);
        if (!this.lor.Oy().isConstraintSatisfied(bpi2.cKs[0])) {
            return;
        }
        this.cZ(bpi2.cKs[0]);
    }

    private void cZ(SFVector3 sFVector3) {
        assert (this.lov == null);
        SFGUID sFGUID = null;
        if (hip.bqA()) {
            sFGUID = bvd.cWP;
        } else {
            this.lot = this.jsc.Ua();
            sFGUID = bvd.i(bvd.cWP, this.lot);
        }
        lkj lkj2 = (lkj)this.MessageDelegator.a(25345, this.getGUID(), sFGUID);
        lkj2.j(0);
        lkj2.S(this.lor.br());
        lkj2.setPosition(sFVector3);
        float f2 = (float)(Math.PI * Math.random());
        lkj2.setRotation(new jei(new SFVector3(0.0f, f2, 0.0f)));
        lkj2.ep(true);
        lkj2.eu(null);
        this.MessageDelegator.w(lkj2);
        this.lov = lkj2;
    }
}

