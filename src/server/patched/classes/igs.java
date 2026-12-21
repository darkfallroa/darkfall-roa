// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import spenefett.gamelogic.darkfall.SFDarkfallConstants;
import spenefett.util.SFVector3;

public class igs {
    public static final int iRc = 6;
    public static final int iRd = 0;
    public static final int iRe = 1;
    public static final int iRf = 2;
    public static final int iRg = 3;
    public static final int iRh = 4;
    public static final int iRi = 5;
    public static final int iRj = 6;
    public static final int iRk = 0;
    public static final int iRl = 1;
    public static final int iRm = 2;
    public static final int iRn = 10;
    public static final int iRo = -100;
    public static final int iRp = 0;
    public static final int iRq = 10;
    public static final int iRt = -4;
    public static final int iRu = -8;
    public static final int iRv = -1;
    public static final String iRw = "Neutral";
    public static final String iRx = "Good";
    public static final String iRy = "Evil";
    public static final SFVector3 iRz = new SFVector3(Float.MAX_VALUE, Float.MAX_VALUE, Float.MAX_VALUE);
    public static final boolean iRA = false;
    public static final float iRB = 0.1f;
    public static final float iRC = 2.0f;
    public static final float iRD = 4.0f;
    public static final float iRE = 10.0f;
    public static final float iRF = 3.5f;
    public static final float iRG = 10.0f;
    public static final float iRH = 1.0f;
    public static final float iRI = 3.5f;
    public static final float iRJ = 100.0f;
    public static final float iRK = 1000.0f;
    public static final float iRL = 20.0f;
    public static final int iRM = 1000;
    public static final int iRN = 1000;
    public static final float iRO = 1.0f;
    public static final float iRP = 0.05f;
    public static final float iRQ = 0.001f;
    public static final float iRR = 1.0f;
    private static List iRS = null;
    private static List iRT = null;
    public static String[] iRU = new String[]{null, "slider_shaft_color_skin_alfar.bmp", "slider_shaft_color_skin_dwarf.bmp", "slider_shaft_color_skin_human.bmp", "slider_shaft_color_skin_mahirim.bmp", "slider_shaft_color_skin_mirdain.bmp", "slider_shaft_color_skin_ork.bmp"};
    public static String[] iRV = new String[]{null, "slider_shaft_color_hair_alfar.bmp", "slider_shaft_color_hair_dwarf.bmp", "slider_shaft_color_hair_human.bmp", "slider_shaft_color_hair_mahirim.bmp", "slider_shaft_color_hair_mirdain.bmp", "slider_shaft_color_hair_ork.bmp"};

    public static int ny(String string) {
        if (string == null || string.trim().equals("")) {
            return 0;
        }
        if (SFDarkfallConstants.Races.a((SFDarkfallConstants.Races)SFDarkfallConstants.Races.DF_RACE_ALFAR_ENUM).contains(string.toLowerCase())) {
            return 1;
        }
        if (SFDarkfallConstants.Races.a((SFDarkfallConstants.Races)SFDarkfallConstants.Races.DF_RACE_DWARF_ENUM).contains(string.toLowerCase())) {
            return 2;
        }
        if (SFDarkfallConstants.Races.a((SFDarkfallConstants.Races)SFDarkfallConstants.Races.DF_RACE_HUMAN_ENUM).contains(string.toLowerCase())) {
            return 3;
        }
        if (SFDarkfallConstants.Races.a((SFDarkfallConstants.Races)SFDarkfallConstants.Races.DF_RACE_MAHIRIM_ENUM).contains(string.toLowerCase())) {
            return 4;
        }
        if (SFDarkfallConstants.Races.a((SFDarkfallConstants.Races)SFDarkfallConstants.Races.DF_RACE_MIRDAIN_ENUM).contains(string.toLowerCase())) {
            return 5;
        }
        if (SFDarkfallConstants.Races.a((SFDarkfallConstants.Races)SFDarkfallConstants.Races.DF_RACE_ORK_ENUM).contains(string.toLowerCase())) {
            return 6;
        }
        return 0;
    }

