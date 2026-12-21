// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.physicalobject.SFPhysicalObject;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.gamelogic.framework.object.sensor.SFSensorConstants$SensorTypes;
import spenefett.util.SFGameTime;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFListItemTree;

public class dfr
extends dfo
implements cqp {
    private cys vpr = null;
    private static SFListItemTree ResourceTree = SFGamelogicInfo.sby();

    public dfr(SFSensorConstants$SensorTypes sFSensorConstants$SensorTypes) {
        super(sFSensorConstants$SensorTypes);
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        assert (this.vpr != null);
        if (this.vpr.isScheduledForRemoval()) {
            this.iio();
            this.Active = false;
        } else {
            this.iij();
        }
    }

    @Override
    public void initialize() {
        super.initialize();
        this.vpr = (cys)this.MessageDelegator.aad(this.vpn);
        if (this.vpr == null) {
            this.cgq();
            return;
        }
        if (!SFResourceConstants.brg(this.vpr.getResourceType())) {
            this.cgq();
            return;
        }
        this.vpr.aaf(this);
        this.iij();
    }

    @Override
    public void cleanUp() {
        if (this.vpr != null) {
            this.vpr.aag(this);
        }
        super.cleanUp();
    }

    private void iij() {
        assert (this.vpr != null);
        if (!this.vpr.hut()) {
            this.cgq();
        }
    }

    private void cgq() {
        assert (this.dny != null);
        assert (this.vpn != null);
        gpn gpn2 = (gpn)this.MessageDelegator.aap(517, this.GUID, this.dny);
        this.MessageDelegator.abd(gpn2);
        this.Active = false;
    }

    @Override
    public boolean aab(SFPhysicalObject sFPhysicalObject, afu afu2) {
        return true;
    }

    @Override
    public void aad(SFPhysicalObject sFPhysicalObject) {
        if (this.vpr == null) {
            return;
        }
        if (this.vpr != sFPhysicalObject) {
            return;
        }
        this.cgq();
    }

    @Override
    public void aaa(SFPhysicalObject sFPhysicalObject, afu afu2) {
        if (afu2.getType() != 352) {
            return;
        }
        if (this.vpr == null) {
            return;
        }
        if (this.vpr != sFPhysicalObject) {
            return;
        }
        this.cgq();
    }
}

