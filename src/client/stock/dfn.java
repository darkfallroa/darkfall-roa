// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.SFObject;
import spenefett.gamelogic.framework.object.sensor.SFSensorConstants$SensorTypes;
import spenefett.util.SFGameTime;

public class dfn
extends dfo {
    private int hdp = 0;
    private int vpk = 0;
    private css vpl = null;

    public dfn(SFSensorConstants$SensorTypes sFSensorConstants$SensorTypes) {
        super(sFSensorConstants$SensorTypes);
    }

    public void anu(int n) {
        this.hdp = n;
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        assert (this.vpl != null);
        if (this.vpl.isScheduledForRemoval()) {
            this.iio();
            this.Active = false;
        } else {
            this.iik();
        }
    }

    @Override
    public void initialize() {
        super.initialize();
        SFObject sFObject = this.MessageDelegator.aad(this.vpn);
        if (sFObject == null) {
            this.Active = false;
            return;
        }
        if (!(sFObject instanceof css)) {
            this.Active = false;
            return;
        }
        this.vpl = (css)sFObject;
        this.iik();
    }

    private void iik() {
        assert (this.hdp > 0);
        assert (this.vpl != null);
        int n = this.vpl.hah().goy().bfw(this.hdp);
        if (this.vpk != n) {
            this.vpk = n;
            this.cgq();
        }
    }

    private void cgq() {
        assert (this.dny != null);
        assert (this.vpn != null);
        assert (this.hdp > 0);
        assert (this.vpk > 0);
        gpg gpg2 = (gpg)this.MessageDelegator.aap(519, this.GUID, this.dny);
        gpg2.hdp = this.hdp;
        gpg2.hdt = this.vpk;
        this.MessageDelegator.abd(gpg2);
        this.Active = false;
    }
}

