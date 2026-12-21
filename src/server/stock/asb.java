// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class asb {
    public final int aZq;
    public final int akl;

    public asb(int n2, int n3) {
        this.aZq = n2;
        this.akl = n3;
    }

    public boolean equals(Object object) {
        if (object instanceof asb) {
            asb asb2 = (asb)object;
            if (this.akl == asb2.akl && this.aZq == asb2.aZq) {
                return true;
            }
        }
        return false;
    }

    public final String getResourceName() {
        return hsj.bvJ().getName(this.akl);
    }

    public final String getSkillName() {
        return hsj.bvK().getName(this.aZq);
    }

    public int hashCode() {
        return this.akl;
    }

    public String toString() {
        assert (this.akl > 0);
        assert (this.aZq > 0);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("WorkStationResource='");
        stringBuilder.append(this.getResourceName());
        stringBuilder.append("' CraftingSkill=");
        stringBuilder.append(this.getSkillName());
        stringBuilder.append("'");
        return stringBuilder.toString();
    }
}

