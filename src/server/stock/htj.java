// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.skill.SFSkillConstants$TargetInfoTypes;

public abstract class htj {
    public final SFSkillConstants$TargetInfoTypes izf;
    public int duZ = 0;

    public htj(SFSkillConstants$TargetInfoTypes sFSkillConstants$TargetInfoTypes) {
        this.izf = sFSkillConstants$TargetInfoTypes;
    }

    public final htj bxd() {
        htj htj2 = null;
        try {
            Class<?> clazz = this.getClass();
            htj2 = (htj)clazz.newInstance();
            this.a(htj2);
        }
        catch (Exception exception) {
            // empty catch block
        }
        return htj2;
    }

    public boolean Qk() {
        return true;
    }

    public final boolean bxe() {
        return this instanceof akz;
    }

    protected void a(htj htj2) {
        htj2.duZ = this.duZ;
    }
}

