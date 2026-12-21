// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class irl {
    private int ResourceType = 0;

    public irl(int n2) {
        this.ResourceType = n2;
        assert (this.ResourceType > 0);
    }

    public int br() {
        return this.ResourceType;
    }

    public boolean equals(Object object) {
        irl irl2;
        return object instanceof irl && this.ResourceType == (irl2 = (irl)object).br();
    }

    public String getResourceName() {
        return hsj.bvJ().getName(this.ResourceType);
    }

    public int hashCode() {
        return this.ResourceType;
    }

    public String toString() {
        return "SFPaperdollItemKey: Resource='" + this.getResourceName() + "'";
    }
}

