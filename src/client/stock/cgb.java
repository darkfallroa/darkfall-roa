// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;

public class cgb {
    private List oux;
    private boolean jcl;
    private boolean ouy;
    private String ouz;

    public boolean equals(Object object) {
        if (this == object) {
            return true;
        }
        if (object == null) {
            return false;
        }
        if (!(object instanceof cgb)) {
            return false;
        }
        cgb cgb2 = (cgb)object;
        if (this.jcl != cgb2.jcl) {
            return false;
        }
        if (this.ouy != cgb2.ouy) {
            return false;
        }
        return !(this.ouz == null ? cgb2.ouz != null : !this.ouz.equals(cgb2.ouz));
    }

    public List fux() {
        return this.oux;
    }

    public String fuy() {
        return this.ouz;
    }

    public int hashCode() {
        int n = 31;
        int n2 = 1;
        n2 = 31 * n2 + (this.jcl ? 1231 : 1237);
        n2 = 31 * n2 + (this.ouy ? 1231 : 1237);
        n2 = 31 * n2 + (this.ouz == null ? 0 : this.ouz.hashCode());
        return n2;
    }

    public boolean fuz() {
        return this.ouy;
    }

    public boolean dme() {
        return this.jcl;
    }

    public void ach(List list) {
        this.oux = list;
    }

    public void als(boolean bl) {
        this.jcl = bl;
    }

    public void alt(boolean bl) {
        this.ouy = bl;
    }

    public void amg(String string) {
        this.ouz = string;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SFZoneInfo: ZoneName='");
        stringBuilder.append(this.ouz);
        stringBuilder.append("'");
        return stringBuilder.toString();
    }
}

