// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.clientcontrol.persist.SFPersistenceWorkerType;
import spenefett.util.SFGUID;

public class quu
extends amu {
    private qwj cjam;
    private int dfe = -1;

    public quu() {
        super(SFPersistenceWorkerType.SAVE_ONE_LEASE);
    }

    public void aac(qwj qwj2) {
        if (this.bmc()) {
            nhv.aav(5, "SFPersistenceWorkerSaveOneLease", "setData: Can't set the lease while working.");
            return;
        }
        this.cjam = qwj2;
        if (qwj2 != null) {
            this.dfe = qwj2.dfe;
        }
    }

    public int bnx() {
        return this.dfe;
    }

    @Override
    protected void bmk() {
    }

    @Override
    protected void bmj() {
        if (this.cjam == null) {
            this.adx("No lease to save");
            return;
        }
        if (this.cjam.dfe <= 0) {
            this.adx("Lease has no CharacterID");
            return;
        }
        maz[] mazArray = new maz[]{new maz()};
        mazArray[0].chy(4);
        mazArray[0].ahm(SFGUID.DUMMY_GUID);
        mazArray[0].bll(String.valueOf(this.cjam.dfe));
        mazArray[0].aac(this.cjam);
        mazArray[0].blk("character_leases");
        gbl gbl2 = (gbl)this.MessageDelegator.aap(28673, this.GUID, net.bovu);
        gbl2.airq = mazArray;
        this.MessageDelegator.abd(gbl2);
    }

    @Override
    protected void aab(amw amw2, mba[] mbaArray) {
        if (mbaArray != null && mbaArray.length > 0 && mbaArray[0].kph() == 0) {
            this.adx(null);
        } else {
            this.adx("Lease write failed on the storage node");
        }
    }

    public qwj vnl() {
        return this.cjam;
    }
}

