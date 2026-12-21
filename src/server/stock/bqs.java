// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.clientcontrol.persist.SFPersistenceWorkerType;
import spenefett.util.SFGUID;

public class bqs
extends etv {
    private dox cLG;
    private SFGUID jR;

    public bqs() {
        super(SFPersistenceWorkerType.WRITE_SINGLE_OBJECT);
    }

    public void a(dox dox2, SFGUID sFGUID) {
        if (this.bTA()) {
            dkh.c(5, "SFPersistenceWorkerWriteSingleObject", "setObjectAndGUID: Can't set object and GUID while working.");
            assert (false);
            return;
        }
        this.cLG = dox2;
        this.jR = sFGUID;
    }

    @Override
    protected void x() {
    }

    @Override
    protected void y() {
        if (this.jR == null) {
            this.pI("PersistenceGUID is null");
            return;
        }
        if (this.cLG == null) {
            this.pI("Object is null");
            return;
        }
        this.a(new SFGUID[]{this.jR}, new dox[]{this.cLG}, null);
    }

    @Override
    protected void b(ckj ckj2, isq[] isqArray) {
        if (isqArray.length != 1) {
            this.pI("Unexpected number of results: " + isqArray.length + ", expected 1 for GUID " + this.jR + " object " + this.cLG);
            return;
        }
        if (isqArray[0].getResult() != 0) {
            this.pI("Error writing guid " + this.jR + " object " + this.cLG + ": " + isqArray[0].getResult());
            return;
        }
        this.pI(null);
    }

    public dox Vi() {
        return this.cLG;
    }

    public SFGUID AV() {
        return this.jR;
    }
}

