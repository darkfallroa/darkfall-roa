// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGamelogicInfo;

public class cpp {
    private int ResourceType = 0;

    public cpp(int n) {
        this.ResourceType = n;
        assert (this.ResourceType > 0);
    }

    public int getResourceType() {
        return this.ResourceType;
    }

    public boolean equals(Object object) {
        cpp cpp2;
        return object instanceof cpp && this.ResourceType == (cpp2 = (cpp)object).getResourceType();
    }

    public String getResourceName() {
        return SFGamelogicInfo.sby().dww(this.ResourceType);
    }

    public int hashCode() {
        return this.ResourceType;
    }

    public String toString() {
        return "SFPaperdollItemKey: Resource='" + this.getResourceName() + "'";
    }
}

