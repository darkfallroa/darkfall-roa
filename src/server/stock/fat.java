// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;
import spenefett.util.SFGUID;

public class fat
extends awl {
    @Override
    public void initialize() {
        int n2;
        super.initialize();
        String string = (String)this.bmO.get("accountname");
        String string2 = (String)this.bmO.get("skillname");
        String string3 = (String)this.bmO.get("level");
        if (string == null || string2 == null || string3 == null) {
            this.cU("Required params: accountname, skillname, level");
            return;
        }
        SFGUID sFGUID = this.bmK.agj().qS(string);
        if (sFGUID == null) {
            this.cU("'accountname' " + string + " is not valid");
            return;
        }
        int n3 = hsj.bvK().getType(string2);
        if (n3 <= 0) {
            this.cU("SkillName: " + string2 + " is not valid.");
            return;
        }
        try {
            n2 = Integer.parseInt(string3.trim());
        }
        catch (NumberFormatException numberFormatException) {
            this.cU("Level '" + string3 + "' is not valid.");
            return;
        }
        hhh hhh2 = (hhh)this.MessageDelegator.a(4624, this.GUID, sFGUID);
        hhh2.ConfigType = 8;
        hhh2.SkillType = n3;
        hhh2.SkillLevel = n2;
        this.MessageDelegator.w(hhh2);
        fsj fsj2 = new fsj("You level in " + string2 + " has been set to " + n2);
        this.c(sFGUID, SFChatConstants$ChatNotificationType.NOTIFICATION_ADMIN_PERSONAL_ONSCREEN, fsj2);
        this.FS();
    }
}

