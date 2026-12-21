// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.skill.SFSkillConstants$SkillConsumeTypes;

public class bdw
extends ao {
    private blk clW = null;

    public bdw() {
        this.bf = SFSkillConstants$SkillConsumeTypes.RESOURCE_QUANTITY;
    }

    public void a(blk blk2) {
        this.clW = blk2;
    }

    @Override
    public void P() {
        assert (this.clW != null);
        if (knm.kCe) {
            return;
        }
        gxu gxu2 = (gxu)this.clW.ckV().aty().bWI().eR().rK();
        if (gxu2 == null) {
            return;
        }
        iup iup2 = this.clW.Sa();
        if (iup2 == null) {
            return;
        }
        assert ((float)iup2.eo() > 0.0f);
        assert (iup2.apb() != null);
        assert (iup2.bKv() != null);
        assert (iup2.apb().length == iup2.bKv().length);
        gxu2.c(iup2);
    }

    public String getResourceName() {
        return this.clW.getResourceName();
    }

    @Override
    protected void a(ao ao2) {
        super.a(ao2);
        bdw bdw2 = (bdw)ao2;
    }
}

