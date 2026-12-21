// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.clientcontrol.persist.SFPersistenceWorkerType;
import spenefett.util.SFGUID;

public class kbw
extends etv {
    dox[] fJu;
    SFGUID[] aCu;

    public kbw() {
        super(SFPersistenceWorkerType.WRITE_MULTIPLE_OBJECTS);
    }

    public void a(dox[] doxArray, SFGUID[] sFGUIDArray) {
        if (this.bTA()) {
            dkh.c(5, "SFPersistenceWorkerWriteMultipleObjects", "setObjectsAndGUIDs: Can't set objects and guids while working");
            assert (false);
            return;
        }
        if (doxArray.length != sFGUIDArray.length) {
            dkh.c(5, "SFPersistenceWorkerWriteMultipleObjects", "setObjectsAndGUIDs: Array lengths doesn't match. GUIDs=" + sFGUIDArray.length + ", Objects=" + doxArray.length);
            assert (false);
            return;
        }
        this.fJu = doxArray;
        this.aCu = sFGUIDArray;
    }

    @Override
    protected void x() {
    }

    @Override
    protected void y() {
        if (this.fJu == null) {
            this.pI("Objects is null");
            return;
        }
        if (this.aCu == null) {
            this.pI("GUIDs is null");
            return;
        }
        if (this.fJu.length != this.aCu.length) {
            this.pI("Array length mismatch: GUIDs.length " + this.aCu.length + ", Objects.length " + this.fJu.length);
            return;
        }
        if (this.fJu.length == 0) {
            this.pI(null);
            return;
        }
        this.a(this.aCu, this.fJu, null);
    }

    @Override
    protected void b(ckj ckj2, isq[] isqArray) {
        if (isqArray.length != this.aCu.length) {
            this.pI("handleWriteObjectResults: Unexpected number of results " + isqArray.length + ", expected " + this.aCu.length);
            return;
        }
        String string = null;
        int n2 = 0;
        for (isq isq2 : isqArray) {
            if (isq2.getResult() == 0) continue;
            if (string == null) {
                string = "Error writing object #" + n2 + " GUID " + this.aCu[n2] + " Object " + this.fJu[n2] + ": " + isq2.getResult();
            }
            dkh.c(5, "SFPersistenceWorkerWriteMultipleObjects", "handleWriteObjectResults: Error writing object #" + n2 + " GUID " + this.aCu[n2] + " Object " + this.fJu[n2] + ": " + isq2.getResult());
        }
        this.pI(string);
    }

    public dox[] aKX() {
        return this.fJu;
    }

    public SFGUID[] Mo() {
        return this.aCu;
    }
}

