// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;
import spenefett.util.SFGUID;

public class fuw
extends fwj {
    public boolean aigw = false;
    public SFGUID zbe;
    public SFGUID[] aigu;
    public SFGUID zbf;
    private int ahrv = -1;

    fuw() {
        super(8013);
    }

    public SFChatConstants$ChatNotificationType cen() {
        return SFChatConstants$ChatNotificationType.getValue(this.ahrv);
    }

    public void aak(SFChatConstants$ChatNotificationType sFChatConstants$ChatNotificationType) {
        this.ahrv = sFChatConstants$ChatNotificationType.ordinal();
    }
}

