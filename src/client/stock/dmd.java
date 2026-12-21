// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.skill.SFSkillConstants$OperationOnSkillPartExitTypes;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants$SkillPartTypes;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants$TargetObjectTypes;

public abstract class dmd {
    private SFSkillConstants$SkillPartTypes xns = null;
    private SFSkillConstants$TargetObjectTypes xnt = null;
    private SFSkillConstants$OperationOnSkillPartExitTypes xnu = null;
    private boolean xnv = false;

    public final SFSkillConstants$SkillPartTypes iyq() {
        return this.xns;
    }

    public final void aal(SFSkillConstants$SkillPartTypes sFSkillConstants$SkillPartTypes) {
        this.xns = sFSkillConstants$SkillPartTypes;
    }

    public final SFSkillConstants$TargetObjectTypes iyr() {
        return this.xnt;
    }

    public final void aac(SFSkillConstants$TargetObjectTypes sFSkillConstants$TargetObjectTypes) {
        this.xnt = sFSkillConstants$TargetObjectTypes;
    }

    public SFSkillConstants$OperationOnSkillPartExitTypes iys() {
        return this.xnu;
    }

    public void aaa(SFSkillConstants$OperationOnSkillPartExitTypes sFSkillConstants$OperationOnSkillPartExitTypes) {
        this.xnu = sFSkillConstants$OperationOnSkillPartExitTypes;
    }

    public boolean iyt() {
        return this.xnv;
    }

    public void arq(boolean bl) {
        this.xnv = bl;
    }

    public final dmd iyu() {
        dmd dmd2 = null;
        try {
            Class<?> clazz = this.getClass();
            dmd2 = (dmd)clazz.newInstance();
            this.aad(dmd2);
        }
        catch (Exception exception) {
            // empty catch block
        }
        return dmd2;
    }

    public final String iyv() {
        if (this.xns == null) {
            return null;
        }
        return this.xns.name();
    }

    public final String iyw() {
        if (this.xnt == null) {
            return null;
        }
        return this.xnt.name();
    }

    public abstract int gmb();

    public final String iyx() {
        return nnk.dzk(this.gmb());
    }

    public final String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(this.getClass().getSimpleName());
        stringBuilder.append(": SkillPart='");
        stringBuilder.append(this.iyv());
        stringBuilder.append("' TargetObject='");
        stringBuilder.append(this.iyw());
        stringBuilder.append("' AnimationName='");
        stringBuilder.append(this.iyx());
        stringBuilder.append("'");
        return stringBuilder.toString();
    }

    protected void aad(dmd dmd2) {
        dmd2.aal(this.xns);
        dmd2.aac(this.xnt);
        dmd2.aaa(this.xnu);
        dmd2.arq(this.xnv);
    }
}

