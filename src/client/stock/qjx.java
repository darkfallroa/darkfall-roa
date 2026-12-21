// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Comparator;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.gui.darkfall.components.SFComponentInventory;

public class qjx
implements Comparator {
    public qjx(SFComponentInventory sFComponentInventory) {
    }

    public int aaa(hsc hsc2, hsc hsc3) {
        int n = SFResourceConstants.bsl(hsc2.aobs.Type).compareTo(SFResourceConstants.bsl(hsc3.aobs.Type));
        if (n != 0) {
            return n;
        }
        int n2 = Boolean.compare(SFComponentInventory.acb(hsc2), SFComponentInventory.acb(hsc3));
        if (n2 != 0) {
            return n2;
        }
        return hsc2.mia().fjh().compareTo(hsc3.mia().fjh());
    }

    public /* synthetic */ int compare(Object object, Object object2) {
        return this.aaa((hsc)object, (hsc)object2);
    }
}

