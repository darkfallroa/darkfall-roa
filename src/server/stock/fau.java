// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import spenefett.gamelogic.framework.clientcontrol.persist.SFPersistenceStorableCategory;
import spenefett.gamelogic.framework.clientcontrol.persist.SFPersistenceWorkerType;

public class fau
extends etv {
    private int dXV;
    private List fTT;

    public fau() {
        super(SFPersistenceWorkerType.GET_GUID_RANGE);
    }

    public void so(int n2) {
        if (this.bTA()) {
            dkh.c(5, "SFPersistenceWorkerGetServerCharacterGUIDs", "setServerIndex: Can't set server index while working");
            assert (false);
            return;
        }
        this.dXV = n2;
    }

    @Override
    protected void x() {
        this.fTT = null;
    }

    @Override
    protected void y() {
        if (this.dXV < 0) {
            this.pI("ServerIndex is invalid");
            return;
        }
        int n2 = 50000 + this.dXV * 10000;
        int n3 = n2 + 10000;
        this.a(SFPersistenceStorableCategory.PERSISTENT_SESSION_OBJECT.getPersistenceGUID(n2), SFPersistenceStorableCategory.PERSISTENT_SESSION_OBJECT.getPersistenceGUID(n3), null);
    }

    @Override
    protected void a(ckj ckj2, List list) {
        this.fTT = list;
        this.pI(null);
    }

    public List aLJ() {
        return this.fTT;
    }
}

