// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class cpg {
    private cpf qnr = null;

    public cpf gqy() {
        return this.qnr;
    }

    public void aab(cpf cpf2) {
        this.qnr = cpf2;
    }

    public cpg gqz() {
        cpg cpg2 = new cpg();
        return cpg2;
    }

    public int cim() {
        if (this.qnr == null) {
            return -1;
        }
        return this.qnr.hdo.ordinal();
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SFFeatureLayerSlot: ");
        if (this.qnr == null) {
            stringBuilder.append(" FeatureItem=null");
        } else {
            stringBuilder.append(this.qnr);
        }
        return stringBuilder.toString();
    }
}

