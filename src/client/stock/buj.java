// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.TreeMap;
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;
import spenefett.util.SFGUID;

public class buj
extends bte {
    @Override
    public void initialize() {
        super.initialize();
        String string = (String)this.naq.get("string");
        String string2 = (String)this.naq.get("accountname");
        if (string == null || string2 == null) {
            this.akq("'string' and 'accountname' parameter required.");
            return;
        }
        SFGUID sFGUID = this.nan.ash().ako(string2);
        if (sFGUID == null) {
            this.akq("'accountname' " + string2 + " is not valid");
            return;
        }
        nmc nmc2 = new nmc(string);
        this.aac(sFGUID, SFChatConstants$ChatNotificationType.NOTIFICATION_ADMIN_PERSONAL_ONSCREEN, nmc2);
        TreeMap treeMap = ner.rzt();
        treeMap.put("Result", "OK");
        this.aal(treeMap);
        this.ezk();
    }
}

