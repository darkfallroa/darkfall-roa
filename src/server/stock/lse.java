// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;

public class lse
extends awl {
    @Override
    public void initialize() {
        int n2;
        int n3;
        super.initialize();
        String string = (String)this.bmO.get("character");
        String string2 = (String)this.bmO.get("resourcetype");
        String string3 = (String)this.bmO.get("quantity");
        if (string == null || string2 == null || string3 == null) {
            this.cU("Required parameters: character, resourcetype, quantity");
            return;
        }
        try {
            n3 = Integer.parseInt(string.trim());
        }
        catch (NumberFormatException numberFormatException) {
            this.cU("CharacterID '" + string3 + "' is not valid.");
            return;
        }
        SFGUID sFGUID = null;
        try {
            sFGUID = bvd.jH(n3);
        }
        catch (AssertionError assertionError) {
            this.cU("CharacterID '" + string3 + "' is not valid.");
            return;
        }
        if (sFGUID == null) {
            this.cU("'character' " + n3 + " is not valid");
            return;
        }
        int n4 = hsj.bvJ().getType(string2);
        if (n4 <= 0) {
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
        nArray[0] = n4;
        nArray2[0] = n2;
        ceu2.aMt = nArray2;
        ceu2.ResourceTypes = nArray;
        ceu2.jse = true;
        this.MessageDelegator.w(ceu2);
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

