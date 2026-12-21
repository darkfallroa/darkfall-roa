// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.darkfall;

import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import spenefett.gamelogic.darkfall.SFDarkfallConstants$Genders;
import spenefett.gamelogic.darkfall.SFDarkfallConstants$RaceGenderEnum;
import spenefett.gamelogic.darkfall.SFDarkfallConstants$Races;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.util.SFGamelogicInfo$TileRating;
import spenefett.util.SFVector3;

public class SFDarkfallConstants {
    public static final int ajw = 48;
    public static final float ajx = 0.25f;
    public static final boolean ajy = true;
    public static final int[] ajz = new int[]{1, 5815, 3087, 14021, 13915, 4937, 6713, 47, 97, 12550, 3749, 12847, 7143, 2817, 12398, 2736, 12666, 12659, 2739, 12544, 12610, 12653, 5003, 5003, 10450, 12587, 3943, 549, 3930, 12605, 2752, 12380, 12624, 12626, 12609, 5329, 6518, 6400, 8178, 12559, 12531, 12528, 12522, 8660, 8333, 12501, 12478, 12405, 6763, 12442, 11485, 12435, 3047, 12422, 12417, 12010, 6163, 5624, 6488, 1138, 4701, 8349, 11016, 8065, 4965, 184, 8395, 6113, 7161, 3050, 333, 8010, 3642, 5474, 12313, 12309, 10741, 11937, 12234, 12262, 12211, 126, 12227, 322, 12218, 12205, 7604, 12162, 12148, 12120, 6692, 4474, 12132, 12128, 11963, 12022, 12119, 11661, 11367, 2130, 11723, 11250, 3843, 12073, 11895, 11344, 11413, 4666, 12090, 12071, 11570, 2819, 12038, 12029, 10340, 12003, 11809, 11587, 3556, 11911, 11880, 2322, 5128, 6619, 1771, 11861, 11701, 11304, 11788, 11222, 11710, 11709, 7856, 9966, 4825, 11256, 1424, 11620, 11576, 11525, 11377, 11353, 11364, 11322, 11287, 4043, 11191, 11183, 10706, 4119, 5444, 8195, 3766, 11079, 1088, 11142, 9189, 11107, 10058, 11115, 4845, 10995, 11098, 6349, 1263, 5760, 7290, 3289, 2098, 1643, 638, 1312, 1429, 5790, 10446, 11031, 11030, 11029, 6770, 362, 3183, 10923, 7021, 1612, 10999, 10985, 3049, 10962, 10959, 4140, 5142, 4319, 3272, 10920, 2965, 4063, 2153, 5582, 1298, 10901, 2824, 10898, 7753, 10896, 10892, 7587, 4372, 1100, 10864, 3127, 10885, 7204, 1299, 7292, 10881, 2301, 10873, 4418, 341, 10866, 6323, 10861, 7105, 10858, 10871, 10854, 10852, 10840, 10839, 3295, 523, 10808, 2156, 3188, 7896, 10776, 6556, 2289, 5927, 10758, 10757, 6253, 7072, 8903, 10750, 9848, 10731, 3230, 10627, 10716, 10697, 1636, 10665, 6655, 5463, 4842, 10659, 10645, 2787, 8769, 10618, 10624, 6432, 3672, 10588, 6275, 4729, 10603, 10596, 8338, 3845, 7302, 5843, 9499, 9606, 10014, 10035, 1066, 8214, 6759, 10587, 10554, 8619, 2454, 8597, 9887, 9399, 8355, 6092, 1917, 10560, 9589, 92, 9660, 10539, 10335, 10526, 21, 1432, 432, 3232, 8750, 588, 10489, 9624, 10476, 10461, 5169, 9417, 10087, 4105, 8909, 10328, 7379, 10246, 10239, 86, 7329, 10079, 9160, 2158, 6310, 9220, 8653, 8950, 2663, 9010, 684, 2899, 270, 5786, 735, 8818, 9755, 9705, 514, 9733, 4756, 4173, 4728, 9600, 3732, 9453, 9390, 6003, 2444, 954, 9254, 181, 3812, 5086, 1040, 277, 5484, 3461, 963, 413, 9059, 9041, 9032, 3143, 6646, 8563, 1807, 2591, 316, 5689, 5164, 2778, 5327, 4507, 8223, 1278, 8657, 6, 8590, 1105, 8471, 8436, 8364, 8327, 3170, 8296, 2770, 3125, 403, 8279, 6777, 3137, 8236, 7, 2722, 8197, 4470, 6621, 3252, 5, 54, 37, 103, 7230, 6579, 7212, 6887, 6729, 3159, 7362, 8, 1699, 2028, 62, 1518, 6608, 427, 611, 1677, 49, 299, 56, 1844, 3194, 7376, 2389, 7144, 7501, 4206, 6620, 7904, 6696, 7822, 1070, 5742, 4985, 6288, 6975, 6917, 6802, 6796, 3831, 2311, 3528, 324, 6376, 6560, 8246, 6656, 6735, 6773, 2265, 6367, 6326, 5222, 6248, 6208, 2447, 6096, 6119, 2753, 2989, 3815, 6031, 6389, 4471, 6812, 5952, 5948, 2337, 3777, 612, 4129, 4125, 5774, 5602, 5656, 4178, 5638, 5606, 4210, 1415, 4919, 1406, 5452, 632, 5408, 5355, 5337, 5282, 5209, 4839, 538, 3830, 78, 4870, 4832, 4472, 4809, 4807, 4790, 3034, 1354, 3100, 4603, 2906, 4551, 2067, 4385, 4262, 4281, 4164, 781, 4162, 4046, 4025, 2429, 3939, 2585, 3913, 3908, 1390, 3879, 3016, 3824, 600, 2536, 1314, 3586, 3564, 3573, 3552, 2238, 3433, 3432, 3420, 3400, 3342, 3330, 3032, 3247, 3231, 3149, 1987, 2485, 3115, 3029, 2847, 3059, 1963, 2852, 2669, 1631, 2872, 69, 3056, 2851, 642, 4511, 2270, 2406, 2769, 2317, 2709, 2695, 2681, 500, 2676, 2674, 2231, 1472, 2879, 2685, 3479, 2677, 447, 2659, 876, 2657, 2574, 2571, 712, 2522, 1721, 2481, 2469, 1832, 2381, 2324, 2254, 2210, 2159, 2032, 2011, 1446, 24, 1857, 1848, 1821, 1785, 1763, 82, 1655, 999, 1610, 1458, 1115, 1093, 802, 778, 722, 594, 616, 205, 348, 400, 169, 196, 244, 115, 52, 42, 38, 27, 2675, 124, 32, 147, 66, 776, 992, 199, 18, 239, 357, 3174, 201, 111, 2734, 122, 165, 2806, 23, 1620, 44, 3172, 15, 186, 112, 1629, 2091, 2179, 129, 2023, 95, 459, 114, 211, 120, 912, 756, 2693, 75, 625, 2206, 614, 162, 139, 627, 2037, 83, 16, 1590, 345, 6424, 127, 2738, 19, 269, 151, 1273, 1077, 1816, 93, 801, 128, 1615, 2692, 819, 794, 2689, 355, 1030, 2127, 1665, 247, 998, 315, 1027, 1515, 961, 144, 36, 837, 65, 156, 94, 2036, 39, 64, 137, 33, 254, 74, 170, 190, 22, 30, 59, 2500, 440, 70, 251, 9, 3532, 2696, 87, 130, 1005, 313, 61, 670, 1112, 412, 11, 285, 12, 2090, 1002, 15534, 343, 4063, 7564};
    public static final int aka = 5;
    public static final int akb = 3;
    public static final int akc = 6;
    public static final int akd = 0;
    public static final int ake = 1;
    public static final int akf = 2;
    public static final int akg = 3;
    public static final int akh = 4;
    public static final int aki = 5;
    public static final int akj = 6;
    public static final Set lbd = Collections.unmodifiableSet(new HashSet<String>(Arrays.asList("ff32")));
    public static final String lbh = "ff32";
    public static final String nqi = "Dawnshore";
    public static final int alel = 21039;
    public static final long algu = 30000L;
    public static final long algv = 10000L;
    public static final String algx = "Leaving Dawnshore is permanent - you can never return. Use the portal again within 30 seconds to depart for your racial capital.";
    public static final String ccha = "The isle is closed to you.";
    public static final String asqa = "TUTORIAL_GRADUATION:";
    public static final Map cchb = SFDarkfallConstants.gxx();
    public static final String cchc = "Departure Arch (one-way)";
    public static final int akk = 0;
    public static final int akl = 1;
    public static final int akm = 2;
    public static final String akn = "Male";
    public static final String ako = "Female";
    public static final int akp = 0;
    public static final int akq = 0;
    public static final int akr = 0;
    public static final int aks = 1000;
    public static final int akt = -1000;
    public static final int aku = 0;
    public static final int akv = 100;
    public static final int akw = -100;
    public static final int akx = 200;
    public static final int aky = 100;
    public static final int akz = 1;
    public static final String ala = "Saint";
    public static final String alb = "Villain";
    public static final String alc = "";
    public static final int ald = -50;
    public static final int ale = 0;
    public static final int alf = -50;
    public static final int alg = -1;
    public static final String alh = "Neutral";
    public static final String ali = "Good";
    public static final String alj = "Evil";
    public static final SFVector3 alk = new SFVector3(Float.MAX_VALUE, Float.MAX_VALUE, Float.MAX_VALUE);
    public static final boolean all = true;
    public static final float alm = 0.2f;
    public static final float aln = 2.0f;
    public static final float alo = 4.0f;
    public static final float alp = 10.0f;
    public static final float alq = 2.0f;
    public static final float alr = 10.0f;
    public static final float als = 1.0f;
    public static final float alt = 3.5f;
    public static final int alu = 1200;
    public static final float alv = 100.0f;
    public static final float alw = 1000.0f;
    public static final float alx = 20.0f;
    public static final int aly = 250;
    public static final int alz = 250;
    public static final float ama = 1.0f;
    public static final float amb = 0.05f;
    public static final float amc = 0.001f;
    public static final float amd = 1.0f;
    public static final boolean ame = true;
    public static final boolean amf = false;
    private static List amg = null;
    private static List amh = null;
    public static String[] ami = new String[]{null, "slider_shaft_color_skin_alfar.bmp", "slider_shaft_color_skin_dwarf.bmp", "slider_shaft_color_skin_human.bmp", "slider_shaft_color_skin_mahirim.bmp", "slider_shaft_color_skin_mirdain.bmp", "slider_shaft_color_skin_ork.bmp"};
    public static String[] amj = new String[]{null, "slider_shaft_color_hair_alfar.bmp", "slider_shaft_color_hair_dwarf.bmp", "slider_shaft_color_hair_human.bmp", "slider_shaft_color_hair_mahirim.bmp", "slider_shaft_color_hair_mirdain.bmp", "slider_shaft_color_hair_ork.bmp"};

