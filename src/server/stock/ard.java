// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;

public class ard
extends fda
implements hbm {
    public int bu = -1;
    public boolean aXH = false;
    private int aXI = -1;

    ard() {
        super(11782);
    }

    @Override
    public int ac() {
        return this.bu;
    }

    @Override
    public void j(int n2) {
        this.bu = n2;
    }

    public SFChatConstants$ChatNotificationType Ch() {
        if (this.aXI < 0) {
            return null;
        }
        return SFChatConstants$ChatNotificationType.getValue(this.aXI);
    }

    public void b(SFChatConstants$ChatNotificationType sFChatConstants$ChatNotificationType) {
        if (sFChatConstants$ChatNotificationType != null) {
            this.aXI = sFChatConstants$ChatNotificationType.ordinal();
        }
    }
}

