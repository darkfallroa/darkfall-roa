// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;
import spenefett.gamelogic.framework.object.clan.kos.SFClanKOSOperationResultType;
import spenefett.gui.darkfall.managers.SFManagerForCharacter;

public class jla
implements ndf {
    final /* synthetic */ SFManagerForCharacter auso;

    public jla(SFManagerForCharacter sFManagerForCharacter) {
        this.auso = sFManagerForCharacter;
    }

    public void aab(fao fao2) {
        int n = fao2.agov;
        nlg nlg2 = null;
        if (n == SFClanKOSOperationResultType.ERROR_IN_PROCESSING.ordinal()) {
            nlg2 = nfb.bsez;
        } else if (n == SFClanKOSOperationResultType.KOS_LIST_FULL.ordinal()) {
            nlg2 = nfb.bsfa;
        } else if (n == SFClanKOSOperationResultType.PLAYER_ALREADY_ON_KOSLIST.ordinal()) {
            nlg2 = nfb.bsfb;
        } else if (n == SFClanKOSOperationResultType.PLAYER_MEMBER_OF_CLAN.ordinal()) {
            nlg2 = nfb.bsfc;
        } else if (n == SFClanKOSOperationResultType.REQUESTING_PLAYER_NOT_HIGH_ENOUGH_RANK.ordinal() || n == SFClanKOSOperationResultType.REQUESTING_PLAYER_NOT_MEMBER_OF_CLAN.ordinal()) {
            nlg2 = nfb.bsfd;
        }
        if (nlg2 != null) {
            this.auso.auqq.aaa(new nlg[]{nlg2}, SFChatConstants$ChatNotificationType.NOTIFICATION_GENERIC);
        }
        this.auso.odg();
    }

    @Override
    public /* synthetic */ void aah(Object object) {
        this.aab((fao)object);
    }
}

