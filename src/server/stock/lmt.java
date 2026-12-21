// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.skill.SFSkillConstants$PerformingObjectTypes;
import spenefett.gamelogic.framework.object.skill.server.duration.SFDurationSkillServer$PerformingStates;

public abstract class lmt {
    protected final SFSkillConstants$PerformingObjectTypes loi;
    protected loa ezX = null;

    public lmt(SFSkillConstants$PerformingObjectTypes sFSkillConstants$PerformingObjectTypes) {
        this.loi = sFSkillConstants$PerformingObjectTypes;
    }

    public final SFSkillConstants$PerformingObjectTypes cnC() {
        return this.loi;
    }

    public final loa ckV() {
        return this.ezX;
    }

    public final void n(loa loa2) {
        this.ezX = loa2;
    }

    public final lmt cnD() {
        lmt lmt2 = null;
        try {
            Class<?> clazz = this.getClass();
            lmt2 = (lmt)clazz.newInstance();
            this.a(lmt2);
        }
        catch (Exception exception) {
            // empty catch block
        }
        return lmt2;
    }

    public void a(SFDurationSkillServer$PerformingStates sFDurationSkillServer$PerformingStates) {
    }

    public void xc() {
    }

    public final String getName() {
        return this.loi.name();
    }

    public void jY() {
    }

    public void jZ() {
    }

    public String toString() {
        return this.getName();
    }

    protected void a(lmt lmt2) {
    }
}

