// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.sensor.SFSensorConstants$SensorTypes;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;

public abstract class dfo
extends cgf
implements cgj {
    protected SFSensorConstants$SensorTypes hep = null;
    protected SFGUID dny = null;
    protected SFGUID vpn = null;

    public dfo(SFSensorConstants$SensorTypes sFSensorConstants$SensorTypes) {
        this.ObjectType = 31;
        this.hep = sFSensorConstants$SensorTypes;
    }

    public final SFSensorConstants$SensorTypes iil() {
        return this.hep;
    }

    public final SFGUID iim() {
        return this.dny;
    }

    public final void bae(SFGUID sFGUID) {
        this.dny = sFGUID;
    }

    public final SFGUID iin() {
        return this.vpn;
    }

    public final void baf(SFGUID sFGUID) {
        this.vpn = sFGUID;
    }

    @Override
    public void initialize() {
        super.initialize();
        this.iip();
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 515: {
                this.aaa((gpl)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    protected final void iio() {
        gph gph2 = (gph)this.MessageDelegator.aap(520, this.GUID, this.dny);
        this.MessageDelegator.abd(gph2);
    }

    private void aaa(gpl gpl2) {
        assert (this.dny != null);
        if (gpl2.ajnu) {
            gpm gpm2 = (gpm)this.MessageDelegator.aap(516, this.GUID, this.dny);
            this.MessageDelegator.abd(gpm2);
        }
        this.Active = false;
        this.MessageDelegator.aoi(this.GUID);
    }

    private void iip() {
        assert (this.dny != null);
        assert (this.vpn != null);
        goz goz2 = (goz)this.MessageDelegator.aap(514, this.GUID, this.dny);
        goz2.ajnd = this.hep.ordinal();
        goz2.vpn = this.vpn;
        goz2.dhk = this.GUID;
        this.MessageDelegator.abd(goz2);
    }
}

