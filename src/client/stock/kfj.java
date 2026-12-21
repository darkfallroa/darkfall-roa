// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Comparator;
import spenefett.gui.framework.components.NewWindowComponents.SFComponentBrowseClans;

public class kfj
implements Comparator {
    public kfj(SFComponentBrowseClans sFComponentBrowseClans) {
    }

    public int aaa(jlt jlt2, jlt jlt3) {
        return jlt2.amo.compareToIgnoreCase(jlt3.amo);
    }

    public /* synthetic */ int compare(Object object, Object object2) {
        return this.aaa((jlt)object, (jlt)object2);
    }
}

