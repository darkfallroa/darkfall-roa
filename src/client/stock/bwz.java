// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.attribute.SFAttributeTypes;
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;
import spenefett.gamelogic.framework.object.functionobject.SFFunctionConstants$FunctionObjectTypes;
import spenefett.gamelogic.framework.object.physicalobject.SFPhysicalObject;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.util.SFGamelogicInfo;

public class bwz
extends bvy {
    public bwz() {
        this.njf = SFFunctionConstants$FunctionObjectTypes.APPLY_BOOLEAN_MODIFIER;
    }

    @Override
    public void aaa(int n, foo foo2) {
        assert (foo2 != null);
        if (foo2.kor() != 9227) {
            nhv.aav(5, "SFApplyBooleanModifierFO", "doFunction() FunctionMessage is not SFFunctionEffectMessage.");
            nhv.aav(5, "SFApplyBooleanModifierFO", "doFunction() FromGUID=" + String.valueOf(foo2.aej()) + " Message is: " + foo2.getClass().getName());
            this.fdb();
            return;
        }
        SFPhysicalObject sFPhysicalObject = (SFPhysicalObject)this.apq(foo2.TargetObjectGUID);
        if (sFPhysicalObject == null) {
            nhv.aav(5, "SFApplyBooleanModifierFO", "performEffect() TargetObject " + String.valueOf(foo2.TargetObjectGUID) + " was not found.");
            this.fdb();
            return;
        }
        this.aaa(sFPhysicalObject, (fnp)foo2);
        this.fdb();
    }

    private void aaa(SFPhysicalObject sFPhysicalObject, fnp fnp2) {
        assert (sFPhysicalObject != null);
        nfl nfl2 = (nfl)SFGamelogicInfo.sbv().dxj(fnp2.EffectType);
        if (nfl2 == null) {
            nhv.aav(5, "SFApplyBooleanModifierFO", "performEffect() Invalid effecttype provided: " + fnp2.EffectType);
            return;
        }
        if (fnp2.xsx) {
            this.aae(fnp2.hjk, SFChatConstants$ChatNotificationType.NOTIFICATION_NEWBIE_PROTECTION_ON_SOURCE_PREVENTS_DAMAGE_ON_PLAYER_SOURCE, new nlg[0]);
            this.aae(sFPhysicalObject.getGUID(), SFChatConstants$ChatNotificationType.NOTIFICATION_NEWBIE_PROTECTION_ON_SOURCE_PREVENTS_DAMAGE_TARGET, new nlg[0]);
            return;
        }
        if (sFPhysicalObject.dph() && ((cuu)sFPhysicalObject).gwg()) {
            if (ResourceTree.adz(fnp2.hjl, SFResourceConstants.ucs)) {
                this.aae(fnp2.hjk, SFChatConstants$ChatNotificationType.NOTIFICATION_NEWBIE_PROTECTION_ON_TARGET_PREVENTS_DAMAGE_SOURCE, new nlg[0]);
            }
            this.aae(sFPhysicalObject.getGUID(), SFChatConstants$ChatNotificationType.NOTIFICATION_NEWBIE_PROTECTION_ON_TARGET_PREVENTS_DAMAGE_TARGET, new nlg[0]);
            return;
        }
        neh[] nehArray = nfl2.sau();
        if (nehArray == null) {
            nhv.aav(5, "SFApplyBooleanModifierFO", "performEffect() Effect '" + nfl2.getName() + "' has no attribute alterations.");
            return;
        }
        assert (nehArray.length == 1) : nehArray.length;
        afr afr2 = SFAttributeTypes.aen(nehArray[0].AttributeType);
        assert (afr2.cbh == 0) : afr2;
        azy azy2 = new azy();
        azy2.aiu(this.MessageDelegator.kbu());
        azy2.abc(fnp2.EffectDuration);
        azy2.aou(1);
        azy2.aot(afr2.cbf);
        azy2.aow(0);
        azy2.aiv(fnp2.hjk);
        azy2.aox(fnp2.hjl);
        azy2.aoy(fnp2.hjm);
        azy2.aoz(fnp2.EffectType);
        azy2.apa(fnp2.hjo);
        azy2.aiw(this.GUID);
        switch (azy2.cif()) {
            case 1376: {
                azy2.afl(true);
                break;
            }
            case 10448: {
                azy2.afl(false);
                break;
            }
            case 4102: {
                azy2.afl(true);
                break;
            }
            case 14590: {
                azy2.afl(true);
                break;
            }
            case 1377: {
                azy2.afl(true);
                break;
            }
            default: {
                nhv.aav(5, "SFApplyBooleanModifierFO", "performEffect() Unknown attributetype provided: '" + afr2.cbg + "'");
                azy2.afl(true);
            }
        }
        gbd gbd2 = (gbd)this.MessageDelegator.aap(5377, this.GUID, fnp2.TargetObjectGUID);
        gbd2.airo = true;
        gbd2.airp = new baa[]{azy2};
        this.MessageDelegator.abd(gbd2);
    }
}

