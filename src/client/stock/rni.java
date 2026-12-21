// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.physicalobject.SFPhysicalObject;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;

public final class rni
implements rnd {
    private dep coor = null;

    @Override
    public synchronized String fcz(int n) {
        SFPhysicalObject sFPhysicalObject;
        if (SFResourceConstants.ResourceTree.dww(n) == null) {
            return null;
        }
        if (this.coor == null) {
            this.coor = new dep(true);
        }
        if ((sFPhysicalObject = this.coor.bvm(n)) == null || sFPhysicalObject.gvx() == null) {
            nhv.aav(5, "SFResourceConstants", "isBoundNoTradeType() No template for '" + SFResourceConstants.ResourceTree.dww(n) + "', treated as not bound.");
            return "";
        }
        agi agi2 = sFPhysicalObject.gvx().adl(4100);
        if (agi2 == null || agi2.aqc() == null) {
            return "";
        }
        return agi2.aqc();
    }
}

