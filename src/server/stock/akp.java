// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import spenefett.util.SFGUID;

public class akp {
    private SFGUID Mb = null;
    private List aEJ = kvs.Il(2);

    public akp(aji aji2) {
        assert (aji2 != null);
        assert (aji2.xA() != null);
        assert (aji2.xA().getGUID() != null);
        this.Mb = aji2.xA().getGUID();
        this.f(aji2);
    }

    public SFGUID yd() {
        return this.Mb;
    }

    public List ye() {
        return this.aEJ;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SFTreePath: [");
        int n2 = this.aEJ.size();
        for (int i2 = 0; i2 < n2; ++i2) {
            if (i2 > 0) {
                stringBuilder.append(", ");
            }
            aji aji2 = (aji)this.aEJ.get(i2);
            stringBuilder.append(aji2.xA().getGUID());
        }
        stringBuilder.append("]");
        return stringBuilder.toString();
    }

    private void f(aji aji2) {
        do {
            this.aEJ.add(aji2);
        } while ((aji2 = aji2.xy()) != null);
    }
}

