// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Random;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.util.SFGamelogicInfo;

public class doo {
    private static final float xve = 0.05f;
    private static final float xvf = 10000.0f;
    private static final double xvg = 1.0E-4;
    private static final float xvh = 10000.0f;
    private static final float xvi = 100000.0f;
    private static final float xvj = 1000000.0f;
    private static final float xvk = 1.0E7f;
    private int xvl;
    private float xvm = 0.0f;
    private static Random sfn;

    public doo() {
        sfn = new Random();
    }

    public void cbw(int n) {
        this.xvm += (float)n * 0.05f;
    }

    public String jcf() {
        return SFGamelogicInfo.sby().dww(this.xvl);
    }

    public float jcg() {
        if (this.xvl == SFResourceConstants.vdu) {
            return 10000.0f;
        }
        if (this.xvl == SFResourceConstants.vdv) {
            return 100000.0f;
        }
        if (this.xvl == SFResourceConstants.vdw) {
            return 1000000.0f;
        }
        if (this.xvl == SFResourceConstants.vdx) {
            return 1.0E7f;
        }
        return 10000.0f;
    }

    public boolean jch() {
        if (this.xvm < this.jcg()) {
            return false;
        }
        return sfn.nextDouble() < 1.0E-4;
    }

    public final int jci() {
        return this.xvl;
    }

    public final void cbx(int n) {
        this.xvl = n;
    }

    public final int jcj() {
        int n = (int)this.xvm;
        this.xvm = 0.0f;
        return n;
    }

    public final int jck() {
        return (int)this.xvm;
    }

    public final void and(float f) {
        this.xvm = f;
        if (this.xvm < 0.0f) {
            assert (false);
            this.xvm = 0.0f;
        }
    }
}

