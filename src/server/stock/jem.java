// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;
import spenefett.util.SFGUID;

public class jem
extends jnu {
    public boolean eAN = false;
    public SFGUID Mb = null;
    public String dCj = null;
    private int aXI = -1;

    jem() {
        super(8000);
    }

    public SFChatConstants$ChatNotificationType Ch() {
        if (this.aXI < 0) {
            return null;
        }
        return SFChatConstants$ChatNotificationType.getValue(this.aXI);
    }

    public void b(SFChatConstants$ChatNotificationType sFChatConstants$ChatNotificationType) {
        this.aXI = sFChatConstants$ChatNotificationType.ordinal();
    }

    @Override
    public String toString() {
        return null;
    }
}

