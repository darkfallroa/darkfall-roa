// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.skill.SFSkillConstants;
import spenefett.input.gamelogic.SFGamelogicActionHandler;

public class loe {
    private static final double bebk = 0.8;
    private static final double bebl = 0.25;
    private static final double bebm = 0.5;
    private final SFGamelogicActionHandler bebn;
    public boolean bdxp = false;
    private int bebo = -1;
    private double bebp = 0.0;
    private double bebq = 0.0;
    private double bdxr = 0.0;
    private int bebr = -1;

    public loe(SFGamelogicActionHandler sFGamelogicActionHandler) {
        this.bebn = sFGamelogicActionHandler;
    }

    public int qjq() {
        return this.bebr;
    }

    public boolean aib(double d) {
        if (this.bdxp) {
            return true;
        }
        return d - this.bebq < 0.5;
    }

    public void aad(int n, double d) {
        if (this.bebo != n) {
            this.bebo = n;
        } else if (d - this.bebp <= 0.25 && d - this.bebq >= 0.5) {
            this.aae(n, d);
        }
        this.bebp = d;
    }

    public void aar(int n, double d) {
        if (d - this.bebq < 0.5) {
            return;
        }
        this.aae(n, d);
    }

    private String bfo(int n) {
        return SFSkillConstants.bfo(n);
    }

    private boolean ahy(double d) {
        if (this.bdxr == 0.0) {
            return false;
        }
        if (d >= this.bdxr) {
            this.bdxr = 0.0;
            this.bebr = -1;
            return false;
        }
        return true;
    }

    private void aae(int n, double d) {
        if (this.bdxp) {
            return;
        }
        if (this.ahy(d)) {
            return;
        }
        cnw cnw2 = this.bebn.qis().qje().hah().goy();
        if (cnw2.gni() != 3) {
            return;
        }
        if (cnw2.gnm() == 3) {
            return;
        }
        if (cnw2.goe()) {
            return;
        }
        this.bebq = d;
        this.bdxp = true;
        this.bdxr = d + 0.8;
        this.bebr = n;
    }
}

