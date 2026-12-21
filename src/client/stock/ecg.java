// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.Map;
import java.util.StringTokenizer;
import spenefett.gamelogic.darkfall.SFDarkfallConstants;
import spenefett.gamelogic.framework.webgate.Filters$NewsReelFilters;
import spenefett.gamelogic.framework.webgate.Filters$NewsReelTimeFilters;
import spenefett.util.SFGUID;

public class ecg
extends ebw {
    private int abaw = -1;
    private int aboc = -1;
    private int abod = -1;
    private int aboe = -1;
    private int abof = -1;
    private int abog = -1;
    private int aboh = -1;
    private int aboi = -1;
    private int[] aazw = null;
    private int aazx = -1;
    private boolean aboj = false;
    private String abok = null;
    private int[] abol = null;
    private String abom = null;
    private int[] abon = null;
    private int[] aboo = null;
    private int[] abop = null;
    private int[] aboq = null;
    private int abor = -1;
    private int lnp = -1;
    private int abos = -1;
    private int abot = -1;
    private String fjk = null;
    private SFGUID esz = null;
    private SFGUID aayw = null;
    private SFGUID lms = null;
    private String gql = null;
    private int abou = -1;

    public ecg(Map map2) {
        super(map2);
    }

    public int[] klz() {
        String string;
        if (this.aboo == null && (string = (String)this.kla().get(ebs.atr("ApplicationState"))) != null && !string.trim().equals("")) {
            String string2 = null;
            try {
                StringTokenizer stringTokenizer = new StringTokenizer(string, ":", false);
                this.aboo = new int[stringTokenizer.countTokens()];
                int n = 0;
                while (stringTokenizer.hasMoreTokens()) {
                    try {
                        string2 = stringTokenizer.nextToken();
                        this.aboo[n] = Integer.parseInt(string2);
                        ++n;
                    }
                    catch (NumberFormatException numberFormatException) {
                        this.aboo = null;
                        break;
                    }
                }
            }
            catch (NullPointerException nullPointerException) {
                this.aboo = null;
            }
        }
        if (this.aboo == null || this.aboo.length > 20) {
            return null;
        }
        return (int[])this.aboo.clone();
    }

    public int kma() {
        if (this.abor == -1) {
            try {
                this.abor = Integer.parseInt((String)this.kla().get(ebs.atr("GuardPolicy")));
            }
            catch (Exception exception) {
                this.abor = -1;
            }
        }
        return this.abor;
    }

    public int kmb() {
        if (this.abou == -1) {
            try {
                this.abou = Integer.parseInt((String)this.kla().get(ebs.atr("ClanBankPolicy")));
            }
            catch (Exception exception) {
                this.abou = -1;
            }
        }
        return this.abou;
    }

    public int kmc() {
        if (this.abos == -1) {
            try {
                this.abos = Integer.parseInt((String)this.kla().get(ebs.atr("RequestedRank")));
            }
            catch (Exception exception) {
                this.abos = -1;
            }
        }
        return this.abos;
    }

    public int kmd() {
        if (this.abot == -1) {
            try {
                this.abot = Integer.parseInt((String)this.kla().get(ebs.atr("PoliticAffiliationType")));
            }
            catch (Exception exception) {
                this.abot = -1;
            }
        }
        return this.abot;
    }

    public int kme() {
        if (this.abaw == -1) {
            try {
                this.abaw = Integer.parseInt((String)this.kla().get(ebs.atr("TypeFilter")));
            }
            catch (NumberFormatException numberFormatException) {
                this.abaw = 1;
            }
        }
        return this.abaw;
    }

    public int kmf() {
        if (this.aboc == -1) {
            try {
                this.aboc = Integer.parseInt((String)this.kla().get(ebs.atr("StatusFilter")));
            }
            catch (NumberFormatException numberFormatException) {
                this.aboc = 1;
            }
        }
        return this.aboc;
    }

    public int kmg() {
        if (this.abod == -1) {
            try {
                this.abod = Integer.parseInt((String)this.kla().get(ebs.atr("ChallengeFilter")));
            }
            catch (NumberFormatException numberFormatException) {
                this.abod = 1;
            }
        }
        return this.abod;
    }

    public int kmh() {
        if (this.aboe == -1) {
            try {
                this.aboe = Integer.parseInt((String)this.kla().get(ebs.atr("CityHamletFilter")));
            }
            catch (NumberFormatException numberFormatException) {
                this.aboe = 1;
            }
        }
        return this.aboe;
    }

    public int kmi() {
        if (this.abog == -1) {
            try {
                this.abog = Integer.parseInt((String)this.kla().get(ebs.atr("StructureStateFilter")));
            }
            catch (NumberFormatException numberFormatException) {
                this.abog = 1;
            }
        }
        return this.abog;
    }

    public int kmj() {
        if (this.abof == -1) {
            try {
                this.abof = Integer.parseInt((String)this.kla().get(ebs.atr("CityHamletStatusFilter")));
            }
            catch (NumberFormatException numberFormatException) {
                this.abof = 1;
            }
        }
        return this.abof;
    }

    public int kmk() {
        if (this.aboi == -1) {
            try {
                this.aboi = Integer.parseInt((String)this.kla().get(ebs.atr("PoliticFilter")));
            }
            catch (NumberFormatException numberFormatException) {
                this.aboi = 1;
            }
        }
        return this.aboi;
    }

    public int kml() {
        if (this.aboh == -1) {
            try {
                this.aboh = Integer.parseInt((String)this.kla().get(ebs.atr("SourceClanFilter")));
            }
            catch (NumberFormatException numberFormatException) {
                this.aboh = 1;
            }
        }
        return this.aboh;
    }

    public int[] kmm() {
        String string;
        if (this.aazw == null && (string = (String)this.kla().get(ebs.atr("NewsReelFilter"))) != null && !string.trim().equals("")) {
            String string2 = null;
            try {
                StringTokenizer stringTokenizer = new StringTokenizer(string, ":", false);
                this.aazw = new int[stringTokenizer.countTokens()];
                int n = 0;
                while (stringTokenizer.hasMoreTokens()) {
                    try {
                        string2 = stringTokenizer.nextToken();
                        int n2 = Integer.parseInt(string2);
                        if (!Filters$NewsReelFilters.isValidOrdinal(n2)) {
                            this.aazw = null;
                            break;
                        }
                        this.aazw[n] = n2;
                        ++n;
                    }
                    catch (NumberFormatException numberFormatException) {
                        nhv.aav(5, "SFWebGateClanXMLParser", "getNewsReelFilter() Invalid Target Current Filter : " + string2);
                        this.aazw = null;
                        break;
                    }
                }
            }
            catch (NullPointerException nullPointerException) {
                nhv.aav(5, "SFWebGateClanXMLParser", "getNewsReelFilter() Invalid Target Current Filter : " + string2);
                this.aazw = null;
            }
        }
        return this.aazw;
    }

    public int kmn() {
        if (this.aazx == -1) {
            try {
                this.aazx = Integer.parseInt((String)this.kla().get(ebs.atr("TimeFilter")));
            }
            catch (NumberFormatException numberFormatException) {
                this.aazx = Filters$NewsReelTimeFilters.ONE_DAY.ordinal();
            }
        }
        return this.aazx;
    }

    public int eii() {
        if (this.lnp == -1) {
            try {
                this.lnp = Integer.parseInt((String)this.kla().get(ebs.atr("ChallengeID")));
            }
            catch (NumberFormatException numberFormatException) {
                this.lnp = 1;
            }
        }
        return this.lnp;
    }

    public SFGUID bod() {
        if (this.lms == null) {
            try {
                int n = Integer.parseInt((String)this.kla().get(ebs.atr("CityID")));
                this.lms = ebr.chl(n);
            }
            catch (NumberFormatException numberFormatException) {
                this.lms = null;
            }
        }
        return this.lms;
    }

    public int[] kmo() {
        String string;
        if (this.abop == null && (string = (String)this.kla().get(ebs.atr("TargetsCurrentRanks"))) != null && !string.trim().equals("")) {
            String string2 = null;
            try {
                StringTokenizer stringTokenizer = new StringTokenizer(string, ":", false);
                this.abop = new int[stringTokenizer.countTokens()];
                int n = 0;
                while (stringTokenizer.hasMoreTokens()) {
                    try {
                        string2 = stringTokenizer.nextToken();
                        this.abop[n] = Integer.parseInt(string2);
                        ++n;
                    }
                    catch (NumberFormatException numberFormatException) {
                        this.abop = null;
                        break;
                    }
                }
            }
            catch (NullPointerException nullPointerException) {
                this.abop = null;
            }
        }
        if (this.abop == null || this.abop.length > 20) {
            return null;
        }
        return (int[])this.abop.clone();
    }

    public int[] kmp() {
        String string;
        if (this.aboq == null && (string = (String)this.kla().get(ebs.atr("TargetsNewRanks"))) != null && !string.trim().equals("")) {
            String string2 = null;
            try {
                StringTokenizer stringTokenizer = new StringTokenizer(string, ":", false);
                this.aboq = new int[stringTokenizer.countTokens()];
                int n = 0;
                while (stringTokenizer.hasMoreTokens()) {
                    try {
                        string2 = stringTokenizer.nextToken();
                        this.aboq[n] = Integer.parseInt(string2);
                        ++n;
                    }
                    catch (NumberFormatException numberFormatException) {
                        this.aboq = null;
                        break;
                    }
                }
            }
            catch (NullPointerException nullPointerException) {
                this.aboq = null;
            }
        }
        if (this.aboq == null || this.aboq.length > 20) {
            return null;
        }
        return (int[])this.aboq.clone();
    }

    public SFGUID auz() {
        if (this.esz == null) {
            try {
                int n = Integer.parseInt((String)this.kla().get(ebs.atr("ClanID")));
                this.esz = ebr.chk(n);
            }
            catch (NumberFormatException numberFormatException) {
                this.esz = null;
            }
        }
        return this.esz;
    }

    public SFGUID kmq() {
        if (this.aayw == null) {
            try {
                int n = Integer.parseInt((String)this.kla().get(ebs.atr("TargetClanID")));
                this.aayw = ebr.chk(n);
            }
            catch (NumberFormatException numberFormatException) {
                this.aayw = null;
            }
        }
        return this.aayw;
    }

    public boolean kmr() {
        try {
            String string = (String)this.kla().get(ebs.atr("ConfigurationsAcceptMembers"));
            if (string != null) {
                int n = Integer.parseInt(string);
                this.aboj = n == 1;
            }
        }
        catch (NumberFormatException numberFormatException) {
            this.aboj = false;
        }
        return this.aboj;
    }

    public String kms() {
        if (this.abok == null) {
            this.abok = (String)this.kla().get(ebs.atr("ConfigurationsRace"));
            if (this.abok == null) {
                this.abon = null;
                return null;
            }
            ArrayList arrayList = ner.rzj();
            String[] stringArray = this.abok.split(":");
            this.abol = new int[stringArray.length];
            for (int i = 0; i < stringArray.length; ++i) {
                String string = stringArray[i];
                if (string == null) {
                    this.abol = null;
                    return null;
                }
                if (arrayList.contains(string)) {
                    this.abol = null;
                    return null;
                }
                arrayList.add(string);
                try {
                    int n = Integer.parseInt(string);
                    if (!SFDarkfallConstants.aak(n)) {
                        this.abol = null;
                        return null;
                    }
                    this.abol[i] = n;
                    continue;
                }
                catch (NumberFormatException numberFormatException) {
                    this.abol = null;
                    return null;
                }
            }
        }
        return this.abok;
    }

    public int[] kmt() {
        return this.abol;
    }

    public String kmu() {
        if (this.abom == null) {
            this.abom = (String)this.kla().get(ebs.atr("ConfigurationsAlignments"));
            if (this.abom == null) {
                this.abon = null;
                return null;
            }
            ArrayList arrayList = ner.rzj();
            String[] stringArray = this.abom.split(":");
            this.abon = new int[stringArray.length];
            for (int i = 0; i < stringArray.length; ++i) {
                String string = stringArray[i];
                if (string == null) {
                    this.abon = null;
                    return null;
                }
                if (arrayList.contains(string)) {
                    this.abon = null;
                    return null;
                }
                arrayList.add(string);
                try {
                    int n = Integer.parseInt(string);
                    if (n != 1 && n != -1) {
                        this.abon = null;
                        return null;
                    }
                    this.abon[i] = n;
                    continue;
                }
                catch (NumberFormatException numberFormatException) {
                    this.abon = null;
                    return null;
                }
            }
        }
        return this.abom;
    }

    public int[] kmv() {
        return this.abon;
    }

    public String awc() {
        if (this.fjk != null) {
            return this.fjk;
        }
        this.fjk = (String)this.kla().get(ebs.atr("ClanName"));
        this.fjk = this.atu(this.fjk);
        return this.fjk;
    }

    public String dxa() {
        if (this.gql != null) {
            return this.gql;
        }
        this.gql = (String)this.kla().get(ebs.atr("CityName"));
        this.gql = this.atu(this.gql);
        return this.gql;
    }
}

