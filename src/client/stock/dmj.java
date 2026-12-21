// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.skill.SFSkillConstants$SkillConsumeTypes;

public class dmj
extends dnd {
    private axe xod = null;

    public dmj() {
        this.xqe = SFSkillConstants$SkillConsumeTypes.ATTRIBUTE_VALUE;
    }

    public void aaa(axe axe2) {
        this.xod = axe2;
    }

    @Override
    public void cdy() {
        float f;
        assert (this.xod != null);
        assert (this.xod.cdr() > 0);
        if (ddt.txt) {
            return;
        }
        float f2 = this.xod.cdw();
        if (f2 <= 0.0f) {
            nhv.aav(5, "SFAttributeValueConsume", "doConsume() RequiredAttributeValue is invalid: " + f2);
            return;
        }
        qta qta2 = this.xod.cem().ioi().isy().bes() == null ? null : this.xod.cem().ioi().isy().bes().vin();
        float f3 = f = qta2 == null || this.xod.cdr() != 384 && this.xod.cdr() != 400 ? f2 : qta2.aai(this.xod.cem().aod(), this.xod.cdr(), f2);
        if (this.xod.cdr() == 352 && qta2 != null && qta2.abt(this.xod.cem().aod(), f2)) {
            return;
        }
        this.xod.cem().ioi().isy().gvx().aaa(this.xod.cdr(), -f);
    }

    @Override
    protected void aaa(dnd dnd2) {
        super.aaa(dnd2);
        dmj dmj2 = (dmj)dnd2;
    }
}

