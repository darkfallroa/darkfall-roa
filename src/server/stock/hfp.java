// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import spenefett.gamelogic.framework.clientcontrol.persist.SFPersistenceStorableCategory;
import spenefett.gamelogic.framework.clientcontrol.persist.SFPersistenceWorkerType;

public class hfp
extends etv {
    private SFPersistenceStorableCategory hWI;
    private List fTT;

    public hfp() {
        super(SFPersistenceWorkerType.GET_CATEGORY_GUIDS);
    }

    public void a(SFPersistenceStorableCategory sFPersistenceStorableCategory) {
        if (this.bTA()) {
            dkh.c(5, "SFPersistenceWorkerGetCategoryGUIDs", "setCategory: Can't set category while working");
            assert (false);
            return;
        }
        this.hWI = sFPersistenceStorableCategory;
    }

    @Override
    public String toString() {
        return super.toString() + " Category " + (Object)((Object)this.hWI);
    }

    @Override
    protected void x() {
        this.fTT = null;
    }

    @Override
    protected void y() {
        if (this.hWI == null) {
            this.pI("Category not set");
            return;
        }
        this.a(this.hWI.getPersistenceGUIDRangeBegin(), this.hWI.getPersistenceGUIDRangeEnd(), null);
    }

    @Override
    protected void a(ckj ckj2, List list) {
        this.fTT = list;
        this.pI(null);
    }

    public SFPersistenceStorableCategory p() {
        return this.hWI;
    }

    public List aLJ() {
        return this.fTT;
    }
}

