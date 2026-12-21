// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants$PerformingObjectTypes;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants$SkillPartTypes;
import spenefett.util.SFGUID;

public class dmu
extends dmo {
    private boolean xpk = false;
    private boolean xpl = false;
    private double xpm = 0.0;

    public dmu() {
        super(SFSkillConstants$PerformingObjectTypes.PERFORMING_OBJECT_TELEPORTATION);
    }

    public void ars(boolean bl) {
        this.xpk = bl;
    }

    public void art(boolean bl) {
        this.xpl = bl;
    }

    @Override
    public void izk() {
        assert (this.xpm == 0.0);
        double d = this.hce.aac(SFSkillConstants$SkillPartTypes.SKILLPART_PERFORMING);
        this.xpm = this.hce.getMessageDelegator().fcs().TotalTime + d - 0.1;
    }

    @Override
    public void inh() {
        double d = this.hce.getMessageDelegator().fcs().TotalTime + 0.15;
        if (d >= this.xpm) {
            this.izq();
        }
        this.xpm = 0.0;
    }

    @Override
    protected void aaa(dmo dmo2) {
        super.aaa(dmo2);
        dmu dmu2 = (dmu)dmo2;
        dmu2.ars(this.xpk);
        dmu2.art(this.xpl);
    }

    private void izq() {
        if (!this.hce.ioc()) {
            this.hce.aav(SFChatConstants$ChatNotificationType.NOTIFICATION_SKILL_FAILURE, new nly(this.hce.ios()));
            return;
        }
        SFGUID sFGUID = null;
        sFGUID = this.hce.ioy() ? this.hce.ioi().isy().getGUID() : this.hce.img().itt();
        gzh gzh2 = (gzh)this.hce.getMessageDelegator().aap(11048, this.hce.getGUID(), sFGUID);
        gzh2.xpk = this.xpk;
        gzh2.xpl = this.xpl;
        gzh2.akbr = this.hce.aod() == SFSkillConstants.vxt || this.hce.aod() == SFSkillConstants.vxu;
        this.hce.getMessageDelegator().abd(gzh2);
    }
}

