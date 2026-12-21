// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.skill.SFSkillConstants$SkillConsumeTypes;

public class igh
extends ao {
    private gty iQj = null;

    public igh() {
        this.bf = SFSkillConstants$SkillConsumeTypes.RESOURCE_QUANTITY;
    }

    public void a(gty gty2) {
        this.iQj = gty2;
    }

    @Override
    public void P() {
        assert (this.iQj != null);
        if (knm.kCe) {
            return;
        }
        gxu gxu2 = (gxu)this.iQj.ckV().aty().bWI().eR().rK();
        if (gxu2 == null) {
            return;
        }
        iup iup2 = this.iQj.Sa();
        if (iup2 == null) {
            return;
        }
        assert ((float)iup2.eo() > 0.0f);
        assert (iup2.apb() != null);
        assert (iup2.bKv() != null);
        assert (iup2.apb().length == iup2.bKv().length);
        gxu2.c(iup2);
    }

    public void bjz() {
        assert (this.iQj != null);
        if (knm.kCe) {
            return;
        }
        gxu gxu2 = (gxu)this.iQj.ckV().aty().bWI().eR().rK();
        if (gxu2 == null) {
            return;
        }
        iup iup2 = this.iQj.Sa();
        if (iup2 == null) {
            return;
        }
        assert ((float)iup2.eo() > 0.0f);
        assert (iup2.apb() != null);
        assert (iup2.bKv() != null);
        assert (iup2.apb().length == iup2.bKv().length);
        if (iup2.eo() >= 1 && iup2.eo() == 1) {
            return;
        }
        int n2 = iup2.eo() - 1;
        gxu2.a(iup2, n2);
    }

    public String getResourceName() {
        return this.iQj.getResourceName();
    }

    @Override
    protected void a(ao ao2) {
        super.a(ao2);
        igh igh2 = (igh)ao2;
    }
}

