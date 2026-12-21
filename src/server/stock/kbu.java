// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.skill.SFSkillConstants$DynamicAnimationTypes;

public class kbu
extends cyu {
    private SFSkillConstants$DynamicAnimationTypes jYQ = null;
    private kor dYB = null;

    public SFSkillConstants$DynamicAnimationTypes bWw() {
        return this.jYQ;
    }

    public void a(SFSkillConstants$DynamicAnimationTypes sFSkillConstants$DynamicAnimationTypes) {
        this.jYQ = sFSkillConstants$DynamicAnimationTypes;
    }

    public kor byW() {
        return this.dYB;
    }

    public void bn(kor kor2) {
        this.dYB = kor2;
    }

    @Override
    public int oG() {
        return this.bWx();
    }

    @Override
    protected void c(cyu cyu2) {
        super.c(cyu2);
        kbu kbu2 = (kbu)cyu2;
        kbu2.a(this.jYQ);
    }

    private int bWx() {
        assert (this.dYB != null);
        assert (this.dYB.aty() != null);
        assert (this.dYB.aty().bWI() != null);
        assert (this.dYB.aty().bWI().iH() != null);
        drx drx2 = this.dYB.aty().bWI();
        if (drx2 instanceof knc) {
            if (drx2.aup().jv(10400) == 4) {
                switch (this.jYQ) {
                    case DYNAMIC_ANIMATION_HALBERD: {
                        return 16777663;
                    }
                    case DYNAMIC_ANIMATION_KNIVES: {
                        return 16777661;
                    }
                    case DYNAMIC_ANIMATION_SINGLEHAND: {
                        return 0x10001C0;
                    }
                    case DYNAMIC_ANIMATION_TWO_HANDED: {
                        return 16777662;
                    }
                }
            }
            gfo gfo2 = ((knc)drx2).cdd().csc();
            switch (this.jYQ) {
                case DYNAMIC_ANIMATION_BLOCKING: {
                    return gfo2.bdj();
                }
                case DYNAMIC_ANIMATION_GANK_ATTACK: {
                    return gfo2.bdk();
                }
                case DYNAMIC_ANIMATION_GANK_CHARGE: {
                    return gfo2.bdl();
                }
                case DYNAMIC_ANIMATION_HALBERD: {
                    return gfo2.bdm();
                }
                case DYNAMIC_ANIMATION_KNIVES: {
                    return gfo2.bdn();
                }
                case DYNAMIC_ANIMATION_MELEE_POWER: {
                    return gfo2.bdo();
                }
                case DYNAMIC_ANIMATION_MOUNT_ATTACK: {
                    return gfo2.bdp();
                }
                case DYNAMIC_ANIMATION_SINGLEHAND: {
                    return gfo2.bdq();
                }
                case DYNAMIC_ANIMATION_TWO_HANDED: {
                    return gfo2.bdr();
                }
                case DYNAMIC_ANIMATION_WHIRLWIND: {
                    return gfo2.bds();
                }
            }
            dkh.c(5, "SFAnimationInfoDynamic", "getCurrentAnimationState(P) Invalid dynamicanimationtype provided: " + (Object)((Object)this.jYQ));
            return -1;
        }
        if (drx2 instanceof iwl) {
            joj joj2 = ((iwl)drx2).bKQ().pX();
            switch (this.jYQ) {
                case DYNAMIC_ANIMATION_HALBERD: {
                    return joj2.bdm();
                }
                case DYNAMIC_ANIMATION_KNIVES: {
                    return joj2.bdn();
                }
                case DYNAMIC_ANIMATION_SINGLEHAND: {
                    return joj2.bdq();
                }
                case DYNAMIC_ANIMATION_TWO_HANDED: {
                    return joj2.bdr();
                }
            }
            dkh.c(5, "SFAnimationInfoDynamic", "getCurrentAnimationState(GM) Invalid dynamicanimationtype provided: " + (Object)((Object)this.jYQ));
            return -1;
        }
        dkh.c(5, "SFAnimationInfoDynamic", "getCurrentAnimationState() Unhandled creatureobject provided: " + drx2.getClass().getName());
        assert (false);
        return -1;
    }
}

