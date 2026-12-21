// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.physicalobject.SFPhysicalObject;
import spenefett.util.SFGameTime;

public abstract class cth
extends ctn {
    protected final cng rfq;

    public cth(boolean bl) {
        super(bl);
        this.ObjectType = 111;
        this.rfq = this.qva ? new cnj((ctj)this) : new cni((cti)this);
    }

    public final cng hbz() {
        return this.rfq;
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        super.doTick(sFGameTime);
        this.rfq.doTick(sFGameTime);
    }

    @Override
    public final cnx hah() {
        return this.rfq;
    }

    @Override
    public void initialize() {
        super.initialize();
        this.rfq.setGUID(this.MessageDelegator.kbu());
        this.MessageDelegator.aaa(this.rfq);
    }

    @Override
    public void setScheduledForRemoval() {
        super.setScheduledForRemoval();
        this.rfq.setActive(false);
        this.MessageDelegator.aoi(this.rfq.getGUID());
    }

    @Override
    public void aap(SFPhysicalObject sFPhysicalObject) {
        super.aap(sFPhysicalObject);
        cth cth2 = (cth)sFPhysicalObject;
        this.rfq.aab(cth2.hah());
    }

    public void hbp() {
        this.hay();
    }

    public void aol(boolean bl) {
        this.aok(bl);
    }

    public void hbq() {
        this.haz();
    }

    public void hbr() {
        this.hbc();
    }

    public void hbs() {
        this.hbd();
    }
}

