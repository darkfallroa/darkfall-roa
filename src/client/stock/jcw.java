// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.List;
import spenefett.gamelogic.framework.object.inventory.SFInventoryConstants$WeaponTypes;
import spenefett.util.SFPersistence;

public abstract class jcw
extends jcu {
    protected List atjz;

    public jcw() {
        this.atjz = new ArrayList();
    }

    public jcw(List list) {
        this.atjz = list;
    }

    @Override
    public boolean persistentPersist(SFPersistence sFPersistence) {
        int n = this.atjz.size();
        int n2 = sFPersistence.persist("WeaponTypeCount", n);
        SFPersistence sFPersistence2 = sFPersistence.newScope("WeaponTypes");
        for (int i = 0; i < n2; ++i) {
            SFInventoryConstants$WeaponTypes sFInventoryConstants$WeaponTypes = sFPersistence.isReading() ? SFInventoryConstants$WeaponTypes.TOOL : (SFInventoryConstants$WeaponTypes)this.atjz.get(i);
            sFInventoryConstants$WeaponTypes = (SFInventoryConstants$WeaponTypes)sFPersistence2.persist("WeaponType" + (i + 1), sFInventoryConstants$WeaponTypes);
            if (!sFPersistence.isReading()) continue;
            this.atjz.add(sFInventoryConstants$WeaponTypes);
        }
        return sFPersistence.isReading();
    }

    public List ntg() {
        return this.atjz;
    }
}

