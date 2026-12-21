// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class cda
extends hoz {
    public final int dyO;

    public cda(int n2, double d2, double d3, int n3) {
        super(n2, d2, d3);
        this.dyO = n3;
    }

    public String abP() {
        return hsj.bvK().getName(this.dyO);
    }

    @Override
    public boolean kU(int n2) {
        return hsj.bvK().isDescendant(n2, this.dyO);
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(super.toString());
        stringBuilder.append(" BlockingSkill='");
        stringBuilder.append(hsj.bvK().getName(this.dyO));
        stringBuilder.append("'");
        return stringBuilder.toString();
    }
}

