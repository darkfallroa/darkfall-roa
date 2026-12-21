// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;
import spenefett.gamelogic.message.SFMessageBase;

public class hsa
extends esw {
    private final jis gT;
    private double ivK = 0.0;
    private static final double ivL = 0.5;

    public hsa(jis jis2) {
        this.gT = jis2;
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.caC()) {
            case 26121: {
                this.a((ga)sFMessageBase);
                break;
            }
            case 26117: {
                this.a((hxl)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    private void a(ga ga2) {
        assert (ga2.kp != null);
        assert (ga2.ResourceType > 0);
        if (this.ivK + 0.5 > this.MessageDelegator.yx().TotalTime) {
            return;
        }
        this.ivK = this.MessageDelegator.yx().TotalTime;
        ph ph2 = (ph)this.MessageDelegator.a(26116, this.getGUID(), ga2.kp);
        ph2.mD = this.gT.getGUID();
        this.MessageDelegator.w(ph2);
    }

    private void a(hxl hxl2) {
        switch (hxl2.cW) {
            case 3: {
                this.gT.g(SFChatConstants$ChatNotificationType.NOTIFICATION_SLOT_MACHINE_NOT_ENOUGH_RESOURCES_IN_BACKPACK, lft.Jo(hxl2.sc), new fsj(Integer.toString(hxl2.iER)));
                return;
            }
            case 2: {
                this.gT.g(SFChatConstants$ChatNotificationType.NOTIFICATION_SLOT_MACHINE_IN_USE);
                return;
            }
        }
        assert (hxl2.cW == 1);
        if (hxl2.cW != 1) {
            return;
        }
        if (hxl2.iET > 0) {
            assert (hxl2.iEU > 0);
            ceu ceu2 = (ceu)this.MessageDelegator.a(7955, this.getGUID(), this.gT.getGUID());
            int[] nArray = new int[1];
            int[] nArray2 = new int[1];
            nArray[0] = hxl2.iEU;
            nArray2[0] = hxl2.iET;
            ceu2.aMt = nArray2;
            ceu2.ResourceTypes = nArray;
            ceu2.jse = true;
            this.gT.receiveMessage(ceu2);
        }
        if (!hxl2.iES) {
            if (hxl2.iET > 0) {
                this.gT.g(SFChatConstants$ChatNotificationType.NOTIFICATION_SLOT_MACHINE_NORMAL_WIN, lft.Jo(hxl2.iEU), new fsj(Integer.toString(hxl2.iET)));
            }
        } else {
            assert (hxl2.iET > 0);
            if (hxl2.iET <= 0) {
                dkh.c(5, "SFPersonalGamblingManager", "handleSlotMachineAccessResponseMessage() Jackpot signalled, but winquantity = 0");
                return;
            }
            this.gT.g(SFChatConstants$ChatNotificationType.NOTIFICATION_SLOT_MACHINE_JACKPOT, lft.Jo(hxl2.iEU), new fsj(Integer.toString(hxl2.iET)));
            this.gT.f(SFChatConstants$ChatNotificationType.NOTIFICATION_SLOT_MACHINE_JACKPOT_GLOBAL, lft.Jo(hxl2.iEU), new fsj(Integer.toString(hxl2.iET)));
        }
    }
}

