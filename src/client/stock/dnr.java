// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.skill.SFSkillConstants$SynchronizedObjectTypes;

public class dnr
extends dns {
    private boolean xtb = true;
    private dmd xtc = null;

    public boolean jaz() {
        return this.xtb;
    }

    public void arw(boolean bl) {
        this.xtb = bl;
    }

    public dmd jba() {
        return this.xtc;
    }

    public void aae(dmd dmd2) {
        assert (dmd2 != null);
        this.xtc = dmd2;
    }

    @Override
    public SFSkillConstants$SynchronizedObjectTypes jbb() {
        if (this.xtc instanceof dme) {
            return SFSkillConstants$SynchronizedObjectTypes.SYNCHRONIZED_ANIMATION_DYNAMIC;
        }
        if (this.xtc instanceof dmg) {
            return SFSkillConstants$SynchronizedObjectTypes.SYNCHRONIZED_ANIMATION_SIMPLE;
        }
        return null;
    }

    @Override
    protected void aaa(dns dns2) {
        assert (this.xtc != null);
        super.aaa(dns2);
        dnr dnr2 = (dnr)dns2;
        dnr2.arw(this.xtb);
        dnr2.aae(this.xtc.iyu());
    }
}

