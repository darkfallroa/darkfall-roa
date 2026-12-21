// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;
import spenefett.util.SFGamelogicInfo;

public class bug
extends bte {
    @Override
    public void initialize() {
        int n;
        super.initialize();
        String string = (String)this.naq.get("accountname");
        String string2 = (String)this.naq.get("resourcetype");
        String string3 = (String)this.naq.get("quantity");
        if (string == null || string2 == null || string3 == null) {
            this.akq("Required parameters: accountname, resourcetype, quantity");
            return;
        }
        SFGUID sFGUID = this.nan.ash().ako(string);
        if (sFGUID == null) {
            this.akq("'accountname' " + string + " is not valid");
            return;
        }
        int n2 = SFGamelogicInfo.sby().arm(string2);
        if (n2 <= 0) {
            this.akq("ResourceType '" + string2 + "' is not valid");
            return;
        }
        try {
            n = Integer.parseInt(string3.trim());
        }
        catch (NumberFormatException numberFormatException) {
            this.akq("Quantity '" + string3 + "' is not valid.");
            return;
        }
        if (n < 1 || n > 100000) {
            this.akq("Quantity must be between 1 and 100000");
            return;
        }
        fww fww2 = (fww)this.MessageDelegator.aap(7955, this.getGUID(), sFGUID);
        int[] nArray = new int[1];
        int[] nArray2 = new int[1];
        nArray[0] = n2;
        nArray2[0] = n;
        fww2.ahtg = nArray2;
        fww2.ResourceTypes = nArray;
        fww2.acom = true;
        this.MessageDelegator.abd(fww2);
        nmc nmc2 = new nmc("You have been granted a gift by an admin. Check your backpack.");
        this.aac(sFGUID, SFChatConstants$ChatNotificationType.NOTIFICATION_ADMIN_PERSONAL_ONSCREEN, nmc2);
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 11034: {
                this.akq("Could not reach the PSO of the player.");
                break;
            }
            case 7956: {
                fwx fwx2 = (fwx)sFMessageBase;
                if (!fwx2.aikq) {
                    this.akq("Could not create the resource on the recipient.");
                    return;
                }
                this.ezk();
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }
}

