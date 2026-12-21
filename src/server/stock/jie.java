// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.paperdoll.SFMeshItem$MeshItemTypes;

public abstract class jie {
    private final SFMeshItem$MeshItemTypes jAQ;
    private int lh = 0;
    private sd[] jAR = null;

    public jie(SFMeshItem$MeshItemTypes sFMeshItem$MeshItemTypes) {
        this.jAQ = sFMeshItem$MeshItemTypes;
    }

    public final SFMeshItem$MeshItemTypes bQk() {
        return this.jAQ;
    }

    public final int wc() {
        return this.lh;
    }

    public final void dK(int n2) {
        this.lh = n2;
    }

    public final sd[] bQl() {
        return this.jAR;
    }

    public final void a(sd[] sdArray) {
        this.jAR = sdArray;
    }

    public final jie bQm() {
        jie jie2 = null;
        try {
            Class<?> clazz = this.getClass();
            jie2 = (jie)clazz.newInstance();
            this.a(jie2);
        }
        catch (Exception exception) {
            // empty catch block
        }
        return jie2;
    }

    public final String getName() {
        return this.jAQ.name();
    }

    public final String bQn() {
        return ctf.mn(this.lh);
    }

    public final boolean bQo() {
        return this.jAQ == SFMeshItem$MeshItemTypes.SUBSET_MESHITEM;
    }

    public String toString() {
        assert (this.jAR != null);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(this.getClass().getSimpleName());
        stringBuilder.append(": Subset='");
        stringBuilder.append(this.bQn());
        stringBuilder.append("'");
        return stringBuilder.toString();
    }

    protected void a(jie jie2) {
        assert (this.jAR != null);
        jie2.dK(this.lh);
        jie2.a(this.bQq());
    }

    public final void d(sd sd2) {
        assert (this.jAR != null);
        assert (sd2 != null);
        if (this.Fi(sd2.aQ()) >= 0) {
            return;
        }
        sd[] sdArray = new sd[this.jAR.length + 1];
        for (sd sdArray[var3_3] : this.jAR) {
        }
        sdArray[this.jAR.length] = sd2;
        this.jAR = sdArray;
    }

    public final int bQp() {
        assert (this.jAR != null);
        int n2 = 0;
        while (true) {
            boolean bl2 = true;
            int n3 = this.jAR.length;
            for (int i2 = 0; i2 < n3; ++i2) {
                if (this.jAR[i2].aQ() != n2) continue;
                bl2 = false;
            }
            if (bl2) {
                return n2;
            }
            ++n2;
        }
    }

    public final sd Fh(int n2) {
        assert (this.jAR != null);
        int n3 = this.Fi(n2);
        if (n3 < 0) {
            return null;
        }
        return this.jAR[n3];
    }

    public final sd[] bQq() {
        if (this.jAR == null) {
            return null;
        }
        sd[] sdArray = new sd[this.jAR.length];
        int n2 = sdArray.length;
        for (int i2 = 0; i2 < n2; ++i2) {
            sdArray[i2] = this.jAR[i2].nd();
        }
        return sdArray;
    }

    public final void e(sd sd2) {
        assert (this.jAR != null);
        assert (sd2 != null);
        sd[] sdArray = new sd[this.jAR.length - 1];
        int n2 = 0;
        boolean bl2 = false;
        int n3 = this.jAR.length;
        for (int i2 = 0; i2 < n3; ++i2) {
            if (this.jAR[i2].equals(sd2)) {
                bl2 = true;
                continue;
            }
            sdArray[n2] = this.jAR[i2];
            ++n2;
        }
        if (!bl2) {
            return;
        }
        this.jAR = sdArray;
    }

    private int Fi(int n2) {
        assert (this.jAR != null);
        int n3 = this.jAR.length;
        for (int i2 = 0; i2 < n3; ++i2) {
            if (this.jAR[i2].aQ() != n2) continue;
            return i2;
        }
        return -1;
    }
}

