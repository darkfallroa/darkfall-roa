// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Comparator;
import spenefett.gui.darkfall.abilities.SFComponentAbilitiesListPanel;

public class qiw
implements Comparator {
    public qiw(SFComponentAbilitiesListPanel sFComponentAbilitiesListPanel) {
    }

    public final int aab(qjr qjr2, qjr qjr3) {
        return qjr2.buev.compareToIgnoreCase(qjr3.buev);
    }

    public /* synthetic */ int compare(Object object, Object object2) {
        return this.aab((qjr)object, (qjr)object2);
    }
}