    public static boolean ayl(String string) {
        return string != null && lbd.contains(string.toLowerCase()) && rep.wmo();
    }

    public static String afx(int n) {
        switch (n) {
            case 3: {
                return "Sanguine";
            }
            case 2: {
                return "Sanguine";
            }
            case 5: {
                return "Sanguine";
            }
            case 6: {
                return "Flaming Skull";
            }
            case 4: {
                return "Flaming Skull";
            }
            case 1: {
                return "Shoal";
            }
        }
        return null;
    }

    private static Map gxx() {
        HashMap<String, SFVector3> hashMap = new HashMap<String, SFVector3>();
        hashMap.put(lbh, new SFVector3(16022.0f, 267.0f, -15582.0f));
        return Collections.unmodifiableMap(hashMap);
    }

    public static boolean byx(String string) {
        return string != null && cchb.containsKey(string.toLowerCase()) && rep.wmo();
    }

    public static final int aaa(SFGamelogicInfo$TileRating sFGamelogicInfo$TileRating) {
        if (sFGamelogicInfo$TileRating != null) {
            switch (sFGamelogicInfo$TileRating) {
                case LAWFUL_PLAYER_CITY: 
                case LAWLESS_PLAYER_CITY: {
                    return 1500;
                }
            }
            return 3000;
        }
        return 1500;
    }

