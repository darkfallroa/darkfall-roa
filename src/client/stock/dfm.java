// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.sensor.SFSensorConstants$SensorTypes;
import spenefett.util.SFGameTime;
import spenefett.util.SFVector3;

public class dfm
extends dfo {
    private static final float vpg = 1.0f;
    private cjc vph = null;
    private SFVector3 vpi = null;

    public dfm(SFSensorConstants$SensorTypes sFSensorConstants$SensorTypes) {
        super(sFSensorConstants$SensorTypes);
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        assert (this.vph != null);
        if (this.vph.isScheduledForRemoval()) {
            this.iio();
            this.Active = false;
        } else {
            this.iij();
        }
    }

    @Override
    public void initialize() {
        super.initialize();
        this.vph = (cjc)this.MessageDelegator.aad(this.vpn);
        if (this.vph == null) {
            nhv.aav(5, "SFObjectPositionSensor", "initialize() Could not find object " + String.valueOf(this.vpn));
            this.Active = false;
            return;
        }
        this.iij();
    }

    private void iij() {
        float f;
        assert (this.vph != null);
        SFVector3 sFVector3 = this.vph.gav();
        if (this.vpi != null && (f = Math.abs(this.vpi.distanceLength(sFVector3))) < 1.0f) {
            return;
        }
        this.aff(sFVector3);
        this.vpi = sFVector3;
    }

    private void aff(SFVector3 sFVector3) {
        assert (this.dny != null);
        assert (this.vpn != null);
        assert (sFVector3 != null);
        gpf gpf2 = (gpf)this.MessageDelegator.aap(518, this.GUID, this.dny);
        gpf2.Position = sFVector3;
        this.MessageDelegator.abd(gpf2);
    }
}

