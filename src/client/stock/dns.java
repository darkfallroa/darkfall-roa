// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.skill.SFSkillConstants$SynchronizedObjectTypes;

public abstract class dns {
    private float xte = 0.0f;
    private float xtf = 1.0f;

    public float jbc() {
        return this.xte;
    }

    public void amz(float f) {
        this.xte = f;
    }

    public float jbd() {
        return this.xtf;
    }

    public void ana(float f) {
        this.xtf = f;
    }

    public final dns jbe() {
        dns dns2 = null;
        try {
            Class<?> clazz = this.getClass();
            dns2 = (dns)clazz.newInstance();
            this.aaa(dns2);
        }
        catch (Exception exception) {
            // empty catch block
        }
        return dns2;
    }

    public final String jbf() {
        return this.jbb().name();
    }

    public abstract SFSkillConstants$SynchronizedObjectTypes jbb();

    protected void aaa(dns dns2) {
        assert (this.xte >= 0.0f && this.xte <= this.xtf) : this.xte;
        assert (this.xtf >= this.xte && (double)this.xtf <= 1.0) : this.xtf;
        dns2.amz(this.xte);
        dns2.ana(this.xtf);
    }
}

