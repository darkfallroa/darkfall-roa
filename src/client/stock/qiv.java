// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Comparator;
import spenefett.gui.darkfall.abilities.SFComponentAbilitiesListPanel;

public class qiv
implements Comparator {
    public qiv(SFComponentAbilitiesListPanel sFComponentAbilitiesListPanel) {
    }

    public final int aaa(qjr qjr2, qjr qjr3) {
        return Double.compare(qjr2.cfir, qjr3.cfir);
    }

    public /* synthetic */ int compare(Object object, Object object2) {
        return this.aaa((qjr)object, (qjr)object2);
    }
}

