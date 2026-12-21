// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.skill.SFSkillConstants$SynchronizedObjectTypes;
import spenefett.util.SFGUID;

public class dnu
extends dns {
    private dnp xtj = null;
    private SFGUID hjp = null;

    public dnp jbj() {
        return this.xtj;
    }

    public void aaa(dnp dnp2) {
        this.xtj = dnp2;
    }

    public SFGUID ciw() {
        return this.hjp;
    }

    public void aix(SFGUID sFGUID) {
        this.hjp = sFGUID;
    }

    @Override
    public SFSkillConstants$SynchronizedObjectTypes jbb() {
        return SFSkillConstants$SynchronizedObjectTypes.SYNCHRONIZED_SPECIALEFFECT;
    }

    @Override
    protected void aaa(dns dns2) {
        assert (this.xtj != null);
        super.aaa(dns2);
        dnu dnu2 = (dnu)dns2;
        dnu2.aaa(this.xtj.jas());
    }
}