    public static int nz(String string) {
        if (string.equalsIgnoreCase("human")) {
            return 3;
        }
        if (string.equalsIgnoreCase("dwarf")) {
            return 2;
        }
        if (string.equalsIgnoreCase("mirdain")) {
            return 5;
        }
        if (string.equalsIgnoreCase("alfar")) {
            return 1;
        }
        if (string.equalsIgnoreCase("ork")) {
            return 6;
        }
        if (string.equalsIgnoreCase("mahirim")) {
            return 4;
        }
        assert (false) : "Unknown Race!";
        return 0;
    }

    public static int nA(String string) {
        if (string == null || string.trim().equals("")) {
            return 0;
        }
        if (SFDarkfallConstants.Genders.a((SFDarkfallConstants.Genders)SFDarkfallConstants.Genders.DF_GENDER_MALE_ENUM).contains(string.toLowerCase())) {
            return 1;
        }
        if (SFDarkfallConstants.Genders.a((SFDarkfallConstants.Genders)SFDarkfallConstants.Genders.DF_GENDER_FEMALE_ENUM).contains(string.toLowerCase())) {
            return 2;
        }
        return 0;
    }

    public static int nB(String string) {
        if (string.equalsIgnoreCase("male")) {
            return 1;
        }
        if (string.equalsIgnoreCase("female")) {
            return 2;
        }
        return 0;
    }

    public static boolean Cp(int n) {
        return n == 3 || n == 1 || n == 2 || n == 4 || n == 5 || n == 6;
    }

    public static String Cq(int n) {
        switch (n) {
            case 0: {
                return "Unknown Race";
            }
            case 3: {
                return "Human";
            }
            case 2: {
                return "Dwarf";
            }
            case 5: {
                return "Mirdain";
            }
            case 1: {
                return "Alfar";
            }
            case 6: {
                return "Ork";
            }
            case 4: {
                return "Mahirim";
            }
        }
        return null;
    }

    public static String U(String string, String string2) {
        return string + " " + string2;
    }

    public static List bEy() {
        if (iRS == null) {
            iRS = kvs.cgy();
            iRS.add(igs.Cq(3));
            iRS.add(igs.Cq(2));
            iRS.add(igs.Cq(5));
            iRS.add(igs.Cq(1));
            iRS.add(igs.Cq(6));
            iRS.add(igs.Cq(4));
        }
        return iRS;
    }

    public static List bEz() {
        if (iRT == null) {
            iRT = kvs.cgy();
            iRT.add(iRy);
            iRT.add(iRx);
        }
        return iRT;
    }

    public static int nC(String string) {
        if (string.equals(iRy)) {
            return -1;
        }
        return 1;
    }

    public static String Cr(int n) {
        if (n >= 0) {
            return iRx;
        }
        return iRy;
    }

    public static boolean pU(int n) {
        return n < 0;
    }

    public static boolean bB(int n, int n2) {
        int n3 = igs.Cv(n);
        int n4 = igs.Cv(n2);
        if (n3 == 0) {
            return true;
        }
        if (n4 == 0) {
            return true;
        }
        return igs.bC(n3, n4);
    }

    public static boolean bC(int n, int n2) {
        return DfRaceRules.allied(n, n2);
    }

    public static int[] Cs(int n) {
        return DfRaceRules.eligibleRaces(n);
    }

    public static String Ct(int n) {
        if (n == lft.kYL || n == lft.kYM) {
            return "Alfar";
        }
        if (n == lft.kYP || n == lft.kYQ) {
            return "Human";
        }
        if (n == lft.kYN || n == lft.kYO) {
            return "Dwarf";
        }
        if (n == lft.kYT || n == lft.kYU) {
            return "Mirdain";
        }
        if (n == lft.kYR || n == lft.kYS) {
            return "Mahirim";
        }
        if (n == lft.kYV || n == lft.kYW) {
            return "Ork";
        }
        return null;
    }

    public static int Cu(int n) {
        if (n == lft.kYL || n == lft.kYP || n == lft.kYN || n == lft.kYT || n == lft.kYR || n == lft.kYV) {
            return 2;
        }
        if (n == lft.kYM || n == lft.kYQ || n == lft.kYO || n == lft.kYU || n == lft.kYS || n == lft.kYW) {
            return 1;
        }
        return 0;
    }

    public static int Cv(int n) {
        if (n == lft.kYL || n == lft.kYM) {
            return 1;
        }
        if (n == lft.kYP || n == lft.kYQ) {
            return 3;
        }
        if (n == lft.kYN || n == lft.kYO) {
            return 2;
        }
        if (n == lft.kYT || n == lft.kYU) {
            return 5;
        }
        if (n == lft.kYR || n == lft.kYS) {
            return 4;
        }
        if (n == lft.kYV || n == lft.kYW) {
            return 6;
        }
        return 0;
    }

