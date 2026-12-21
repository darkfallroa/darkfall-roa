// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;
import spenefett.gui.darkfall.SFGuiDarkfall;

class jui
extends hju {
    jui(juh juh2, SFGuiDarkfall sFGuiDarkfall, String string, kag kag2, lfo lfo2, boolean bl, boolean bl2) {
        super(sFGuiDarkfall, string, kag2, lfo2, bl, bl2);
    }

    @Override
    public void lys() {
        if (((SFGuiDarkfall)this.axfv).mfz().aofv.ojh()) {
            ((SFGuiDarkfall)this.axfv).mfz().aaa(new nlg[]{new nly("Finish or cancel the current enchant before switching tabs.")}, SFChatConstants$ChatNotificationType.NOTIFICATION_GENERIC);
            return;
        }
        super.lys();
    }
}

