// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Comparator;
import spenefett.gui.framework.components.NewWindowComponents.SFComponentBrowseClans;

public class kfk
implements Comparator {
    public kfk(SFComponentBrowseClans sFComponentBrowseClans) {
    }

    public int aaa(jlt jlt2, jlt jlt3) {
        return jlt3.amo.compareToIgnoreCase(jlt2.amo);
    }

    public /* synthetic */ int compare(Object object, Object object2) {
        return this.aaa((jlt)object, (jlt)object2);
    }
}

