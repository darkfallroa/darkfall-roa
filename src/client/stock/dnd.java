// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.skill.SFSkillConstants$SkillConsumeTypes;

public abstract class dnd {
    protected SFSkillConstants$SkillConsumeTypes xqe = null;

    public SFSkillConstants$SkillConsumeTypes izs() {
        return this.xqe;
    }

    public final dnd izt() {
        dnd dnd2 = null;
        try {
            Class<?> clazz = this.getClass();
            dnd2 = (dnd)clazz.newInstance();
            this.aaa(dnd2);
        }
        catch (Exception exception) {
            // empty catch block
        }
        return dnd2;
    }

    public abstract void cdy();

    public final String izu() {
        assert (this.xqe != null);
        return this.xqe.name();
    }

    public void izv() {
    }

    protected void aaa(dnd dnd2) {
    }
}

