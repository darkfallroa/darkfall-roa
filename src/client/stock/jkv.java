// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;
import spenefett.gamelogic.framework.object.clan.SFClanOperationsResult;
import spenefett.gui.darkfall.managers.SFManagerForCharacter;

public class jkv
implements ndf {
    final /* synthetic */ SFManagerForCharacter ausj;

    public jkv(SFManagerForCharacter sFManagerForCharacter) {
        this.ausj = sFManagerForCharacter;
    }

    public void aaa(eyw eyw2) {
        if (eyw2.afxh != null) {
            this.ausj.aupr = eyw2.afxh;
            this.ausj.aups = eyw2.agmb != null ? eyw2.agmb : new String[]{};
            this.ausj.aupt = eyw2.agmc != null ? eyw2.agmc : new String[]{};
            this.ausj.aupu = eyw2.agma;
            this.ausj.aupv.say();
            return;
        }
        SFClanOperationsResult sFClanOperationsResult = SFClanOperationsResult.getValueByOrdinal(eyw2.aglz);
        nlg nlg2 = null;
        if (sFClanOperationsResult == SFClanOperationsResult.OPERATION_UNSUCCESSFULL) {
            nlg2 = nfb.bsfe;
        } else if (sFClanOperationsResult == SFClanOperationsResult.PLAYER_ALREADY_BANNED) {
            nlg2 = nfb.bsff;
        } else if (sFClanOperationsResult == SFClanOperationsResult.PLAYER_IS_NOT_BANNED) {
            nlg2 = nfb.bsfg;
        } else if (sFClanOperationsResult == SFClanOperationsResult.INVALID_ACCESS_LEVEL || sFClanOperationsResult == SFClanOperationsResult.REQUESTING_PLAYER_NOT_CLANMEMBER) {
            nlg2 = nfb.bsfh;
        }
        if (nlg2 != null) {
            this.ausj.auqq.aaa(new nlg[]{nlg2}, SFChatConstants$ChatNotificationType.NOTIFICATION_GENERIC);
        }
        if (sFClanOperationsResult == SFClanOperationsResult.OPERATION_SUCCESSFULL || sFClanOperationsResult == SFClanOperationsResult.PLAYER_UNBANNED) {
            this.ausj.odm();
        }
    }

    @Override
    public /* synthetic */ void aah(Object object) {
        this.aaa((eyw)object);
    }
}

