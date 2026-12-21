// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Collection;
import spenefett.gamelogic.framework.clientcontrol.persist.SFPersistenceWorkerType;
import spenefett.util.SFGUID;

public class ajd
extends etv {
    private SFGUID[] aCu;

    public ajd() {
        super(SFPersistenceWorkerType.DELETE_OBJECT_LIST);
    }

    public void c(Collection collection) {
        this.aCu = collection.toArray(new SFGUID[collection.size()]);
    }

    public void c(SFGUID[] sFGUIDArray) {
        this.aCu = sFGUIDArray;
    }

    @Override
    protected void x() {
    }

    @Override
    protected void y() {
        if (this.aCu == null) {
            this.pI("GUIDs is null");
            return;
        }
        if (this.aCu.length == 0) {
            this.pI(null);
            return;
        }
        this.b(this.aCu, null);
    }

    @Override
    protected void a(ckj ckj2, isq[] isqArray) {
        if (isqArray.length != this.aCu.length) {
            this.pI("Unexpected number of results " + isqArray.length);
            return;
        }
        for (isq isq2 : isqArray) {
            if (isq2.getResult() == 0 || isq2.getResult() == 2) continue;
            this.pI("Could not delete object with GUID " + isq2.aj() + ": " + isq2.getResult());
            return;
        }
        this.pI(null);
    }
}

