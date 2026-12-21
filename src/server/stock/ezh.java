// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.clientcontrol.persist.SFPersistenceWorkerType;
import spenefett.util.SFGUID;

public class ezh
extends etv {
    private Class[] fJt;
    private SFGUID[] aCu;
    private dox[] fJu;

    public ezh() {
        super(SFPersistenceWorkerType.LOAD_MULTIPLE_OBJECTS);
    }

    public void a(Class[] classArray, SFGUID[] sFGUIDArray) {
        if (this.bTA()) {
            dkh.c(5, "SFPersistenceWorkerLoadMultipleObjects", "setClassesAndGUIDs: Can't set classes and GUIDs while working");
            assert (false);
            return;
        }
        if (classArray.length != sFGUIDArray.length) {
            dkh.c(5, "SFPersistenceWorkerLoadMultipleObjects", "setClassesAndGUIDs: Array length mismatch: ExpectedClasses " + classArray.length + " GUIDs " + sFGUIDArray.length);
            assert (false);
            return;
        }
        this.fJt = classArray;
        this.aCu = sFGUIDArray;
    }

    @Override
    protected void x() {
        this.fJu = null;
    }

    @Override
    protected void y() {
        if (this.fJt == null) {
            this.pI("ExpectedClasses is null");
            return;
        }
        if (this.aCu == null) {
            this.pI("GUIDs is null");
            return;
        }
        if (this.fJt.length != this.aCu.length) {
            this.pI("Array length mismatchs: ExpectedClasses " + this.fJt.length + " GUIDs " + this.aCu.length);
            return;
        }
        if (this.aCu.length == 0) {
            this.pI(null);
        }
        this.a(this.aCu, null);
    }

    @Override
    protected void c(ckj ckj2, isq[] isqArray) {
        if (isqArray.length != this.aCu.length) {
            this.pI("Invalid number of results " + isqArray.length + ", expected " + this.aCu.length);
            return;
        }
        this.fJu = new dox[isqArray.length];
        String string = null;
        for (int i2 = 0; i2 < isqArray.length; ++i2) {
            if (isqArray[i2].getResult() != 0) {
                if (string == null) {
                    string = "Error reading " + this.aCu[i2] + ": " + isqArray[i2].getResult();
                }
                dkh.c(5, "SFPersistenceWorkerLoadMultipleObjects", "handleReadObjectResults: Error reading " + this.aCu[i2] + ": " + isqArray[i2].getResult());
                continue;
            }
            if (!this.fJt[i2].isInstance(isqArray[i2].Vz())) {
                if (string == null) {
                    string = "Expected class " + this.fJt[i2].getSimpleName() + ", got " + isqArray[i2].Vz().getClass().getSimpleName() + " for guid " + this.aCu[i2];
                }
                dkh.c(5, "SFPersistenceWorkerLoadMultipleObjects", "handleReadObjectResults: Expected class " + this.fJt[i2].getSimpleName() + ", got " + isqArray[i2].Vz().getClass().getSimpleName() + " for guid " + this.aCu[i2]);
                continue;
            }
            this.fJu[i2] = isqArray[i2].Vz();
        }
        this.pI(string);
    }

    public dox[] aKX() {
        return this.fJu;
    }
}

