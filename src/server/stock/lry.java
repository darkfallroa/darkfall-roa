// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class lry
extends fnb {
    private boolean lsT = true;

    public boolean cqD() {
        return this.lsT;
    }

    public void pn(boolean bl2) {
        this.lsT = bl2;
    }

    @Override
    public String getFunctionName() {
        return kjo.Hq(this.bt);
    }

    @Override
    public boolean equals(Object object) {
        if (object instanceof lry) {
            return super.equals(object);
        }
        return false;
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SFGamelogicFunctionCode: Function='");
        stringBuilder.append(this.getFunctionName());
        stringBuilder.append(" SimpleFunction=");
        stringBuilder.append(this.lsT);
        stringBuilder.append("' ");
        stringBuilder.append(this.aRh());
        return stringBuilder.toString();
    }
}

