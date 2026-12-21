// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;

public class fuo
extends ftr
implements ekp {
    public int nhn = -1;
    public boolean aigr = false;
    private int ahrv = -1;

    fuo() {
        super(11782);
    }

    @Override
    public int hqo() {
        return this.nhn;
    }

    @Override
    public void blt(int n) {
        this.nhn = n;
    }

    public SFChatConstants$ChatNotificationType cen() {
        if (this.ahrv < 0) {
            return null;
        }
        return SFChatConstants$ChatNotificationType.getValue(this.ahrv);
    }

    public void aak(SFChatConstants$ChatNotificationType sFChatConstants$ChatNotificationType) {
        if (sFChatConstants$ChatNotificationType != null) {
            this.ahrv = sFChatConstants$ChatNotificationType.ordinal();
        }
    }
}

