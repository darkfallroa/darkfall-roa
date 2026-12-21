// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.clientcontrol.persist.SFPersistenceWorkerType;
import spenefett.util.SFGUID;

public class qup
extends amu {
    private String cjak = "";

    public qup() {
        super(SFPersistenceWorkerType.DELETE_INSTANCE_HOST);
    }

    public void cez(String string) {
        if (this.bmc()) {
            nhv.aav(5, "SFPersistenceWorkerDeleteInstanceHost", "setSatelliteID: Can't set the satellite while working.");
            return;
        }
        this.cjak = string != null ? string : "";
    }

    public final String vng() {
        return this.cjak;
    }

    @Override
    protected void bmk() {
    }

    @Override
    protected void bmj() {
        if (this.cjak.trim().equals("")) {
            this.adx("No SatelliteID to clear");
            return;
        }
        maz[] mazArray = new maz[]{new maz()};
        mazArray[0].chy(6);
        mazArray[0].ahm(SFGUID.DUMMY_GUID);
        mazArray[0].bll(this.cjak);
        mazArray[0].blk("instance_hosts");
        gbl gbl2 = (gbl)this.MessageDelegator.aap(28673, this.GUID, net.bovu);
        gbl2.airq = mazArray;
        this.MessageDelegator.abd(gbl2);
        this.adx(null);
    }
}

