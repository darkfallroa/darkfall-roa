// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.clientcontrol.stateobject.SFStateObjectConstants$EventPropertyTypes;

public abstract class kpm
extends fui {
    protected int SkillType = 0;
    protected double anS = 0.0;
    protected double mM = 0.0;

    public kpm(SFStateObjectConstants$EventPropertyTypes sFStateObjectConstants$EventPropertyTypes) {
        super(sFStateObjectConstants$EventPropertyTypes);
    }

    public final int gQ() {
        return this.SkillType;
    }

    public final void au(int n2) {
        this.SkillType = n2;
    }

    public final double SL() {
        return this.anS;
    }

    public final void bI(double d2) {
        this.anS = d2;
    }

    public final double cdX() {
        return this.mM;
    }

    public final void bJ(double d2) {
        this.mM = d2;
    }

    public final String bU(int n2) {
        return hsj.bvK().getName(n2);
    }
}

