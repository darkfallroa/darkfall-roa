// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.sensor.SFSensorConstants$SensorTypes;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;

public abstract class cm
extends esw
implements lct {
    protected SFSensorConstants$SensorTypes dC = null;
    protected SFGUID dD = null;
    protected SFGUID dE = null;

    public cm(SFSensorConstants$SensorTypes sFSensorConstants$SensorTypes) {
        this.ObjectType = 31;
        this.dC = sFSensorConstants$SensorTypes;
    }

    public final SFSensorConstants$SensorTypes ba() {
        return this.dC;
    }

    public final SFGUID bb() {
        return this.dD;
    }

    public final void g(SFGUID sFGUID) {
        this.dD = sFGUID;
    }

    public final SFGUID bc() {
        return this.dE;
    }

    public final void h(SFGUID sFGUID) {
        this.dE = sFGUID;
    }

    @Override
    public void initialize() {
        super.initialize();
        this.be();
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.caC()) {
            case 515: {
                this.a((jdp)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    protected final void bd() {
        bdi bdi2 = (bdi)this.MessageDelegator.a(520, this.GUID, this.dD);
        this.MessageDelegator.w(bdi2);
    }

    private void a(jdp jdp2) {
        assert (this.dD != null);
        if (jdp2.awP) {
            pm pm2 = (pm)this.MessageDelegator.a(516, this.GUID, this.dD);
            this.MessageDelegator.w(pm2);
        }
        this.Active = false;
        this.MessageDelegator.bv(this.GUID);
    }

    private void be() {
        assert (this.dD != null);
        assert (this.dE != null);
        fnh fnh2 = (fnh)this.MessageDelegator.a(514, this.GUID, this.dD);
        fnh2.awO = this.dC.ordinal();
        fnh2.dE = this.dE;
        fnh2.ab = this.GUID;
        this.MessageDelegator.w(fnh2);
    }
}

