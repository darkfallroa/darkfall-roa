// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class htv {
    public final int SkillType;
    public final int ResourceType;

    public htv(int n2, int n3) {
        this.SkillType = n2;
        this.ResourceType = n3;
    }

    public boolean equals(Object object) {
        if (object instanceof htv) {
            htv htv2 = (htv)object;
            if (this.SkillType == htv2.SkillType && this.ResourceType == htv2.ResourceType) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return this.SkillType | this.ResourceType;
    }

    public String toString() {
        return "SFMissileInfoKey: SkillType=" + this.SkillType + " ResourceType=" + this.ResourceType;
    }
}

