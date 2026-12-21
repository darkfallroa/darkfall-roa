// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGamelogicInfo;

public class dem {
    public final int ubt;
    private afm[] caq = null;

    public dem(int n) {
        this.ubt = n;
    }

    public afm[] bpj() {
        return this.caq;
    }

    public void aai(afm[] afmArray) {
        assert (afmArray != null);
        assert (afmArray.length > 0);
        this.caq = afmArray;
    }

    public afm acx(int n) {
        if (n <= 0) {
            return null;
        }
        if (this.caq == null) {
            return null;
        }
        int n2 = this.caq.length;
        for (int i = 0; i < n2; ++i) {
            if (this.caq[i].getType() != n) continue;
            return this.caq[i];
        }
        return null;
    }

    public agi adl(int n) {
        afm afm2 = this.acx(n);
        if (afm2 == null) {
            return null;
        }
        if (afm2 instanceof agi) {
            return (agi)afm2;
        }
        return null;
    }

    public afu adb(int n) {
        afm afm2 = this.acx(n);
        if (afm2 == null) {
            return null;
        }
        if (afm2 instanceof afu) {
            return (afu)afm2;
        }
        return null;
    }

    public final String igh() {
        return SFGamelogicInfo.sby().dww(this.ubt);
    }

    public String toString() {
        assert (this.caq != null);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SFResourceAttributeInfo: Resource='");
        stringBuilder.append(this.igh());
        stringBuilder.append("' AttributeCount=");
        stringBuilder.append(this.caq.length);
        return stringBuilder.toString();
    }
}

