// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.clientcontrol.persist.SFPersistenceWorkerType;
import spenefett.util.SFGUID;

public class aqb
extends amu {
    private Class[] fvs;
    private SFGUID[] fux;
    private ana fge = new ana();
    private mbb[] fvt;

    public aqb() {
        super(SFPersistenceWorkerType.LOAD_MULTIPLE_OBJECTS);
    }

    public void aaa(Class[] classArray, SFGUID[] sFGUIDArray) {
        if (this.bmc()) {
            nhv.aav(5, "SFPersistenceWorkerLoadMultipleObjects", "setClassesAndGUIDs: Can't set classes and GUIDs while working");
            assert (false);
            return;
        }
        if (classArray.length != sFGUIDArray.length) {
            nhv.aav(5, "SFPersistenceWorkerLoadMultipleObjects", "setClassesAndGUIDs: Array length mismatch: ExpectedClasses " + classArray.length + " GUIDs " + sFGUIDArray.length);
            assert (false);
            return;
        }
        this.fvs = classArray;
        this.fux = sFGUIDArray;
    }

    @Override
    protected void bmk() {
        this.fvt = null;
    }

    @Override
    protected void bmj() {
        if (this.fvs == null) {
            this.adx("ExpectedClasses is null");
            return;
        }
        if (this.fux == null) {
            this.adx("GUIDs is null");
            return;
        }
        if (this.fvs.length != this.fux.length) {
            this.adx("Array length mismatchs: ExpectedClasses " + this.fvs.length + " GUIDs " + this.fux.length);
            return;
        }
        if (this.fux.length == 0) {
            this.adx(null);
        }
        this.aaa(this.fux, null);
    }

    @Override
    protected void aaa(amw amw2, mba[] mbaArray) {
        if (mbaArray.length != this.fux.length) {
            this.adx("Invalid number of results " + mbaArray.length + ", expected " + this.fux.length);
            return;
        }
        this.fvt = new mbb[mbaArray.length];
        String string = null;
        for (int i = 0; i < mbaArray.length; ++i) {
            if (mbaArray[i].kph() != 0) {
                if (string == null) {
                    string = "Error reading " + String.valueOf(this.fux[i]) + ": " + mbaArray[i].kph();
                }
                nhv.aav(5, "SFPersistenceWorkerLoadMultipleObjects", "handleReadObjectResults: Error reading " + String.valueOf(this.fux[i]) + ": " + mbaArray[i].kph());
                continue;
            }
            if (!this.fvs[i].isInstance(mbaArray[i].qrv())) {
                if (string == null) {
                    string = "Expected class " + this.fvs[i].getSimpleName() + ", got " + mbaArray[i].qrv().getClass().getSimpleName() + " for guid " + String.valueOf(this.fux[i]);
                }
                nhv.aav(5, "SFPersistenceWorkerLoadMultipleObjects", "handleReadObjectResults: Expected class " + this.fvs[i].getSimpleName() + ", got " + mbaArray[i].qrv().getClass().getSimpleName() + " for guid " + String.valueOf(this.fux[i]));
                continue;
            }
            this.fvt[i] = mbaArray[i].qrv();
        }
        this.adx(string);
    }

    public mbb[] bsm() {
        return this.fvt;
    }
}

