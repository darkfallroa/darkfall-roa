// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.paperdoll.SFMeshItem;
import spenefett.gamelogic.framework.object.paperdoll.SFMeshItem$MeshItemTypes;
import spenefett.gamelogic.framework.object.paperdoll.SFPaperdollConstants$DummyMeshPriorityLevels;

public class cpd
extends SFMeshItem {
    private SFPaperdollConstants$DummyMeshPriorityLevels qnp = SFPaperdollConstants$DummyMeshPriorityLevels.VISUAL_FEATURE;

    public cpd() {
        super(SFMeshItem$MeshItemTypes.DUMMY_MESHITEM);
    }

    public final SFPaperdollConstants$DummyMeshPriorityLevels gqw() {
        return this.qnp;
    }

    public final void aaa(SFPaperdollConstants$DummyMeshPriorityLevels sFPaperdollConstants$DummyMeshPriorityLevels) {
        assert (sFPaperdollConstants$DummyMeshPriorityLevels != null);
        this.qnp = sFPaperdollConstants$DummyMeshPriorityLevels;
    }

    @Override
    public final void aaa(SFMeshItem sFMeshItem) {
        super.aaa(sFMeshItem);
        cpd cpd2 = (cpd)sFMeshItem;
        cpd2.aaa(this.qnp);
    }
}

