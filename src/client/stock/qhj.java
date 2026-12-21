// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.HashSet;
import java.util.Set;
import spenefett.util.SFPersistence;

public class qhj
implements ndu {
    private static final int cewq = -1;
    private final Set cewr = new HashSet();
    private int cews = -1;
    private boolean cqzs = false;

    public final Set uxg() {
        return new HashSet(this.cewr);
    }

    public final void abn(Set set2) {
        this.cewr.clear();
        this.cewr.addAll(set2);
    }

    public final int uxh() {
        return this.cews;
    }

    public final void eiv(int n) {
        this.cews = n;
    }

    public final boolean xrr() {
        return this.cqzs;
    }

    public final void bxw(boolean bl) {
        this.cqzs = bl;
    }

    @Override
    public boolean persistentPersist(SFPersistence sFPersistence) {
        if (sFPersistence.isReading()) {
            this.cewr.clear();
        }
        int n = this.cewr.size();
        n = sFPersistence.persist("ExpandedLength", n);
        Integer[] integerArray = sFPersistence.isReading() ? null : this.cewr.toArray(new Integer[0]);
        for (int i = 0; i < n; ++i) {
            int n2 = sFPersistence.isReading() ? 0 : integerArray[i];
            n2 = sFPersistence.persist("Expanded" + i, n2);
            if (!sFPersistence.isReading()) continue;
            this.cewr.add(n2);
        }
        this.cews = sFPersistence.persist("SelectedSkillType", this.cews);
        this.cqzs = sFPersistence.persist("SearchInSelected", this.cqzs);
        return sFPersistence.isReading();
    }
}