    public static int Cw(int n) {
        switch (n) {
            case 1: {
                return lft.kYF;
            }
            case 2: {
                return lft.kYG;
            }
            case 3: {
                return lft.kYH;
            }
            case 4: {
                return lft.kYI;
            }
            case 5: {
                return lft.kYJ;
            }
            case 6: {
                return lft.kYK;
            }
        }
        dkh.c((int)5, (String)"SFDarkfallConstants", (String)"getCharacterResourceTypeFromRaceID() Non a RaceID. Returns 0");
        return 0;
    }

    public static boolean Cx(int n) {
        return n == lft.kYM || n == lft.kYO || n == lft.kYS || n == lft.kYU || n == lft.kYQ || n == lft.kYW;
    }

    public static String Cy(int n) {
        switch (n) {
            case 1: {
                return "Male";
            }
            case 2: {
                return "Female";
            }
        }
        dkh.c((int)5, (String)"SFDarkfallConstants", (String)("getRaceName() : Unknown Gender [" + n + "]"));
        return null;
    }

    public static int Cz(int n) {
        switch (n) {
            case 1: {
                return SFDarkfallConstants.RaceGenderEnum.ALFAR_MALE.ordinal();
            }
            case 2: {
                return SFDarkfallConstants.RaceGenderEnum.DWARF_MALE.ordinal();
            }
            case 3: {
                return SFDarkfallConstants.RaceGenderEnum.HUMAN_MALE.ordinal();
            }
            case 4: {
                return SFDarkfallConstants.RaceGenderEnum.MAHIRIM_MALE.ordinal();
            }
            case 5: {
                return SFDarkfallConstants.RaceGenderEnum.MIRDAIN_MALE.ordinal();
            }
            case 6: {
                return SFDarkfallConstants.RaceGenderEnum.ORK_MALE.ordinal();
            }
        }
        return SFDarkfallConstants.RaceGenderEnum.UKNOWN.ordinal();
    }

    public static int CA(int n) {
        switch (n) {
            case 1: {
                return SFDarkfallConstants.RaceGenderEnum.ALFAR_FEMALE.ordinal();
            }
            case 2: {
                return SFDarkfallConstants.RaceGenderEnum.DWARF_FEMALE.ordinal();
            }
            case 3: {
                return SFDarkfallConstants.RaceGenderEnum.HUMAN_FEMALE.ordinal();
            }
            case 4: {
                return SFDarkfallConstants.RaceGenderEnum.MAHIRIM_FEMALE.ordinal();
            }
            case 5: {
                return SFDarkfallConstants.RaceGenderEnum.MIRDAIN_FEMALE.ordinal();
            }
            case 6: {
                return SFDarkfallConstants.RaceGenderEnum.ORK_FEMALE.ordinal();
            }
        }
        return SFDarkfallConstants.RaceGenderEnum.UKNOWN.ordinal();
    }

    public static int CB(int n) {
        if (n == lft.kYP) {
            return SFDarkfallConstants.RaceGenderEnum.HUMAN_FEMALE.ordinal();
        }
        if (n == lft.kYQ) {
            return SFDarkfallConstants.RaceGenderEnum.HUMAN_MALE.ordinal();
        }
        if (n == lft.kYL) {
            return SFDarkfallConstants.RaceGenderEnum.ALFAR_FEMALE.ordinal();
        }
        if (n == lft.kYM) {
            return SFDarkfallConstants.RaceGenderEnum.ALFAR_MALE.ordinal();
        }
        if (n == lft.kYV) {
            return SFDarkfallConstants.RaceGenderEnum.ORK_FEMALE.ordinal();
        }
        if (n == lft.kYW) {
            return SFDarkfallConstants.RaceGenderEnum.ORK_MALE.ordinal();
        }
        if (n == lft.kYN) {
            return SFDarkfallConstants.RaceGenderEnum.DWARF_FEMALE.ordinal();
        }
        if (n == lft.kYO) {
            return SFDarkfallConstants.RaceGenderEnum.DWARF_MALE.ordinal();
        }
        if (n == lft.kYR) {
            return SFDarkfallConstants.RaceGenderEnum.MAHIRIM_FEMALE.ordinal();
        }
        if (n == lft.kYS) {
            return SFDarkfallConstants.RaceGenderEnum.MAHIRIM_MALE.ordinal();
        }
        if (n == lft.kYT) {
            return SFDarkfallConstants.RaceGenderEnum.MIRDAIN_FEMALE.ordinal();
        }
        if (n == lft.kYU) {
            return SFDarkfallConstants.RaceGenderEnum.MIRDAIN_MALE.ordinal();
        }
        return SFDarkfallConstants.RaceGenderEnum.UKNOWN.ordinal();
    }

