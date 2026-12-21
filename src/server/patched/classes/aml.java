// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.chat.SFChatConstants;
import spenefett.gamelogic.framework.object.physicalobject.SFPhysicalObject;
import spenefett.gamelogic.message.SFMessageBase;

public class aml
extends kor {
    public final void br(float f) {
        if (DfProgressionLevels.prevent(this, f)) {
            return;
        }
        assert (this.HM != null);
        assert (this.HM instanceof hdb);
        if (this.cdD() && f >= this.cdx()) {
            return;
        }
        if (f > this.cdx()) {
            f = this.cdx();
        }
        float f2 = this.cdw();
        this.cq(f);
        if (((hdb)this.HM).s(f2, this.cdw())) {
            edv edv2 = (edv)this.MessageDelegator.a(12048, this.GUID, bvd.cVY);
            edv2.RV = 1;
            edv2.SkillLevel = this.cdw();
            this.MessageDelegator.d((SFMessageBase)edv2);
        }
        if (this.HM.bWI() instanceof beo) {
            ((beo)((Object)this.HM.bWI())).Ku().bk(this);
        }
    }

    public final void zM() {
        assert (this.HM != null);
        assert (this.HM instanceof hdb);
        this.br(99.9f);
    }

    public final void bs(float f) {
        assert (this.HM != null);
        assert (this.HM instanceof hdb);
        float f2 = this.NM() + f;
        this.br(f2);
    }

    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.caC()) {
            case 11033: {
                brv brv2 = (brv)sFMessageBase;
                enm[] enmArray = brv2.Li;
                this.a(enmArray);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    protected void b(enm enm2) {
        switch (enm2.tj) {
            case 1: {
                float f = this.NM();
                float f2 = ((fmq)enm2).ake;
                this.cq(f2);
                if (!this.Initialized || this.HM == null) break;
                this.HM.a(SFPhysicalObject.Aspects.ASPECT_SKILLS);
                ((lai)this.HM).br((kor)this);
                fsj fsj2 = new fsj(this.cdz());
                if (hhi.he((float)f2)) {
                    this.d(SFChatConstants.ChatNotificationType.NOTIFICATION_SKILL_POWERGROUP_MAX, new hbe[]{fsj2});
                    break;
                }
                if (hhi.t((float)f, (float)f2)) {
                    this.d(SFChatConstants.ChatNotificationType.NOTIFICATION_SKILL_POWERGROUP_UP, new hbe[]{fsj2});
                    break;
                }
                if (!hhi.u((float)f, (float)f2)) break;
                this.d(SFChatConstants.ChatNotificationType.NOTIFICATION_SKILL_POINT_UP, new hbe[]{fsj2});
                break;
            }
            default: {
                dkh.c((int)5, (String)"SFPassiveSkill", (String)("handlePropertyUpdate() Invalid PropertyID provided: " + enm2.tj));
            }
        }
    }

    private void a(enm[] enmArray) {
        int n = enmArray.length;
        for (int i = 0; i < n; ++i) {
            if (enmArray[i] == null) {
                dkh.c((int)5, (String)"SFPassiveSkill", (String)("handleSubscriptionEvent() GUID=" + this.GUID + " PropertyUpdate " + i + " is null."));
                assert (false);
                continue;
            }
            this.b(enmArray[i]);
        }
    }
}

