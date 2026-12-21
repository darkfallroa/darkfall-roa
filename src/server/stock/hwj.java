// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.LinkedList;
import spenefett.gamelogic.framework.object.SFObject$States;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.response.SFResponseBase;
import spenefett.util.SFGameTime;
import spenefett.util.SFVector3;

public class hwj
extends esw
implements lct {
    public static final double iDo = 1.0;
    public static final int iDp = 300;
    public static final boolean iDq = false;
    private static final boolean iDr = false;
    private double iDs = 0.0;
    private LinkedList iDt = kvs.cgD();
    private LinkedList iDu = kvs.cgD();
    private int iDv = 0;
    private dho iDw = null;
    private static final SFVector3 bnO = new SFVector3(0.0, -1.0, 0.0);
    private static final float eS = 2000.0f;
    private static final SFVector3 iDx = new SFVector3(-8765.266, 274.4287, -16253.518);

    @Override
    public void initialize() {
        super.initialize();
        this.iDs = this.MessageDelegator.yx().TotalTime;
        this.Active = true;
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        if (this.MessageDelegator.aKm().aKn() != SFObject$States.RUNNING) {
            return;
        }
        while (!this.iDu.isEmpty() && !this.iDt.isEmpty()) {
            hlu hlu2 = (hlu)this.iDu.pollFirst();
            SFVector3 sFVector3 = (SFVector3)this.iDt.pollFirst();
            --this.iDv;
            this.a(hlu2, sFVector3);
        }
        if (this.iDv < 300 && sFGameTime.TotalTime - this.iDs >= 1.0 && this.iDw == null) {
            this.byu();
        }
    }

    private SFVector3 bnK() {
        float f2 = hip.idR.x;
        float f3 = hip.idR.z;
        float f4 = izc.lerp(-f2, f2, (float)Math.random());
        float f5 = izc.lerp(-f3, f3, (float)Math.random());
        return new SFVector3(f4, 1000.0f, f5);
    }

    private void byu() {
        assert (this.iDw == null);
        this.iDs = this.MessageDelegator.yx().TotalTime;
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
        this.iDw = dho2;
        this.MessageDelegator.a(dho2);
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.caC()) {
            case 6165: {
                this.iDu.add((hlu)sFMessageBase);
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

    private void handleLineContainmentResponse(bpi bpi2) {
        assert (this.iDw != null);
        this.iDw = null;
        if (bpi2.ResourceTypes == null || bpi2.ResourceTypes.length <= 0) {
            return;
        }
        if (bpi2.ResourceTypes.length != 1) {
            dkh.c(5, "SFTreasureMapManager", "handleLineContainmentResponse(): Multiple hits, wtf?");
            return;
        }
        if (bpi2.ResourceTypes[0] == lft.laC) {
            this.iDt.add(bpi2.cKs[0]);
            ++this.iDv;
        }
    }

    private void a(hlu hlu2, SFVector3 sFVector3) {
        cn cn2 = (cn)this.MessageDelegator.a(10757, this.getGUID(), hlu2.cC());
        avv avv2 = new avv();
        avv2.M(sFVector3);
        avv2.setType(10976);
        cn2.dF = avv2;
        this.MessageDelegator.d(cn2);
    }
}

