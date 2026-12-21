// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Comparator;
import spenefett.gui.darkfall.abilities.SFComponentAbilitiesListPanel;

public class quj
implements Comparator {
    public quj(SFComponentAbilitiesListPanel sFComponentAbilitiesListPanel) {
    }

    public final int aac(qjr qjr2, qjr qjr3) {
        return qjr2.cfio.compareToIgnoreCase(qjr3.cfio);
    }

    public /* synthetic */ int compare(Object object, Object object2) {
        return this.aac((qjr)object, (qjr)object2);
    }
}

