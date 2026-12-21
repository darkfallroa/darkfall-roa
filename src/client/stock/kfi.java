// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import spenefett.gui.framework.components.NewWindowComponents.SFComponentBrowseClans;

public class kfi
implements Comparator {
    private List axxk;
    private boolean axxl;

    public kfi(SFComponentBrowseClans sFComponentBrowseClans, boolean bl, Comparator ... comparatorArray) {
        this.axxk = Arrays.asList(comparatorArray);
        this.axxl = bl;
    }

    public int aaa(jlt jlt2, jlt jlt3) {
        for (Comparator comparator : this.axxk) {
            jlt jlt4;
            jlt jlt5;
            int n = comparator.compare(jlt5 = this.axxl ? jlt2 : jlt3, jlt4 = this.axxl ? jlt3 : jlt2);
            if (n == 0) continue;
            return n;
        }
        return 0;
    }

    public /* synthetic */ int compare(Object object, Object object2) {
        return this.aaa((jlt)object, (jlt)object2);
    }
}

