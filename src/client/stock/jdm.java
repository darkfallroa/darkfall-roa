// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Iterator;
import java.util.List;
import spenefett.gui.darkfall.equipmentfilters.SFItemListSortAndFilterFactory$ItemListOperationType;
import spenefett.util.SFPersistence;
import spenefett.util.SFPoint;

public class jdm
extends jcv {
    private float atle = 0.0f;

    public jdm() {
    }

    public jdm(float f, boolean bl) {
        super(bl);
        this.atle = f;
    }

    @Override
    public SFItemListSortAndFilterFactory$ItemListOperationType nte() {
        return SFItemListSortAndFilterFactory$ItemListOperationType.FILTER_BY_WEAPON_SPEED;
    }

    @Override
    public List adv(List list) {
        Iterator iterator = list.iterator();
        while (iterator.hasNext()) {
            hsc hsc2 = (hsc)iterator.next();
            if (!(this.aac(hsc2, this.atjy) < this.atle)) continue;
            iterator.remove();
        }
        return list;
    }

    @Override
    public boolean persistentPersist(SFPersistence sFPersistence) {
        this.atjy = sFPersistence.persist("IgnoreCastingTimeModifier", this.atjy);
        return sFPersistence.isReading();
    }

    @Override
    public jdb aaa(SFPoint sFPoint, jdf jdf2) {
        return jdf2.aaa(sFPoint, this);
    }

    @Override
    public boolean ntf() {
        return this.atjy;
    }

    @Override
    public void bdj(boolean bl) {
        this.atjy = bl;
    }

    public float getSpeed() {
        return this.atle;
    }

    public void setSpeed(float f) {
        this.atle = f;
    }
}

