// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.paperdoll.SFMeshItem;
import spenefett.gamelogic.framework.object.paperdoll.SFMeshItem$MeshItemTypes;
import spenefett.gamelogic.framework.object.paperdoll.SFPaperdollConstants$SubsetMeshPriorityLevels;

public class cqb
extends SFMeshItem {
    private SFPaperdollConstants$SubsetMeshPriorityLevels qrv = SFPaperdollConstants$SubsetMeshPriorityLevels.HEAD_BODY;
    private String FileName = null;
    private cov qnd = null;

    public cqb() {
        super(SFMeshItem$MeshItemTypes.SUBSET_MESHITEM);
    }

    public final SFPaperdollConstants$SubsetMeshPriorityLevels gub() {
        return this.qrv;
    }

    public final void aaa(SFPaperdollConstants$SubsetMeshPriorityLevels sFPaperdollConstants$SubsetMeshPriorityLevels) {
        assert (sFPaperdollConstants$SubsetMeshPriorityLevels != null);
        this.qrv = sFPaperdollConstants$SubsetMeshPriorityLevels;
    }

    public final String guc() {
        return this.FileName;
    }

    public final void aoe(String string) {
        this.FileName = string;
    }

    public final cov gud() {
        return this.qnd;
    }

    public final void aaf(cov cov2) {
        this.qnd = cov2;
    }

    public final boolean gue() {
        assert (this.FileName != null);
        return !this.FileName.trim().equalsIgnoreCase("NULL");
    }

    @Override
    public final void aaa(SFMeshItem sFMeshItem) {
        super.aaa(sFMeshItem);
        cqb cqb2 = (cqb)sFMeshItem;
        cqb2.aaa(this.qrv);
        cqb2.aoe(this.FileName);
    }
}

