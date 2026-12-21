// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import spenefett.gamelogic.framework.clientcontrol.persist.SFPersistenceWorkerType;
import spenefett.util.SFGUID;

public class fnl
extends etv {
    private SFGUID gbZ;
    private SFGUID gca;

    public fnl() {
        super(SFPersistenceWorkerType.DELETE_OBJECT_RANGE);
    }

    public void E(SFGUID sFGUID, SFGUID sFGUID2) {
        if (this.bTA()) {
            dkh.c(5, "SFPersistenceWorkerDeleteObjects(" + this.getClass().getSimpleName() + ")", "setGUIDRange: Can't set GUID range while working");
            assert (false);
            return;
        }
        this.gbZ = sFGUID;
        this.gca = sFGUID2;
    }

    @Override
    protected void x() {
    }

    @Override
    protected void y() {
        this.a(this.gbZ, this.gca, null);
    }

    @Override
    protected void a(ckj ckj2, List list) {
        if (list.isEmpty()) {
            this.pI(null);
        } else {
            this.b(list.toArray(new SFGUID[list.size()]), null);
        }
    }

    @Override
    protected void a(ckj ckj2, isq[] isqArray) {
        this.pI(null);
    }
}

