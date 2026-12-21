// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.skill.SFSkillConstants$SynchronizedObjectTypes;
import spenefett.util.SFGUID;

public class dzq
extends jwr {
    private epi eNC = null;
    private SFGUID kl = null;

    public epi ayc() {
        return this.eNC;
    }

    public void a(epi epi2) {
        this.eNC = epi2;
    }

    public SFGUID ayd() {
        return this.kl;
    }

    public void fL(SFGUID sFGUID) {
        this.kl = sFGUID;
    }

    @Override
    public SFSkillConstants$SynchronizedObjectTypes kJ() {
        return SFSkillConstants$SynchronizedObjectTypes.SYNCHRONIZED_SPECIALEFFECT;
    }

    @Override
    protected void a(jwr jwr2) {
        assert (this.eNC != null);
        super.a(jwr2);
        dzq dzq2 = (dzq)jwr2;
        dzq2.a(this.eNC.aFx());
    }
}

