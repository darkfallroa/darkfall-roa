// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.skill.SFActiveSkill;

public class clj {
    public final boolean pzk;
    public final int pzl;
    public final float pzm;
    public final double pzn;
    public final int[] pzo;

    private clj() {
        this.pzk = false;
        this.pzl = 0;
        this.pzm = 0.0f;
        this.pzn = 0.0;
        this.pzo = null;
    }

    public clj(boolean bl, SFActiveSkill sFActiveSkill, dnf[] dnfArray, double d) {
        if (dnfArray == null) {
            this.pzo = null;
        } else {
            this.pzo = new int[dnfArray.length];
            for (int i = 0; i < dnfArray.length; ++i) {
                this.pzo[i] = dnfArray[i].xrc.ordinal();
            }
        }
        this.pzk = bl;
        this.pzl = sFActiveSkill.aod();
        this.pzm = sFActiveSkill.cce();
        this.pzn = d;
    }
}

