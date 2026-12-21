// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.skill.SFSkillConstants$BlockingTypes;
import spenefett.gamelogic.framework.object.skill.util.SFSkillExtension$ExtensionType;

public class hcm
extends aty {
    public final SFSkillConstants$BlockingTypes hTj;
    private static dux Xl = hsj.bvK();

    public hcm(int n2, SFSkillConstants$BlockingTypes sFSkillConstants$BlockingTypes) {
        super(n2);
        this.hTj = sFSkillConstants$BlockingTypes;
    }

    public boolean a(int n2, kcf kcf2) {
        assert (n2 > 0);
        assert (kcf2 != null);
        switch (this.hTj) {
            case BLOCK_ALL_SKILLS_AND_ROTATION: {
                return true;
            }
            case BLOCK_ALL_SKILLS_AND_ROTATION_EXCEPT_FIRE_CANNON: {
                return n2 != arc.aUa;
            }
            case BLOCK_ALL_SKILLS_AND_ROTATION_EXCEPT_MOVEMENT_SKILLS: 
            case BLOCK_ALL_SKILLS_EXCEPT_MOVEMENT_SKILLS: {
                if (arc.fe(n2)) {
                    if (n2 != arc.aQQ) {
                        return false;
                    }
                    if (this.b(kcf2)) {
                        return false;
                    }
                    if (hsj.bvK().isDescendant(this.SkillType, arc.aRE)) {
                        return true;
                    }
                    if (hsj.bvK().isDescendant(this.SkillType, arc.aRZ)) {
                        return false;
                    }
                }
                return true;
            }
            case BLOCK_ALL_SKILLS_EXCEPT_ROTATION: {
                return true;
            }
            case BLOCK_ALL_SKILLS_EXCEPT_ROTATION_FIRE_SHOCK_CHARGE: {
                return n2 != arc.cJF;
            }
            case BLOCK_ONLY_ITSELF: {
                return this.SkillType == n2;
            }
        }
        dkh.c(5, "SFBlockingItemSession", "isSkillBlocked() Invalid blockingtype found.");
        dkh.c(5, "SFBlockingItemSession", "isSkillBlocked() " + this.toString());
        return true;
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(super.toString());
        stringBuilder.append(" ");
        stringBuilder.append((Object)this.hTj);
        return stringBuilder.toString();
    }

    private boolean b(kcf kcf2) {
        if (!arc.fg(this.SkillType)) {
            return false;
        }
        if (kcf2.bWI().atA().bGo()) {
            if (Xl.isDescendant(kcf2.bWI().atA().fmA, arc.aSL)) {
                if (kcf2.f(this.SkillType, SFSkillExtension$ExtensionType.ALLOW_JUMPING) != null) {
                    return true;
                }
            } else {
                return kcf2.bWI().atA().d(SFSkillExtension$ExtensionType.ALLOW_JUMPING);
            }
        }
        return false;
    }
}