    public static int aap(String string) {
        if (string == null || string.trim().equals(alc)) {
            return 0;
        }
        if (SFDarkfallConstants$Races.DF_RACE_ALFAR_ENUM.amr.contains(string.toLowerCase())) {
            return 1;
        }
        if (SFDarkfallConstants$Races.DF_RACE_DWARF_ENUM.amr.contains(string.toLowerCase())) {
            return 2;
        }
        if (SFDarkfallConstants$Races.DF_RACE_HUMAN_ENUM.amr.contains(string.toLowerCase())) {
            return 3;
        }
        if (SFDarkfallConstants$Races.DF_RACE_MAHIRIM_ENUM.amr.contains(string.toLowerCase())) {
            return 4;
        }
        if (SFDarkfallConstants$Races.DF_RACE_MIRDAIN_ENUM.amr.contains(string.toLowerCase())) {
            return 5;
        }
        if (SFDarkfallConstants$Races.DF_RACE_ORK_ENUM.amr.contains(string.toLowerCase())) {
            return 6;
        }
        return 0;
    }

    public static int aaq(String string) {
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

    public static int aar(String string) {
        if (string == null || string.trim().equals(alc)) {
            return 0;
        }
        if (SFDarkfallConstants$Genders.DF_GENDER_MALE_ENUM.amm.contains(string.toLowerCase())) {
            return 1;
        }
        if (SFDarkfallConstants$Genders.DF_GENDER_FEMALE_ENUM.amm.contains(string.toLowerCase())) {
            return 2;
        }
        return 0;
    }

    public static int aas(String string) {
        if (string.equalsIgnoreCase("male")) {
            return 1;
        }
        if (string.equalsIgnoreCase("female")) {
            return 2;
        }
        return 0;
    }

    public static boolean aak(int n) {
        return n == 3 || n == 1 || n == 2 || n == 4 || n == 5 || n == 6;
    }

    public static String aal(int n) {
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

    public static String aac(String string, String string2) {
        return string + " " + string2;
    }

    public static List acr() {
        if (amg == null) {
            amg = ner.rzj();
            amg.add(SFDarkfallConstants.aal(3));
            amg.add(SFDarkfallConstants.aal(2));
            amg.add(SFDarkfallConstants.aal(5));
            amg.add(SFDarkfallConstants.aal(1));
            amg.add(SFDarkfallConstants.aal(6));
            amg.add(SFDarkfallConstants.aal(4));
        }
        return amg;
    }

    public static List acs() {
        if (amh == null) {
            amh = ner.rzj();
            amh.add(alj);
            amh.add(ali);
        }
        return amh;
    }

    public static int aat(String string) {
        if (string.equals(alj)) {
            return -1;
        }
        return 1;
    }

    public static String aam(int n) {
        if (n >= 0) {
            return ali;
        }
        return alj;
    }

    public static boolean aan(int n) {
        return n < 0;
    }

    public static boolean aae(int n, int n2) {
        int n3 = SFDarkfallConstants.aar(n);
        int n4 = SFDarkfallConstants.aar(n2);
        if (n3 == 0) {
            return true;
        }
        if (n4 == 0) {
            return true;
        }
        return SFDarkfallConstants.aaf(n3, n4);
    }

    public static boolean aaf(int n, int n2) {
        return true;
    }

    public static int[] aao(int n) {
        switch (n) {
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

    public static String aap(int n) {
        if (n == SFResourceConstants.uer || n == SFResourceConstants.ues) {
            return "Alfar";
        }
        if (n == SFResourceConstants.uev || n == SFResourceConstants.uew) {
            return "Human";
        }
        if (n == SFResourceConstants.uet || n == SFResourceConstants.ueu) {
            return "Dwarf";
        }
        if (n == SFResourceConstants.uez || n == SFResourceConstants.ufa) {
            return "Mirdain";
        }
        if (n == SFResourceConstants.uex || n == SFResourceConstants.uey) {
            return "Mahirim";
        }
        if (n == SFResourceConstants.ufb || n == SFResourceConstants.ufc) {
            return "Ork";
        }
        return null;
    }

    public static int aaq(int n) {
        if (n == SFResourceConstants.uer || n == SFResourceConstants.uev || n == SFResourceConstants.uet || n == SFResourceConstants.uez || n == SFResourceConstants.uex || n == SFResourceConstants.ufb) {
            return 2;
        }
        if (n == SFResourceConstants.ues || n == SFResourceConstants.uew || n == SFResourceConstants.ueu || n == SFResourceConstants.ufa || n == SFResourceConstants.uey || n == SFResourceConstants.ufc) {
            return 1;
        }
        return 0;
    }

    public static int aar(int n) {
        if (n == SFResourceConstants.uer || n == SFResourceConstants.ues) {
            return 1;
        }
        if (n == SFResourceConstants.uev || n == SFResourceConstants.uew) {
            return 3;
        }
        if (n == SFResourceConstants.uet || n == SFResourceConstants.ueu) {
            return 2;
        }
        if (n == SFResourceConstants.uez || n == SFResourceConstants.ufa) {
            return 5;
        }
        if (n == SFResourceConstants.uex || n == SFResourceConstants.uey) {
            return 4;
        }
        if (n == SFResourceConstants.ufb || n == SFResourceConstants.ufc) {
            return 6;
        }
        return 0;
    }

    public static int aas(int n) {
        switch (n) {
            case 1: {
                return SFResourceConstants.uel;
            }
            case 2: {
                return SFResourceConstants.uem;
            }
            case 3: {
                return SFResourceConstants.uen;
            }
            case 4: {
                return SFResourceConstants.ueo;
            }
            case 5: {
                return SFResourceConstants.uep;
            }
            case 6: {
                return SFResourceConstants.ueq;
            }
        }
        nhv.aav(5, "SFDarkfallConstants", "getCharacterResourceTypeFromRaceID() Non a RaceID. Returns 0");
        return 0;
    }

    public static boolean aat(int n) {
        return n == SFResourceConstants.ues || n == SFResourceConstants.ueu || n == SFResourceConstants.uey || n == SFResourceConstants.ufa || n == SFResourceConstants.uew || n == SFResourceConstants.ufc;
    }

    public static String aau(int n) {
        switch (n) {
            case 1: {
                return akn;
            }
            case 2: {
                return ako;
            }
        }
        nhv.aav(5, "SFDarkfallConstants", "getRaceName() : Unknown Gender [" + n + "]");
        return null;
    }

    public static nlg aav(int n) {
        if (n == 1) {
            return nfb.brxv;
        }
        if (n == 2) {
            return nfb.brxw;
        }
        nhv.acz("SFDarkfallConstants", "getGenderUtterance() : Unknown Gender [" + n + "]");
        return null;
    }

    public static nlg aau(String string) {
        if (string.equals(akn)) {
            return nfb.brxv;
        }
        if (string.equals(ako)) {
            return nfb.brxw;
        }
        nhv.acz("SFDarkfallConstants", "getGenderUtterance() : Unknown Gender [" + string + "]");
        return null;
    }

    public static int aaw(int n) {
        switch (n) {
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

    public static int aax(int n) {
        switch (n) {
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

    public static SFDarkfallConstants$RaceGenderEnum aay(int n) {
        if (n == SFResourceConstants.uev) {
            return SFDarkfallConstants$RaceGenderEnum.HUMAN_FEMALE;
        }
        if (n == SFResourceConstants.uew) {
            return SFDarkfallConstants$RaceGenderEnum.HUMAN_MALE;
        }
        if (n == SFResourceConstants.uer) {
            return SFDarkfallConstants$RaceGenderEnum.ALFAR_FEMALE;
        }
        if (n == SFResourceConstants.ues) {
            return SFDarkfallConstants$RaceGenderEnum.ALFAR_MALE;
        }
        if (n == SFResourceConstants.ufb) {
            return SFDarkfallConstants$RaceGenderEnum.ORK_FEMALE;
        }
        if (n == SFResourceConstants.ufc) {
            return SFDarkfallConstants$RaceGenderEnum.ORK_MALE;
        }
        if (n == SFResourceConstants.uet) {
            return SFDarkfallConstants$RaceGenderEnum.DWARF_FEMALE;
        }
        if (n == SFResourceConstants.ueu) {
            return SFDarkfallConstants$RaceGenderEnum.DWARF_MALE;
        }
        if (n == SFResourceConstants.uex) {
            return SFDarkfallConstants$RaceGenderEnum.MAHIRIM_FEMALE;
        }
        if (n == SFResourceConstants.uey) {
            return SFDarkfallConstants$RaceGenderEnum.MAHIRIM_MALE;
        }
        if (n == SFResourceConstants.uez) {
            return SFDarkfallConstants$RaceGenderEnum.MIRDAIN_FEMALE;
        }
        if (n == SFResourceConstants.ufa) {
            return SFDarkfallConstants$RaceGenderEnum.MIRDAIN_MALE;
        }
        return SFDarkfallConstants$RaceGenderEnum.UKNOWN;
    }

    public static String aaz(int n) {
        SFDarkfallConstants$RaceGenderEnum sFDarkfallConstants$RaceGenderEnum = SFDarkfallConstants$RaceGenderEnum.values()[n];
        switch (sFDarkfallConstants$RaceGenderEnum.ordinal()) {
            case 3: {
                return "Alfar Female";
            }
            case 4: {
                return "Alfar Male";
            }
            case 7: {
                return "Dwarf Female";
            }
            case 8: {
                return "Dwarf Male";
            }
            case 1: {
                return "Human Female";
            }
            case 2: {
                return "Human Male";
            }
            case 9: {
                return "Mahirim Female";
            }
            case 10: {
                return "Mahirim Male";
            }
            case 11: {
                return "Mirdain Female";
            }
            case 12: {
                return "Mirdain Male";
            }
            case 5: {
                return "Ork Female";
            }
            case 6: {
                return "Ork Male";
            }
        }
        return "Unknown";
    }

    public static int aag(int n, int n2) {
        int n3 = 0;
        switch (n) {
            case 3: {
                if (n2 == 2) {
                    n3 = SFResourceConstants.uev;
                    break;
                }
                if (n2 != 1) break;
                n3 = SFResourceConstants.uew;
                break;
            }
            case 2: {
                if (n2 == 2) {
                    n3 = SFResourceConstants.uet;
                    break;
                }
                if (n2 != 1) break;
                n3 = SFResourceConstants.ueu;
                break;
            }
            case 5: {
                if (n2 == 2) {
                    n3 = SFResourceConstants.uez;
                    break;
                }
                if (n2 != 1) break;
                n3 = SFResourceConstants.ufa;
                break;
            }
            case 1: {
                if (n2 == 2) {
                    n3 = SFResourceConstants.uer;
                    break;
                }
                if (n2 != 1) break;
                n3 = SFResourceConstants.ues;
                break;
            }
            case 6: {
                if (n2 == 2) {
                    n3 = SFResourceConstants.ufb;
                    break;
                }
                if (n2 != 1) break;
                n3 = SFResourceConstants.ufc;
                break;
            }
            case 4: {
                if (n2 == 2) {
                    n3 = SFResourceConstants.uex;
                    break;
                }
                if (n2 != 1) break;
                n3 = SFResourceConstants.uey;
                break;
            }
            default: {
                n3 = SFResourceConstants.uev;
            }
        }
        return n3;
    }

    public static String aba(int n) {
        int n2 = SFResourceConstants.bso(n);
        if (n2 == SFResourceConstants.uen) {
            return "waw/hum_u_eye_l_01.xml";
        }
        if (n2 == SFResourceConstants.uem) {
            return "waw/dwarf_u_eye_l_01.xml";
        }
        if (n2 == SFResourceConstants.uep) {
            return "waw/mir_u_eye_l_01.xml";
        }
        if (n2 == SFResourceConstants.uel) {
            return "waw/alf_u_eye_l_01.xml";
        }
        if (n2 == SFResourceConstants.ueq) {
            return "waw/ork_u_eye_l_01.xml";
        }
        if (n2 == SFResourceConstants.ueo) {
            return "waw/mahirim_u_eye_l_01.xml";
        }
        assert (false);
        return null;
    }

    public static String abb(int n) {
        int n2 = SFResourceConstants.bso(n);
        if (n2 == SFResourceConstants.uen) {
            return "waw/hum_u_eye_r_01.xml";
        }
        if (n2 == SFResourceConstants.uem) {
            return "waw/dwarf_u_eye_r_01.xml";
        }
        if (n2 == SFResourceConstants.uep) {
            return "waw/mir_u_eye_r_01.xml";
        }
        if (n2 == SFResourceConstants.uel) {
            return "waw/alf_u_eye_r_01.xml";
        }
        if (n2 == SFResourceConstants.ueq) {
            return "waw/ork_u_eye_r_01.xml";
        }
        if (n2 == SFResourceConstants.ueo) {
            return "waw/mahirim_u_eye_r_01.xml";
        }
        assert (false);
        return null;
    }

    public static boolean aav(String string) {
        if (string.toLowerCase().equals("nymgate")) {
            return true;
        }
        if (string.toLowerCase().equals("kydolnyr")) {
            return true;
        }
        if (string.toLowerCase().equals("hymeland")) {
            return true;
        }
        if (string.toLowerCase().equals("namlit")) {
            return true;
        }
        if (string.toLowerCase().equals("laurgul")) {
            return true;
        }
        if (string.toLowerCase().equals("harjik")) {
            return true;
        }
        if (string.toLowerCase().equals("ozenhal")) {
            return true;
        }
        if (string.toLowerCase().equals("chillbourne")) {
            return true;
        }
        if (string.toLowerCase().equals("darkmouth")) {
            return true;
        }
        if (string.toLowerCase().equals("gunseran")) {
            return true;
        }
        return string.toLowerCase().equals("quica");
    }

    public static boolean abc(int n) {
        if (n == 2) {
            return true;
        }
        if (n == 3) {
            return false;
        }
        if (n == 4) {
            return true;
        }
        if (n == 5) {
            return false;
        }
        if (n == 6) {
            return true;
        }
        if (n == 7) {
            return false;
        }
        return n == 1;
    }

    private SFDarkfallConstants() {
    }
}

