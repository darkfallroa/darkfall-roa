// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;
import spenefett.gamelogic.framework.object.physicalobject.SFPhysicalObject$Aspects;
import spenefett.gamelogic.framework.object.skill.SFSkillPowerConstants;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGamelogicInfo;

public class dhe
extends dhf {
    public final void aks(float f) {
        this.aah(f, false);
    }

    public final void aah(float f, boolean bl) {
        assert (this.rcs != null);
        assert (this.rcs instanceof djf);
        if (bl) {
            if (f > 100.0f) {
                f = 100.0f;
            }
            if (f > this.iop()) {
                this.bep(f);
            }
        } else {
            if (this.iox() && f >= this.iop()) {
                return;
            }
            if (f > this.iop()) {
                f = this.iop();
            }
        }
        float f2 = this.ioo();
        this.aku(f);
        if (((djf)this.rcs).aaz(f2, this.ioo())) {
            hem hem2 = (hem)this.MessageDelegator.aap(12048, this.GUID, net.boyy);
            hem2.afnn = 1;
            hem2.SkillLevel = this.ioo();
            this.MessageDelegator.abc(hem2);
        }
        if (this.rcs.isy() instanceof cux) {
            ((cux)this.rcs.isy()).hgq().aac(this);
        }
        ((djf)this.rcs).cad(this.aod());
    }

    @Override
    public void bft(float f) {
        float f2 = this.ioo();
        this.aku(f);
        if (Math.floor(f2 * 10.0f) == Math.floor(this.ioo() * 10.0f)) {
            return;
        }
        hem hem2 = (hem)this.MessageDelegator.aap(12048, this.GUID, net.boyy);
        hem2.afnn = 1;
        hem2.SkillLevel = this.ioo();
        this.MessageDelegator.abc(hem2);
    }

    public final void ioh() {
        assert (this.rcs != null);
        assert (this.rcs instanceof djf);
        this.aks(99.9f);
    }

    public final void akt(float f) {
        assert (this.rcs != null);
        assert (this.rcs instanceof djf);
        float f2 = this.cce();
        float f3 = this.cce() + f;
        this.aks(f3);
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 11033: {
                gze gze2 = (gze)sFMessageBase;
                asq[] asqArray = gze2.ajzz;
                this.aac(asqArray);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    protected void aaa(asq asq2) {
        switch (asq2.dhv) {
            case 1: {
                float f = this.cce();
                float f2 = ((ask)asq2).cxp;
                this.aku(f2);
                if (!this.Initialized || this.rcs == null) break;
                this.rcs.aab(SFPhysicalObject$Aspects.ASPECT_SKILLS);
                ((djd)this.rcs).aez(this);
                nmc nmc2 = new nmc(this.getSkillName());
                njq njq2 = (njq)SFGamelogicInfo.sbz().dxj(this.SkillType);
                if (!njq2.mjr()) break;
                if (SFSkillPowerConstants.alb(f2) && !SFSkillPowerConstants.alb(f)) {
                    this.aav(SFChatConstants$ChatNotificationType.NOTIFICATION_SKILL_POWERGROUP_MAX, nmc2);
                    break;
                }
                if (!SFSkillPowerConstants.aaw(f, f2)) break;
                this.aav(SFChatConstants$ChatNotificationType.NOTIFICATION_SKILL_POWERGROUP_UP, nmc2);
                break;
            }
            default: {
                nhv.aav(5, "SFPassiveSkill", "handlePropertyUpdate() Invalid PropertyID provided: " + asq2.dhv);
            }
        }
    }

    private void aac(asq[] asqArray) {
        int n = asqArray.length;
        for (int i = 0; i < n; ++i) {
            if (asqArray[i] == null) {
                nhv.aav(5, "SFPassiveSkill", "handleSubscriptionEvent() GUID=" + String.valueOf(this.GUID) + " PropertyUpdate " + i + " is null.");
                assert (false);
                continue;
            }
            this.aaa(asqArray[i]);
        }
    }
}

