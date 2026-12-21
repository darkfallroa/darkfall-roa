// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.paperdoll.SFMeshItem$MeshItemTypes;
import spenefett.gamelogic.framework.object.paperdoll.SFPaperdollConstants$DummyMeshPriorityLevels;

public class hdh
extends jie {
    private SFPaperdollConstants$DummyMeshPriorityLevels hUB = SFPaperdollConstants$DummyMeshPriorityLevels.VISUAL_FEATURE;

    public hdh() {
        super(SFMeshItem$MeshItemTypes.DUMMY_MESHITEM);
    }

    public final SFPaperdollConstants$DummyMeshPriorityLevels boL() {
        return this.hUB;
    }

    public final void a(SFPaperdollConstants$DummyMeshPriorityLevels sFPaperdollConstants$DummyMeshPriorityLevels) {
        assert (sFPaperdollConstants$DummyMeshPriorityLevels != null);
        this.hUB = sFPaperdollConstants$DummyMeshPriorityLevels;
    }

    @Override
    protected final void a(jie jie2) {
        super.a(jie2);
        hdh hdh2 = (hdh)jie2;
        hdh2.a(this.hUB);
    }
}

