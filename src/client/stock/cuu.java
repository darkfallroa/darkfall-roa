// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.SFObject;
import spenefett.gamelogic.framework.object.physicalobject.SFPhysicalObject;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFGameTime;

public abstract class cuu
extends css
implements cpc {
    public static int rps = 0;
    protected final cog rpt;

    public cuu(boolean bl) {
        super(bl);
        this.ObjectType = 114;
        this.rpt = this.qva ? new cok((cux)this) : new coi((cuv)this);
    }

    public final cog hfk() {
        return this.rpt;
    }

    public abstract cps hcb();

    public abstract void aaa(cps var1);

    public abstract dge hfl();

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
    public void cleanUp() {
        super.cleanUp();
        if (SFDarkfallConfig.saf()) {
            --rps;
        }
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        super.doTick(sFGameTime);
        if (this.hag() != null) {
            this.hag().fos().abf(sFGameTime);
        }
        this.rpt.doTick(sFGameTime);
    }

    public final cub hfm() {
        return (cub)((Object)this.hap());
    }

    @Override
    public final cnx hah() {
        return this.rpt;
    }

    @Override
    public void initialize() {
        super.initialize();
        this.rpt.setGUID(this.MessageDelegator.kbu());
        this.MessageDelegator.aaa(this.rpt);
        if (SFDarkfallConfig.saf()) {
            ++rps;
        }
    }

    @Override
    public final boolean gwg() {
        return this.gvx().ada(10928);
    }

    @Override
    public int ayu() {
        return this.gvx().adj(11104);
    }

    @Override
    public final boolean dph() {
        return true;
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
        this.rpt.setActive(false);
        this.MessageDelegator.aoi(this.rpt.getGUID());
    }

    @Override
    public void any(boolean bl) {
    }

    @Override
    public void aap(SFPhysicalObject sFPhysicalObject) {
        super.aap(sFPhysicalObject);
        cuu cuu2 = (cuu)sFPhysicalObject;
        this.rpt.aab(cuu2.hfk());
    }

    @Override
    public void gwn() {
        super.gwn();
        if (!this.qva) {
            ((coi)this.rpt).gpw();
        }
    }

    public void hfn() {
        this.hay();
    }

    public void aov(boolean bl) {
        this.aok(bl);
    }

    public void hfo() {
        this.haz();
    }

    public void hfp() {
        this.hbb();
    }

    public void hfq() {
        this.hbc();
    }

    public void hfr() {
        this.hbd();
    }

    public void hfs() {
        this.hba();
    }
}

