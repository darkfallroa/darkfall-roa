// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.skill.SFSkillConstants$SynchronizedObjectTypes;

public class nl
extends jwr {
    private boolean Hk = true;
    private cyu Hl = null;

    public boolean kH() {
        return this.Hk;
    }

    public void O(boolean bl2) {
        this.Hk = bl2;
    }

    public cyu kI() {
        return this.Hl;
    }

    public void a(cyu cyu2) {
        assert (cyu2 != null);
        this.Hl = cyu2;
    }

    @Override
    public SFSkillConstants$SynchronizedObjectTypes kJ() {
        if (this.Hl instanceof kbu) {
            return SFSkillConstants$SynchronizedObjectTypes.SYNCHRONIZED_ANIMATION_DYNAMIC;
        }
        if (this.Hl instanceof irp) {
            return SFSkillConstants$SynchronizedObjectTypes.SYNCHRONIZED_ANIMATION_SIMPLE;
        }
        return null;
    }

    @Override
    protected void a(jwr jwr2) {
        assert (this.Hl != null);
        super.a(jwr2);
        nl nl2 = (nl)jwr2;
        nl2.O(this.Hk);
        nl2.a(this.Hl.ama());
    }
}

