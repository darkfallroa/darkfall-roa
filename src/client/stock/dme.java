// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.skill.SFSkillConstants$DynamicAnimationTypes;

public class dme
extends dmd {
    private SFSkillConstants$DynamicAnimationTypes xnw = null;
    private dhf xnx = null;

    public SFSkillConstants$DynamicAnimationTypes iyy() {
        return this.xnw;
    }

    public void aaa(SFSkillConstants$DynamicAnimationTypes dynamicAnimationTypes) {
        this.xnw = dynamicAnimationTypes;
    }

    public dhf iyz() {
        return this.xnx;
    }

    public void afb(dhf dhf2) {
        this.xnx = dhf2;
    }

    @Override
    public int gmb() {
        return this.iza();
    }

    @Override
    protected void aad(dmd dmd2) {
        super.aad(dmd2);
        dme dme2 = (dme)dmd2;
        dme2.aaa(this.xnw);
    }

    private int iza() {
        assert (this.xnx != null);
        assert (this.xnx.ioi() != null);
        assert (this.xnx.ioi().isy() != null);
        assert (this.xnx.ioi().isy().hah() != null);
        css css2 = this.xnx.ioi().isy();
        if (css2 instanceof cuu) {
            if (css2.gvx().adj(10400) == 4) {
                switch (this.xnw) {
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
            cmg cmg2 = ((cuu)css2).hfk().gps();
            switch (this.xnw) {
                case DYNAMIC_ANIMATION_BLOCKING: {
                    return cmg2.gln();
                }
                case DYNAMIC_ANIMATION_GANK_ATTACK: {
                    return cmg2.glo();
                }
                case DYNAMIC_ANIMATION_GANK_CHARGE: {
                    return cmg2.glq();
                }
                case DYNAMIC_ANIMATION_HALBERD: {
                    return cmg2.glg();
                }
                case DYNAMIC_ANIMATION_KNIVES: {
                    return cmg2.glh();
                }
                case DYNAMIC_ANIMATION_MELEE_POWER: {
                    return cmg2.glr();
                }
                case DYNAMIC_ANIMATION_MOUNT_ATTACK: {
                    return cmg2.gls();
                }
                case DYNAMIC_ANIMATION_SINGLEHAND: {
                    return cmg2.gli();
                }
                case DYNAMIC_ANIMATION_TWO_HANDED: {
                    return cmg2.glj();
                }
                case DYNAMIC_ANIMATION_WHIRLWIND: {
                    return cmg2.glt();
                }
            }
            nhv.aav(5, "SFAnimationInfoDynamic", "getCurrentAnimationState(P) Invalid dynamicanimationtype provided: " + String.valueOf((Object)this.xnw));
            return -1;
        }
        if (css2 instanceof ctk) {
            cmd cmd2 = ((ctk)css2).hca().gmx();
            switch (this.xnw) {
                case DYNAMIC_ANIMATION_HALBERD: {
                    return cmd2.glg();
                }
                case DYNAMIC_ANIMATION_KNIVES: {
                    return cmd2.glh();
                }
                case DYNAMIC_ANIMATION_SINGLEHAND: {
                    return cmd2.gli();
                }
                case DYNAMIC_ANIMATION_TWO_HANDED: {
                    return cmd2.glj();
                }
            }
            nhv.aav(5, "SFAnimationInfoDynamic", "getCurrentAnimationState(GM) Invalid dynamicanimationtype provided: " + String.valueOf((Object)this.xnw));
            return -1;
        }
        nhv.aav(5, "SFAnimationInfoDynamic", "getCurrentAnimationState() Unhandled creatureobject provided: " + css2.getClass().getName());
        assert (false);
        return -1;
    }
}

