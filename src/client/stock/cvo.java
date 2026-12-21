// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.physicalobject.SFPhysicalObject;
import spenefett.util.SFGameTime;
import spenefett.util.SFGamelogicInfo;

public class cvo
extends SFPhysicalObject
implements cgj {
    protected cvr rwm = null;
    protected cvq rwn = null;

    public cvo(boolean bl) {
        super(bl);
        this.ObjectType = 129;
    }

    @Override
    public void cleanUp() {
        super.cleanUp();
        if (this.rwn != null) {
            this.rwn.remove();
            this.rwn = null;
        }
    }

    public final cvr him() {
        return this.rwm;
    }

    public final void aaa(cvr cvr2) {
        this.rwm = cvr2;
    }

    @Override
    public void gwm() {
        super.gwm();
        cvr cvr2 = (cvr)SFGamelogicInfo.sek().get(this.getResourceType());
        if (cvr2 == null) {
            nhv.aav(5, "SFHouse", "handleMeshObjectAdded() HouseInfo == null: " + this.gwa());
            assert (false);
            return;
        }
        this.aaa(cvr2);
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        super.doTick(sFGameTime);
        if (this.rwn != null) {
            this.rwn.doTick(sFGameTime);
        }
    }
}

