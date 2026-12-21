// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.physicalobject.SFPhysicalObject;
import spenefett.util.SFGameTime;

public abstract class csy
extends ctn {
    protected final cmk rep;

    public csy(boolean bl) {
        super(bl);
        this.ObjectType = 125;
        this.rep = this.qva ? new cmn((cta)this) : new cmm((csz)this);
    }

    public final cmk hbo() {
        return this.rep;
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        super.doTick(sFGameTime);
        this.rep.doTick(sFGameTime);
    }

    @Override
    public final cnx hah() {
        return this.rep;
    }

    @Override
    public void initialize() {
        super.initialize();
        this.rep.setGUID(this.MessageDelegator.kbu());
        this.MessageDelegator.aaa(this.rep);
    }

    @Override
    public void setScheduledForRemoval() {
        super.setScheduledForRemoval();
        this.rep.setActive(false);
        this.MessageDelegator.aoi(this.rep.getGUID());
    }

    @Override
    public void aap(SFPhysicalObject sFPhysicalObject) {
        super.aap(sFPhysicalObject);
        csy csy2 = (csy)sFPhysicalObject;
        this.rep.aab(csy2.hah());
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

