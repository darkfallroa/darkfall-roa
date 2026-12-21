// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.sensor.SFSensorConstants$SensorTypes;
import spenefett.util.SFGameTime;

public class cry
extends cm {
    private int JK = 0;
    private int dYo = 0;
    private drx dYp = null;

    public cry(SFSensorConstants$SensorTypes sFSensorConstants$SensorTypes) {
        super(sFSensorConstants$SensorTypes);
    }

    public void bC(int n2) {
        this.JK = n2;
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        assert (this.dYp != null);
        if (this.dYp.isScheduledForRemoval()) {
            this.bd();
            this.Active = false;
        } else {
            this.ajg();
        }
    }

    @Override
    public void initialize() {
        super.initialize();
        kof kof2 = this.MessageDelegator.br(this.dE);
        if (kof2 == null) {
            this.Active = false;
            return;
        }
        if (!(kof2 instanceof drx)) {
            this.Active = false;
            return;
        }
        this.dYp = (drx)kof2;
        this.ajg();
    }

    private void ajg() {
        assert (this.JK > 0);
        assert (this.dYp != null);
        int n2 = this.dYp.iH().LI().GR(this.JK);
        if (this.dYo != n2) {
            this.dYo = n2;
            this.acf();
        }
    }

    private void acf() {
        assert (this.dD != null);
        assert (this.dE != null);
        assert (this.JK > 0);
        assert (this.dYo > 0);
        eoh eoh2 = (eoh)this.MessageDelegator.a(519, this.GUID, this.dD);
        eoh2.JK = this.JK;
        eoh2.NF = this.dYo;
        this.MessageDelegator.w(eoh2);
        this.Active = false;
    }
}

