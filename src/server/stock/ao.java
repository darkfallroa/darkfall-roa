// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.skill.SFSkillConstants$SkillConsumeTypes;

public abstract class ao {
    protected SFSkillConstants$SkillConsumeTypes bf = null;

    public SFSkillConstants$SkillConsumeTypes N() {
        return this.bf;
    }

    public final ao O() {
        ao ao2 = null;
        try {
            Class<?> clazz = this.getClass();
            ao2 = (ao)clazz.newInstance();
            this.a(ao2);
        }
        catch (Exception exception) {
            // empty catch block
        }
        return ao2;
    }

    public abstract void P();

    public final String getName() {
        assert (this.bf != null);
        return this.bf.name();
    }

    public void Q() {
    }

    protected void a(ao ao2) {
    }
}

