// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.Map;
import java.util.StringTokenizer;
import spenefett.gamelogic.framework.webgate.Filters$NewsReelFilters;
import spenefett.gamelogic.framework.webgate.Filters$NewsReelTimeFilters;
import spenefett.util.SFGUID;

public class itu
extends huy {
    private int eNI = -1;
    private int blC = -1;
    private int blB = -1;
    private int o = -1;
    private int jhf = -1;
    private int p = -1;
    private int jax = -1;
    private int hJS = -1;
    private int[] ilP = null;
    private int ilQ = -1;
    private boolean ms = false;
    private String jhg = null;
    private int[] jhh = null;
    private String jhi = null;
    private int[] jhj = null;
    private int[] jhk = null;
    private int[] bwG = null;
    private int[] bwH = null;
    private int jhl = -1;
    private int glu = -1;
    private int jhm = -1;
    private int jhn = -1;
    private String K = null;
    private SFGUID L = null;
    private SFGUID abE = null;
    private SFGUID kb = null;
    private String fG = null;
    private int lGp = -1;

    public itu(Map map2) {
        super(map2);
    }

    public int[] bJK() {
        String string;
        if (this.jhk == null && (string = (String)this.bxX().get(fin.iW("ApplicationState"))) != null && !string.trim().equals("")) {
            String string2 = null;
            try {
                StringTokenizer stringTokenizer = new StringTokenizer(string, ":", false);
                this.jhk = new int[stringTokenizer.countTokens()];
                int n2 = 0;
                while (stringTokenizer.hasMoreTokens()) {
                    try {
                        string2 = stringTokenizer.nextToken();
                        this.jhk[n2] = Integer.parseInt(string2);
                        ++n2;
                    }
                    catch (NumberFormatException numberFormatException) {
                        this.jhk = null;
                        break;
                    }
                }
            }
            catch (NullPointerException nullPointerException) {
                this.jhk = null;
            }
        }
        if (this.jhk == null || this.jhk.length > 20) {
            return null;
        }
        return (int[])this.jhk.clone();
    }

    public int aEk() {
        if (this.jhl == -1) {
            try {
                this.jhl = Integer.parseInt((String)this.bxX().get(fin.iW("GuardPolicy")));
            }
            catch (Exception exception) {
                this.jhl = -1;
            }
        }
        return this.jhl;
    }

    public int bXb() {
        if (this.lGp == -1) {
            try {
                this.lGp = Integer.parseInt((String)this.bxX().get(fin.iW("ClanBankPolicy")));
            }
            catch (Exception exception) {
                this.lGp = -1;
            }
        }
        return this.lGp;
    }

    public int bJL() {
        if (this.jhm == -1) {
            try {
                this.jhm = Integer.parseInt((String)this.bxX().get(fin.iW("RequestedRank")));
            }
            catch (Exception exception) {
                this.jhm = -1;
            }
        }
        return this.jhm;
    }

    public int bJM() {
        if (this.jhn == -1) {
            try {
                this.jhn = Integer.parseInt((String)this.bxX().get(fin.iW("PoliticAffiliationType")));
            }
            catch (Exception exception) {
                this.jhn = -1;
            }
        }
        return this.jhn;
    }

    public int bJN() {
        if (this.eNI == -1) {
            try {
                this.eNI = Integer.parseInt((String)this.bxX().get(fin.iW("TypeFilter")));
            }
            catch (NumberFormatException numberFormatException) {
                this.eNI = 1;
            }
        }
        return this.eNI;
    }

    public int bJO() {
        if (this.blC == -1) {
            try {
                this.blC = Integer.parseInt((String)this.bxX().get(fin.iW("StatusFilter")));
            }
            catch (NumberFormatException numberFormatException) {
                this.blC = 1;
            }
        }
        return this.blC;
    }

    public int bJP() {
        if (this.blB == -1) {
            try {
                this.blB = Integer.parseInt((String)this.bxX().get(fin.iW("ChallengeFilter")));
            }
            catch (NumberFormatException numberFormatException) {
                this.blB = 1;
            }
        }
        return this.blB;
    }

    public int bJQ() {
        if (this.o == -1) {
            try {
                this.o = Integer.parseInt((String)this.bxX().get(fin.iW("CityHamletFilter")));
            }
            catch (NumberFormatException numberFormatException) {
                this.o = 1;
            }
        }
        return this.o;
    }

    public int bJR() {
        if (this.p == -1) {
            try {
                this.p = Integer.parseInt((String)this.bxX().get(fin.iW("StructureStateFilter")));
            }
            catch (NumberFormatException numberFormatException) {
                this.p = 1;
            }
        }
        return this.p;
    }

    public int bJS() {
        if (this.jhf == -1) {
            try {
                this.jhf = Integer.parseInt((String)this.bxX().get(fin.iW("CityHamletStatusFilter")));
            }
            catch (NumberFormatException numberFormatException) {
                this.jhf = 1;
            }
        }
        return this.jhf;
    }

    public int bJT() {
        if (this.hJS == -1) {
            try {
                this.hJS = Integer.parseInt((String)this.bxX().get(fin.iW("PoliticFilter")));
            }
            catch (NumberFormatException numberFormatException) {
                this.hJS = 1;
            }
        }
        return this.hJS;
    }

    public int bJU() {
        if (this.jax == -1) {
            try {
                this.jax = Integer.parseInt((String)this.bxX().get(fin.iW("SourceClanFilter")));
            }
            catch (NumberFormatException numberFormatException) {
                this.jax = 1;
            }
        }
        return this.jax;
    }

    public int[] bJV() {
        String string;
        if (this.ilP == null && (string = (String)this.bxX().get(fin.iW("NewsReelFilter"))) != null && !string.trim().equals("")) {
            String string2 = null;
            try {
                StringTokenizer stringTokenizer = new StringTokenizer(string, ":", false);
                this.ilP = new int[stringTokenizer.countTokens()];
                int n2 = 0;
                while (stringTokenizer.hasMoreTokens()) {
                    try {
                        string2 = stringTokenizer.nextToken();
                        int n3 = Integer.parseInt(string2);
                        if (!Filters$NewsReelFilters.isValidOrdinal(n3)) {
                            this.ilP = null;
                            break;
                        }
                        this.ilP[n2] = n3;
                        ++n2;
                    }
                    catch (NumberFormatException numberFormatException) {
                        dkh.c(5, "SFWebGateClanXMLParser", "getNewsReelFilter() Invalid Target Current Filter : " + string2);
                        this.ilP = null;
                        break;
                    }
                }
            }
            catch (NullPointerException nullPointerException) {
                dkh.c(5, "SFWebGateClanXMLParser", "getNewsReelFilter() Invalid Target Current Filter : " + string2);
                this.ilP = null;
            }
        }
        return this.ilP;
    }

    public int bJW() {
        if (this.ilQ == -1) {
            try {
                this.ilQ = Integer.parseInt((String)this.bxX().get(fin.iW("TimeFilter")));
            }
            catch (NumberFormatException numberFormatException) {
                this.ilQ = Filters$NewsReelTimeFilters.ONE_DAY.ordinal();
            }
        }
        return this.ilQ;
    }

    public int bJX() {
        if (this.glu == -1) {
            try {
                this.glu = Integer.parseInt((String)this.bxX().get(fin.iW("ChallengeID")));
            }
            catch (NumberFormatException numberFormatException) {
                this.glu = 1;
            }
        }
        return this.glu;
    }

    public SFGUID el() {
        if (this.kb == null) {
            try {
                int n2 = Integer.parseInt((String)this.bxX().get(fin.iW("CityID")));
                this.kb = hdg.yV(n2);
            }
            catch (NumberFormatException numberFormatException) {
                this.kb = null;
            }
        }
        return this.kb;
    }

    public int[] bJY() {
        String string;
        if (this.bwG == null && (string = (String)this.bxX().get(fin.iW("TargetsCurrentRanks"))) != null && !string.trim().equals("")) {
            String string2 = null;
            try {
                StringTokenizer stringTokenizer = new StringTokenizer(string, ":", false);
                this.bwG = new int[stringTokenizer.countTokens()];
                int n2 = 0;
                while (stringTokenizer.hasMoreTokens()) {
                    try {
                        string2 = stringTokenizer.nextToken();
                        this.bwG[n2] = Integer.parseInt(string2);
                        ++n2;
                    }
                    catch (NumberFormatException numberFormatException) {
                        this.bwG = null;
                        break;
                    }
                }
            }
            catch (NullPointerException nullPointerException) {
                this.bwG = null;
            }
        }
        if (this.bwG == null || this.bwG.length > 20) {
            return null;
        }
        return (int[])this.bwG.clone();
    }

    public int[] bJZ() {
        String string;
        if (this.bwH == null && (string = (String)this.bxX().get(fin.iW("TargetsNewRanks"))) != null && !string.trim().equals("")) {
            String string2 = null;
            try {
                StringTokenizer stringTokenizer = new StringTokenizer(string, ":", false);
                this.bwH = new int[stringTokenizer.countTokens()];
                int n2 = 0;
                while (stringTokenizer.hasMoreTokens()) {
                    try {
                        string2 = stringTokenizer.nextToken();
                        this.bwH[n2] = Integer.parseInt(string2);
                        ++n2;
                    }
                    catch (NumberFormatException numberFormatException) {
                        this.bwH = null;
                        break;
                    }
                }
            }
            catch (NullPointerException nullPointerException) {
                this.bwH = null;
            }
        }
        if (this.bwH == null || this.bwH.length > 20) {
            return null;
        }
        return (int[])this.bwH.clone();
    }

    public SFGUID nu() {
        if (this.L == null) {
            try {
                int n2 = Integer.parseInt((String)this.bxX().get(fin.iW("ClanID")));
                this.L = hdg.yU(n2);
            }
            catch (NumberFormatException numberFormatException) {
                this.L = null;
            }
        }
        return this.L;
    }

    public SFGUID bKa() {
        if (this.abE == null) {
            try {
                int n2 = Integer.parseInt((String)this.bxX().get(fin.iW("TargetClanID")));
                this.abE = hdg.yU(n2);
            }
            catch (NumberFormatException numberFormatException) {
                this.abE = null;
            }
        }
        return this.abE;
    }

    public boolean bKb() {
        try {
            String string = (String)this.bxX().get(fin.iW("ConfigurationsAcceptMembers"));
            if (string != null) {
                int n2 = Integer.parseInt(string);
                this.ms = n2 == 1;
            }
        }
        catch (NumberFormatException numberFormatException) {
            this.ms = false;
        }
        return this.ms;
    }

    public String bKc() {
        if (this.jhg == null) {
            this.jhg = (String)this.bxX().get(fin.iW("ConfigurationsRace"));
            if (this.jhg == null) {
                this.jhj = null;
                return null;
            }
            ArrayList arrayList = kvs.cgy();
            String[] stringArray = this.jhg.split(":");
            this.jhh = new int[stringArray.length];
            for (int i2 = 0; i2 < stringArray.length; ++i2) {
                String string = stringArray[i2];
                if (string == null) {
                    this.jhh = null;
                    return null;
                }
                if (arrayList.contains(string)) {
                    this.jhh = null;
                    return null;
                }
                arrayList.add(string);
                try {
                    int n2 = Integer.parseInt(string);
                    if (!igs.Cp(n2)) {
                        this.jhh = null;
                        return null;
                    }
                    this.jhh[i2] = n2;
                    continue;
                }
                catch (NumberFormatException numberFormatException) {
                    this.jhh = null;
                    return null;
                }
            }
        }
        return this.jhg;
    }

    public int[] bKd() {
        return this.jhh;
    }

    public String bKe() {
        if (this.jhi == null) {
            this.jhi = (String)this.bxX().get(fin.iW("ConfigurationsAlignments"));
            if (this.jhi == null) {
                this.jhj = null;
                return null;
            }
            ArrayList arrayList = kvs.cgy();
            String[] stringArray = this.jhi.split(":");
            this.jhj = new int[stringArray.length];
            for (int i2 = 0; i2 < stringArray.length; ++i2) {
                String string = stringArray[i2];
                if (string == null) {
                    this.jhj = null;
                    return null;
                }
                if (arrayList.contains(string)) {
                    this.jhj = null;
                    return null;
                }
                arrayList.add(string);
                try {
                    int n2 = Integer.parseInt(string);
                    if (n2 != 1 && n2 != -1) {
                        this.jhj = null;
                        return null;
                    }
                    this.jhj[i2] = n2;
                    continue;
                }
                catch (NumberFormatException numberFormatException) {
                    this.jhj = null;
                    return null;
                }
            }
        }
        return this.jhi;
    }

    public int[] bKf() {
        return this.jhj;
    }

    public String oP() {
        if (this.K != null) {
            return this.K;
        }
        this.K = (String)this.bxX().get(fin.iW("ClanName"));
        this.K = this.mI(this.K);
        return this.K;
    }

    public String pe() {
        if (this.fG != null) {
            return this.fG;
        }
        this.fG = (String)this.bxX().get(fin.iW("CityName"));
        this.fG = this.mI(this.fG);
        return this.fG;
    }
}

