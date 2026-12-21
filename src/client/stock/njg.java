// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Comparator;
import spenefett.gamelogic.framework.object.paperdoll.SFPaperdollConstants$LayerTypes;

class njg
implements Comparator {
    njg() {
    }

    public int aaa(nje nje2, nje nje3) {
        SFPaperdollConstants$LayerTypes sFPaperdollConstants$LayerTypes = nje2.fnn();
        SFPaperdollConstants$LayerTypes sFPaperdollConstants$LayerTypes2 = nje3.fnn();
        return sFPaperdollConstants$LayerTypes.compareTo(sFPaperdollConstants$LayerTypes2);
    }

    public /* synthetic */ int compare(Object object, Object object2) {
        return this.aaa((nje)object, (nje)object2);
    }
}

