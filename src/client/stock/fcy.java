// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;

public class fcy
extends fbh {
    public static final int agse = -1;
    public boolean agly = false;
    public boolean agsf = false;
    private int agsg = -1;
    public nlg[] agsh = null;

    fcy() {
        super(13891);
    }

    public boolean kwn() {
        return this.agsg > -1;
    }

    public SFChatConstants$ChatNotificationType kwo() {
        if (!this.kwn()) {
            return null;
        }
        return SFChatConstants$ChatNotificationType.getValue(this.agsg);
    }

    public void aaf(SFChatConstants$ChatNotificationType sFChatConstants$ChatNotificationType) {
        this.agsg = sFChatConstants$ChatNotificationType.ordinal();
    }
}

