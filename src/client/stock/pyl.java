// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.worldbuilder.managers.SFLevelConverter;
import spenefett.worldbuilder.managers.SFLevelConverter$LevelTypes;

public class pyl
implements Comparable {
    public lqo cbxi;
    public SFLevelConverter$LevelTypes cbxj = SFLevelConverter$LevelTypes.LAND;

    public pyl(SFLevelConverter sFLevelConverter) {
    }

    public int aaa(pyl pyl2) {
        if (this.equals(pyl2)) {
            return 0;
        }
        return this.hashCode() - pyl2.hashCode();
    }

    public boolean equals(Object object) {
        if (this == object) {
            return true;
        }
        if (object == null) {
            return false;
        }
        if (!(object instanceof pyl)) {
            return false;
        }
        pyl pyl2 = (pyl)object;
        if (this.cbxi == null ? pyl2.cbxi != null : !this.cbxi.equals(pyl2.cbxi)) {
            return false;
        }
        return !(this.cbxj == null ? pyl2.cbxj != null : !this.cbxj.equals((Object)pyl2.cbxj));
    }

    public int hashCode() {
        int n = 31;
        int n2 = 1;
        n2 = 31 * n2 + (this.cbxi == null ? 0 : this.cbxi.hashCode());
        n2 = 31 * n2 + (this.cbxj == null ? 0 : this.cbxj.hashCode());
        return n2;
    }

    public String toString() {
        return "File = " + String.valueOf(this.cbxi) + ", Type = " + String.valueOf((Object)this.cbxj);
    }

    public /* synthetic */ int compareTo(Object object) {
        return this.aaa((pyl)object);
    }
}

