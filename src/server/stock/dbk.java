// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.sensor.SFSensorConstants$SensorTypes;
import spenefett.util.SFGameTime;

public class dbk
extends cm
implements lug {
    private mp emi = null;
    private static dux ResourceTree = hsj.bvJ();

    public dbk(SFSensorConstants$SensorTypes sFSensorConstants$SensorTypes) {
        super(sFSensorConstants$SensorTypes);
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        assert (this.emi != null);
        if (this.emi.isScheduledForRemoval()) {
            this.bd();
            this.Active = false;
        } else {
            this.Zc();
        }
    }

    @Override
    public void initialize() {
        super.initialize();
        this.emi = (mp)this.MessageDelegator.br(this.dE);
        if (this.emi == null) {
            this.acf();
            return;
        }
        if (!lft.Je(this.emi.br())) {
            this.acf();
            return;
        }
        this.emi.a(this);
        this.Zc();
    }

    @Override
    public void cleanUp() {
        if (this.emi != null) {
            this.emi.b(this);
        }
        super.cleanUp();
    }

    private void Zc() {
        assert (this.emi != null);
        if (!this.emi.jD()) {
            this.acf();
        }
    }

    private void acf() {
        assert (this.dD != null);
        assert (this.dE != null);
        agm agm2 = (agm)this.MessageDelegator.a(517, this.GUID, this.dD);
        this.MessageDelegator.w(agm2);
        this.Active = false;
    }

    @Override
    public boolean b(gcu gcu2, efr efr2) {
        return true;
    }

    @Override
    public void b(gcu gcu2) {
        if (this.emi == null) {
            return;
        }
        if (this.emi != gcu2) {
            return;
        }
        this.acf();
    }

    @Override
    public void a(gcu gcu2, efr efr2) {
        if (efr2.getType() != 352) {
            return;
        }
        if (this.emi == null) {
            return;
        }
        if (this.emi != gcu2) {
            return;
        }
        this.acf();
    }
}

