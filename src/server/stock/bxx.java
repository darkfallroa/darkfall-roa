// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.sensor.SFSensorConstants$SensorTypes;
import spenefett.util.SFGameTime;
import spenefett.util.SFVector3;

public class bxx
extends cm {
    private static final float deY = 1.0f;
    private bdf deZ = null;
    private SFVector3 dfa = null;

    public bxx(SFSensorConstants$SensorTypes sFSensorConstants$SensorTypes) {
        super(sFSensorConstants$SensorTypes);
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        assert (this.deZ != null);
        if (this.deZ.isScheduledForRemoval()) {
            this.bd();
            this.Active = false;
        } else {
            this.Zc();
        }
    }

    @Override
    public void initialize() {
        super.initialize();
        this.deZ = (bdf)this.MessageDelegator.br(this.dE);
        if (this.deZ == null) {
            dkh.c(5, "SFObjectPositionSensor", "initialize() Could not find object " + this.dE);
            this.Active = false;
            return;
        }
        this.Zc();
    }

    private void Zc() {
        float f2;
        assert (this.deZ != null);
        SFVector3 sFVector3 = this.deZ.getPosition();
        if (this.dfa != null && (f2 = Math.abs(this.dfa.distanceLength(sFVector3))) < 1.0f) {
            return;
        }
        this.ac(sFVector3);
        this.dfa = sFVector3;
    }

    private void ac(SFVector3 sFVector3) {
        assert (this.dD != null);
        assert (this.dE != null);
        assert (sFVector3 != null);
        kdj kdj2 = (kdj)this.MessageDelegator.a(518, this.GUID, this.dD);
        kdj2.Position = sFVector3;
        this.MessageDelegator.w(kdj2);
    }
}

