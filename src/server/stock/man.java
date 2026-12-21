// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.clientcontrol.persist.SFPersistenceWorkerType;
import spenefett.util.SFGUID;

public final class man
extends etv {
    private Class lES;
    private SFGUID jR;
    private dox lET;
    private boolean lEU = false;

    public man() {
        super(SFPersistenceWorkerType.LOAD_SINGLE_OBJECT);
    }

    public void a(Class clazz, SFGUID sFGUID) {
        if (this.bTA()) {
            dkh.c(5, "SFPersistenceWorkerLoadSingleObject", "setClassAndGUID: Can't set Class and GUID while working");
            assert (false);
            return;
        }
        this.jR = sFGUID;
        this.lES = clazz;
    }

    public void pS(boolean bl2) {
        if (this.bTA()) {
            dkh.c(5, "SFPersistenceWorkerLoadSingleObject", "setNotFoundIsOK: Can't set NotFoundIsOK while working");
            assert (false);
            return;
        }
        this.lEU = bl2;
    }

    public dox cuP() {
        return this.lET;
    }

    @Override
    protected void x() {
        this.lET = null;
    }

    @Override
    protected void y() {
        if (this.lES == null) {
            this.pI("ExpectedClass is null");
            return;
        }
        if (this.jR == null) {
            this.pI("PersistenceGUID is null");
            return;
        }
        SFGUID[] sFGUIDArray = new SFGUID[]{this.jR};
        this.a(sFGUIDArray, null);
    }

    @Override
    protected void c(ckj ckj2, isq[] isqArray) {
        if (isqArray.length != 1) {
            this.pI("Unexpected number of results when reading " + this.lES.getSimpleName() + " with GUID " + this.jR + ": " + isqArray.length);
            return;
        }
        isq isq2 = isqArray[0];
        if (!isq2.aj().equals(this.jR)) {
            this.pI("Unexpected ObjectGUID " + isq2.aj() + " when reading " + this.lES.getSimpleName() + " with GUID " + this.jR + ": " + isqArray.length);
            return;
        }
        if (!this.lEU || isq2.getResult() != 2) {
            if (isq2.getResult() != 0) {
                this.pI("Could not read " + this.lES.getSimpleName() + " with GUID " + this.jR + ": " + isq2.getResult());
                return;
            }
            if (!this.lES.isInstance(isq2.Vz())) {
                this.pI("Could not read " + this.jR + ": Received a " + isq2.Vz().getClass().getSimpleName() + " instance, expected a " + this.lES.getSimpleName());
                return;
            }
        }
        this.lET = isq2.Vz();
        this.pI(null);
    }

    public SFGUID AV() {
        return this.jR;
    }
}

