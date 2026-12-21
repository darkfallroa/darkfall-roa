// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Map;
import java.util.StringTokenizer;
import spenefett.gamelogic.framework.webgate.Filters$TimeFilters;
import spenefett.gamelogic.framework.webgate.Filters$VaultSourceFilters;

public class ebw
extends cgf {
    private static final String ablh = "\\<[^>]*>";
    private static final String abli = "\\&#60;[^>]*&#62;";
    private static final String ablj = "\\&lt;[^>]*&gt;";
    private final Map ablk;
    private int[] abll = null;
    private String[] ablm = null;
    private int[] abln = null;
    private int ablo = -1;
    private int MeditationPoints = -1;
    private int abav = -1;
    private int abax = -1;
    private int lfo = -1;
    private int lfp = -1;
    private String ablp = null;
    private String ablq = null;
    private String ablr = null;
    private String abls = null;
    private int rjq = -1;
    private int ID = -1;
    private String Title = null;
    private String gnq = null;
    private boolean ablt = false;
    private String ablu = null;

    public ebw(Map map2) {
        this.ablk = map2;
    }

    public boolean kkf() {
        String string;
        String string2 = ebs.atr("ReloadFilters");
        if (string2 != null && (string = (String)this.ablk.get(string2)) != null) {
            return Boolean.valueOf(string);
        }
        return false;
    }

    public boolean kkg() {
        String string;
        String string2 = ebs.atr("AutoMeditation");
        if (string2 != null && (string = (String)this.ablk.get(string2)) != null) {
            return string.equals(String.valueOf("1"));
        }
        return false;
    }

    public boolean kkh() {
        String string;
        String string2 = ebs.atr("EnableMeditation");
        if (string2 != null && (string = (String)this.ablk.get(string2)) != null) {
            return string.equals(String.valueOf("1"));
        }
        return false;
    }

    public int kki() {
        String string;
        String string2 = ebs.atr("SkillID");
        if (string2 != null && (string = (String)this.ablk.get(string2)) != null) {
            try {
                this.ablo = Integer.parseInt(string);
            }
            catch (NumberFormatException numberFormatException) {
                this.ablo = -1;
            }
        }
        return this.ablo;
    }

    public int fje() {
        String string = ebs.atr("MeditationPoints");
        if (string != null) {
            String string2 = (String)this.ablk.get(string);
            try {
                this.MeditationPoints = Integer.parseInt(string2);
            }
            catch (NumberFormatException numberFormatException) {
                this.MeditationPoints = -1;
            }
        }
        return this.MeditationPoints;
    }

    public int kkj() {
        if (this.abav == -1) {
            try {
                this.abav = Integer.parseInt((String)this.ablk.get(ebs.atr("TimeFilter")));
            }
            catch (NumberFormatException numberFormatException) {
                this.abav = Filters$TimeFilters.Day.ordinal();
            }
        }
        return this.abav;
    }

    public int kkk() {
        if (this.abax == -1) {
            try {
                this.abax = Integer.parseInt((String)this.ablk.get(ebs.atr("OwnerFilter")));
            }
            catch (NumberFormatException numberFormatException) {
                this.abax = Filters$VaultSourceFilters.Players.ordinal();
            }
        }
        return this.abax;
    }

    public int kkl() {
        if (this.lfo == -1) {
            try {
                this.lfo = Integer.parseInt((String)this.ablk.get(ebs.atr("GridCurrentPage")));
            }
            catch (NumberFormatException numberFormatException) {
                this.lfo = -1;
            }
        }
        return this.lfo;
    }

    public int kkm() {
        if (this.lfp == -1) {
            try {
                this.lfp = Integer.parseInt((String)this.ablk.get(ebs.atr("GridCurrentStartRow")));
            }
            catch (NumberFormatException numberFormatException) {
                this.lfp = -1;
            }
        }
        return this.lfp;
    }

    public int kkn() {
        if (this.rjq == -1) {
            try {
                this.rjq = Integer.parseInt((String)this.ablk.get(ebs.atr("OperationType")));
            }
            catch (NumberFormatException numberFormatException) {
                this.rjq = -1;
            }
        }
        return this.rjq;
    }

    public int eld() {
        if (this.ID == -1) {
            try {
                this.ID = Integer.parseInt((String)this.ablk.get(ebs.atr("ID")));
            }
            catch (NumberFormatException numberFormatException) {
                this.ID = -1;
            }
        }
        return this.ID;
    }

    public String[] kko() {
        String string;
        if (this.ablm == null && (string = (String)this.kla().get(ebs.atr("TargetsCharacterNameS"))) != null && !string.trim().equals("")) {
            String string2 = null;
            try {
                StringTokenizer stringTokenizer = new StringTokenizer(string, ":", false);
                this.ablm = new String[stringTokenizer.countTokens()];
                int n = 0;
                while (stringTokenizer.hasMoreTokens()) {
                    string2 = stringTokenizer.nextToken();
                    this.ablm[n] = this.atu(string2);
                    ++n;
                }
            }
            catch (Exception exception) {
                this.ablm = null;
            }
        }
        if (this.ablm == null || this.ablm.length > 20) {
            return null;
        }
        return this.ablm;
    }

    public int[] kkp() {
        String string;
        if (this.abln == null && (string = (String)this.kla().get(ebs.atr("Actions"))) != null && !string.trim().equals("")) {
            String string2 = null;
            try {
                StringTokenizer stringTokenizer = new StringTokenizer(string, ":", false);
                this.abln = new int[stringTokenizer.countTokens()];
                int n = 0;
                while (stringTokenizer.hasMoreTokens()) {
                    try {
                        string2 = stringTokenizer.nextToken();
                        this.abln[n] = Integer.parseInt(string2);
                        ++n;
                    }
                    catch (NumberFormatException numberFormatException) {
                        this.abln = null;
                        break;
                    }
                }
            }
            catch (Exception exception) {
                this.abln = null;
            }
        }
        if (this.abln == null || this.abln.length > 20) {
            return null;
        }
        return (int[])this.abln.clone();
    }

    public int[] kkq() {
        String string;
        if (this.abll == null && (string = (String)this.kla().get(ebs.atr("TargetsCharacterIDS"))) != null && !string.trim().equals("")) {
            String string2 = null;
            try {
                StringTokenizer stringTokenizer = new StringTokenizer(string, ":", false);
                this.abll = new int[stringTokenizer.countTokens()];
                int n = 0;
                while (stringTokenizer.hasMoreTokens()) {
                    try {
                        string2 = stringTokenizer.nextToken();
                        int n2 = Integer.parseInt(string2);
                        Integer n3 = ebr.chn(n2);
                        if (n3 == null) {
                            this.abll = null;
                            break;
                        }
                        if (!net.dwj(n3)) {
                            this.abll = null;
                            break;
                        }
                        this.abll[n] = n3;
                        ++n;
                    }
                    catch (NumberFormatException numberFormatException) {
                        this.abll = null;
                        break;
                    }
                }
            }
            catch (Exception exception) {
                this.abll = null;
            }
        }
        if (this.abll == null || this.abll.length > 20) {
            return null;
        }
        return this.abll;
    }

    public String kkr() {
        if (this.ablp != null) {
            return this.ablp;
        }
        this.ablp = (String)this.ablk.get(ebs.atr("SortOrder"));
        this.ablp = this.atu(this.ablp);
        return this.ablp;
    }

    public String kks() {
        if (this.ablq != null) {
            return this.ablq;
        }
        this.ablq = (String)this.ablk.get(ebs.atr("SortColumnID"));
        this.ablq = this.atu(this.ablq);
        return this.ablq;
    }

    public String kkt() {
        if (this.ablr != null) {
            return this.ablr;
        }
        this.ablr = (String)this.ablk.get(ebs.atr("SearchColumn"));
        this.ablr = this.atu(this.ablr);
        return this.ablr;
    }

    public String kku() {
        if (this.abls != null) {
            return this.abls;
        }
        this.abls = (String)this.ablk.get(ebs.atr("SearchValue"));
        this.abls = this.atu(this.abls);
        return this.abls;
    }

    public String kkv() {
        if (this.ablr != null) {
            return this.ablr;
        }
        this.ablr = (String)this.ablk.get(ebs.atr("MultiSearchValue"));
        this.ablr = this.atu(this.ablr);
        return this.ablr;
    }

    public String kkw() {
        if (this.abls != null) {
            return this.abls;
        }
        this.abls = (String)this.ablk.get(ebs.atr("MultiSearchColumn"));
        this.abls = this.atu(this.abls);
        return this.abls;
    }

    public String getTitle() {
        if (this.Title != null) {
            return this.Title;
        }
        this.Title = (String)this.ablk.get(ebs.atr("Title"));
        this.Title = this.atu(this.Title);
        return this.Title;
    }

    public String getText() {
        if (this.gnq != null) {
            return this.gnq;
        }
        this.gnq = (String)this.ablk.get(ebs.atr("Text"));
        this.gnq = this.atu(this.gnq);
        return this.gnq;
    }

    protected boolean abb(String string, String string2) {
        if (string == null) {
            return true;
        }
        return string.matches(string2);
    }

    public String atu(String string) {
        if (string == null || string.trim().equals("")) {
            return string;
        }
        string = string.replaceAll(ablh, "");
        string = string.replaceAll(abli, "");
        if ((string = string.replaceAll(ablj, "")).equals("")) {
            return string;
        }
        StringBuffer stringBuffer = new StringBuffer();
        char[] cArray = string.toCharArray();
        block3: for (int i = 0; i < cArray.length; ++i) {
            switch (cArray[i]) {
                case '\"': 
                case '\'': 
                case ';': 
                case '\\': {
                    stringBuffer.append("\\" + cArray[i]);
                    continue block3;
                }
                default: {
                    stringBuffer.append(cArray[i]);
                }
            }
        }
        return stringBuffer.toString();
    }

    public boolean kkx() {
        String string = (String)this.kla().get(ebs.atr("ogb"));
        this.ablt = Boolean.parseBoolean(string);
        return this.ablt;
    }

    public boolean kky() {
        String string = (String)this.kla().get(ebs.atr("odo"));
        return Boolean.parseBoolean(string);
    }

    public String kkz() {
        if (this.ablu == null) {
            this.ablu = (String)this.kla().get(ebs.atr("RemoteHost"));
        }
        return this.ablu;
    }

    protected Map kla() {
        return this.ablk;
    }
}

