// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.clientcontrol.persist.SFPersistenceWorkerType;
import spenefett.util.SFGUID;

public class aqq
extends amu {
    private mbb fxl;
    private SFGUID fid;

    public aqq() {
        super(SFPersistenceWorkerType.WRITE_SINGLE_OBJECT);
    }

    public void aac(mbb mbb2, SFGUID sFGUID) {
        if (this.bmc()) {
            nhv.aav(5, "SFPersistenceWorkerWriteSingleObject", "setObjectAndGUID: Can't set object and GUID while working.");
            assert (false);
            return;
        }
        this.fxl = mbb2;
        this.fid = sFGUID;
    }

    @Override
    protected void bmk() {
    }

    @Override
    protected void bmj() {
        if (this.fid == null) {
            this.adx("PersistenceGUID is null");
            return;
        }
        if (this.fxl == null) {
            this.adx("Object is null");
            return;
        }
        this.aaa(new SFGUID[]{this.fid}, new mbb[]{this.fxl}, null);
    }

    @Override
    protected void aab(amw amw2, mba[] mbaArray) {
        if (mbaArray.length != 1) {
            this.adx("Unexpected number of results: " + mbaArray.length + ", expected 1 for GUID " + String.valueOf(this.fid) + " object " + String.valueOf(this.fxl));
            return;
        }
        if (mbaArray[0].kph() != 0) {
            this.adx("Error writing guid " + String.valueOf(this.fid) + " object " + String.valueOf(this.fxl) + ": " + mbaArray[0].kph());
            return;
        }
        this.adx(null);
    }

    public mbb btc() {
        return this.fxl;
    }

    public SFGUID bol() {
        return this.fid;
    }
}

