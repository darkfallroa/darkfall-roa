// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Set;
import spenefett.gamelogic.framework.object.ai.util.SFAIGuardTowerInfo$SFGuardTowerTypes;

public class elt {
    private static final int[] frp = new int[]{lft.kYF};
    private static final int[] frq = new int[]{lft.kYH, lft.kYJ, lft.kYG};
    private static final int[] frr = new int[]{lft.kYK, lft.kYI};
    private final Set axX = kvs.cgA();
    private float frs;
    private int frt;
    private int Race;
    private float Radius;
    private SFAIGuardTowerInfo$SFGuardTowerTypes fru;

    public void a(ibk ibk2) {
        this.axX.add(ibk2);
    }

    public int qG(int n2) {
        if (hsj.bvJ().isDescendant(n2, lft.kYg)) {
            int[] nArray;
            for (int n3 : nArray = this.aEs()) {
                if (!hsj.bvJ().isDescendant(n2, n3)) continue;
                return this.Race;
            }
            return n2;
        }
        return lft.kYd;
    }

    public Set aEn() {
        return this.axX;
    }

    public float aEo() {
        return this.frs;
    }

    public String aEp() {
        return hsj.bvJ().getName(this.frt);
    }

    public int aEq() {
        return this.frt;
    }

    public SFAIGuardTowerInfo$SFGuardTowerTypes aEr() {
        return this.fru;
    }

    public int getRace() {
        return this.Race;
    }

    public float getRadius() {
        return this.Radius;
    }

    public boolean dN(int n2) {
        return n2 != this.Race;
    }

    public void fF(float f2) {
        if ((double)f2 <= 0.0) {
            hpf.aP.error("Global rate of fire cannot be less or equal to 0.0, it will be set to 1.0");
            this.frs = 1.0f;
            return;
        }
        this.frs = f2;
    }

    public void qH(int n2) {
        this.frt = n2;
    }

    public void a(SFAIGuardTowerInfo$SFGuardTowerTypes sFAIGuardTowerInfo$SFGuardTowerTypes) {
        this.fru = sFAIGuardTowerInfo$SFGuardTowerTypes;
    }

    public void setRace(int n2) {
        this.Race = n2;
    }

    public void setRadius(float f2) {
        this.Radius = f2;
    }

    private int[] aEs() {
        if (this.Race == lft.kYH || this.Race == lft.kYJ || this.Race == lft.kYG) {
            return frq;
        }
        if (this.Race == lft.kYK || this.Race == lft.kYI) {
            return frr;
        }
        if (this.Race == lft.kYF) {
            return frp;
        }
        assert (false) : "This tower has not a racial identity";
        return new int[0];
    }
}

