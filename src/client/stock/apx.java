// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import spenefett.gamelogic.framework.clientcontrol.persist.SFPersistenceStorableCategory;
import spenefett.gamelogic.framework.clientcontrol.persist.SFPersistenceWorkerType;

public class apx
extends amu {
    private SFPersistenceStorableCategory fvd;
    private List fgi;

    public apx() {
        super(SFPersistenceWorkerType.GET_CATEGORY_GUIDS);
    }

    public void aae(SFPersistenceStorableCategory sFPersistenceStorableCategory) {
        if (this.bmc()) {
            nhv.aav(5, "SFPersistenceWorkerGetCategoryGUIDs", "setCategory: Can't set category while working");
            assert (false);
            return;
        }
        this.fvd = sFPersistenceStorableCategory;
    }

    @Override
    public String toString() {
        return super.toString() + " Category " + String.valueOf((Object)this.fvd);
    }

    @Override
    protected void bmk() {
        this.fgi = null;
    }

    @Override
    protected void bmj() {
        if (this.fvd == null) {
            this.adx("Category not set");
            return;
        }
        ana ana2 = new ana();
        List list = ana2.aam(this.fvd.getPersistenceGUIDRangeBegin(), this.fvd.getPersistenceGUIDRangeEnd());
        this.aaa(null, list);
    }

    @Override
    protected void aaa(amw amw2, List list) {
        this.fgi = list;
        this.adx(null);
    }

    public SFPersistenceStorableCategory bsi() {
        return this.fvd;
    }

    public List bsj() {
        return this.fgi;
    }
}

