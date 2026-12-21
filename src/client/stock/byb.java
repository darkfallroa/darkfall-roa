// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;
import spenefett.gamelogic.framework.object.functionobject.SFFunctionConstants$FunctionObjectTypes;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.gamelogic.framework.object.resource.SFTrainingRule;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;
import spenefett.util.SFGamelogicInfo;

public class byb
extends bvy {
    private static final float nrj = 3.0f;
    private static final float nrk = 6.0f;
    private static final boolean nrl = true;
    private static final float nrm = 100.0f;
    private static final boolean nrn = false;
    private static final boolean nro = false;
    private static final boolean nrp = false;
    private static final float nrq = 0.5f;
    private static final float cnkl = 80.0f;
    private fof nrr = null;
    private cux npc = null;

    public byb() {
        this.njf = SFFunctionConstants$FunctionObjectTypes.SKILL_CREATOR;
    }

    @Override
    public final void aaa(int n, foo foo2) {
        Object object;
        if (foo2 == null) {
            nhv.aav(5, "SFReadManualFO", "doFunction() FunctionMessage is null.");
            this.fdb();
            return;
        }
        if (foo2.kor() != 9246) {
            nhv.aav(5, "SFReadManualFO", "doFunction() Invalid message received: " + foo2.getClass().getName());
            this.fdb();
            return;
        }
        this.nrr = (fof)foo2;
        if (this.nrr.ahvz == null) {
            nhv.aav(5, "SFReadManualFO", "doFunction() ManualGUID is null.");
            if (this.nrr.lbw()) {
                this.aaa(this.nrr, false);
            }
            this.fdb();
            return;
        }
        cux cux2 = (cux)this.MessageDelegator.aad(this.nrr.TargetObjectGUID);
        if (cux2 != null && cux2.hag() != null && cux2.hag().fgb() != null && qzr.acs((cdi)(object = ((cec)cux2.hag().fgb()).ase(this.nrr.ahvz)))) {
            boolean bl = qzr.aaa(cux2, (cdi)object);
            if (this.nrr.lbw()) {
                this.aaa(this.nrr, bl);
            }
            this.fdb();
            return;
        }
        if (this.nrr.ahwa <= 0) {
            nhv.aav(5, "SFReadManualFO", "doFunction() ManualSkillType is invalid.");
            if (this.nrr.lbw()) {
                this.aaa(this.nrr, false);
            }
            this.fdb();
            return;
        }
        this.npc = (cux)this.MessageDelegator.aad(this.nrr.TargetObjectGUID);
        if (this.npc == null) {
            nhv.aav(5, "SFReadManualFO", "doFunction() TargetObject " + String.valueOf(this.nrr.TargetObjectGUID) + " was not found.");
            if (this.nrr.lbw()) {
                this.aaa(this.nrr, false);
            }
            this.fdb();
            return;
        }
        object = this.npc.had().bzj(this.nrr.ahwa);
        if (object == null) {
            String string = SFGamelogicInfo.sbz().dww(this.nrr.ahwa);
            boolean bl = true;
            SFTrainingRule sFTrainingRule = dho.byx(this.nrr.ahwa);
            SFGUID sFGUID = net.acu(net.bpdb, this.npc.hbg().axt());
            this.aag(sFGUID, SFChatConstants$ChatNotificationType.NOTIFICATION_SKILL_MANUAL_SKILL_UNKNOWN, new nmc(""));
            bl = false;
            if (!bl) {
                if (this.nrr.lbw()) {
                    this.aaa(this.nrr, false);
                }
                this.fdb();
                return;
            }
            this.aaa(this.nrr.ahwa, this.nrr.SourceObjectGUID, 1.0f);
            return;
        }
        if (((dhf)object).ioo() >= 100.0f) {
            // empty if block
        }
        cec cec2 = (cec)this.npc.hag().fgb();
        cdi cdi2 = cec2.ase(this.nrr.ahvz);
        if (object != null && this.npc.hbg() != null && this.npc.hbg().aad((dhf)object, 1.0f) <= 0.0f) {
            return;
        }
        boolean bl = cdi2.getResourceType() == SFResourceConstants.vcw || cdi2.getResourceType() == SFResourceConstants.vcx ? cec2.atc(this.nrr.ahvz) : cec2.abk(this.nrr.ahvz, 1);
        if (!bl) {
            nhv.aav(5, "SFReadManualFO", "doFunction() ManualItem " + String.valueOf(this.nrr.ahvz) + " could not be removed.");
            if (this.nrr.lbw()) {
                this.aaa(this.nrr, false);
            }
            this.fdb();
            return;
        }
        String string = ((dhf)object).getSkillName();
        SFGUID sFGUID = net.acu(net.bpdb, this.npc.hbg().axt());
        float f = (100.0f - ((dhf)object).cce()) / 80.0f;
        if (((dhf)object).cce() > 75.0f) {
            f = (float)((double)f + 0.025);
        }
        if (this.npc.hbg() != null) {
            f = Math.max(0.0f, this.npc.hbg().aad((dhf)object, f));
        }
        if (object instanceof dhe) {
            if (((dhf)object).ioo() < 100.0f) {
                ((dhe)object).akt(f);
                this.aag(sFGUID, SFChatConstants$ChatNotificationType.NOTIFICATION_SKILL_MANUAL_SKILL_INCREASED, new nmc(string), new nmc(String.format("%.2f", Float.valueOf(f))));
            }
        } else if (object instanceof djq) {
            if (((dhf)object).ioo() < 100.0f) {
                ((djq)object).amb(f);
                this.aag(sFGUID, SFChatConstants$ChatNotificationType.NOTIFICATION_SKILL_MANUAL_SKILL_INCREASED, new nmc(string), new nmc(String.format("%.2f", Float.valueOf(f))));
            }
        } else {
            nhv.aav(5, "SFReadManualFO", "doFunction() Unknown skilltype");
            if (this.nrr.lbw()) {
                this.aaa(this.nrr, false);
            }
            this.fdb();
            return;
        }
        if (this.nrr.lbw()) {
            this.aaa(this.nrr, true);
        }
        this.fdb();
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 4610: {
                this.aaa((gqo)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    private void aaa(gqo gqo2) {
        dhf dhf2 = gqo2.xnx;
        if (dhf2 == null) {
            nhv.aav(5, "SFReadManualFO", "handleSkillCreateResponse() Skill received from resourcemanager is null.");
            if (this.nrr.lbw()) {
                this.aaa(this.nrr, false);
            }
            this.fdb();
            return;
        }
        cec cec2 = (cec)this.npc.hag().fgb();
        boolean bl = cec2.atc(this.nrr.ahvz);
        if (!bl) {
            nhv.aav(5, "SFReadManualFO", "handleSkillCreateResponse() ManualItem " + String.valueOf(this.nrr.ahvz) + " could not be removed.");
            if (this.nrr.lbw()) {
                this.aaa(this.nrr, false);
            }
            this.fdb();
            return;
        }
        this.MessageDelegator.aaa(dhf2);
        this.npc.had().aaa(dhf2, false);
        this.npc.hae().abw(dhf2.getGUID(), dhf2.aod());
        SFGUID sFGUID = net.acu(net.bpdb, this.npc.hbg().axt());
        this.aag(sFGUID, SFChatConstants$ChatNotificationType.NOTIFICATION_SKILL_ADDED, new nmc(dhf2.getSkillName()));
        if (this.nrr.lbw()) {
            this.aaa(this.nrr, true);
        }
        this.fdb();
    }

    private void aag(SFGUID sFGUID, SFChatConstants$ChatNotificationType sFChatConstants$ChatNotificationType, nlg ... nlgArray) {
        assert (sFGUID != null);
        assert (sFChatConstants$ChatNotificationType != null);
        euj euj2 = (euj)this.MessageDelegator.aap(2305, this.GUID, sFGUID);
        euj2.aaf(sFChatConstants$ChatNotificationType);
        euj2.agbe = nlgArray;
        this.MessageDelegator.abd(euj2);
    }

    private void aaa(int n, SFGUID sFGUID, float f) {
        assert (n > 0);
        assert (sFGUID != null);
        gqn gqn2 = (gqn)this.MessageDelegator.aap(4609, this.GUID, net.bpch);
        gqn2.SkillType = n;
        gqn2.aino = 1;
        gqn2.dpj = sFGUID;
        gqn2.SkillLevel = f;
        this.MessageDelegator.abd(gqn2);
    }
}

