// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Map;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;

public class btg
extends bte {
    private int nas = 0;
    private String fjk = null;
    private SFGUID esz = null;

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 13936: {
                this.aaa((faq)sFMessageBase);
                break;
            }
            case 19995: {
                this.aaa((ffn)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    private void aaa(faq faq2) {
        int n = -1;
        String[] stringArray = faq2.kuu();
        if (stringArray != null) {
            for (int i = 0; i < stringArray.length; ++i) {
                if (!stringArray[i].toLowerCase().equals(this.fjk.toLowerCase())) continue;
                this.fjk = stringArray[i];
                n = i;
                break;
            }
        }
        if (n > -1) {
            this.esz = faq2.btb()[n];
            ffl ffl2 = (ffl)this.MessageDelegator.aap(19994, this.GUID, this.esz);
            ffl2.cme(this.nas);
            this.MessageDelegator.abd(ffl2);
        } else {
            this.akq("No clan could be found with the name, '" + this.fjk + "'!");
        }
    }

    private void aaa(ffn ffn2) {
        switch (ffn2.kph()) {
            case 2: {
                Map map2 = ner.rzk();
                map2.put("Clan Name", this.fjk);
                map2.put("Result", "Challenge Successfully Aborted!");
                this.aal(map2);
                this.ezk();
                break;
            }
            case 1: {
                this.akq("The clan , '" + this.fjk + "', is not in a challenge! Command not valid!");
                break;
            }
            default: {
                this.akq("An unknown error occurred! Command cannot be completed!");
            }
        }
    }

    @Override
    public void initialize() {
        this.fjk = (String)this.naq.get("clan_name");
        String string = (String)this.naq.get("abort_type");
        if (this.fjk == null || string == null) {
            this.akq("Need 'clan_name' and 'abort_type' ('type' can be any of '0'='Both Clans Draw Abort' or '1'='Silent Single Clan Abort')");
            return;
        }
        try {
            this.nas = Integer.parseInt(string);
        }
        catch (NumberFormatException numberFormatException) {
            this.nas = -1;
        }
        if (this.nas < 0 || this.nas > 1) {
            this.akq("'abort-Type' invalid! Can only be '0'='Both Clans Draw Abort' or '1'='Silent Single Clan Abort'");
            return;
        }
        fap fap2 = (fap)this.MessageDelegator.aap(13935, this.GUID, net.aagg);
        this.MessageDelegator.abd(fap2);
    }
}

