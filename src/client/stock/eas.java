// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.gamelogic.framework.task.SFComplexTaskDefinition;
import spenefett.gamelogic.framework.task.SFSimpleTaskDefinition;
import spenefett.util.SFGUID;
import spenefett.util.SFGamelogicInfo;

public class eas
extends cgf {
    private final String aawo = "\n";

    void aab(SFGUID sFGUID, ddr[] ddrArray) {
        if (ddrArray == null || ddrArray.length == 0) {
            return;
        }
        for (ddr ddr2 : ddrArray) {
            nlg nlg2 = SFResourceConstants.bru(ddr2.ResourceType);
            if (nlg2 == null) continue;
            nls nls2 = new nls(ddr2.gjm);
            this.aal(sFGUID, SFChatConstants$ChatNotificationType.NOTIFICATION_TASK_TAB_REWARD, nlg2, nls2);
        }
    }

    public void aaa(SFGUID sFGUID, int[] nArray, int[] nArray2) {
        if (nArray == null || nArray.length == 0 || nArray2 == null || nArray2.length != nArray.length) {
            return;
        }
        for (int i = 0; i < nArray.length; ++i) {
            nlg nlg2;
            String string = SFGamelogicInfo.sby().dww(nArray[i]);
            if (string == null || (nlg2 = SFResourceConstants.bru(nArray[i])) == null) continue;
            int n = nArray2[i];
            nls nls2 = new nls(n);
            this.aal(sFGUID, SFChatConstants$ChatNotificationType.NOTIFICATION_TASK_TAB_REWARD, nlg2, nls2);
        }
    }

    public void aaa(SFSimpleTaskDefinition sFSimpleTaskDefinition, SFGUID sFGUID) {
        this.aal(sFGUID, SFChatConstants$ChatNotificationType.NOTIFICATION_TASK_TAB_TASK_UNLOCKED, sFSimpleTaskDefinition.getNameUtterance());
    }

    public void aab(SFSimpleTaskDefinition sFSimpleTaskDefinition, SFGUID sFGUID) {
        this.aal(sFGUID, SFChatConstants$ChatNotificationType.NOTIFICATION_TASK_TAB_TASK_UNLOCKED, sFSimpleTaskDefinition.getNameUtterance());
    }

    public void aaa(SFComplexTaskDefinition sFComplexTaskDefinition, SFGUID sFGUID) {
        this.aal(sFGUID, SFChatConstants$ChatNotificationType.NOTIFICATION_TASK_TAB_TASK_UNLOCKED, sFComplexTaskDefinition.getNameUtterance());
    }

    public void aaa(SFSimpleTaskDefinition sFSimpleTaskDefinition, int n, SFGUID sFGUID) {
        int n2 = sFSimpleTaskDefinition.getFinalStage();
        if (n == n2) {
            return;
        }
        this.aal(sFGUID, SFChatConstants$ChatNotificationType.NOTIFICATION_TASK_TAB_STAGE_COMPLETED, new nls(n), sFSimpleTaskDefinition.getNameUtterance());
    }

    public void aac(SFSimpleTaskDefinition sFSimpleTaskDefinition, SFGUID sFGUID) {
        this.aal(sFGUID, SFChatConstants$ChatNotificationType.NOTIFICATION_TASK_TAB_TASK_COMPLETED, sFSimpleTaskDefinition.getNameUtterance());
    }

    private void aal(SFGUID sFGUID, SFChatConstants$ChatNotificationType sFChatConstants$ChatNotificationType, nlg ... nlgArray) {
        euj euj2 = (euj)this.MessageDelegator.aap(2305, this.getGUID(), sFGUID);
        euj2.aaf(sFChatConstants$ChatNotificationType);
        euj2.agbe = nlgArray;
        euj2.jth = sFChatConstants$ChatNotificationType.ordinal();
        this.MessageDelegator.abd(euj2);
    }
}

