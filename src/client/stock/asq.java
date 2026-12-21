// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public abstract class asq
implements Comparable {
    public final int glt;
    public int dhv = -1;

    public asq(int n) {
        this.glt = n;
    }

    protected asq() {
        this.glt = -1;
    }

    public int compareTo(Object object) {
        if (object instanceof asq) {
            int n;
            asq asq2 = (asq)object;
            int n2 = this.wmk();
            if (n2 != (n = asq2.wmk())) {
                return n2 < n ? -1 : 1;
            }
            if (n2 > 0) {
                return 0;
            }
            if (this.glt < asq2.glt) {
                return -1;
            }
            if (this.glt > asq2.glt) {
                return 1;
            }
            if (this.dhv > asq2.dhv) {
                return 1;
            }
            if (this.dhv < asq2.dhv) {
                return -1;
            }
            return 0;
        }
        nhv.aav(5, "SFPropertyUpdate", "compareTo() Object not a propertyupdate: " + object.getClass().getName());
        assert (false);
        return 1;
    }

    protected int wmk() {
        return 0;
    }

    public final asq bzl() {
        asq asq2;
        block2: {
            asq2 = null;
            try {
                Class<?> clazz = this.getClass();
                asq2 = (asq)clazz.newInstance();
                this.aab(asq2);
            }
            catch (Exception exception) {
                nhv.aad("SFPropertyUpdate", exception);
                if (glu) break block2;
                throw new AssertionError();
            }
        }
        return asq2;
    }

    public final String bzm() {
        return Integer.toString(this.glt);
    }

    public abstract Object bzj();

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(this.getClass().getSimpleName());
        stringBuilder.append(": ");
        stringBuilder.append("PropertyUpdateType=" + this.glt);
        stringBuilder.append("PropertyUpdateID=" + this.dhv);
        return stringBuilder.toString();
    }

    protected void aab(asq asq2) {
        asq2.dhv = this.dhv;
    }
}

