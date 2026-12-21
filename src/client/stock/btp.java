// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Map;
import spenefett.gamelogic.framework.object.clan.conquest.SFClanConquestConfig;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;

public class btp
extends bte {
    private String gql = null;
    private double nbk = 0.0;

    @Override
    public void initialize() {
        this.gql = (String)this.naq.get("city_name");
        if (this.gql == null) {
            this.akq("Parameter <city_name> is missing!!!");
            return;
        }
        String string = (String)this.naq.get("grace_period");
        if (string == null) {
            this.akq("Parameter <grace_period> is missing!!!");
            return;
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
                this.nbk = (double)n6 * 86400.0 + (double)n7 * 3600.0 + (double)n8 * 60.0;
            }
            catch (NumberFormatException numberFormatException) {
                this.akq("grace_period parameter '" + string + "' cannot be parsed to a vaild time!!!... Parameter should be in the form '[dd:][hh:]mm' or 'x[d|h|m]' (defaults: Minutes)... [E.g. 1:30 or 20m or 1:2:30 or 1d or 45]");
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
            this.nbk = (double)n * d;
        }
        catch (NumberFormatException numberFormatException) {
            this.akq("grace_period parameter '" + string + "' cannot be parsed to a vaild time!!!... Parameter should be in the form '[dd:][hh:]mm' or 'x[d|h|m]' (defaults: Minutes)... [E.g. 1:30 or 20m or 1:2:30 or 1d or 45]");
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
            case 20019: {
                this.aaa((fgz)sFMessageBase);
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

    private void abb(SFGUID sFGUID, SFGUID sFGUID2) {
        fgy fgy2 = (fgy)this.MessageDelegator.aap(20018, this.GUID, sFGUID);
        fgy2.als(sFGUID2);
        fgy2.agp(this.nbk);
        this.MessageDelegator.abd(fgy2);
    }

    private void aaa(ewq ewq2) {
        for (int i = 0; i < ewq2.aghr.length; ++i) {
            if (ewq2.aghr[i].compareToIgnoreCase(this.gql) != 0) continue;
            this.gql = ewq2.aghr[i];
            if (ewq2.aghw[i].equals(net.boys)) {
                this.akq("City '" + this.gql + "' is neutral!");
                return;
            }
            this.abb(ewq2.aghw[i], ewq2.aght[i]);
            return;
        }
        this.akq("No city can be located matching the name '" + this.gql + "'!!!");
    }

    private void aaa(fgz fgz2) {
        String string = "Set grace period command for " + this.gql + " ";
        if (fgz2.bsg()) {
            Map map2 = ner.rzk();
            map2.put("City Name", this.gql);
            map2.put("Grace Period", SFClanConquestConfig.adg(this.nbk));
            map2.put("Result", string + "completed!");
            this.aal(map2);
            this.ezk();
        } else {
            switch (fgz2.kph()) {
                case 0: {
                    this.akq(string + "failed for an unspecified reason!!!");
                    return;
                }
                case 2: {
                    this.akq(string + "failed because the city is currently being challenged!!!");
                    return;
                }
            }
        }
    }
}

