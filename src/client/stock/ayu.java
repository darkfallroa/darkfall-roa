// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.constraint.SFConstraintConstants;
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;
import spenefett.util.SFGamelogicInfo;

public abstract class ayu
extends axn {
    private int SkillType = 0;
    private int hbd = 0;
    private float hev = 0.0f;

    public final int cgr() {
        return this.SkillType;
    }

    public final void aoc(int n) {
        this.SkillType = n;
    }

    public final int cgs() {
        return this.hbd;
    }

    public final void aod(int n) {
        this.hbd = n;
    }

    public final String cgt() {
        return SFConstraintConstants.anq(this.hbd);
    }

    public final float cgu() {
        if (this.hev == 0.0f) {
            this.hev = this.cgw();
        }
        return this.hev;
    }

    public final String cgv() {
        return SFGamelogicInfo.sbz().dww(this.SkillType);
    }

    @Override
    public final void reset() {
        super.reset();
        this.hev = 0.0f;
    }

    @Override
    protected final boolean cdn() {
        this.hcf = null;
        this.hcg = null;
        float f = this.hce.ioi().bzw(this.SkillType);
        float f2 = this.cgu();
        boolean bl = false;
        switch (this.hbd) {
            case 1: {
                boolean bl2 = bl = f >= f2;
                if (bl) break;
                this.hcf = SFChatConstants$ChatNotificationType.NOTIFICATION_CONSTRAINT_SKILL_LEVEL_TOO_SMALL;
                break;
            }
            case 2: {
                boolean bl3 = bl = f > f2;
                if (bl) break;
                this.hcf = SFChatConstants$ChatNotificationType.NOTIFICATION_CONSTRAINT_SKILL_LEVEL_TOO_SMALL;
                break;
            }
            case 3: {
                boolean bl4 = bl = f <= f2;
                if (bl) break;
                this.hcf = SFChatConstants$ChatNotificationType.NOTIFICATION_CONSTRAINT_SKILL_LEVEL_TOO_LARGE;
                break;
            }
            case 4: {
                boolean bl5 = bl = f < f2;
                if (bl) break;
                this.hcf = SFChatConstants$ChatNotificationType.NOTIFICATION_CONSTRAINT_SKILL_LEVEL_TOO_LARGE;
                break;
            }
            default: {
                return false;
            }
        }
        if (!bl) {
            this.hcg = new nlg[3];
            this.hcg[0] = new nly(this.cgv());
            this.hcg[1] = new nlp(f2);
            this.hcg[2] = new nlp(f);
        }
        return bl;
    }

    protected abstract float cgw();

    @Override
    protected void aaa(axn axn2) {
        super.aaa(axn2);
        ayu ayu2 = (ayu)axn2;
        ayu2.aoc(this.SkillType);
        ayu2.aod(this.hbd);
    }
}

