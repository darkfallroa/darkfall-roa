// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.clientcontrol.persist.SFPersistenceWorkerType;
import spenefett.util.SFGUID;

public class aqp
extends amu {
    mbb[] fvt;
    SFGUID[] fux;

    public aqp() {
        super(SFPersistenceWorkerType.WRITE_MULTIPLE_OBJECTS);
    }

    public void aaa(mbb[] mbbArray, SFGUID[] sFGUIDArray) {
        if (this.bmc()) {
            nhv.aav(5, "SFPersistenceWorkerWriteMultipleObjects", "setObjectsAndGUIDs: Can't set objects and guids while working");
            assert (false);
            return;
        }
        if (mbbArray.length != sFGUIDArray.length) {
            nhv.aav(5, "SFPersistenceWorkerWriteMultipleObjects", "setObjectsAndGUIDs: Array lengths doesn't match. GUIDs=" + sFGUIDArray.length + ", Objects=" + mbbArray.length);
            assert (false);
            return;
        }
        this.fvt = mbbArray;
        this.fux = sFGUIDArray;
    }

    @Override
    protected void bmk() {
    }

    @Override
    protected void bmj() {
        if (this.fvt == null) {
            this.adx("Objects is null");
            return;
        }
        if (this.fux == null) {
            this.adx("GUIDs is null");
            return;
        }
        if (this.fvt.length != this.fux.length) {
            this.adx("Array length mismatch: GUIDs.length " + this.fux.length + ", Objects.length " + this.fvt.length);
            return;
        }
        if (this.fvt.length == 0) {
            this.adx(null);
            return;
        }
        this.aaa(this.fux, this.fvt, null);
    }

    @Override
    protected void aab(amw amw2, mba[] mbaArray) {
        if (mbaArray.length != this.fux.length) {
            this.adx("handleWriteObjectResults: Unexpected number of results " + mbaArray.length + ", expected " + this.fux.length);
            return;
        }
        String string = null;
        int n = 0;
        for (mba mba2 : mbaArray) {
            if (mba2.kph() == 0) continue;
            if (string == null) {
                string = "Error writing object #" + n + " GUID " + String.valueOf(this.fux[n]) + " Object " + String.valueOf(this.fvt[n]) + ": " + mba2.kph();
            }
            nhv.aav(5, "SFPersistenceWorkerWriteMultipleObjects", "handleWriteObjectResults: Error writing object #" + n + " GUID " + String.valueOf(this.fux[n]) + " Object " + String.valueOf(this.fvt[n]) + ": " + mba2.kph());
        }
        this.adx(string);
    }

    public mbb[] bsm() {
        return this.fvt;
    }

    public SFGUID[] btb() {
        return this.fux;
    }
}

