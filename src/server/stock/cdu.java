// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;
import spenefett.gamelogic.framework.object.sensor.SFSensorConstants$SensorTypes;
import spenefett.util.SFGUID;

public abstract class cdu
extends lfn
implements anc,
evc {
    protected SFSensorConstants$SensorTypes dC = null;
    protected boolean dzT = true;
    protected boolean clO = false;
    protected SFGUID dzU = null;

    @Override
    public final SFSensorConstants$SensorTypes ba() {
        return this.dC;
    }

    public final void a(SFSensorConstants$SensorTypes sFSensorConstants$SensorTypes) {
        this.dC = sFSensorConstants$SensorTypes;
    }

    @Override
    protected final boolean o() {
        if (!this.dzT) {
            // empty if block
        }
        return this.dzT;
    }

    @Override
    protected void a(lfn lfn2) {
        super.a(lfn2);
        cdu cdu2 = (cdu)lfn2;
        cdu2.a(this.dC);
    }

    protected final void ace() {
        this.bG = null;
        this.bH = null;
        switch (this.dC) {
            case LIFE_SENSOR: {
                this.bG = SFChatConstants$ChatNotificationType.NOTIFICATION_CONSTRAINT_EVENT_OCCURED;
                break;
            }
            case UNSPAWNABLE_SENSOR: {
                this.bG = SFChatConstants$ChatNotificationType.NOTIFICATION_CONSTRAINT_EVENT_OCCURED;
                break;
            }
            default: {
                return;
            }
        }
    }

    @Override
    public final void bd() {
        this.dzT = false;
    }

    @Override
    public void acf() {
    }

    @Override
    public void la(int n2) {
    }

    @Override
    public void nz() {
        assert (this.dC != null);
        assert (this.ezX.cdE());
        assert (!this.clO);
        assert (this.dzT);
    }

    @Override
    public final void nA() {
        assert (this.dC != null);
        assert (this.ezX.cdE());
        if (this.clO) {
            this.ezX.atU().boC().b(this, this.dzU);
            this.dzT = true;
            this.clO = false;
            this.dzU = null;
        }
    }
}

