// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;

public class heu
extends ijc {
    private int aKM;
    public int aKN;
    public hbe[] aKO;

    heu() {
        super(2305);
    }

    heu(int n2) {
        super(n2);
    }

    public SFChatConstants$ChatNotificationType Ap() {
        return SFChatConstants$ChatNotificationType.getValue(this.aKM);
    }

    public void a(SFChatConstants$ChatNotificationType sFChatConstants$ChatNotificationType) {
        this.aKM = sFChatConstants$ChatNotificationType.ordinal();
    }
}

