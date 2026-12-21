// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;

public class eui
extends euh {
    private int agbd;
    public int jth;
    public cbk agbn;

    eui() {
        super(2313);
    }

    eui(int n) {
        super(n);
    }

    public SFChatConstants$ChatNotificationType ehp() {
        return SFChatConstants$ChatNotificationType.getValue(this.agbd);
    }

    public void aaf(SFChatConstants$ChatNotificationType sFChatConstants$ChatNotificationType) {
        this.agbd = sFChatConstants$ChatNotificationType.ordinal();
    }
}

