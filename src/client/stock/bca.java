// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import com.thoughtworks.xstream.annotations.XStreamAlias;
import java.util.Set;

@XStreamAlias(value="AIServerNode")
public class bca
implements Comparable {
    public int icd;
    public Set ice = ner.rzl();

    private bca() {
    }

    public int aaa(bca bca2) {
        if (this.equals(bca2)) {
            return 0;
        }
        return this.icd - bca2.icd;
    }

    public boolean equals(Object object) {
        if (this == object) {
            return true;
        }
        if (object == null) {
            return false;
        }
        if (this.getClass() != object.getClass()) {
            return false;
        }
        bca bca2 = (bca)object;
        return this.icd == bca2.icd;
    }

    public int hashCode() {
        int n = 31;
        int n2 = 1;
        n2 = 31 * n2 + this.icd;
        return n2;
    }

    public /* synthetic */ int compareTo(Object object) {
        return this.aaa((bca)object);
    }
}

