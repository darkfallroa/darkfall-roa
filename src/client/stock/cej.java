// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.util.SFGUID;
import spenefett.util.SFGamelogicInfo;

public class cej
implements Comparable {
    public SFGUID GUID = null;
    public int ResourceType = 0;
    public int hij = 0;
    public String ont = null;
    public int gjm = 0;

    public int compareTo(Object object) {
        cej cej2 = (cej)object;
        return this.GUID.compareTo(cej2.GUID);
    }

    public cej frr() {
        cej cej2 = new cej();
        cej2.GUID = this.GUID;
        cej2.ResourceType = this.ResourceType;
        cej2.gjm = this.gjm;
        return cej2;
    }

    public final boolean equals(Object object) {
        if (object instanceof cej) {
            cej cej2 = (cej)object;
            return cej2.GUID.equals(this.GUID) && cej2.ResourceType == this.ResourceType && cej2.gjm == this.gjm;
        }
        assert (false);
        return false;
    }

    public String getResourceName() {
        return SFGamelogicInfo.sby().dww(this.ResourceType);
    }

    public boolean fnx() {
        assert (this.ResourceType > 0);
        return SFGamelogicInfo.sby().adz(this.ResourceType, SFResourceConstants.ukc);
    }

    public String toString() {
        return "SFItemInfo: GUID=" + String.valueOf(this.GUID) + " ResourceType='" + this.getResourceName() + "' Quantity=" + this.gjm;
    }
}

