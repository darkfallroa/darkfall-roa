// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.darkfall.components.SFComponentInventory;
import spenefett.gui.darkfall.components.SFComponentInventory$PercentBarType;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class koe
extends SFComponentInventory {
    public koe(SFGuiDarkfall sFGuiDarkfall, String string, SFPoint sFPoint, SFSize sFSize, lbb lbb2, htr htr2, SFPoint sFPoint2) {
        super(sFGuiDarkfall, string, sFPoint, sFSize, lbb2, htr2, SFComponentInventory$PercentBarType.NONE);
    }

    public boolean aaf(ipi ipi2) {
        return SFGamelogicInfo.sby().adz(ipi2.nga().Type, SFResourceConstants.ukc);
    }

    @Override
    public boolean aaa(ipi ipi2, boolean bl, boolean bl2, boolean bl3) {
        if (bl3 || bl2) {
            return false;
        }
        if (!this.aaf(ipi2)) {
            return false;
        }
        if (this.mmz().size() != 0) {
            return false;
        }
        return super.aaa(ipi2, bl, false, false);
    }

    @Override
    public ipi aam(hsc hsc2) {
        ipi ipi2 = new ipi(this.nde(), null, new SFPoint(5, 5), null, hsc2, hsc2.mjw(), false, true, true, false);
        this.aal(ipi2);
        return ipi2;
    }
}

