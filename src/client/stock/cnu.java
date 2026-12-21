// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGamelogicInfo;

public class cnu
extends col {
    private int[] qgg = null;

    public int[] gnd() {
        return this.qgg;
    }

    public void abd(int[] nArray) {
        this.qgg = nArray;
    }

    public boolean equals(Object object) {
        assert (this.qgg != null);
        if (object instanceof cnu) {
            cnu cnu2 = (cnu)object;
            if (this.qjv != cnu2.gpy()) {
                return false;
            }
            if (cnu2.gnd() == null || cnu2.gnd().length != this.qgg.length) {
                return false;
            }
            int n = this.qgg.length;
            for (int i = 0; i < n; ++i) {
                if (this.qgg[i] == cnu2.gnd()[i]) continue;
                return false;
            }
            return true;
        }
        return false;
    }

    @Override
    public boolean aaa(cnx cnx2) {
        int n = cnx2.gov();
        assert (this.qgg != null);
        assert (n >= 0);
        int n2 = this.qgg.length;
        for (int i = 0; i < n2; ++i) {
            if (!(this.qjv ? this.qgg[i] != n : this.qgg[i] == n)) continue;
            return true;
        }
        return false;
    }

    @Override
    public String toString() {
        assert (this.qgg != null);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SFMovementSkillRequirement: ");
        stringBuilder.append(super.toString());
        int n = this.qgg.length;
        for (int i = 0; i < n; ++i) {
            stringBuilder.append(" MovementSkill='");
            stringBuilder.append(this.alj(this.qgg[i]));
            stringBuilder.append("'");
        }
        return stringBuilder.toString();
    }

    @Override
    protected void aaa(col col2) {
        assert (this.qgg != null);
        super.aaa(col2);
        cnu cnu2 = (cnu)col2;
        int[] nArray = new int[this.qgg.length];
        System.arraycopy(this.qgg, 0, nArray, 0, this.qgg.length);
        cnu2.abd(nArray);
    }

    private String alj(int n) {
        assert (n >= 0);
        if (n == 0) {
            return "null";
        }
        return SFGamelogicInfo.sbz().dww(n);
    }
}

