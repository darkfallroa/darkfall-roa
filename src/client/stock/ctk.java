// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.SFObject;
import spenefett.gamelogic.framework.object.physicalobject.SFPhysicalObject;
import spenefett.util.SFGameTime;

public abstract class ctk
extends ctn
implements cpc {
    protected final cnk rfv;

    public ctk(boolean bl) {
        super(bl);
        this.ObjectType = 112;
        this.rfv = this.qva ? new cnn((ctm)this) : new cnm((ctl)this);
    }

    public final cnk hca() {
        return this.rfv;
    }

    public abstract cps hcb();

    public abstract void aaa(cps var1);

    @Override
    public final void addRelation(dyr dyr2) {
        if (dyr2 == null) {
            return;
        }
        if (dyr2.ccb().equals(this.GUID) && dyr2.ccc().equals(this.GUID)) {
            return;
        }
        switch (dyr2.getRelationType()) {
            case 1034: {
                SFObject sFObject = this.MessageDelegator.aad(dyr2.ccc());
                if (sFObject == null) {
                    return;
                }
                if (!(sFObject instanceof cps)) {
                    return;
                }
                if (this.hcb() == null) {
                    this.aaa((cps)sFObject);
                    this.hcb().aaa(this);
                    break;
                }
                if (this.hcb().getGUID().equals(sFObject.getGUID())) {
                    return;
                }
                this.aaa((cps)sFObject);
                this.hcb().aaa(this);
                break;
            }
            default: {
                super.addRelation(dyr2);
            }
        }
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        super.doTick(sFGameTime);
        this.rfv.doTick(sFGameTime);
    }

    @Override
    public final cnx hah() {
        return this.rfv;
    }

    @Override
    public void initialize() {
        super.initialize();
        this.rfv.setGUID(this.MessageDelegator.kbu());
        this.MessageDelegator.aaa(this.rfv);
    }

    @Override
    public final void removeRelation(dyr dyr2) {
        if (dyr2 == null) {
            return;
        }
        if (dyr2.ccb().equals(this.GUID) && dyr2.ccc().equals(this.GUID)) {
            return;
        }
        switch (dyr2.getRelationType()) {
            case 1034: {
                if (this.hcb() == null) {
                    return;
                }
                if (!this.hcb().getGUID().equals(dyr2.ccc())) {
                    return;
                }
                this.aaa((cps)null);
                break;
            }
            default: {
                super.removeRelation(dyr2);
            }
        }
    }

    @Override
    public void setScheduledForRemoval() {
        super.setScheduledForRemoval();
        this.rfv.setActive(false);
        this.MessageDelegator.aoi(this.rfv.getGUID());
    }

    @Override
    public final void any(boolean bl) {
    }

    @Override
    public void aap(SFPhysicalObject sFPhysicalObject) {
        super.aap(sFPhysicalObject);
        ctk ctk2 = (ctk)sFPhysicalObject;
        this.rfv.aab(ctk2.hah());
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

