// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;
import spenefett.gamelogic.framework.object.sensor.SFSensorConstants$SensorTypes;
import spenefett.util.SFGUID;

public abstract class ayq
extends axn
implements ays,
diq {
    protected SFSensorConstants$SensorTypes hep = null;
    protected boolean heq = true;
    protected boolean her = false;
    protected SFGUID hes = null;

    @Override
    public final SFSensorConstants$SensorTypes cgn() {
        return this.hep;
    }

    public final void aaa(SFSensorConstants$SensorTypes sensorTypes) {
        this.hep = sensorTypes;
    }

    @Override
    protected final boolean cdn() {
        if (!this.heq) {
            // empty if block
        }
        return this.heq;
    }

    @Override
    protected void aaa(axn axn2) {
        super.aaa(axn2);
        ayq ayq2 = (ayq)axn2;
        ayq2.aaa(this.hep);
    }

    protected final void cgo() {
        this.hcf = null;
        this.hcg = null;
        switch (this.hep) {
            case LIFE_SENSOR: {
                this.hcf = SFChatConstants$ChatNotificationType.NOTIFICATION_CONSTRAINT_EVENT_OCCURED;
                break;
            }
            case UNSPAWNABLE_SENSOR: {
                this.hcf = SFChatConstants$ChatNotificationType.NOTIFICATION_CONSTRAINT_EVENT_OCCURED;
                break;
            }
            default: {
                return;
            }
        }
    }

    @Override
    public final void cgp() {
        this.heq = false;
    }

    @Override
    public void cgq() {
    }

    @Override
    public void anz(int n) {
    }

    @Override
    public void cef() {
        assert (this.hep != null);
        assert (this.hce.ioy());
        assert (!this.her);
        assert (this.heq);
    }

    @Override
    public final void ceg() {
        assert (this.hep != null);
        assert (this.hce.ioy());
        if (this.her) {
            this.hce.imh().iua().aab(this, this.hes);
            this.heq = true;
            this.her = false;
            this.hes = null;
        }
    }
}

