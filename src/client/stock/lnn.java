// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.input.gamelogic.SFGamelogicActionHandler;

public class lnn {
    private static final double bdxm = 3.0;
    private static final double bdxn = 0.5;
    private final SFGamelogicActionHandler bdxo;
    public boolean bdxp = false;
    private double bdxq = 0.0;
    private double bdxr = 0.0;

    public lnn(SFGamelogicActionHandler sFGamelogicActionHandler) {
        this.bdxo = sFGamelogicActionHandler;
    }

    public void ahx(double d) {
        if (d - this.bdxq >= 0.5) {
            this.ahz(d);
        }
    }

    private boolean ahy(double d) {
        if (this.bdxr == 0.0) {
            return false;
        }
        if (d >= this.bdxr) {
            this.bdxr = 0.0;
            return false;
        }
        return true;
    }

    private void ahz(double d) {
        if (this.bdxp) {
            return;
        }
        if (this.ahy(d)) {
            return;
        }
        cnw cnw2 = this.bdxo.qis().qje().hah().goy();
        if (cnw2.goe()) {
            return;
        }
        assert (cnw2.god());
        this.bdxq = d;
        this.bdxp = true;
        this.bdxr = d + 3.0;
    }

    public boolean aia(double d) {
        if (this.bdxp) {
            return true;
        }
        return d - this.bdxq < 0.5;
    }
}

