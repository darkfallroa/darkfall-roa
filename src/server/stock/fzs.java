// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;

public class fzs {
    private List hbr;
    private boolean nP;
    private boolean hbs;
    private String hbt;

    public boolean equals(Object object) {
        if (this == object) {
            return true;
        }
        if (object == null) {
            return false;
        }
        if (!(object instanceof fzs)) {
            return false;
        }
        fzs fzs2 = (fzs)object;
        if (this.nP != fzs2.nP) {
            return false;
        }
        if (this.hbs != fzs2.hbs) {
            return false;
        }
        return !(this.hbt == null ? fzs2.hbt != null : !this.hbt.equals(fzs2.hbt));
    }

    public List aZL() {
        return this.hbr;
    }

    public String aZM() {
        return this.hbt;
    }

    public int hashCode() {
        int n2 = 31;
        int n3 = 1;
        n3 = 31 * n3 + (this.nP ? 1231 : 1237);
        n3 = 31 * n3 + (this.hbs ? 1231 : 1237);
        n3 = 31 * n3 + (this.hbt == null ? 0 : this.hbt.hashCode());
        return n3;
    }

    public boolean aZN() {
        return this.hbs;
    }

    public boolean isLoaded() {
        return this.nP;
    }

    public void ax(List list) {
        this.hbr = list;
    }

    public void z(boolean bl2) {
        this.nP = bl2;
    }

    public void jS(boolean bl2) {
        this.hbs = bl2;
    }

    public void kd(String string) {
        this.hbt = string;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SFZoneInfo: ZoneName='");
        stringBuilder.append(this.hbt);
        stringBuilder.append("'");
        return stringBuilder.toString();
    }
}

