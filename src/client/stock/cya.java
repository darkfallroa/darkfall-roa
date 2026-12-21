// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.physicalobject.SFPhysicalObject;

public abstract class cya
extends cys {
    protected cmo skr = null;
    protected bbm sec = null;

    public cya(boolean bl) {
        super(bl);
        this.ObjectType = 84;
        this.skr = bl ? new cms(this) : new cmq(this);
    }

    public final cmo hpm() {
        return this.skr;
    }

    @Override
    public final cnx hah() {
        return this.skr;
    }

    public void aab(cnw cnw2, boolean bl) {
    }

    @Override
    public void initialize() {
        super.initialize();
        this.skr.setGUID(this.MessageDelegator.kbu());
        this.MessageDelegator.aaa(this.skr);
    }

    @Override
    public void setScheduledForRemoval() {
        super.setScheduledForRemoval();
        this.skr.setActive(false);
        this.MessageDelegator.aoi(this.skr.getGUID());
    }

    @Override
    public void aap(SFPhysicalObject sFPhysicalObject) {
        super.aap(sFPhysicalObject);
        cya cya2 = (cya)sFPhysicalObject;
        if (this.skr != null) {
            this.skr.aab(cya2.hpm());
        }
    }

    public bbm hpn() {
        return this.sec;
    }

    public void aaa(bbm bbm2) {
        this.sec = bbm2;
    }
}

