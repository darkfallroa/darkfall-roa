// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;

public class lrq
extends awl {
    @Override
    public void initialize() {
        super.initialize();
        String string = (String)this.bmO.get("string");
        if (string == null) {
            this.cU("'string' parameter required");
            return;
        }
        fsj fsj2 = new fsj(string);
        this.c(SFChatConstants$ChatNotificationType.NOTIFICATION_ADMIN_GLOBAL, fsj2);
        this.FS();
    }
}

