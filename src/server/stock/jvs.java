// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;
import spenefett.util.SFGUID;

public class jvs
extends jnu {
    public static final int jjh = 1;
    public static final int jji = 2;
    public static final int jjj = 4;
    public static final int jjk = 8;
    public int FO = 0;
    public boolean eAN = false;
    public SFGUID dZf = null;
    public SFGUID dZg = null;
    public SFGUID dZi = null;
    public SFGUID jjm = null;
    private int aXI = -1;

    jvs() {
        super(7970);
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
}

