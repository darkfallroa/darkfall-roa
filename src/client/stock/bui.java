// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.TreeMap;
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;

public class bui
extends bte {
    @Override
    public void initialize() {
        super.initialize();
        String string = (String)this.naq.get("string");
        if (string == null) {
            this.akq("'string' parameter required.");
            return;
        }
        nmc nmc2 = new nmc(string);
        this.aam(SFChatConstants$ChatNotificationType.NOTIFICATION_ADMIN_GLOBAL_ONSCREEN, nmc2);
        TreeMap treeMap = ner.rzt();
        treeMap.put("Result", "OK");
        this.aal(treeMap);
        this.ezk();
    }
}