    public static String CC(int n) {
        SFDarkfallConstants.RaceGenderEnum raceGenderEnum = SFDarkfallConstants.RaceGenderEnum.values()[n];
        switch (hth.izd[raceGenderEnum.ordinal()]) {
            case 1: {
                return "Alfar Female";
            }
            case 2: {
                return "Alfar Male";
            }
            case 3: {
                return "Dwarf Female";
            }
            case 4: {
                return "Dwarf Male";
            }
            case 5: {
                return "Human Female";
            }
            case 6: {
                return "Human Male";
            }
            case 7: {
                return "Mahirim Female";
            }
            case 8: {
                return "Mahirim Male";
            }
            case 9: {
                return "Mirdain Female";
            }
            case 10: {
                return "Mirdain Male";
            }
            case 11: {
                return "Ork Female";
            }
            case 12: {
                return "Ork Male";
            }
        }
        return "Unknown";
    }

    public static int bD(int n, int n2) {
        int n3 = 0;
        switch (n) {
            case 3: {
                if (n2 == 2) {
                    n3 = lft.kYP;
                    break;
                }
                if (n2 != 1) break;
                n3 = lft.kYQ;
                break;
            }
            case 2: {
                if (n2 == 2) {
                    n3 = lft.kYN;
                    break;
                }
                if (n2 != 1) break;
                n3 = lft.kYO;
                break;
            }
            case 5: {
                if (n2 == 2) {
                    n3 = lft.kYT;
                    break;
                }
                if (n2 != 1) break;
                n3 = lft.kYU;
                break;
            }
            case 1: {
                if (n2 == 2) {
                    n3 = lft.kYL;
                    break;
                }
                if (n2 != 1) break;
                n3 = lft.kYM;
                break;
            }
            case 6: {
                if (n2 == 2) {
                    n3 = lft.kYV;
                    break;
                }
                if (n2 != 1) break;
                n3 = lft.kYW;
                break;
            }
            case 4: {
                if (n2 == 2) {
                    n3 = lft.kYR;
                    break;
                }
                if (n2 != 1) break;
                n3 = lft.kYS;
                break;
            }
            default: {
                n3 = lft.kYP;
            }
        }
        return n3;
    }

    public static String CD(int n) {
        int n2 = lft.JE(n);
        if (n2 == lft.kYH) {
            return "waw/hum_u_eye_l_01.xml";
        }
        if (n2 == lft.kYG) {
            return "waw/dwarf_u_eye_l_01.xml";
        }
        if (n2 == lft.kYJ) {
            return "waw/mir_u_eye_l_01.xml";
        }
        if (n2 == lft.kYF) {
            return "waw/alf_u_eye_l_01.xml";
        }
        if (n2 == lft.kYK) {
            return "waw/ork_u_eye_l_01.xml";
        }
        if (n2 == lft.kYI) {
            return "waw/mahirim_u_eye_l_01.xml";
        }
        assert (false);
        return null;
    }

    public static String CE(int n) {
        int n2 = lft.JE(n);
        if (n2 == lft.kYH) {
            return "waw/hum_u_eye_r_01.xml";
        }
        if (n2 == lft.kYG) {
            return "waw/dwarf_u_eye_r_01.xml";
        }
        if (n2 == lft.kYJ) {
            return "waw/mir_u_eye_r_01.xml";
        }
        if (n2 == lft.kYF) {
            return "waw/alf_u_eye_r_01.xml";
        }
        if (n2 == lft.kYK) {
            return "waw/ork_u_eye_r_01.xml";
        }
        if (n2 == lft.kYI) {
            return "waw/mahirim_u_eye_r_01.xml";
        }
        assert (false);
        return null;
    }

    private igs() {
    }
}

