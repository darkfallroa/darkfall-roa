// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.paperdoll.SFMeshItem$MeshItemTypes;
import spenefett.gamelogic.framework.object.paperdoll.SFPaperdollConstants$SubsetMeshPriorityLevels;

public class cca
extends jie {
    private SFPaperdollConstants$SubsetMeshPriorityLevels dxb = SFPaperdollConstants$SubsetMeshPriorityLevels.HEAD_BODY;
    private String FileName = null;
    private eec dxc = null;

    public cca() {
        super(SFMeshItem$MeshItemTypes.SUBSET_MESHITEM);
    }

    public final SFPaperdollConstants$SubsetMeshPriorityLevels abu() {
        return this.dxb;
    }

    public final void a(SFPaperdollConstants$SubsetMeshPriorityLevels sFPaperdollConstants$SubsetMeshPriorityLevels) {
        assert (sFPaperdollConstants$SubsetMeshPriorityLevels != null);
        this.dxb = sFPaperdollConstants$SubsetMeshPriorityLevels;
    }

    public final String getFileName() {
        return this.FileName;
    }

    public final void setFileName(String string) {
        this.FileName = string;
    }

    public final eec abv() {
        return this.dxc;
    }

    public final void a(eec eec2) {
        this.dxc = eec2;
    }

    public final boolean abw() {
        assert (this.FileName != null);
        return !this.FileName.trim().equalsIgnoreCase("NULL");
    }

    @Override
    protected final void a(jie jie2) {
        super.a(jie2);
        cca cca2 = (cca)jie2;
        cca2.a(this.dxb);
        cca2.setFileName(this.FileName);
    }
}

