// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.physicalobject.SFPhysicalObject;
import spenefett.util.SFGameTime;
import spenefett.util.SFGamelogicInfo;

public class crq
extends SFPhysicalObject
implements cgj {
    protected bbl qvu = null;
    protected cqu qyw = null;

    public crq(boolean bl) {
        super(bl);
        this.ObjectType = 99;
    }

    public final bbl gxv() {
        return this.qvu;
    }

    public final void aab(bbl bbl2) {
        this.qvu = bbl2;
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        super.doTick(sFGameTime);
        if (this.qyw != null) {
            this.qyw.doTick(sFGameTime);
        }
    }

    @Override
    public void cleanUp() {
        super.cleanUp();
        if (this.qyw != null) {
            this.qyw.remove();
            this.qyw = null;
        }
    }

    @Override
    public void gwm() {
        super.gwm();
        bbl bbl2 = (bbl)SFGamelogicInfo.sdp().get(this.getResourceType());
        if (bbl2 == null) {
            assert (false);
            return;
        }
        this.qvu = bbl2;
        this.gxw();
    }

    private void gxw() {
        afm afm2 = this.gvx().acx(1408);
        if (afm2 == null) {
            return;
        }
        if (!(afm2 instanceof afs)) {
            nhv.aav(5, "SFBuildingServer", "handleObjectInitialized() Not a boolean attribute");
            assert (false);
            return;
        }
        if (this.qvu.coy() == null) {
            assert (false);
            return;
        }
        afs afs2 = (afs)afm2;
        this.qyw = new cqu(this);
        this.qyw.aod(afs2.aoa());
        this.qyw.setMeshXML(this.qvu.coy());
        this.qyw.setGUID(this.MessageDelegator.kbu());
        this.MessageDelegator.aaa(this.qyw);
    }

    public boolean gvj() {
        if (this.qyw == null) {
            return false;
        }
        return this.qyw.gvj();
    }

    public void gvk() {
        if (this.qyw == null) {
            return;
        }
        this.qyw.gvk();
    }

    public boolean gvq() {
        if (this.qyw == null) {
            return false;
        }
        return this.qyw.gvq();
    }
}

