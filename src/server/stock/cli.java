// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import com.thoughtworks.xstream.annotations.XStreamAlias;
import java.util.Set;

@XStreamAlias(value="AIServerNode")
class cli
implements Comparable {
    int dJc;
    Set dJd = kvs.cgA();

    private cli() {
    }

    public int a(cli cli2) {
        if (this.equals(cli2)) {
            return 0;
        }
        return this.dJc - cli2.dJc;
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
        cli cli2 = (cli)object;
        return this.dJc == cli2.dJc;
    }

    public int hashCode() {
        int n2 = 31;
        int n3 = 1;
        n3 = 31 * n3 + this.dJc;
        return n3;
    }
}

