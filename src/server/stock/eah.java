// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.clientcontrol.stateobject.SFStateObjectConstants$StateObjectTypes;

public class eah
extends fli {
    private float SkillLevel = 0.0f;

    public eah() {
        super(2);
        this.hdM = SFStateObjectConstants$StateObjectTypes.SKILL;
    }

    public float NM() {
        return this.SkillLevel;
    }

    public void cq(float f2) {
        this.SkillLevel = f2;
    }

    @Override
    public String av(int n2) {
        switch (n2) {
            case 1: {
                return "SkillLevel";
            }
        }
        return super.av(n2);
    }

    @Override
    public void a(cps cps2, int n2) {
        if (cps2.caC() != 12048) {
            return;
        }
        edv edv2 = (edv)cps2;
        boolean bl2 = false;
        if ((edv2.RV & 1) > 0 && this.SkillLevel != edv2.SkillLevel) {
            this.SkillLevel = edv2.SkillLevel;
            this.bg(1, n2);
            bl2 = true;
        }
        if (bl2) {
            this.baU();
        }
    }

    @Override
    protected enm h(int n2, int n3) {
        switch (n2) {
            case 1: {
                fmq fmq2 = new fmq();
                fmq2.tj = n2;
                fmq2.ake = this.SkillLevel;
                return fmq2;
            }
        }
        return super.h(n2, n3);
    }
}

