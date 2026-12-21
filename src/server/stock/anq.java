// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;

public class anq
extends ewr {
    private int aKM;
    public int aKN;
    public hbe[] aKO;

    anq() {
        super(2332);
    }

    public SFChatConstants$ChatNotificationType Ap() {
        return SFChatConstants$ChatNotificationType.getValue(this.aKM);
    }

    public void a(SFChatConstants$ChatNotificationType sFChatConstants$ChatNotificationType) {
        this.aKM = sFChatConstants$ChatNotificationType.ordinal();
    }
}

