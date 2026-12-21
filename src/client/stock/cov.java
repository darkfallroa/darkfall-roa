// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class cov
extends cpb {
    public boolean qmf = false;
    public float qmg = 0.0f;
    public String qmh = null;
    private cpa qmi = null;

    @Override
    public final cpa gqg() {
        return this.qmi;
    }

    public final void gqh() {
        assert (this.qmi == null);
        this.qmi = new cpa();
    }

    public final cov gqi() {
        assert (this.GUID != null);
        cov cov2 = new cov();
        cov2.GUID = this.GUID;
        cov2.ResourceType = this.ResourceType;
        cov2.qmf = this.qmf;
        cov2.qmg = this.qmg;
        cov2.qno = this.qno;
        cov2.qmh = this.qmh;
        return cov2;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SFApparelItem: GUID=");
        stringBuilder.append(this.GUID);
        stringBuilder.append(" ResourceType='");
        stringBuilder.append(this.gqv());
        stringBuilder.append("' HasPaperdollItem=");
        stringBuilder.append(this.qmf);
        return stringBuilder.toString();
    }
}

