// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;
import spenefett.gamelogic.framework.object.physicalobject.SFPhysicalObject$Aspects;
import spenefett.gamelogic.message.SFMessageBase;

public class aml
extends kor {
    public final void br(float f2) {
        assert (this.HM != null);
        assert (this.HM instanceof hdb);
        if (this.cdD() && f2 >= this.cdx()) {
            return;
        }
        if (f2 > this.cdx()) {
            f2 = this.cdx();
        }
        float f3 = this.cdw();
        this.cq(f2);
        if (((hdb)this.HM).s(f3, this.cdw())) {
            edv edv2 = (edv)this.MessageDelegator.a(12048, this.GUID, bvd.cVY);
            edv2.RV = 1;
            edv2.SkillLevel = this.cdw();
            this.MessageDelegator.d(edv2);
        }
        if (this.HM.bWI() instanceof beo) {
            ((beo)this.HM.bWI()).Ku().bk(this);
        }
    }

    public final void zM() {
        assert (this.HM != null);
        assert (this.HM instanceof hdb);
        this.br(99.9f);
    }

    public final void bs(float f2) {
        assert (this.HM != null);
        assert (this.HM instanceof hdb);
        float f3 = this.NM() + f2;
        this.br(f3);
    }

    @Override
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
                float f2 = this.NM();
                float f3 = ((fmq)enm2).ake;
                this.cq(f3);
                if (!this.Initialized || this.HM == null) break;
                this.HM.a(SFPhysicalObject$Aspects.ASPECT_SKILLS);
                ((lai)this.HM).br(this);
                fsj fsj2 = new fsj(this.cdz());
                if (hhi.he(f3)) {
                    this.d(SFChatConstants$ChatNotificationType.NOTIFICATION_SKILL_POWERGROUP_MAX, fsj2);
                    break;
                }
                if (hhi.t(f2, f3)) {
                    this.d(SFChatConstants$ChatNotificationType.NOTIFICATION_SKILL_POWERGROUP_UP, fsj2);
                    break;
                }
                if (!hhi.u(f2, f3)) break;
                this.d(SFChatConstants$ChatNotificationType.NOTIFICATION_SKILL_POINT_UP, fsj2);
                break;
            }
            default: {
                dkh.c(5, "SFPassiveSkill", "handlePropertyUpdate() Invalid PropertyID provided: " + enm2.tj);
            }
        }
    }

    private void a(enm[] enmArray) {
        int n2 = enmArray.length;
        for (int i2 = 0; i2 < n2; ++i2) {
            if (enmArray[i2] == null) {
                dkh.c(5, "SFPassiveSkill", "handleSubscriptionEvent() GUID=" + this.GUID + " PropertyUpdate " + i2 + " is null.");
                assert (false);
                continue;
            }
            this.b(enmArray[i2]);
        }
    }
}

