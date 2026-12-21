// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public class gkw
implements Comparable {
    public SFGUID GUID = null;
    public int ResourceType = 0;
    public int jW = 0;

    public int compareTo(Object object) {
        gkw gkw2 = (gkw)object;
        return this.GUID.compareTo(gkw2.GUID);
    }

    public gkw bfn() {
        gkw gkw2 = new gkw();
        gkw2.GUID = this.GUID;
        gkw2.ResourceType = this.ResourceType;
        gkw2.jW = this.jW;
        return gkw2;
    }

    public final boolean equals(Object object) {
        if (object instanceof gkw) {
            gkw gkw2 = (gkw)object;
            return gkw2.GUID.equals(this.GUID) && gkw2.ResourceType == this.ResourceType && gkw2.jW == this.jW;
        }
        assert (false);
        return false;
    }

    public String getResourceName() {
        return hsj.bvJ().getName(this.ResourceType);
    }

    public boolean zv() {
        assert (this.ResourceType > 0);
        return hsj.bvJ().isDescendant(this.ResourceType, lft.laj);
    }

    public String toString() {
        return "SFItemInfo: GUID=" + this.GUID + " ResourceType='" + this.getResourceName() + "' Quantity=" + this.jW;
    }
}

