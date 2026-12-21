// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.TreeMap;
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;
import spenefett.util.SFGUID;

public class hnp
extends awl {
    @Override
    public void initialize() {
        super.initialize();
        String string = (String)this.bmO.get("string");
        String string2 = (String)this.bmO.get("accountname");
        if (string == null || string2 == null) {
            this.cU("'string' and 'accountname' parameter required.");
            return;
        }
        SFGUID sFGUID = this.bmK.agj().qS(string2);
        if (sFGUID == null) {
            this.cU("'accountname' " + string2 + " is not valid");
            return;
        }
        fsj fsj2 = new fsj(string);
        this.c(sFGUID, SFChatConstants$ChatNotificationType.NOTIFICATION_ADMIN_PERSONAL_ONSCREEN, fsj2);
        TreeMap treeMap = kvs.cgJ();
        treeMap.put("Result", "OK");
        this.c(treeMap);
        this.FS();
    }
}

