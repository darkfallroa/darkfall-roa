// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;
import spenefett.util.SFGUID;

public class fvx
extends fwj {
    public boolean aigw = false;
    public SFGUID zbe = null;
    public SFGUID ahxo = null;
    public SFGUID zbf = null;
    private int ahrv = -1;

    fvx() {
        super(7961);
    }

    public SFChatConstants$ChatNotificationType cen() {
        if (this.ahrv < 0) {
            return null;
        }
        return SFChatConstants$ChatNotificationType.getValue(this.ahrv);
    }

    public void aak(SFChatConstants$ChatNotificationType sFChatConstants$ChatNotificationType) {
        this.ahrv = sFChatConstants$ChatNotificationType.ordinal();
    }
}

