// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.clientcontrol.persist.SFPersistenceWorkerType;
import spenefett.util.SFGUID;

public class qus
extends amu {
    private int dfe = -1;
    private qwj cjam;
    private boolean cjan = false;

    public qus() {
        super(SFPersistenceWorkerType.LOAD_ONE_LEASE);
    }

    public void aiv(int n) {
        if (this.bmc()) {
            nhv.aav(5, "SFPersistenceWorkerLoadOneLease", "setCharacterID: Can't set the character while working.");
            return;
        }
        this.dfe = n;
    }

    @Override
    protected void bmk() {
        this.cjam = null;
        this.cjan = false;
    }

    @Override
    protected void bmj() {
        if (this.dfe <= 0) {
            this.adx("No CharacterID to look up");
            return;
        }
        maz[] mazArray = new maz[]{new maz()};
        mazArray[0].chy(5);
        mazArray[0].ahm(SFGUID.DUMMY_GUID);
        mazArray[0].bll(String.valueOf(this.dfe));
        mazArray[0].blk("character_leases");
        gbl gbl2 = (gbl)this.MessageDelegator.aap(28673, this.GUID, net.bovu);
        gbl2.airq = mazArray;
        this.MessageDelegator.abd(gbl2);
    }

    @Override
    protected void aaa(amw amw2, mba[] mbaArray) {
        if (mbaArray == null || mbaArray.length <= 0) {
            this.adx("No Results Found");
            return;
        }
        if (mbaArray[0].kph() == 2) {
            this.adx(null);
            return;
        }
        if (mbaArray[0].kph() != 0) {
            this.adx("Error reading lease for character " + this.dfe + ": " + mbaArray[0].kph());
            return;
        }
        if (!(mbaArray[0].qrv() instanceof qwj)) {
            this.adx("Error reading lease for character " + this.dfe + ": expected a lease storage object");
            return;
        }
        this.cjam = (qwj)mbaArray[0].qrv();
        this.cjan = true;
        this.adx(null);
    }

    public final int vnj() {
        return this.dfe;
    }

    public final boolean vnk() {
        return this.cjan;
    }

    public qwj vnl() {
        return this.cjam;
    }
}

