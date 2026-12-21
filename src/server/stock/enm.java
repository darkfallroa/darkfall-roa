// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public abstract class enm
implements Comparable {
    public final int ftF;
    public int tj = -1;

    public enm(int n2) {
        this.ftF = n2;
    }

    protected enm() {
        this.ftF = -1;
    }

    public int compareTo(Object object) {
        if (object instanceof enm) {
            enm enm2 = (enm)object;
            if (this.ftF < enm2.ftF) {
                return -1;
            }
            if (this.ftF > enm2.ftF) {
                return 1;
            }
            if (this.tj > enm2.tj) {
                return 1;
            }
            if (this.tj < enm2.tj) {
                return -1;
            }
            return 0;
        }
        dkh.c(5, "SFPropertyUpdate", "compareTo() Object not a propertyupdate: " + object.getClass().getName());
        assert (false);
        return 1;
    }

    public final enm aFd() {
        enm enm2;
        block2: {
            enm2 = null;
            try {
                Class<?> clazz = this.getClass();
                enm2 = (enm)clazz.newInstance();
                this.a(enm2);
            }
            catch (Exception exception) {
                dkh.log("SFPropertyUpdate", exception);
                if (s) break block2;
                throw new AssertionError();
            }
        }
        return enm2;
    }

    public final String aFe() {
        return Integer.toString(this.ftF);
    }

    public abstract Object dK();

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(this.getClass().getSimpleName());
        stringBuilder.append(": ");
        stringBuilder.append("PropertyUpdateType=" + this.ftF);
        return stringBuilder.toString();
    }

    protected void a(enm enm2) {
        enm2.tj = this.tj;
    }
}

