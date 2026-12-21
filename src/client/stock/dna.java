// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.skill.SFSkillConstants$SkillConsumeTypes;

public class dna
extends dnd {
    private aym xpz = null;

    public dna() {
        this.xqe = SFSkillConstants$SkillConsumeTypes.RESOURCE_QUANTITY;
    }

    public void aaa(aym aym2) {
        this.xpz = aym2;
    }

    @Override
    public void cdy() {
        assert (this.xpz != null);
        if (ddt.txu) {
            return;
        }
        cec cec2 = (cec)this.xpz.cem().ioi().isy().hag().fgb();
        if (cec2 == null) {
            return;
        }
        cey cey2 = this.xpz.cgi();
        if (cey2 == null) {
            return;
        }
        assert ((float)cey2.byd() > 0.0f);
        assert (cey2.fqw() != null);
        assert (cey2.ftl() != null);
        assert (cey2.fqw().length == cey2.ftl().length);
        cec2.aac(cey2);
    }

    public void cgm() {
        assert (this.xpz != null);
        if (ddt.txu) {
            return;
        }
        cec cec2 = (cec)this.xpz.cem().ioi().isy().hag().fgb();
        if (cec2 == null) {
            return;
        }
        cey cey2 = this.xpz.cgi();
        if (cey2 == null) {
            return;
        }
        assert ((float)cey2.byd() > 0.0f);
        assert (cey2.fqw() != null);
        assert (cey2.ftl() != null);
        assert (cey2.fqw().length == cey2.ftl().length);
        if (cey2.byd() < 1) {
            return;
        }
        if (cey2.byd() == 1) {
            return;
        }
        int n = cey2.byd() - 1;
        cec2.aaa(cey2, n);
    }

    public String getResourceName() {
        return this.xpz.cgl();
    }

    @Override
    protected void aaa(dnd dnd2) {
        super.aaa(dnd2);
        dna dna2 = (dna)dnd2;
    }
}

