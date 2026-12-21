// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.skill.SFSkillConstants$SkillConsumeTypes;

public class ivq
extends ao {
    private bpe jjd = null;

    public ivq() {
        this.bf = SFSkillConstants$SkillConsumeTypes.ATTRIBUTE_VALUE;
    }

    public void a(bpe bpe2) {
        this.jjd = bpe2;
    }

    @Override
    public void P() {
        assert (this.jjd != null);
        assert (this.jjd.DY() > 0);
        if (knm.kCd) {
            return;
        }
        float f2 = this.jjd.UA();
        if (f2 <= 0.0f) {
            dkh.c(5, "SFAttributeValueConsume", "doConsume() RequiredAttributeValue is invalid: " + f2);
            return;
        }
        this.jjd.ckV().aty().bWI().aup().j(this.jjd.DY(), -f2);
    }

    @Override
    protected void a(ao ao2) {
        super.a(ao2);
        ivq ivq2 = (ivq)ao2;
    }
}

