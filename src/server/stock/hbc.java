// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.response.SFResponseBase;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;
import spenefett.util.SFVector3;

public class hbc
extends esw
implements lct {
    private SFGUID hRe = null;
    private int hRf = -1;
    private static final double hRg = 5.0;
    private static final double hRh = 3600.0;
    private static final double hRi = 3000.0;
    private static final SFVector3 bnO = new SFVector3(0.0, -1.0, 0.0);
    private static final float eS = 2000.0f;
    private double hRj = -3000.0;
    private double hRk = 0.0;
    private dho hRl = null;
    private hyl hRm = null;
    private final bon hRn;
    private static final boolean hRo = false;

    public hbc(bon bon2) {
        assert (bon2 != null);
        this.hRn = bon2;
    }

    public boolean bnG() {
        if (this.hRe != null) {
            return true;
        }
        return this.hRm != null;
    }

    public boolean bnH() {
        return this.hRl != null;
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        this.bnJ();
    }

    public void remove() {
        if (this.hRe != null) {
            this.iC(this.hRe);
            this.hRe = null;
        }
        this.MessageDelegator.bv(this.getGUID());
    }

    @Override
    public void initialize() {
        super.initialize();
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.caC()) {
            case 19458: {
                this.c((hgk)sFMessageBase);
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

    public boolean bnI() {
        if (!this.bnG()) {
            return false;
        }
        if (this.hRe == null) {
            return false;
        }
        this.iC(this.hRe);
        this.hRe = null;
        return true;
    }

    @Override
    public void cleanUp() {
        super.cleanUp();
    }

    private void bnJ() {
        if (this.bnG()) {
            if (this.hRj + 3600.0 < this.MessageDelegator.yx().TotalTime && this.hRe != null) {
                this.iC(this.hRe);
                this.hRe = null;
            }
        } else if (!this.bnH() && this.hRj + 3000.0 < this.MessageDelegator.yx().TotalTime && this.hRk + 5.0 < this.MessageDelegator.yx().TotalTime) {
            this.hRk = this.MessageDelegator.yx().TotalTime;
            this.bnL();
        }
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
        this.bS(bpi2.cKs[0]);
    }

    private void bS(SFVector3 sFVector3) {
        assert (this.hRm == null);
        SFGUID sFGUID = null;
        if (hip.bqA()) {
            sFGUID = bvd.cWB;
        } else {
            this.hRf = this.hRn.Ua();
            sFGUID = bvd.i(bvd.cWB, this.hRf);
        }
        hyl hyl2 = (hyl)this.MessageDelegator.a(19457, this.getGUID(), sFGUID);
        hyl2.j(0);
        hyl2.S(lft.lag);
        hyl2.setPosition(sFVector3);
        float f2 = (float)(Math.PI * Math.random());
        hyl2.setRotation(new jei(new SFVector3(0.0f, f2, 0.0f)));
        hyl2.ep(true);
        hyl2.eu(null);
        this.MessageDelegator.w(hyl2);
        this.hRm = hyl2;
    }

    private void c(hgk hgk2) {
        assert (this.hRm != null);
        assert (this.hRe == null);
        assert (hgk2.pR() != null);
        this.hRe = hgk2.pR();
        this.hRj = this.MessageDelegator.yx().TotalTime;
        this.hRm = null;
        this.hRn.a(this.hRe, this);
    }

    private void iC(SFGUID sFGUID) {
        assert (sFGUID != null);
        SFGUID sFGUID2 = null;
        sFGUID2 = hip.bqA() ? bvd.cWB : bvd.i(bvd.cWB, this.hRf);
        cjx cjx2 = (cjx)this.MessageDelegator.a(19459, this.getGUID(), sFGUID2);
        cjx2.ex(false);
        cjx2.aw(sFGUID);
        this.MessageDelegator.w(cjx2);
        this.hRn.b(sFGUID, this);
    }
}

