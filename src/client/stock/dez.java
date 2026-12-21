// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGamelogicInfo;

public class dez {
    public final int vkv;
    public final int vkw;

    public dez(int n, int n2) {
        this.vkv = n;
        this.vkw = n2;
    }

    public boolean equals(Object object) {
        if (object instanceof dez) {
            dez dez2 = (dez)object;
            if (this.vkw == dez2.vkw && this.vkv == dez2.vkv) {
                return true;
            }
        }
        return false;
    }

    public final String igz() {
        return SFGamelogicInfo.sby().dww(this.vkw);
    }

    public final String iha() {
        return SFGamelogicInfo.sbz().dww(this.vkv);
    }

    public int hashCode() {
        return this.vkw;
    }

    public String toString() {
        assert (this.vkw > 0);
        assert (this.vkv > 0);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("WorkStationResource='");
        stringBuilder.append(this.igz());
        stringBuilder.append("' CraftingSkill=");
        stringBuilder.append(this.iha());
        stringBuilder.append("'");
        return stringBuilder.toString();
    }
}

