// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.clientcontrol.persist.SFPersistenceWorkerType;
import spenefett.util.SFGUID;

public final class aqe
extends amu {
    private Class fwj;
    private SFGUID fid;
    private mbb fwk;
    private boolean fwl = false;

    public aqe() {
        super(SFPersistenceWorkerType.LOAD_SINGLE_OBJECT);
    }

    public void aaa(Class clazz, SFGUID sFGUID) {
        if (this.bmc()) {
            nhv.aav(5, "SFPersistenceWorkerLoadSingleObject", "setClassAndGUID: Can't set Class and GUID while working");
            assert (false);
            return;
        }
        this.fid = sFGUID;
        this.fwj = clazz;
    }

    public void aem(boolean bl) {
        if (this.bmc()) {
            nhv.aav(5, "SFPersistenceWorkerLoadSingleObject", "setNotFoundIsOK: Can't set NotFoundIsOK while working");
            assert (false);
            return;
        }
        this.fwl = bl;
    }

    public mbb bsz() {
        return this.fwk;
    }

    public void aaa(mbb mbb2) {
        this.fwk = mbb2;
    }

    @Override
    protected void bmk() {
        this.fwk = null;
    }

    @Override
    protected void bmj() {
        if (this.fwj == null) {
            this.adx("ExpectedClass is null");
            return;
        }
        if (this.fid == null) {
            this.adx("PersistenceGUID is null");
            return;
        }
        SFGUID[] sFGUIDArray = new SFGUID[]{this.fid};
        this.aaa(sFGUIDArray, null);
    }

    @Override
    protected void aaa(amw amw2, mba[] mbaArray) {
        if (mbaArray.length != 1) {
            this.adx("Unexpected number of results when reading " + this.fwj.getSimpleName() + " with GUID " + String.valueOf(this.fid) + ": " + mbaArray.length);
            return;
        }
        mba mba2 = mbaArray[0];
        if (!mba2.bsf().equals(this.fid)) {
            this.adx("Unexpected ObjectGUID " + String.valueOf(mba2.bsf()) + " when reading " + this.fwj.getSimpleName() + " with GUID " + String.valueOf(this.fid) + ": " + mbaArray.length);
            return;
        }
        if (!this.fwl || mba2.kph() != 2) {
            if (mba2.kph() != 0) {
                this.adx("Could not read " + this.fwj.getSimpleName() + " with GUID " + String.valueOf(this.fid) + ": " + mba2.kph());
                return;
            }
            if (!this.fwj.isInstance(mba2.qrv())) {
                this.adx("Could not read " + String.valueOf(this.fid) + ": Received a " + mba2.qrv().getClass().getSimpleName() + " instance, expected a " + this.fwj.getSimpleName());
                return;
            }
        }
        this.fwk = mba2.qrv();
        this.adx(null);
    }

    public SFGUID bol() {
        return this.fid;
    }
}

