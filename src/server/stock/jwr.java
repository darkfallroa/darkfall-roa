// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.skill.SFSkillConstants$SynchronizedObjectTypes;

public abstract class jwr {
    private float jTA = 0.0f;
    private float jTB = 1.0f;

    public float bVz() {
        return this.jTA;
    }

    public void iR(float f2) {
        this.jTA = f2;
    }

    public float bVA() {
        return this.jTB;
    }

    public void iS(float f2) {
        this.jTB = f2;
    }

    public final jwr bVB() {
        jwr jwr2 = null;
        try {
            Class<?> clazz = this.getClass();
            jwr2 = (jwr)clazz.newInstance();
            this.a(jwr2);
        }
        catch (Exception exception) {
            // empty catch block
        }
        return jwr2;
    }

    public final String getName() {
        return this.kJ().name();
    }

    public abstract SFSkillConstants$SynchronizedObjectTypes kJ();

    protected void a(jwr jwr2) {
        assert (this.jTA >= 0.0f && this.jTA <= this.jTB) : this.jTA;
        assert (this.jTB >= this.jTA && (double)this.jTB <= 1.0) : this.jTB;
        jwr2.iR(this.jTA);
        jwr2.iS(this.jTB);
    }
}

