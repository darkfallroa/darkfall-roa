// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;

public final class rdi {
    public static final int clna = 0;
    public static final int clnb = 1;
    public static final int clnc = 2;
    public static final int clnd = 3;

    private rdi() {
    }

    public static SFChatConstants$ChatNotificationType etc(int n) {
        switch (n) {
            case 0: {
                return SFChatConstants$ChatNotificationType.NOTIFICATION_PET_SUMMONED;
            }
            case 2: {
                return SFChatConstants$ChatNotificationType.NOTIFICATION_PET_VANISHED;
            }
        }
        return null;
    }

    public static boolean etd(int n) {
        return n == 2 || n == 3;
    }
}

