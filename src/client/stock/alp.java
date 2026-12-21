// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.gamelogic.message.SFMessageBase;

public class alp
extends cgf {
    private final aiq euc;
    private double eud = 0.0;
    private static final double eue = 0.5;

    public alp(aiq aiq2) {
        this.euc = aiq2;
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 26121: {
                this.aaa((gsb)sFMessageBase);
                break;
            }
            case 26117: {
                this.aaa((grr)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    private void aaa(gsb gsb2) {
        assert (gsb2.ajta != null);
        assert (gsb2.ResourceType > 0);
        if (this.eud + 0.5 > this.MessageDelegator.fcs().TotalTime) {
            return;
        }
        this.eud = this.MessageDelegator.fcs().TotalTime;
        grq grq2 = (grq)this.MessageDelegator.aap(26116, this.getGUID(), gsb2.ajta);
        grq2.mvx = this.euc.getGUID();
        this.MessageDelegator.abd(grq2);
    }

    private void aaa(grr grr2) {
        switch (grr2.agn) {
            case 3: {
                this.euc.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_SLOT_MACHINE_NOT_ENOUGH_RESOURCES_IN_BACKPACK, SFResourceConstants.bru(grr2.hhc), new nmc(Integer.toString(grr2.ajst)));
                return;
            }
            case 2: {
                this.euc.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_SLOT_MACHINE_IN_USE);
                return;
            }
        }
        assert (grr2.agn == 1);
        if (grr2.agn != 1) {
            return;
        }
        if (grr2.ajsv > 0) {
            assert (grr2.ajsw > 0);
            fww fww2 = (fww)this.MessageDelegator.aap(7955, this.getGUID(), this.euc.getGUID());
            int[] nArray = new int[1];
            int[] nArray2 = new int[1];
            nArray[0] = grr2.ajsw;
            nArray2[0] = grr2.ajsv;
            fww2.ahtg = nArray2;
            fww2.ResourceTypes = nArray;
            fww2.acom = true;
            this.euc.receiveMessage(fww2);
        }
        if (!grr2.ajsu) {
            if (grr2.ajsv > 0) {
                this.euc.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_SLOT_MACHINE_NORMAL_WIN, SFResourceConstants.bru(grr2.ajsw), new nmc(Integer.toString(grr2.ajsv)));
            }
        } else {
            assert (grr2.ajsv > 0);
            if (grr2.ajsv <= 0) {
                nhv.aav(5, "SFPersonalGamblingManager", "handleSlotMachineAccessResponseMessage() Jackpot signalled, but winquantity = 0");
                return;
            }
            this.euc.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_SLOT_MACHINE_JACKPOT, SFResourceConstants.bru(grr2.ajsw), new nmc(Integer.toString(grr2.ajsv)));
            this.euc.aab(SFChatConstants$ChatNotificationType.NOTIFICATION_SLOT_MACHINE_JACKPOT_GLOBAL, SFResourceConstants.bru(grr2.ajsw), new nmc(Integer.toString(grr2.ajsv)));
        }
    }
}

