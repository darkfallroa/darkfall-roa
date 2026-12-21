// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.paperdoll.SFMeshItem;
import spenefett.gamelogic.framework.object.paperdoll.SFMeshItem$MeshItemTypes;
import spenefett.gamelogic.framework.object.paperdoll.SFPaperdollConstants$AttachedMeshPriorityLevels;

public class cox
extends SFMeshItem {
    private SFPaperdollConstants$AttachedMeshPriorityLevels qnc = SFPaperdollConstants$AttachedMeshPriorityLevels.HEAD_ROBE_HOOD;
    private String AttachPointName = null;
    private String FileName = null;
    private boolean cnoa = false;
    private cov qnd = null;

    public cox() {
        super(SFMeshItem$MeshItemTypes.ATTACHED_MESHITEM);
    }

    public final SFPaperdollConstants$AttachedMeshPriorityLevels gqm() {
        return this.qnc;
    }

    public final void aaa(SFPaperdollConstants$AttachedMeshPriorityLevels sFPaperdollConstants$AttachedMeshPriorityLevels) {
        assert (sFPaperdollConstants$AttachedMeshPriorityLevels != null);
        this.qnc = sFPaperdollConstants$AttachedMeshPriorityLevels;
    }

    public final String getAttachPointName() {
        return this.AttachPointName;
    }

    public final void setAttachPointName(String string) {
        this.AttachPointName = string;
    }

    public final String gqn() {
        return this.FileName;
    }

    public final void anw(String string) {
        this.FileName = string;
    }

    public final boolean wxp() {
        return this.cnoa;
    }

    public final void bwu(boolean bl) {
        this.cnoa = bl;
    }

    public final cov gqo() {
        return this.qnd;
    }

    public final void aab(cov cov2) {
        this.qnd = cov2;
    }

    @Override
    public final void aaa(SFMeshItem sFMeshItem) {
        super.aaa(sFMeshItem);
        cox cox2 = (cox)sFMeshItem;
        cox2.aaa(this.qnc);
        cox2.setAttachPointName(this.AttachPointName);
        cox2.anw(this.FileName);
        cox2.bwu(this.cnoa);
    }
}

