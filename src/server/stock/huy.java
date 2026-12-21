// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Map;
import java.util.StringTokenizer;
import spenefett.gamelogic.framework.webgate.Filters$TimeFilters;
import spenefett.gamelogic.framework.webgate.Filters$VaultSourceFilters;

public class huy
extends esw {
    private static final String iAP = "\\<[^>]*>";
    private static final String iAQ = "\\&#60;[^>]*&#62;";
    private static final String iAR = "\\&lt;[^>]*&gt;";
    private final Map dzA;
    private int[] iAS = null;
    private String[] iAT = null;
    private int[] qz = null;
    private int iAU = -1;
    private int dYh = -1;
    private int uZ = -1;
    private int iAV = -1;
    private int tI = -1;
    private int tJ = -1;
    private String hBp = null;
    private String iAW = null;
    private String iAX = null;
    private String iAY = null;
    private int FO = -1;
    private int ID = -1;
    private String Title = null;
    private String bD = null;
    private boolean iAZ = false;
    private String hVC = null;

    public huy(Map map2) {
        this.dzA = map2;
    }

    public boolean bxD() {
        String string;
        String string2 = fin.iW("ReloadFilters");
        if (string2 != null && (string = (String)this.dzA.get(string2)) != null) {
            return Boolean.valueOf(string);
        }
        return false;
    }

    public boolean bxE() {
        String string;
        String string2 = fin.iW("AutoMeditation");
        if (string2 != null && (string = (String)this.dzA.get(string2)) != null) {
            return string.equals(String.valueOf("1"));
        }
        return false;
    }

    public boolean bxF() {
        String string;
        String string2 = fin.iW("EnableMeditation");
        if (string2 != null && (string = (String)this.dzA.get(string2)) != null) {
            return string.equals(String.valueOf("1"));
        }
        return false;
    }

    public int bxG() {
        String string;
        String string2 = fin.iW("SkillID");
        if (string2 != null && (string = (String)this.dzA.get(string2)) != null) {
            try {
                this.iAU = Integer.parseInt(string);
            }
            catch (NumberFormatException numberFormatException) {
                this.iAU = -1;
            }
        }
        return this.iAU;
    }

    public int bxH() {
        String string = fin.iW("MeditationPoints");
        if (string != null) {
            String string2 = (String)this.dzA.get(string);
            try {
                this.dYh = Integer.parseInt(string2);
            }
            catch (NumberFormatException numberFormatException) {
                this.dYh = -1;
            }
        }
        return this.dYh;
    }

    public int bxI() {
        if (this.uZ == -1) {
            try {
                this.uZ = Integer.parseInt((String)this.dzA.get(fin.iW("TimeFilter")));
            }
            catch (NumberFormatException numberFormatException) {
                this.uZ = Filters$TimeFilters.Day.ordinal();
            }
        }
        return this.uZ;
    }

    public int bxJ() {
        if (this.iAV == -1) {
            try {
                this.iAV = Integer.parseInt((String)this.dzA.get(fin.iW("OwnerFilter")));
            }
            catch (NumberFormatException numberFormatException) {
                this.iAV = Filters$VaultSourceFilters.Players.ordinal();
            }
        }
        return this.iAV;
    }

    public int bxK() {
        if (this.tI == -1) {
            try {
                this.tI = Integer.parseInt((String)this.dzA.get(fin.iW("GridCurrentPage")));
            }
            catch (NumberFormatException numberFormatException) {
                this.tI = -1;
            }
        }
        return this.tI;
    }

    public int bxL() {
        if (this.tJ == -1) {
            try {
                this.tJ = Integer.parseInt((String)this.dzA.get(fin.iW("GridCurrentStartRow")));
            }
            catch (NumberFormatException numberFormatException) {
                this.tJ = -1;
            }
        }
        return this.tJ;
    }

    public int VA() {
        if (this.FO == -1) {
            try {
                this.FO = Integer.parseInt((String)this.dzA.get(fin.iW("OperationType")));
            }
            catch (NumberFormatException numberFormatException) {
                this.FO = -1;
            }
        }
        return this.FO;
    }

    public int getID() {
        if (this.ID == -1) {
            try {
                this.ID = Integer.parseInt((String)this.dzA.get(fin.iW("ID")));
            }
            catch (NumberFormatException numberFormatException) {
                this.ID = -1;
            }
        }
        return this.ID;
    }

    public String[] bxM() {
        String string;
        if (this.iAT == null && (string = (String)this.bxX().get(fin.iW("TargetsCharacterNameS"))) != null && !string.trim().equals("")) {
            String string2 = null;
            try {
                StringTokenizer stringTokenizer = new StringTokenizer(string, ":", false);
                this.iAT = new String[stringTokenizer.countTokens()];
                int n2 = 0;
                while (stringTokenizer.hasMoreTokens()) {
                    string2 = stringTokenizer.nextToken();
                    this.iAT[n2] = this.mI(string2);
                    ++n2;
                }
            }
            catch (Exception exception) {
                this.iAT = null;
            }
        }
        if (this.iAT == null || this.iAT.length > 20) {
            return null;
        }
        return this.iAT;
    }

    public int[] bxN() {
        String string;
        if (this.qz == null && (string = (String)this.bxX().get(fin.iW("Actions"))) != null && !string.trim().equals("")) {
            String string2 = null;
            try {
                StringTokenizer stringTokenizer = new StringTokenizer(string, ":", false);
                this.qz = new int[stringTokenizer.countTokens()];
                int n2 = 0;
                while (stringTokenizer.hasMoreTokens()) {
                    try {
                        string2 = stringTokenizer.nextToken();
                        this.qz[n2] = Integer.parseInt(string2);
                        ++n2;
                    }
                    catch (NumberFormatException numberFormatException) {
                        this.qz = null;
                        break;
                    }
                }
            }
            catch (Exception exception) {
                this.qz = null;
            }
        }
        if (this.qz == null || this.qz.length > 20) {
            return null;
        }
        return (int[])this.qz.clone();
    }

    public int[] bxO() {
        String string;
        if (this.iAS == null && (string = (String)this.bxX().get(fin.iW("TargetsCharacterIDS"))) != null && !string.trim().equals("")) {
            String string2 = null;
            try {
                StringTokenizer stringTokenizer = new StringTokenizer(string, ":", false);
                this.iAS = new int[stringTokenizer.countTokens()];
                int n2 = 0;
                while (stringTokenizer.hasMoreTokens()) {
                    try {
                        string2 = stringTokenizer.nextToken();
                        int n3 = Integer.parseInt(string2);
                        Integer n4 = hdg.yX(n3);
                        if (n4 == null) {
                            this.iAS = null;
                            break;
                        }
                        if (!bvd.jD(n4)) {
                            this.iAS = null;
                            break;
                        }
                        this.iAS[n2] = n4;
                        ++n2;
                    }
                    catch (NumberFormatException numberFormatException) {
                        this.iAS = null;
                        break;
                    }
                }
            }
            catch (Exception exception) {
                this.iAS = null;
            }
        }
        if (this.iAS == null || this.iAS.length > 20) {
            return null;
        }
        return this.iAS;
    }

    public String bxP() {
        if (this.hBp != null) {
            return this.hBp;
        }
        this.hBp = (String)this.dzA.get(fin.iW("SortOrder"));
        this.hBp = this.mI(this.hBp);
        return this.hBp;
    }

    public String bxQ() {
        if (this.iAW != null) {
            return this.iAW;
        }
        this.iAW = (String)this.dzA.get(fin.iW("SortColumnID"));
        this.iAW = this.mI(this.iAW);
        return this.iAW;
    }

    public String bxR() {
        if (this.iAX != null) {
            return this.iAX;
        }
        this.iAX = (String)this.dzA.get(fin.iW("SearchColumn"));
        this.iAX = this.mI(this.iAX);
        return this.iAX;
    }

    public String bxS() {
        if (this.iAY != null) {
            return this.iAY;
        }
        this.iAY = (String)this.dzA.get(fin.iW("SearchValue"));
        this.iAY = this.mI(this.iAY);
        return this.iAY;
    }

    public String bxT() {
        if (this.iAX != null) {
            return this.iAX;
        }
        this.iAX = (String)this.dzA.get(fin.iW("MultiSearchValue"));
        this.iAX = this.mI(this.iAX);
        return this.iAX;
    }

    public String bxU() {
        if (this.iAY != null) {
            return this.iAY;
        }
        this.iAY = (String)this.dzA.get(fin.iW("MultiSearchColumn"));
        this.iAY = this.mI(this.iAY);
        return this.iAY;
    }

    public String getTitle() {
        if (this.Title != null) {
            return this.Title;
        }
        this.Title = (String)this.dzA.get(fin.iW("Title"));
        this.Title = this.mI(this.Title);
        return this.Title;
    }

    public String getText() {
        if (this.bD != null) {
            return this.bD;
        }
        this.bD = (String)this.dzA.get(fin.iW("Text"));
        this.bD = this.mI(this.bD);
        return this.bD;
    }

    protected boolean S(String string, String string2) {
        if (string == null) {
            return true;
        }
        return string.matches(string2);
    }

    public String mI(String string) {
        if (string == null || string.trim().equals("")) {
            return string;
        }
        string = string.replaceAll(iAP, "");
        string = string.replaceAll(iAQ, "");
        if ((string = string.replaceAll(iAR, "")).equals("")) {
            return string;
        }
        StringBuffer stringBuffer = new StringBuffer();
        char[] cArray = string.toCharArray();
        block3: for (int i2 = 0; i2 < cArray.length; ++i2) {
            switch (cArray[i2]) {
                case '\"': 
                case '\'': 
                case ';': 
                case '\\': {
                    stringBuffer.append("\\" + cArray[i2]);
                    continue block3;
                }
                default: {
                    stringBuffer.append(cArray[i2]);
                }
            }
        }
        return stringBuffer.toString();
    }

    public boolean bxV() {
        String string = (String)this.bxX().get(fin.iW("ogb"));
        this.iAZ = Boolean.parseBoolean(string);
        return this.iAZ;
    }

    public boolean bxW() {
        String string = (String)this.bxX().get(fin.iW("odo"));
        return Boolean.parseBoolean(string);
    }

    public String bpk() {
        if (this.hVC == null) {
            this.hVC = (String)this.bxX().get(fin.iW("RemoteHost"));
        }
        return this.hVC;
    }

    protected Map bxX() {
        return this.dzA;
    }
}

