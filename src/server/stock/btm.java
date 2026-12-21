// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class btm {
    private kts cQd = null;

    public kts Wc() {
        return this.cQd;
    }

    public void a(kts kts2) {
        this.cQd = kts2;
    }

    public btm Wd() {
        btm btm2 = new btm();
        return btm2;
    }

    public int We() {
        if (this.cQd == null) {
            return -1;
        }
        return this.cQd.br.ordinal();
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SFFeatureLayerSlot: ");
        if (this.cQd == null) {
            stringBuilder.append(" FeatureItem=null");
        } else {
            stringBuilder.append(this.cQd);
        }
        return stringBuilder.toString();
    }
}

