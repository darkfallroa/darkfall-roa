// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.clientcontrol.stateobject.SFStateObjectConstants$EventPropertyTypes;
import spenefett.util.SFGamelogicInfo;

public abstract class aui
extends auw {
    protected int SkillType = 0;
    protected double gnu = 0.0;
    protected double dhw = 0.0;

    public aui(SFStateObjectConstants$EventPropertyTypes sFStateObjectConstants$EventPropertyTypes) {
        super(sFStateObjectConstants$EventPropertyTypes);
    }

    public final int cah() {
        return this.SkillType;
    }

    public final void ali(int n) {
        this.SkillType = n;
    }

    public final double cai() {
        return this.gnu;
    }

    public final void aaz(double d) {
        this.gnu = d;
    }

    public final double caj() {
        return this.dhw;
    }

    public final void aba(double d) {
        this.dhw = d;
    }

    public final String alj(int n) {
        return SFGamelogicInfo.sbz().dww(n);
    }
}

