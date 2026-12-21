// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import spenefett.gamelogic.darkfall.SFDarkfallConstants$Genders;
import spenefett.gamelogic.darkfall.SFDarkfallConstants$RaceGenderEnum;
import spenefett.gamelogic.darkfall.SFDarkfallConstants$Races;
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
        if (SFDarkfallConstants$Races.a(SFDarkfallConstants$Races.DF_RACE_ALFAR_ENUM).contains(string.toLowerCase())) {
            return 1;
        }
        if (SFDarkfallConstants$Races.a(SFDarkfallConstants$Races.DF_RACE_DWARF_ENUM).contains(string.toLowerCase())) {
            return 2;
        }
        if (SFDarkfallConstants$Races.a(SFDarkfallConstants$Races.DF_RACE_HUMAN_ENUM).contains(string.toLowerCase())) {
            return 3;
        }
        if (SFDarkfallConstants$Races.a(SFDarkfallConstants$Races.DF_RACE_MAHIRIM_ENUM).contains(string.toLowerCase())) {
            return 4;
        }
        if (SFDarkfallConstants$Races.a(SFDarkfallConstants$Races.DF_RACE_MIRDAIN_ENUM).contains(string.toLowerCase())) {
            return 5;
        }
        if (SFDarkfallConstants$Races.a(SFDarkfallConstants$Races.DF_RACE_ORK_ENUM).contains(string.toLowerCase())) {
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
        if (SFDarkfallConstants$Genders.a(SFDarkfallConstants$Genders.DF_GENDER_MALE_ENUM).contains(string.toLowerCase())) {
            return 1;
        }
        if (SFDarkfallConstants$Genders.a(SFDarkfallConstants$Genders.DF_GENDER_FEMALE_ENUM).contains(string.toLowerCase())) {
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

    public static boolean Cp(int n2) {
        return n2 == 3 || n2 == 1 || n2 == 2 || n2 == 4 || n2 == 5 || n2 == 6;
    }

    public static String Cq(int n2) {
        switch (n2) {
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

    public static String Cr(int n2) {
        if (n2 >= 0) {
            return iRx;
        }
        return iRy;
    }

    public static boolean pU(int n2) {
        return n2 < 0;
    }

    public static boolean bB(int n2, int n3) {
        int n4 = igs.Cv(n2);
        int n5 = igs.Cv(n3);
        if (n4 == 0) {
            return true;
        }
        if (n5 == 0) {
            return true;
        }
        return igs.bC(n4, n5);
    }

    public static boolean bC(int n2, int n3) {
        if (n2 == n3) {
            return true;
        }
        switch (n2) {
            case 2: 
            case 3: 
            case 5: {
                switch (n3) {
                    case 2: 
                    case 3: 
                    case 5: {
                        return true;
                    }
                }
                return false;
            }
            case 4: 
            case 6: {
                switch (n3) {
                    case 4: 
                    case 6: {
                        return true;
                    }
                }
                return false;
            }
            case 1: {
                return n3 == 1;
            }
        }
        return true;
    }

    public static int[] Cs(int n2) {
        switch (n2) {
            case 1: {
                return new int[]{1};
            }
            case 2: 
            case 3: 
            case 5: {
                return new int[]{2, 3, 5};
            }
            case 4: 
            case 6: {
                return new int[]{6, 4};
            }
        }
        return null;
    }

    public static String Ct(int n2) {
        if (n2 == lft.kYL || n2 == lft.kYM) {
            return "Alfar";
        }
        if (n2 == lft.kYP || n2 == lft.kYQ) {
            return "Human";
        }
        if (n2 == lft.kYN || n2 == lft.kYO) {
            return "Dwarf";
        }
        if (n2 == lft.kYT || n2 == lft.kYU) {
            return "Mirdain";
        }
        if (n2 == lft.kYR || n2 == lft.kYS) {
            return "Mahirim";
        }
        if (n2 == lft.kYV || n2 == lft.kYW) {
            return "Ork";
        }
        return null;
    }

    public static int Cu(int n2) {
        if (n2 == lft.kYL || n2 == lft.kYP || n2 == lft.kYN || n2 == lft.kYT || n2 == lft.kYR || n2 == lft.kYV) {
            return 2;
        }
        if (n2 == lft.kYM || n2 == lft.kYQ || n2 == lft.kYO || n2 == lft.kYU || n2 == lft.kYS || n2 == lft.kYW) {
            return 1;
        }
        return 0;
    }

    public static int Cv(int n2) {
        if (n2 == lft.kYL || n2 == lft.kYM) {
            return 1;
        }
        if (n2 == lft.kYP || n2 == lft.kYQ) {
            return 3;
        }
        if (n2 == lft.kYN || n2 == lft.kYO) {
            return 2;
        }
        if (n2 == lft.kYT || n2 == lft.kYU) {
            return 5;
        }
        if (n2 == lft.kYR || n2 == lft.kYS) {
            return 4;
        }
        if (n2 == lft.kYV || n2 == lft.kYW) {
            return 6;
        }
        return 0;
    }

    public static int Cw(int n2) {
        switch (n2) {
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
        dkh.c(5, "SFDarkfallConstants", "getCharacterResourceTypeFromRaceID() Non a RaceID. Returns 0");
        return 0;
    }

    public static boolean Cx(int n2) {
        return n2 == lft.kYM || n2 == lft.kYO || n2 == lft.kYS || n2 == lft.kYU || n2 == lft.kYQ || n2 == lft.kYW;
    }

    public static String Cy(int n2) {
        switch (n2) {
            case 1: {
                return "Male";
            }
            case 2: {
                return "Female";
            }
        }
        dkh.c(5, "SFDarkfallConstants", "getRaceName() : Unknown Gender [" + n2 + "]");
        return null;
    }

    public static int Cz(int n2) {
        switch (n2) {
            case 1: {
                return SFDarkfallConstants$RaceGenderEnum.ALFAR_MALE.ordinal();
            }
            case 2: {
                return SFDarkfallConstants$RaceGenderEnum.DWARF_MALE.ordinal();
            }
            case 3: {
                return SFDarkfallConstants$RaceGenderEnum.HUMAN_MALE.ordinal();
            }
            case 4: {
                return SFDarkfallConstants$RaceGenderEnum.MAHIRIM_MALE.ordinal();
            }
            case 5: {
                return SFDarkfallConstants$RaceGenderEnum.MIRDAIN_MALE.ordinal();
            }
            case 6: {
                return SFDarkfallConstants$RaceGenderEnum.ORK_MALE.ordinal();
            }
        }
        return SFDarkfallConstants$RaceGenderEnum.UKNOWN.ordinal();
    }

    public static int CA(int n2) {
        switch (n2) {
            case 1: {
                return SFDarkfallConstants$RaceGenderEnum.ALFAR_FEMALE.ordinal();
            }
            case 2: {
                return SFDarkfallConstants$RaceGenderEnum.DWARF_FEMALE.ordinal();
            }
            case 3: {
                return SFDarkfallConstants$RaceGenderEnum.HUMAN_FEMALE.ordinal();
            }
            case 4: {
                return SFDarkfallConstants$RaceGenderEnum.MAHIRIM_FEMALE.ordinal();
            }
            case 5: {
                return SFDarkfallConstants$RaceGenderEnum.MIRDAIN_FEMALE.ordinal();
            }
            case 6: {
                return SFDarkfallConstants$RaceGenderEnum.ORK_FEMALE.ordinal();
            }
        }
        return SFDarkfallConstants$RaceGenderEnum.UKNOWN.ordinal();
    }

    public static int CB(int n2) {
        if (n2 == lft.kYP) {
            return SFDarkfallConstants$RaceGenderEnum.HUMAN_FEMALE.ordinal();
        }
        if (n2 == lft.kYQ) {
            return SFDarkfallConstants$RaceGenderEnum.HUMAN_MALE.ordinal();
        }
        if (n2 == lft.kYL) {
            return SFDarkfallConstants$RaceGenderEnum.ALFAR_FEMALE.ordinal();
        }
        if (n2 == lft.kYM) {
            return SFDarkfallConstants$RaceGenderEnum.ALFAR_MALE.ordinal();
        }
        if (n2 == lft.kYV) {
            return SFDarkfallConstants$RaceGenderEnum.ORK_FEMALE.ordinal();
        }
        if (n2 == lft.kYW) {
            return SFDarkfallConstants$RaceGenderEnum.ORK_MALE.ordinal();
        }
        if (n2 == lft.kYN) {
            return SFDarkfallConstants$RaceGenderEnum.DWARF_FEMALE.ordinal();
        }
        if (n2 == lft.kYO) {
            return SFDarkfallConstants$RaceGenderEnum.DWARF_MALE.ordinal();
        }
        if (n2 == lft.kYR) {
            return SFDarkfallConstants$RaceGenderEnum.MAHIRIM_FEMALE.ordinal();
        }
        if (n2 == lft.kYS) {
            return SFDarkfallConstants$RaceGenderEnum.MAHIRIM_MALE.ordinal();
        }
        if (n2 == lft.kYT) {
            return SFDarkfallConstants$RaceGenderEnum.MIRDAIN_FEMALE.ordinal();
        }
        if (n2 == lft.kYU) {
            return SFDarkfallConstants$RaceGenderEnum.MIRDAIN_MALE.ordinal();
        }
        return SFDarkfallConstants$RaceGenderEnum.UKNOWN.ordinal();
    }

    public static String CC(int n2) {
        SFDarkfallConstants$RaceGenderEnum sFDarkfallConstants$RaceGenderEnum = SFDarkfallConstants$RaceGenderEnum.values()[n2];
        switch (sFDarkfallConstants$RaceGenderEnum) {
            case ALFAR_FEMALE: {
                return "Alfar Female";
            }
            case ALFAR_MALE: {
                return "Alfar Male";
            }
            case DWARF_FEMALE: {
                return "Dwarf Female";
            }
            case DWARF_MALE: {
                return "Dwarf Male";
            }
            case HUMAN_FEMALE: {
                return "Human Female";
            }
            case HUMAN_MALE: {
                return "Human Male";
            }
            case MAHIRIM_FEMALE: {
                return "Mahirim Female";
            }
            case MAHIRIM_MALE: {
                return "Mahirim Male";
            }
            case MIRDAIN_FEMALE: {
                return "Mirdain Female";
            }
            case MIRDAIN_MALE: {
                return "Mirdain Male";
            }
            case ORK_FEMALE: {
                return "Ork Female";
            }
            case ORK_MALE: {
                return "Ork Male";
            }
        }
        return "Unknown";
    }

    public static int bD(int n2, int n3) {
        int n4 = 0;
        switch (n2) {
            case 3: {
                if (n3 == 2) {
                    n4 = lft.kYP;
                    break;
                }
                if (n3 != 1) break;
                n4 = lft.kYQ;
                break;
            }
            case 2: {
                if (n3 == 2) {
                    n4 = lft.kYN;
                    break;
                }
                if (n3 != 1) break;
                n4 = lft.kYO;
                break;
            }
            case 5: {
                if (n3 == 2) {
                    n4 = lft.kYT;
                    break;
                }
                if (n3 != 1) break;
                n4 = lft.kYU;
                break;
            }
            case 1: {
                if (n3 == 2) {
                    n4 = lft.kYL;
                    break;
                }
                if (n3 != 1) break;
                n4 = lft.kYM;
                break;
            }
            case 6: {
                if (n3 == 2) {
                    n4 = lft.kYV;
                    break;
                }
                if (n3 != 1) break;
                n4 = lft.kYW;
                break;
            }
            case 4: {
                if (n3 == 2) {
                    n4 = lft.kYR;
                    break;
                }
                if (n3 != 1) break;
                n4 = lft.kYS;
                break;
            }
            default: {
                n4 = lft.kYP;
            }
        }
        return n4;
    }

    public static String CD(int n2) {
        int n3 = lft.JE(n2);
        if (n3 == lft.kYH) {
            return "waw/hum_u_eye_l_01.xml";
        }
        if (n3 == lft.kYG) {
            return "waw/dwarf_u_eye_l_01.xml";
        }
        if (n3 == lft.kYJ) {
            return "waw/mir_u_eye_l_01.xml";
        }
        if (n3 == lft.kYF) {
            return "waw/alf_u_eye_l_01.xml";
        }
        if (n3 == lft.kYK) {
            return "waw/ork_u_eye_l_01.xml";
        }
        if (n3 == lft.kYI) {
            return "waw/mahirim_u_eye_l_01.xml";
        }
        assert (false);
        return null;
    }

    public static String CE(int n2) {
        int n3 = lft.JE(n2);
        if (n3 == lft.kYH) {
            return "waw/hum_u_eye_r_01.xml";
        }
        if (n3 == lft.kYG) {
            return "waw/dwarf_u_eye_r_01.xml";
        }
        if (n3 == lft.kYJ) {
            return "waw/mir_u_eye_r_01.xml";
        }
        if (n3 == lft.kYF) {
            return "waw/alf_u_eye_r_01.xml";
        }
        if (n3 == lft.kYK) {
            return "waw/ork_u_eye_r_01.xml";
        }
        if (n3 == lft.kYI) {
            return "waw/mahirim_u_eye_r_01.xml";
        }
        assert (false);
        return null;
    }

    private igs() {
    }
}

