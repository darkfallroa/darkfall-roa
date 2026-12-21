// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;
import spenefett.util.SFGUID;

public class fha
extends awl {
    @Override
    public void initialize() {
        Object object;
        super.initialize();
        String string = (String)this.bmO.get("accountname");
        String string2 = (String)this.bmO.get("attributename");
        String string3 = (String)this.bmO.get("value");
        if (string == null || string2 == null || string3 == null) {
            this.cU("Required params: accountname, attributename, value");
            return;
        }
        SFGUID sFGUID = this.bmK.agj().qS(string);
        if (sFGUID == null) {
            this.cU("'accountname' " + string + " is not valid");
            return;
        }
        int n2 = nc.ai(string2);
        if (n2 <= 0) {
            this.cU("AttributeName '" + string2 + "' is not valid.");
            return;
        }
        int n3 = nc.bf(n2);
        dsy dsy2 = null;
        switch (n3) {
            case 0: {
                boolean bl2;
                try {
                    bl2 = Boolean.parseBoolean(string3.trim());
                }
                catch (NumberFormatException numberFormatException) {
                    this.cU("Value '" + string3 + "' is not valid.");
                    return;
                }
                object = new exf();
                ((dsy)object).setType(n2);
                ((exf)object).hL(bl2);
                dsy2 = object;
                break;
            }
            case 2: {
                float f2 = 0.0f;
                try {
                    f2 = Float.valueOf(string3).floatValue();
                }
                catch (NumberFormatException numberFormatException) {
                    this.cU("Value '" + string3 + "' is not valid.");
                    return;
                }
                cds cds2 = (cds)this.MessageDelegator.a(10755, this.GUID, sFGUID);
                cds2.cpc = 2;
                cds2.AttributeType = n2;
                cds2.dzS = f2;
                this.MessageDelegator.w(cds2);
                return;
            }
            case 3: {
                int n4 = 0;
                try {
                    n4 = Integer.valueOf(string3);
                }
                catch (NumberFormatException numberFormatException) {
                    this.cU("Value '" + string3 + "' is not valid.");
                    return;
                }
                object = new biu();
                ((dsy)object).setType(n2);
                ((biu)object).hT(n4);
                dsy2 = object;
                break;
            }
            case 7: {
                String string4 = string3;
                object = new eme();
                ((dsy)object).setType(n2);
                ((eme)object).ib(string4);
                dsy2 = object;
                break;
            }
            default: {
                this.cU("Invalid datatype provided");
                return;
            }
        }
        cn cn2 = (cn)this.MessageDelegator.a(10757, this.GUID, sFGUID);
        cn2.dF = dsy2;
        this.MessageDelegator.w(cn2);
        object = new fsj("You level in " + string2 + " has been set to " + string3);
        this.c(sFGUID, SFChatConstants$ChatNotificationType.NOTIFICATION_ADMIN_PERSONAL_ONSCREEN, new hbe[]{object});
        this.FS();
    }
}

