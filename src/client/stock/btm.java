// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Map;
import spenefett.gamelogic.framework.object.clan.conquest.SFClanConquestConfig;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;

public class btm
extends bte {
    private String gql = null;
    private double nbg = 0.0;

    @Override
    public void initialize() {
        this.gql = (String)this.naq.get("city_name");
        if (this.gql == null) {
            this.akq("Parameter <city_name> is missing!!!");
            return;
        }
        String string = (String)this.naq.get("timer_alteration");
        if (string == null) {
            this.akq("Parameter <timer_alteration> is missing!!!");
            return;
        }
        boolean bl = true;
        if (string.startsWith("-")) {
            bl = false;
            string = string.replace("-", " ").trim();
        } else if (string.startsWith("+")) {
            bl = true;
            string = string.replace("+", " ").trim();
        }
        if (string.contains(":")) {
            int n;
            int n2;
            String[] stringArray = string.split(":");
            int n3 = n2 = stringArray.length == 3 ? 0 : -1;
            int n4 = stringArray.length == 3 ? 1 : (n = stringArray.length == 2 ? 0 : -1);
            int n5 = stringArray.length == 3 ? 2 : (stringArray.length == 2 ? 1 : 0);
            try {
                int n6 = n2 >= 0 ? Integer.parseInt(stringArray[n2].trim()) : 0;
                int n7 = n >= 0 ? Integer.parseInt(stringArray[n].trim()) : 0;
                int n8 = Integer.parseInt(stringArray[n5].trim());
                this.nbg = (double)n6 * 86400.0 + (double)n7 * 3600.0 + (double)n8 * 60.0;
                this.nbg *= (double)(bl ? 1 : -1);
            }
            catch (NumberFormatException numberFormatException) {
                this.akq("timer_alteration parameter '" + string + "' cannot be parsed to a vaild time!!!... Parameter should be in the form '[+|-][dd:][hh:]mm' or '[+|-]x[d|h|m]' (defaults: '+' and Minutes)... [E.g. -1:30 or +20m or 1:2:30 or -1d or 45]");
                return;
            }
        }
        double d = 60.0;
        if (string.endsWith("d")) {
            d = 86400.0;
            string = string.replace("d", " ").trim();
        } else if (string.endsWith("h")) {
            d = 3600.0;
            string = string.replace("h", " ").trim();
        } else if (string.endsWith("m")) {
            d = 60.0;
            string = string.replace("m", " ").trim();
        }
        try {
            int n = Integer.parseInt(string);
            this.nbg = (double)n * d;
            this.nbg *= (double)(bl ? 1 : -1);
        }
        catch (NumberFormatException numberFormatException) {
            this.akq("timer_alteration parameter '" + string + "' cannot be parsed to a vaild time!!!... Parameter should be in the form '[+|-][dd:][hh:]mm' or '[+|-]x[d|h|m]' (defaults: '+' and Minutes)... [E.g. -1:30 or +20m or 1:2:30 or -1d or 45]");
            return;
        }
        this.ezn();
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 18738: {
                this.aaa((ewq)sFMessageBase);
                break;
            }
            case 20016: {
                this.aaa((ffg)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    private void ezn() {
        ewp ewp2 = (ewp)this.MessageDelegator.aap(18737, this.GUID, net.aagg);
        this.MessageDelegator.abd(ewp2);
    }

    private void aba(SFGUID sFGUID, SFGUID sFGUID2) {
        fff fff2 = (fff)this.MessageDelegator.aap(20015, this.GUID, sFGUID);
        fff2.als(sFGUID2);
        fff2.agh(this.nbg);
        this.MessageDelegator.abd(fff2);
    }

    private void aaa(ewq ewq2) {
        for (int i = 0; i < ewq2.aghr.length; ++i) {
            if (ewq2.aghr[i].compareToIgnoreCase(this.gql) != 0) continue;
            this.gql = ewq2.aghr[i];
            if (ewq2.aghw[i].equals(net.boys)) {
                this.akq("City '" + this.gql + "' is neutral!");
                return;
            }
            this.aba(ewq2.aghw[i], ewq2.aght[i]);
            return;
        }
        this.akq("No city can be located matching the name '" + this.gql + "'!!!");
    }

    private void aaa(ffg ffg2) {
        String string = "Adjust timer command for " + this.gql + " ";
        if (ffg2.bsg()) {
            Map map2 = ner.rzk();
            map2.put("City Name", this.gql);
            map2.put("Timer Alteration", SFClanConquestConfig.adg(this.nbg));
            map2.put("Result", string + "completed!");
            this.aal(map2);
            this.ezk();
        } else {
            switch (ffg2.kph()) {
                case 0: {
                    this.akq(string + "failed for an unspecified reason!!!");
                    return;
                }
                case 1: {
                    this.akq(string + "failed because the city is not currently being challenged!!!");
                    return;
                }
                case 4: {
                    this.akq(string + "failed because there is not enough time left on the current phase timer (10s minimum!) to be certain that all attackers would received the instruction before their phase changed!!!");
                    return;
                }
            }
        }
    }
}

