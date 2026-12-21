// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;
import spenefett.util.SFGUID;
import spenefett.util.SFGamelogicInfo;

public class buk
extends bte {
    @Override
    public void initialize() {
        int n;
        super.initialize();
        String string = (String)this.naq.get("accountname");
        String string2 = (String)this.naq.get("skillname");
        String string3 = (String)this.naq.get("level");
        if (string == null || string2 == null || string3 == null) {
            this.akq("Required params: accountname, skillname, level");
            return;
        }
        SFGUID sFGUID = this.nan.ash().ako(string);
        if (sFGUID == null) {
            this.akq("'accountname' " + string + " is not valid");
            return;
        }
        int n2 = SFGamelogicInfo.sbz().arm(string2);
        if (n2 <= 0) {
            this.akq("SkillName: " + string2 + " is not valid.");
            return;
        }
        try {
            n = Integer.parseInt(string3.trim());
        }
        catch (NumberFormatException numberFormatException) {
            this.akq("Level '" + string3 + "' is not valid.");
            return;
        }
        gqm gqm2 = (gqm)this.MessageDelegator.aap(4624, this.GUID, sFGUID);
        gqm2.ConfigType = 8;
        gqm2.SkillType = n2;
        gqm2.SkillLevel = n;
        this.MessageDelegator.abd(gqm2);
        String string4 = (String)this.naq.get("displayname");
        if (string4 == null || string4.isEmpty()) {
            string4 = string2;
        }
        nmc nmc2 = new nmc("Your level in " + string4 + " has been set to " + n);
        this.aac(sFGUID, SFChatConstants$ChatNotificationType.NOTIFICATION_ADMIN_PERSONAL_ONSCREEN, nmc2);
        this.ezk();
    }
}

