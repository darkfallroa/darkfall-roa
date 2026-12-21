// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class hvk
extends ezg {
    private int[] iBS = null;

    public int[] byh() {
        return this.iBS;
    }

    public void N(int[] nArray) {
        this.iBS = nArray;
    }

    public boolean equals(Object object) {
        assert (this.iBS != null);
        if (object instanceof hvk) {
            hvk hvk2 = (hvk)object;
            if (this.dzL != hvk2.acb()) {
                return false;
            }
            if (hvk2.byh() == null || hvk2.byh().length != this.iBS.length) {
                return false;
            }
            int n2 = this.iBS.length;
            for (int i2 = 0; i2 < n2; ++i2) {
                if (this.iBS[i2] == hvk2.byh()[i2]) continue;
                return false;
            }
            return true;
        }
        return false;
    }

    @Override
    public boolean a(bga bga2) {
        int n2 = bga2.LF();
        assert (this.iBS != null);
        assert (n2 >= 0);
        int n3 = this.iBS.length;
        for (int i2 = 0; i2 < n3; ++i2) {
            if (!(this.dzL ? this.iBS[i2] != n2 : this.iBS[i2] == n2)) continue;
            return true;
        }
        return false;
    }

    @Override
    public String toString() {
        assert (this.iBS != null);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SFMovementSkillRequirement: ");
        stringBuilder.append(super.toString());
        int n2 = this.iBS.length;
        for (int i2 = 0; i2 < n2; ++i2) {
            stringBuilder.append(" MovementSkill='");
            stringBuilder.append(this.bU(this.iBS[i2]));
            stringBuilder.append("'");
        }
        return stringBuilder.toString();
    }

    @Override
    protected void a(ezg ezg2) {
        assert (this.iBS != null);
        super.a(ezg2);
        hvk hvk2 = (hvk)ezg2;
        int[] nArray = new int[this.iBS.length];
        System.arraycopy(this.iBS, 0, nArray, 0, this.iBS.length);
        hvk2.N(nArray);
    }

    private String bU(int n2) {
        assert (n2 >= 0);
        if (n2 == 0) {
            return "null";
        }
        return hsj.bvK().getName(n2);
    }
}

