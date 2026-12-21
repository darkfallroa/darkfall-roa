// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Map;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGameTime;
import spenefett.util.SFVector3;

public class cxr
extends cxo
implements cgj {
    private cqp qxp = null;
    private cgi qxr = null;
    private bsm qxq = new bsm(this);
    private static final double sjw = 10.0;
    private static final int sjx = 10;
    private static final double sjy = 10.0;
    private double sjz = 0.0;
    private int ska = 0;
    private int dah = 0;
    private Map skb = ner.rzk();

    public cxr() {
        super(true);
    }

    @Override
    public final bsh gwl() {
        return this.qxq;
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        super.doTick(sFGameTime);
        this.qxq.abe(sFGameTime);
    }

    public int hox() {
        return 10;
    }

    protected boolean gzg() {
        if (!this.gwi()) {
            return false;
        }
        if (this.sjz + 10.0 > this.MessageDelegator.fcs().TotalTime) {
            return false;
        }
        return this.ska < 10;
    }

    @Override
    public void initialize() {
        this.sjz = this.MessageDelegator.fcs().TotalTime;
        super.initialize();
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        if (this.qxr == null || !this.qxr.aaa(sFMessageBase, this)) {
            switch (sFMessageBase.kor()) {
                case 24580: {
                    this.aad((hbd)sFMessageBase);
                    break;
                }
                case 9251: {
                    this.aab((fov)sFMessageBase);
                    break;
                }
                default: {
                    super.receiveMessage(sFMessageBase);
                }
            }
        }
    }

    @Override
    public void cleanUp() {
        super.cleanUp();
    }

    public void gxe() {
        this.gwm();
    }

    public final cqp hoy() {
        return this.qxp;
    }

    public final void aae(cqp cqp2) {
        this.qxp = cqp2;
    }

    public final cgi hoz() {
        return this.qxr;
    }

    public final void aad(cgi cgi2) {
        this.qxr = cgi2;
    }

    @Override
    public void aaf(afu afu2) {
        if (afu2.getType() == 352) {
            bsc bsc2 = (bsc)this.qxq.exz();
            if (bsc2 != null) {
                this.qxq.aaa(5, bsc2);
            }
            if (this.qxp != null) {
                this.qxp.aad(this);
            }
        }
        super.aaf(afu2);
    }

    @Override
    public void aad(afu afu2, float f) {
        super.aad(afu2, f);
        if (this.qxp != null) {
            this.qxp.aaa(this, afu2);
        }
    }

    @Override
    public void gwm() {
        super.gwm();
    }

    private void aad(hbd hbd2) {
        hbe hbe2 = (hbe)this.MessageDelegator.aap(24581, this.getGUID(), hbd2.aej());
        this.MessageDelegator.aab(hbd2, hbe2);
        if (!this.gzg()) {
            hbe2.agn = 1;
            this.MessageDelegator.abd(hbe2);
            return;
        }
        int n = this.dah++;
        hbj[] hbjArray = new hbj[]{hbd2, hbe2};
        this.skb.put(n, hbjArray);
        fou fou2 = (fou)this.MessageDelegator.aap(9250, this.GUID, hbd2.SourceObjectGUID);
        fou2.blt(n);
        fou2.awv(true);
        fou2.agv(10.0);
        this.MessageDelegator.abd(fou2);
    }

    private void aab(fov fov2) {
        hbj[] hbjArray = (hbj[])this.skb.remove(fov2.hqo());
        if (hbjArray == null) {
            return;
        }
        hbd hbd2 = (hbd)hbjArray[0];
        hbe hbe2 = (hbe)hbjArray[1];
        hbe2.agn = fov2.lcb() ? 4 : 0;
        this.MessageDelegator.abd(hbe2);
    }

    public void aad(int n, SFVector3 sFVector3, nir nir2) {
        gsk gsk2 = (gsk)this.MessageDelegator.aap(13057, this.getGUID(), net.bpfx);
        gsk2.setSpecialEffectType(n);
        gsk2.setSourceObjectGUID(null);
        gsk2.setTargetObjectGUID(null);
        gsk2.setSourceRotation(nir2);
        if (nir2 != null) {
            gsk2.ctm(4);
        }
        gsk2.adm(sFVector3);
        this.MessageDelegator.abd(gsk2);
    }
}

