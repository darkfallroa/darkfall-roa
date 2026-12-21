// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;

public class gib {
    private gib hpl = null;
    private List aCX = null;
    private cii hpm = null;

    public gib beL() {
        return this.hpl;
    }

    public void b(gib gib2) {
        this.hpl = gib2;
    }

    public List xz() {
        return this.aCX;
    }

    public cii beM() {
        return this.hpm;
    }

    public void a(cii cii2) {
        this.hpm = cii2;
    }

    public void c(gib gib2) {
        assert (gib2 != null);
        assert (!this.d(gib2));
        if (this.aCX == null) {
            this.aCX = kvs.Il(5);
        }
        assert (gib2.beL() == null);
        assert (gib2.beM() != null);
        gib2.b(this);
        this.aCX.add(gib2);
    }

    public boolean d(gib gib2) {
        assert (gib2 != null);
        if (this.aCX == null) {
            return false;
        }
        return this.aCX.contains(gib2);
    }

    public boolean xB() {
        return this.aCX != null && !this.aCX.isEmpty();
    }

    public boolean equals(Object object) {
        assert (this.hpm != null);
        assert (this.hpm.getGUID() != null);
        if (object instanceof gib) {
            gib gib2 = (gib)object;
            assert (gib2.beM() != null);
            assert (gib2.beM().getGUID() != null);
            return this.hpm.equals(gib2.beM());
        }
        return false;
    }

    public void e(gib gib2) {
        assert (gib2 != null);
        assert (this.d(gib2));
        assert (this.aCX != null);
        assert (gib2.beL() != null);
        assert (gib2.beM() != null);
        gib2.b(null);
        this.aCX.remove(gib2);
        if (this.aCX.isEmpty()) {
            this.aCX = null;
        }
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SFItemNode: ");
        if (this.hpm != null) {
            stringBuilder.append(this.hpm);
        } else {
            stringBuilder.append("ItemBase=null");
        }
        return stringBuilder.toString();
    }
}

