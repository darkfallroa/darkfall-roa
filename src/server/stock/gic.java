// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;

public class gic
extends awl {
    @Override
    public void initialize() {
        int n2;
        super.initialize();
        String string = (String)this.bmO.get("accountname");
        String string2 = (String)this.bmO.get("resourcetype");
        String string3 = (String)this.bmO.get("quantity");
        if (string == null || string2 == null || string3 == null) {
            this.cU("Required parameters: accountname, resourcetype, quantity");
            return;
        }
        SFGUID sFGUID = this.bmK.agj().qS(string);
        if (sFGUID == null) {
            this.cU("'accountname' " + string + " is not valid");
            return;
        }
        int n3 = hsj.bvJ().getType(string2);
        if (n3 <= 0) {
            this.cU("ResourceType '" + string2 + "' is not valid");
            return;
        }
        try {
            n2 = Integer.parseInt(string3.trim());
        }
        catch (NumberFormatException numberFormatException) {
            this.cU("Quantity '" + string3 + "' is not valid.");
            return;
        }
        if (n2 < 1 || n2 > 100000) {
            this.cU("Quantity must be between 1 and 100000");
            return;
        }
        ceu ceu2 = (ceu)this.MessageDelegator.a(7955, this.getGUID(), sFGUID);
        int[] nArray = new int[1];
        int[] nArray2 = new int[1];
        nArray[0] = n3;
        nArray2[0] = n2;
        ceu2.aMt = nArray2;
        ceu2.ResourceTypes = nArray;
        ceu2.jse = true;
        this.MessageDelegator.w(ceu2);
        fsj fsj2 = new fsj("You have been granted a gift by an admin. Check your backpack.");
        this.c(sFGUID, SFChatConstants$ChatNotificationType.NOTIFICATION_ADMIN_PERSONAL_ONSCREEN, fsj2);
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.caC()) {
            case 11034: {
                this.cU("Could not reach the PSO of the player.");
                break;
            }
            case 7956: {
                lmd lmd2 = (lmd)sFMessageBase;
                if (!lmd2.lny) {
                    this.cU("Could not create the resource on the recipient.");
                    return;
                }
                this.FS();
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }
}

