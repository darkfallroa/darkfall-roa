// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.attribute.SFAttributeTypes;
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;
import spenefett.util.SFGUID;

public class btd
extends bte {
    @Override
    public void initialize() {
        Object object;
        super.initialize();
        String string = (String)this.naq.get("accountname");
        String string2 = (String)this.naq.get("attributename");
        String string3 = (String)this.naq.get("value");
        if (string == null || string2 == null || string3 == null) {
            this.akq("Required params: accountname, attributename, value");
            return;
        }
        SFGUID sFGUID = this.nan.ash().ako(string);
        if (sFGUID == null) {
            this.akq("'accountname' " + string + " is not valid");
            return;
        }
        int n = SFAttributeTypes.ace(string2);
        if (n <= 0) {
            this.akq("AttributeName '" + string2 + "' is not valid.");
            return;
        }
        int n2 = SFAttributeTypes.adw(n);
        afm afm2 = null;
        switch (n2) {
            case 0: {
                boolean bl;
                try {
                    bl = Boolean.parseBoolean(string3.trim());
                }
                catch (NumberFormatException numberFormatException) {
                    this.akq("Value '" + string3 + "' is not valid.");
                    return;
                }
                object = new afs();
                ((afm)object).setType(n);
                ((afs)object).acc(bl);
                afm2 = object;
                break;
            }
            case 2: {
                float f = 0.0f;
                try {
                    f = Float.valueOf(string3).floatValue();
                }
                catch (NumberFormatException numberFormatException) {
                    this.akq("Value '" + string3 + "' is not valid.");
                    return;
                }
                eoc eoc2 = (eoc)this.MessageDelegator.aap(10755, this.GUID, sFGUID);
                eoc2.afrw = 2;
                eoc2.AttributeType = n;
                eoc2.afrx = f;
                this.MessageDelegator.abd(eoc2);
                return;
            }
            case 3: {
                int n3 = 0;
                try {
                    n3 = Integer.valueOf(string3);
                }
                catch (NumberFormatException numberFormatException) {
                    this.akq("Value '" + string3 + "' is not valid.");
                    return;
                }
                object = new afx();
                ((afm)object).setType(n);
                ((afx)object).aet(n3);
                afm2 = object;
                break;
            }
            case 7: {
                String string4 = string3;
                object = new agi();
                ((afm)object).setType(n);
                ((agi)object).ach(string4);
                afm2 = object;
                break;
            }
            default: {
                this.akq("Invalid datatype provided");
                return;
            }
        }
        eof eof2 = (eof)this.MessageDelegator.aap(10757, this.GUID, sFGUID);
        eof2.gqd = afm2;
        this.MessageDelegator.abd(eof2);
        object = new nmc("You level in " + string2 + " has been set to " + string3);
        this.aac(sFGUID, SFChatConstants$ChatNotificationType.NOTIFICATION_ADMIN_PERSONAL_ONSCREEN, new nlg[]{object});
        this.ezk();
    }
}

