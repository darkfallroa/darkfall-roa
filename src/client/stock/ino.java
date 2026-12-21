// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Comparator;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.gui.darkfall.components.SFComponentInventoryEnchantingNew;

public class ino
implements Comparator {
    final /* synthetic */ SFComponentInventoryEnchantingNew ares;

    public ino(SFComponentInventoryEnchantingNew sFComponentInventoryEnchantingNew) {
        this.ares = sFComponentInventoryEnchantingNew;
    }

    public int aaa(hsc hsc2, hsc hsc3) {
        int n = Float.compare(this.ares.czd(hsc2.aobs.Type), this.ares.czd(hsc3.aobs.Type));
        if (n != 0) {
            return n;
        }
        return SFResourceConstants.brs(hsc2.aobs.Type).fjh().compareToIgnoreCase(SFResourceConstants.brs(hsc3.aobs.Type).fjh());
    }

    public /* synthetic */ int compare(Object object, Object object2) {
        return this.aaa((hsc)object, (hsc)object2);
    }
}

