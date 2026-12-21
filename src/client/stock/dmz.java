// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.skill.SFSkillConstants$SkillConsumeTypes;

public class dmz
extends dnd {
    private ayj xpx = null;

    public dmz() {
        this.xqe = SFSkillConstants$SkillConsumeTypes.RESOURCE_QUANTITY;
    }

    public void aaa(ayj ayj2) {
        this.xpx = ayj2;
    }

    @Override
    public void cdy() {
        assert (this.xpx != null);
        if (ddt.txu) {
            return;
        }
        cec cec2 = (cec)this.xpx.cem().ioi().isy().hag().fgb();
        if (cec2 == null) {
            return;
        }
        cey cey2 = this.xpx.cfz();
        if (cey2 == null) {
            return;
        }
        assert ((float)cey2.byd() > 0.0f);
        assert (cey2.fqw() != null);
        assert (cey2.ftl() != null);
        assert (cey2.fqw().length == cey2.ftl().length);
        cec2.aac(cey2);
    }

    public String getResourceName() {
        return this.xpx.cga();
    }

    @Override
    protected void aaa(dnd dnd2) {
        super.aaa(dnd2);
        dmz dmz2 = (dmz)dnd2;
    }
}

