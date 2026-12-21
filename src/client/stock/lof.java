// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.skill.SFSkillConstants;

public class lof {
    private static final double bebs = 5.0;
    private static final double bebt = 0.2;
    public final int bebu;
    public boolean bdxp = false;
    public double bebv = 0.0;
    public double bdxr = 0.0;

    public lof(int n) {
        this.bebu = n;
    }

    public String qjr() {
        return SFSkillConstants.bfo(this.bebu);
    }

    public boolean ahy(double d) {
        if (this.bdxr == 0.0) {
            return false;
        }
        if (d >= this.bdxr) {
            this.bdxr = 0.0;
            return false;
        }
        return true;
    }

    public void ahx(double d) {
        if (this.bdxp) {
            return;
        }
        if (this.ahy(d)) {
            return;
        }
        if (this.bebv > 0.0 && d - this.bebv <= 0.2) {
            this.bdxp = true;
            this.bebv = 0.0;
            this.bdxr = d + 5.0;
        } else {
            this.bebv = d;
        }
    }
}

