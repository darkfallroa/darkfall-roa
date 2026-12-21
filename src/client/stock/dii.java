// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.skill.SFSkillConstants;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants$BlockingTypes;
import spenefett.gamelogic.framework.object.skill.util.SFSkillExtension$ExtensionType;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFListItemTree;

public class dii
extends dih {
    public final SFSkillConstants$BlockingTypes xaq;
    private static SFListItemTree kps = SFGamelogicInfo.sbz();

    public dii(int n, SFSkillConstants$BlockingTypes blockingTypes) {
        super(n);
        this.xaq = blockingTypes;
    }

    public boolean aaa(int n, diz diz2) {
        assert (n > 0);
        assert (diz2 != null);
        if (kps.adz(this.xap, SFSkillConstants.wdc)) {
            return false;
        }
        if (SFSkillConstants.fdy(n)) {
            return false;
        }
        switch (this.xaq) {
            case BLOCK_ALL_SKILLS_AND_ROTATION: {
                return true;
            }
            case BLOCK_ALL_SKILLS_AND_ROTATION_EXCEPT_FIRE_CANNON: {
                return n != SFSkillConstants.wgx;
            }
            case BLOCK_ALL_SKILLS_AND_JUMPING_EXCEPT_MOVEMENT_SKILLS: {
                if (SFSkillConstants.bwz(n) && (n == SFSkillConstants.vym || n == SFSkillConstants.vyt)) {
                    return true;
                }
            }
            case BLOCK_ALL_SKILLS_AND_ROTATION_EXCEPT_MOVEMENT_SKILLS: 
            case BLOCK_ALL_SKILLS_EXCEPT_MOVEMENT_SKILLS: {
                if (SFSkillConstants.bwz(n)) {
                    if (n != SFSkillConstants.vym) {
                        return false;
                    }
                    if (this.aaa(diz2)) {
                        return false;
                    }
                    if (SFGamelogicInfo.sbz().adz(this.xap, SFSkillConstants.wad)) {
                        return true;
                    }
                    if (SFGamelogicInfo.sbz().adz(this.xap, SFSkillConstants.way)) {
                        return false;
                    }
                }
                return true;
            }
            case BLOCK_ALL_SKILLS_EXCEPT_ROTATION: {
                return n != SFSkillConstants.vxx && n != SFSkillConstants.vxw;
            }
            case BLOCK_ALL_SKILLS_EXCEPT_ROTATION_FIRE_SHOCK_CHARGE: {
                return n != SFSkillConstants.wgu;
            }
            case BLOCK_ONLY_ITSELF: {
                return this.xap == n;
            }
        }
        nhv.aav(5, "SFBlockingItemSession", "isSkillBlocked() Invalid blockingtype found.");
        nhv.aav(5, "SFBlockingItemSession", "isSkillBlocked() " + this.toString());
        return true;
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(super.toString());
        stringBuilder.append(" ");
        stringBuilder.append((Object)this.xaq);
        return stringBuilder.toString();
    }

    private boolean aaa(diz diz2) {
        if (!SFSkillConstants.bxb(this.xap)) {
            return false;
        }
        if (diz2.isy().haf().jca()) {
            if (kps.adz(diz2.isy().haf().wyn, SFSkillConstants.wdl)) {
                if (diz2.aaf(this.xap, SFSkillExtension$ExtensionType.ALLOW_JUMPING) != null) {
                    return true;
                }
            } else {
                return diz2.isy().haf().jbx();
            }
        }
        return false;
    }
}

