// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Iterator;
import java.util.List;
import spenefett.gui.darkfall.equipmentfilters.SFItemListSortAndFilterFactory$ItemListOperationType;
import spenefett.util.SFPersistence;
import spenefett.util.SFPoint;

public class jdl
extends jcu {
    private float atld = 0.0f;

    public jdl() {
    }

    public jdl(float f) {
        this.atld = f;
    }

    @Override
    public SFItemListSortAndFilterFactory$ItemListOperationType nte() {
        return SFItemListSortAndFilterFactory$ItemListOperationType.FILTER_BY_WEAPON_DAMAGE;
    }

    @Override
    public List adv(List list) {
        Iterator iterator = list.iterator();
        while (iterator.hasNext()) {
            hsc hsc2 = (hsc)iterator.next();
            if (!(this.aay(hsc2) < this.atld)) continue;
            iterator.remove();
        }
        return list;
    }

    @Override
    public boolean persistentPersist(SFPersistence sFPersistence) {
        this.atld = sFPersistence.persist("Damage", this.atld);
        return sFPersistence.isReading();
    }

    @Override
    public jdb aaa(SFPoint sFPoint, jdf jdf2) {
        return jdf2.aaa(sFPoint, this);
    }
}

