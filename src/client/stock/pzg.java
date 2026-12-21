// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.physicalobject.SFPhysicalObject;
import spenefett.gamelogic.framework.object.specialeffect.SFSpecialEffectConstants;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;
import spenefett.util.SFVector3;

public class pzg
extends SFPhysicalObject
implements cgj {
    private static final String ccfg = "se_sea_waterspout";
    private SFGUID ccfh = null;
    private SFGUID ccfi = null;
    private int ccfj = 0;
    private static final int ccfk = 300;
    private float ccfl = Float.NaN;
    private float ccfm = Float.NaN;
    private float ccfn = Float.NaN;

    public pzg(boolean bl) {
        super(bl);
        this.ObjectType = 164;
    }

    public void abg(float f, float f2, float f3) {
        cjc cjc2 = this.gdz();
        if (cjc2 == null) {
            return;
        }
        if (this.gvu()) {
            cjc2.adp(new SFVector3(f, f2, f3));
            cjc2.gbk();
        } else {
            cjc2.ado(new SFVector3(f, f2, f3));
        }
    }

    public SFGUID ujz() {
        cjc cjc2 = this.gdz();
        if (cjc2 == null) {
            return null;
        }
        return cjc2.getGUID();
    }

    @Override
    public void gwm() {
        super.gwm();
        if (this.gvu()) {
            return;
        }
        this.uka();
    }

    @Override
    public void gwn() {
        super.gwn();
        if (!this.gvu()) {
            this.ukb();
        }
    }

    @Override
    public void setScheduledForRemoval() {
        super.setScheduledForRemoval();
        if (!this.gvu()) {
            this.ukb();
        }
    }

    private void uka() {
        if (this.gvu() || this.ccfh != null) {
            return;
        }
        cjc cjc2 = this.gdz();
        if (cjc2 == null || cjc2.getGUID() == null) {
            return;
        }
        int n = SFSpecialEffectConstants.ago(ccfg);
        if (n <= 0) {
            return;
        }
        this.ccfh = this.MessageDelegator.azx(net.bpfw);
        gsk gsk2 = (gsk)this.MessageDelegator.aap(13057, this.getGUID(), net.bpfw);
        if (gsk2 == null) {
            this.ccfh = null;
            return;
        }
        gsk2.SpecialEffectType = n;
        gsk2.hjp = this.ccfh;
        gsk2.StartTime = 0.0;
        gsk2.ajti = true;
        gsk2.TargetPosition = cjc2.gav();
        gsk2.ajtk = 0;
        gsk2.ayt(true);
        this.MessageDelegator.abd(gsk2);
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        if (!this.gvu() && sFMessageBase instanceof gse) {
            gse gse2 = (gse)sFMessageBase;
            if (this.ccfh != null && this.ccfh.equals(gse2.hjp)) {
                this.ccfi = gse2.MainObjectGUID;
            }
            return;
        }
        super.receiveMessage(sFMessageBase);
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        super.doTick(sFGameTime);
        if (this.gvu()) {
            return;
        }
        if (this.ccfi == null) {
            if (this.ccfh != null && ++this.ccfj >= 300) {
                this.ukb();
                this.ccfj = 0;
                this.uka();
            }
            return;
        }
        this.ccfj = 0;
        cjc cjc2 = this.gdz();
        if (cjc2 == null || cjc2.gav() == null) {
            return;
        }
        SFVector3 sFVector3 = cjc2.gav();
        if (sFVector3.x == this.ccfl && sFVector3.y == this.ccfm && sFVector3.z == this.ccfn) {
            return;
        }
        this.ccfl = sFVector3.x;
        this.ccfm = sFVector3.y;
        this.ccfn = sFVector3.z;
        miz miz2 = (miz)this.MessageDelegator.aae(1025);
        miz2.bjk(false);
        miz2.avf(false);
        miz2.blac = 8;
        miz2.ahm(this.ccfi);
        miz2.blu(this.ccfi);
        miz2.blad = sFVector3.x;
        miz2.blae = sFVector3.y;
        miz2.blaf = sFVector3.z;
        miz2.blag = 1.0f;
        this.MessageDelegator.aaa(miz2);
    }

    private void ukb() {
        if (this.gvu() || this.ccfh == null) {
            return;
        }
        gsm gsm2 = (gsm)this.MessageDelegator.aap(13058, this.getGUID(), net.bpfw);
        if (gsm2 != null) {
            gsm2.ajtn = 1;
            gsm2.hjp = this.ccfh;
            this.MessageDelegator.abd(gsm2);
            this.ccfl = Float.NaN;
            this.ccfm = Float.NaN;
            this.ccfn = Float.NaN;
        }
        this.ccfh = null;
        this.ccfi = null;
    }

    public void xqv() {
        cjc cjc2 = this.gdz();
        if (cjc2 == null || this.getGUID() == null || cjc2.getGUID() == null) {
            return;
        }
        this.aam(1027, this.getGUID(), cjc2.getGUID());
    }
}

