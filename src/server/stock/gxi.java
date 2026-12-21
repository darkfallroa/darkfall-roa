// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.paperdoll.SFMeshItem$MeshItemTypes;
import spenefett.gamelogic.framework.object.paperdoll.SFPaperdollConstants$AttachedMeshPriorityLevels;

public class gxi
extends jie {
    private SFPaperdollConstants$AttachedMeshPriorityLevels fGC = SFPaperdollConstants$AttachedMeshPriorityLevels.HEAD_ROBE_HOOD;
    private String AttachPointName = null;
    private String FileName = null;
    private eec dxc = null;

    public gxi() {
        super(SFMeshItem$MeshItemTypes.ATTACHED_MESHITEM);
    }

    public final SFPaperdollConstants$AttachedMeshPriorityLevels aKc() {
        return this.fGC;
    }

    public final void a(SFPaperdollConstants$AttachedMeshPriorityLevels sFPaperdollConstants$AttachedMeshPriorityLevels) {
        assert (sFPaperdollConstants$AttachedMeshPriorityLevels != null);
        this.fGC = sFPaperdollConstants$AttachedMeshPriorityLevels;
    }

    public final String getAttachPointName() {
        return this.AttachPointName;
    }

    public final void setAttachPointName(String string) {
        this.AttachPointName = string;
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

    @Override
    protected final void a(jie jie2) {
        super.a(jie2);
        gxi gxi2 = (gxi)jie2;
        gxi2.a(this.fGC);
        gxi2.setAttachPointName(this.AttachPointName);
        gxi2.setFileName(this.FileName);
    }
}

