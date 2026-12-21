// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.clientcontrol.persist.SFPersistenceWorkerType;
import spenefett.util.SFGUID;

public class quq
extends amu {
    private int dfe = -1;

    public quq() {
        super(SFPersistenceWorkerType.DELETE_ONE_LEASE);
    }

    public void aiv(int n) {
        if (this.bmc()) {
            nhv.aav(5, "SFPersistenceWorkerDeleteOneLease", "setCharacterID: Can't set the character while working.");
            return;
        }
        this.dfe = n;
    }

    @Override
    protected void bmk() {
    }

    @Override
    protected void bmj() {
        if (this.dfe <= 0) {
            this.adx("No CharacterID to clear");
            return;
        }
        maz[] mazArray = new maz[]{new maz()};
        mazArray[0].chy(6);
        mazArray[0].ahm(SFGUID.DUMMY_GUID);
        mazArray[0].bll(String.valueOf(this.dfe));
        mazArray[0].blk("character_leases");
        gbl gbl2 = (gbl)this.MessageDelegator.aap(28673, this.GUID, net.bovu);
        gbl2.airq = mazArray;
        this.MessageDelegator.abd(gbl2);
        this.adx(null);
    }

    public final int bnx() {
        return this.dfe;
    }
}

