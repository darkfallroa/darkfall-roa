// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;
import spenefett.gamelogic.framework.object.functionobject.SFFunctionConstants$FunctionObjectTypes;

public class ue
extends epa {
    public ue() {
        this.fuB = SFFunctionConstants$FunctionObjectTypes.APPLY_BOOLEAN_MODIFIER;
    }

    @Override
    public void a(int n2, ayz ayz2) {
        assert (ayz2 != null);
        if (ayz2.caC() != 9227) {
            dkh.c(5, "SFApplyBooleanModifierFO", "doFunction() FunctionMessage is not SFFunctionEffectMessage.");
            dkh.c(5, "SFApplyBooleanModifierFO", "doFunction() FromGUID=" + ayz2.cC() + " Message is: " + ayz2.getClass().getName());
            this.aAC();
            return;
        }
        gcu gcu2 = (gcu)this.br(ayz2.TargetObjectGUID);
        if (gcu2 == null) {
            dkh.c(5, "SFApplyBooleanModifierFO", "performEffect() TargetObject " + ayz2.TargetObjectGUID + " was not found.");
            this.aAC();
            return;
        }
        this.a(gcu2, (gsx)ayz2);
        this.aAC();
    }

    private void a(gcu gcu2, gsx gsx2) {
        assert (gcu2 != null);
        bei bei2 = (bei)hsj.bvG().pi(gsx2.EffectType);
        if (bei2 == null) {
            dkh.c(5, "SFApplyBooleanModifierFO", "performEffect() Invalid effecttype provided: " + gsx2.EffectType);
            return;
        }
        if (gsx2.Ja) {
            this.e(gsx2.IW, SFChatConstants$ChatNotificationType.NOTIFICATION_NEWBIE_PROTECTION_ON_SOURCE_PREVENTS_DAMAGE_ON_PLAYER_SOURCE, new hbe[0]);
            this.e(gcu2.getGUID(), SFChatConstants$ChatNotificationType.NOTIFICATION_NEWBIE_PROTECTION_ON_SOURCE_PREVENTS_DAMAGE_TARGET, new hbe[0]);
            return;
        }
        if (gcu2.bbg() && ((knc)gcu2).bbf()) {
            if (ResourceTree.isDescendant(gsx2.NG, lft.kYg)) {
                this.e(gsx2.IW, SFChatConstants$ChatNotificationType.NOTIFICATION_NEWBIE_PROTECTION_ON_TARGET_PREVENTS_DAMAGE_SOURCE, new hbe[0]);
            }
            this.e(gcu2.getGUID(), SFChatConstants$ChatNotificationType.NOTIFICATION_NEWBIE_PROTECTION_ON_TARGET_PREVENTS_DAMAGE_TARGET, new hbe[0]);
            return;
        }
        abm[] abmArray = bei2.Kl();
        if (abmArray == null) {
            dkh.c(5, "SFApplyBooleanModifierFO", "performEffect() Effect '" + bei2.getName() + "' has no attribute alterations.");
            return;
        }
        assert (abmArray.length == 1) : abmArray.length;
        emx emx2 = nc.bt(abmArray[0].AttributeType);
        assert (emx2.eDf == 0) : emx2;
        cfs cfs2 = new cfs();
        cfs2.setGUID(this.MessageDelegator.DT());
        cfs2.bm(gsx2.EffectDuration);
        cfs2.Cb(1);
        cfs2.fU(emx2.Type);
        cfs2.Cc(0);
        cfs2.jU(gsx2.IW);
        cfs2.Cd(gsx2.NG);
        cfs2.Ce(gsx2.IY);
        cfs2.ab(gsx2.EffectType);
        cfs2.lR(gsx2.hQ);
        cfs2.g(this.GUID);
        switch (cfs2.DY()) {
            case 1376: {
                cfs2.es(true);
                break;
            }
            case 10448: {
                cfs2.es(false);
                break;
            }
            default: {
                dkh.c(5, "SFApplyBooleanModifierFO", "performEffect() Unknown attributetype provided: '" + emx2.Name + "'");
                cfs2.es(true);
            }
        }
        knr knr2 = (knr)this.MessageDelegator.a(5377, this.GUID, gsx2.TargetObjectGUID);
        knr2.hXf = true;
        knr2.kCX = new igd[]{cfs2};
        this.MessageDelegator.w(knr2);
    }
}

