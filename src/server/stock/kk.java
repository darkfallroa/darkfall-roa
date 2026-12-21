// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;

public abstract class kk
extends lfn {
    private int SkillType = 0;
    private int au = 0;
    private float qr = 0.0f;

    public final int gQ() {
        return this.SkillType;
    }

    public final void au(int n2) {
        this.SkillType = n2;
    }

    public final int m() {
        return this.au;
    }

    public final void f(int n2) {
        this.au = n2;
    }

    public final String n() {
        return po.bI(this.au);
    }

    public final float gR() {
        if (this.qr == 0.0f) {
            this.qr = this.gS();
        }
        return this.qr;
    }

    public final String getSkillName() {
        return hsj.bvK().getName(this.SkillType);
    }

    @Override
    public final void reset() {
        super.reset();
        this.qr = 0.0f;
    }

    @Override
    protected final boolean o() {
        this.bG = null;
        this.bH = null;
        float f2 = this.ezX.aty().Gx(this.SkillType);
        float f3 = this.gR();
        boolean bl2 = false;
        switch (this.au) {
            case 1: {
                boolean bl3 = bl2 = f2 >= f3;
                if (bl2) break;
                this.bG = SFChatConstants$ChatNotificationType.NOTIFICATION_CONSTRAINT_SKILL_LEVEL_TOO_SMALL;
                break;
            }
            case 2: {
                boolean bl4 = bl2 = f2 > f3;
                if (bl2) break;
                this.bG = SFChatConstants$ChatNotificationType.NOTIFICATION_CONSTRAINT_SKILL_LEVEL_TOO_SMALL;
                break;
            }
            case 3: {
                boolean bl5 = bl2 = f2 <= f3;
                if (bl2) break;
                this.bG = SFChatConstants$ChatNotificationType.NOTIFICATION_CONSTRAINT_SKILL_LEVEL_TOO_LARGE;
                break;
            }
            case 4: {
                boolean bl6 = bl2 = f2 < f3;
                if (bl2) break;
                this.bG = SFChatConstants$ChatNotificationType.NOTIFICATION_CONSTRAINT_SKILL_LEVEL_TOO_LARGE;
                break;
            }
            default: {
                return false;
            }
        }
        if (!bl2) {
            this.bH = new hbe[3];
            this.bH[0] = new lns(this.getSkillName());
            this.bH[1] = new r(f3);
            this.bH[2] = new r(f2);
        }
        return bl2;
    }

    protected abstract float gS();

    @Override
    protected void a(lfn lfn2) {
        super.a(lfn2);
        kk kk2 = (kk)lfn2;
        kk2.au(this.SkillType);
        kk2.f(this.au);
    }
}

