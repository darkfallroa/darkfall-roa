// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.inventory.SFInventoryConstants;

public class cpr
extends cpp {
    private int hat = 0;

    public cpr(int n, int n2) {
        super(n);
        this.hat = n2;
        assert (this.hat > 0);
    }

    public int fkf() {
        return this.hat;
    }

    @Override
    public boolean equals(Object object) {
        if (object instanceof cpr) {
            cpr cpr2 = (cpr)object;
            if (super.equals(object) && this.hat == cpr2.fkf()) {
                return true;
            }
        }
        return false;
    }

    public String dyz() {
        return SFInventoryConstants.bbx(this.hat);
    }

    @Override
    public int hashCode() {
        return this.getResourceType() | this.hat;
    }

    @Override
    public String toString() {
        return "SFPaperDollItemKey: Resource='" + this.getResourceName() + "' NPC='" + this.dyz() + "'";
    }
}

