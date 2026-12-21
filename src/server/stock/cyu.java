// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.skill.SFSkillConstants$OperationOnSkillPartExitTypes;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants$SkillPartTypes;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants$TargetObjectTypes;

public abstract class cyu {
    private SFSkillConstants$SkillPartTypes ehJ = null;
    private SFSkillConstants$TargetObjectTypes ehK = null;
    private SFSkillConstants$OperationOnSkillPartExitTypes ehL = null;
    private boolean ehM = false;

    public final SFSkillConstants$SkillPartTypes alW() {
        return this.ehJ;
    }

    public final void a(SFSkillConstants$SkillPartTypes sFSkillConstants$SkillPartTypes) {
        this.ehJ = sFSkillConstants$SkillPartTypes;
    }

    public final SFSkillConstants$TargetObjectTypes alX() {
        return this.ehK;
    }

    public final void a(SFSkillConstants$TargetObjectTypes targetObjectTypes) {
        this.ehK = targetObjectTypes;
    }

    public SFSkillConstants$OperationOnSkillPartExitTypes alY() {
        return this.ehL;
    }

    public void a(SFSkillConstants$OperationOnSkillPartExitTypes sFSkillConstants$OperationOnSkillPartExitTypes) {
        this.ehL = sFSkillConstants$OperationOnSkillPartExitTypes;
    }

    public boolean alZ() {
        return this.ehM;
    }

    public void eY(boolean bl2) {
        this.ehM = bl2;
    }

    public final cyu ama() {
        cyu cyu2 = null;
        try {
            Class<?> clazz = this.getClass();
            cyu2 = (cyu)clazz.newInstance();
            this.c(cyu2);
        }
        catch (Exception exception) {
            // empty catch block
        }
        return cyu2;
    }

    public final String amb() {
        if (this.ehJ == null) {
            return null;
        }
        return this.ehJ.name();
    }

    public final String amc() {
        if (this.ehK == null) {
            return null;
        }
        return this.ehK.name();
    }

    public abstract int oG();

    public final String oI() {
        return byg.ku(this.oG());
    }

    public final String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(this.getClass().getSimpleName());
        stringBuilder.append(": SkillPart='");
        stringBuilder.append(this.amb());
        stringBuilder.append("' TargetObject='");
        stringBuilder.append(this.amc());
        stringBuilder.append("' AnimationName='");
        stringBuilder.append(this.oI());
        stringBuilder.append("'");
        return stringBuilder.toString();
    }

    protected void c(cyu cyu2) {
        cyu2.a(this.ehJ);
        cyu2.a(this.ehK);
        cyu2.a(this.ehL);
        cyu2.eY(this.ehM);
    }
}

