// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Map;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;

public class imw
extends awl {
    private int fBj = 0;
    private String K = null;
    private SFGUID L = null;

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.caC()) {
            case 13936: {
                this.a((bhr)sFMessageBase);
                break;
            }
            case 19995: {
                this.a((aju)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    private void a(bhr bhr2) {
        int n2 = -1;
        String[] stringArray = bhr2.getNames();
        if (stringArray != null) {
            for (int i2 = 0; i2 < stringArray.length; ++i2) {
                if (!stringArray[i2].toLowerCase().equals(this.K.toLowerCase())) continue;
                this.K = stringArray[i2];
                n2 = i2;
                break;
            }
        }
        if (n2 > -1) {
            this.L = bhr2.Mo()[n2];
            eui eui2 = (eui)this.MessageDelegator.a(19994, this.GUID, this.L);
            eui2.rx(this.fBj);
            this.MessageDelegator.w(eui2);
        } else {
            this.cU("No clan could be found with the name, '" + this.K + "'!");
        }
    }

    private void a(aju aju2) {
        switch (aju2.getResult()) {
            case 2: {
                Map map2 = kvs.cgz();
                map2.put("Clan Name", this.K);
                map2.put("Result", "Challenge Successfully Aborted!");
                this.c(map2);
                this.FS();
                break;
            }
            case 1: {
                this.cU("The clan , '" + this.K + "', is not in a challenge! Command not valid!");
                break;
            }
            default: {
                this.cU("An unknown error occurred! Command cannot be completed!");
            }
        }
    }

    @Override
    public void initialize() {
        this.K = (String)this.bmO.get("clan_name");
        String string = (String)this.bmO.get("abort_type");
        if (this.K == null || string == null) {
            this.cU("Need 'clan_name' and 'abort_type' ('type' can be any of '0'='Both Clans Draw Abort' or '1'='Silent Single Clan Abort')");
            return;
        }
        try {
            this.fBj = Integer.parseInt(string);
        }
        catch (NumberFormatException numberFormatException) {
            this.fBj = -1;
        }
        if (this.fBj < 0 || this.fBj > 1) {
            this.cU("'abort-Type' invalid! Can only be '0'='Both Clans Draw Abort' or '1'='Silent Single Clan Abort'");
            return;
        }
        tz tz2 = (tz)this.MessageDelegator.a(13935, this.GUID, bvd.cWf);
        this.MessageDelegator.w(tz2);
    }
}

