// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Set;

public class DfSlayerRNV {
    public static final int cosi = 100;
    public static final int cosj = 3;
    public static final String cosk = "s_Slayer";
    public static final String cosl = "r_NPC Ork Slayer Master";
    public static final String cosm = "r_Slayer Contract Board";
    public static final String cosn = "se_pe_slayer_board_icon";
    public static final String coso = "se_pe_slayer_board_turnin_icon";
    public static final String cosp = "se_pe_slayer_master_icon";
    public static final String cosq = "se_pe_slayer_master_turnin_icon";
    public static final float cosr = -0.1f;
    public static final float coss = 0.0f;
    public static final int cost = 1;
    public static final boolean cosu = false;
    public static final int cosv = 750;
    public static final int cosw = 5;
    public static final String[] cosx = new String[]{"", "Fine", "Superior", "Exceptional", "Peerless", "Immaculate"};
    public static final int cosy = 1;
    public static final int cosz = 2;
    public static final int cota = 3;
    public static final int cotb = 4;
    public static final int cotc = 5;
    public static final int[] cotd = new int[]{0, 2, 2, 3, 3, 4};
    public static final int cote = 0;
    public static final int cotf = 1;
    public static final int cotg = 2;
    public static final int coth = 3;
    public static final int coti = 4;
    public static final int cotj = 5;
    public static final int cotk = 6;
    public static final int cotl = 7;
    public static final int cotm = 8;
    public static final int cotn = 9;
    public static final int coto = 10;
    public static final int cotp = 11;
    public static final int cotq = 12;
    public static final int cotr = 13;
    public static final int cots = 14;
    public static final int cott = 15;
    public static final int cotu = 16;
    public static final int cotv = 17;
    public static final int cotw = 18;
    public static final int cotx = 19;
    public static final int coty = 20;
    public static final int cotz = 21;
    public static final int coua = 22;
    public static final int coub = 23;
    public static final int couc = 24;
    public static final int coud = 25;
    public static final int coue = 26;
    public static final int couf = 27;
    public static final int coug = 28;
    public static final int couh = 29;
    public static final int coui = 30;
    public static final int couj = 31;
    public static final int couk = 32;
    public static final int coul = 33;
    public static final int coum = 34;
    public static final int coun = 35;
    public static final int couo = 36;
    public static final int coup = 37;
    public static final int couq = 38;
    public static final int cour = 39;
    public static final int cous = 40;
    public static final int cout = 41;
    public static final int couu = 42;
    public static final int couv = 43;
    public static final int couw = 44;
    public static final int coux = 45;
    public static final int couy = 46;
    public static final int couz = 47;
    public static final int cova = 48;
    public static final int covb = 49;
    public static final int covc = 50;
    public static final int covd = 51;
    public static final int cove = 52;
    public static final int covf = 53;
    public static final int covg = 54;
    public static final int covh = 55;
    public static final int covi = 56;
    public static final int covj = 57;
    public static final int covk = 58;
    public static final int covl = 59;
    public static final int covm = 60;
    public static final int covn = 61;
    public static final int covo = 62;
    public static final int covp = 63;
    public static final String[][] covq = new String[][]{{"Slashing Protection", String.valueOf(31)}, {"Piercing Protection", String.valueOf(32)}, {"Bludgeoning Protection", String.valueOf(33)}, {"Impact Protection", String.valueOf(34)}, {"Arrow Protection", String.valueOf(35)}, {"Fire Protection", String.valueOf(36)}, {"Cold Protection", String.valueOf(37)}, {"Lightning Protection", String.valueOf(38)}, {"Acid Protection", String.valueOf(39)}, {"Holy Protection", String.valueOf(40)}, {"Unholy Protection", String.valueOf(41)}, {"Arcane Protection", String.valueOf(42)}, {"Poison Protection", String.valueOf(43)}, {"Bleeding Protection", String.valueOf(44)}};
    public static final String[][] covr = new String[][]{{"Slashing Protection", String.valueOf(45)}, {"Piercing Protection", String.valueOf(46)}, {"Bludgeoning Protection", String.valueOf(47)}, {"Impact Protection", String.valueOf(48)}, {"Arrow Protection", String.valueOf(49)}, {"Fire Protection", String.valueOf(50)}, {"Cold Protection", String.valueOf(51)}, {"Lightning Protection", String.valueOf(52)}, {"Acid Protection", String.valueOf(53)}, {"Holy Protection", String.valueOf(54)}, {"Unholy Protection", String.valueOf(55)}, {"Arcane Protection", String.valueOf(56)}, {"Poison Protection", String.valueOf(57)}, {"Bleeding Protection", String.valueOf(58)}};
    public static final int[] covs = new int[]{0, 2, 3, 11, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, 26, 27, 28, 29, 30, 31, 32, 33, 34, 35, 36, 37, 38, 39, 40, 41, 42, 43, 44, 45, 46, 47, 48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 58, 59, 60, 61, 62};
    public static final int[] covt = new int[]{7200, 7152, 7120, 7136, 7168, 7184, 4848, 4864, 4880, 5024, 5104, 5168, 5216, 14704, 14720, 14736, 14752, 14768, 14784, 14800, 14816, 14832, 14848, 14864, 14880, 14896, 14912, 14928, 14944, 14960, 14976, 14992, 15008, 15024, 15040, 15056, 15072, 15088, 15104, 15120, 15136, 15152, 15168, 15184, 15200, 15216, 15232, 15248, 15264, 15280, 15296, 15312, 15328, 15344, 15360, 15376, 15392, 15408, 15424, 15440, 15520, 15536, 15552};
    private static final String[] covu = new String[]{"s_acid rain", "s_acid rain_1", "s_death fog", "s_death fog_1", "s_earthquake", "s_earthquake_1", "s_flames of vengeance", "s_flames of vengeance_1", "s_ice storm", "s_ice storm_1", "s_thunderstorm", "s_thunderstorm_1", "s_toxic rain", "s_toxic rain_1", "s_volcano", "s_volcano_1", "s_wall of fire", "s_wall of fire_1", "s_rain of arrows", "s_rain of arrows_1"};
    private static Set covv = null;
    private static final String covw = "r_Slayer Talisman ";
    public static final int covx = 3;
    public static final int covy = 0;
    public static final int covz = 1;
    public static final int cowa = 2;
    public static final int cowb = 3;
    public static final int cowc = 4;
    public static final int cowd = 5;
    public static final int cowe = 6;
    public static final int cowf = 7;
    public static final int cowg = 100;
    public static final String[] cowh = new String[]{"Slayer XP", "Slayer Points", "Scholar", "Wellspring", "Talisman Luck", "Swift Contract", "Unbowed", "Bloodproof", "Steadfast", "Unspent", "Attuned", "Enduring", "Frugal", "Patient Blade", "Persistence", "Harvest", "Rupture Sooner", "Rupture Deeper", "Bellow", "Ready", "Rally", "Weathered", "Barbs", "Cleanse", "Devotion", "Communion", "Keen Eye", "Ingrained", "Steady", "Spectral", "Sunder", "Slashing Ward", "Piercing Ward", "Bludgeoning Ward", "Impact Ward", "Arrow Ward", "Fire Ward", "Cold Ward", "Lightning Ward", "Acid Ward", "Holy Ward", "Unholy Ward", "Arcane Ward", "Poison Ward", "Bleeding Ward", "Slashing Bane", "Piercing Bane", "Bludgeoning Bane", "Impact Bane", "Arrow Bane", "Fire Bane", "Cold Bane", "Lightning Bane", "Acid Bane", "Holy Bane", "Unholy Bane", "Arcane Bane", "Poison Bane", "Bleeding Bane", "Mending", "Bloodlust", "Frenzied", "Relentless"};
    public static final int cowi = 0;
    public static final int cowj = 1;
    public static final int cowk = 2;
    public static final int cowl = 3;
    public static final int cowm = 4;
    public static final int cown = 5;
    public static final int cowo = -1;
    public static final int cowp = 0;
    public static final int cowq = 1;
    public static final int cowr = 2;
    public static final int cows = 3;
    public static final int cowt = 4;
    public static final int cowu = 5;
    public static final int cowv = 5;
    public static final int coww = 10;
    public static final String[] cowx = new String[]{"Contract", "Very Easy", "Easy", "Medium", "Hard", "Very Hard"};
    public static final int cowy = 0;
    public static final int cowz = 1;
    public static final int coxa = 2;
    public static final int coxb = 3;
    public static final int coxc = 4;
    public static final String[] coxd = new String[]{"Common", "Uncommon", "Rare", "Epic"};
    public static final int coxe = 25;
    public static final int coxf = 4;
    public static final int coxg = 1;
    public static final int coxh = 1;
    public static final int coxi = 3;
    public static final int coxj = 8;
    public static final int coxk = 4;
    public static final int coxl = 0x3FFFFFF;
    public static final int coxm = 0x40000000;

    public static int aaa(int n, DfSlayerConfig dfSlayerConfig) {
        int n2 = dfSlayerConfig == null ? 3 : Math.min(3, dfSlayerConfig.getMaxSlots());
        return Math.max(1, Math.min(n2, 1 + Math.max(0, n)));
    }

    public static int aai(int n, long l) {
        long l2 = Math.max(-8589934588L, Math.min(0x1FFFFFFFCL, l));
        long l3 = (long)n + l2;
        return (int)Math.max(0L, Math.min(Integer.MAX_VALUE, l3));
    }

    public static boolean aaa(String string, int n, DfSlayerConfig dfSlayerConfig, int n2) {
        int n3 = 0;
        int[][] nArray = DfSlayerRNV.cmd(string);
        for (int i = 0; i < nArray.length; ++i) {
            if (nArray[i][0] <= 0) continue;
            ++n3;
        }
        if (n3 >= DfSlayerRNV.aaa(n, dfSlayerConfig)) {
            return false;
        }
        if (n2 == 1) {
            return false;
        }
        return !DfSlayerRNV.fev(n2) || n2 > 4 || n2 == 2;
    }

    public static boolean cma(String string) {
        int[][] nArray = DfSlayerRNV.cmd(string);
        for (int i = 0; i < nArray.length; ++i) {
            if (nArray[i][0] <= 0 || nArray[i][2] <= 0 || nArray[i][1] > 0) continue;
            return true;
        }
        return false;
    }

    public static int cmb(String string) {
        if (string == null) {
            return -1;
        }
        for (int i = 0; i < covr.length; ++i) {
            if (!covr[i][0].equals(string)) continue;
            return Integer.parseInt(covr[i][1]);
        }
        return -1;
    }

    public static int fep(int n) {
        if (n == 7) {
            return 49;
        }
        if (n == 2) {
            return 46;
        }
        if (n == 3) {
            return 45;
        }
        if (n == 5) {
            return 59;
        }
        if (n == 1) {
            return 60;
        }
        return -1;
    }

    public static int cmc(String string) {
        if (string == null) {
            return -1;
        }
        for (int i = 0; i < covq.length; ++i) {
            if (!covq[i][0].equals(string)) continue;
            return Integer.parseInt(covq[i][1]);
        }
        return -1;
    }

    public static boolean feq(int n) {
        if (n == 11 || n == 12 || n == 3 || n == 0 || n == 2) {
            return true;
        }
        if (n == 60 || n == 61 || n == 62) {
            return true;
        }
        return n >= 13 && n <= 30 && n != 18 && n != 21;
    }

    public static boolean fer(int n) {
        if (n <= 0) {
            return false;
        }
        if (covv == null) {
            HashSet<Integer> hashSet = new HashSet<Integer>();
            dux dux2 = hsj.bvK();
            if (dux2 == null) {
                return false;
            }
            StringBuilder stringBuilder = new StringBuilder();
            for (int i = 0; i < covu.length; ++i) {
                int n2 = dux2.getType(covu[i]);
                if (n2 > 0) {
                    hashSet.add(n2);
                    continue;
                }
                if (stringBuilder.length() > 0) {
                    stringBuilder.append(", ");
                }
                stringBuilder.append(covu[i]);
            }
            if (stringBuilder.length() > 0) {
                dkh.c((int)5, (String)"SFSlayerConstants", (String)("isFieldAoeSkill() these field AoE names are not in the skill tree and are therefore NOT warded by Weathered: " + String.valueOf(stringBuilder)));
            }
            covv = hashSet;
        }
        return covv.contains(n);
    }

    public static boolean fes(int n) {
        if (n <= 0) {
            return false;
        }
        String string = hsj.bvJ().getName(n);
        if (string == null || !string.startsWith(covw)) {
            return false;
        }
        if (string.startsWith("r_Slayer Talisman Box")) {
            return false;
        }
        return !string.startsWith("r_Slayer Talisman Unidentified");
    }

    public static boolean fet(int n) {
        if (n <= 0) {
            return false;
        }
        String string = hsj.bvJ().getName(n);
        return string != null && string.startsWith(covw);
    }

    public static String abx(int n, float f) {
        if (n < 0 || n >= cowh.length) {
            return "";
        }
        return DfSlayerRNV.feu(n) + ": " + DfSlayerRNV.aby(n, f);
    }

    public static String aby(int n, float f) {
        int n2;
        String string = DfSlayerRNV.bfy(f) + "%";
        switch (n) {
            case 0: {
                return "+" + string + " Slayer XP from kills";
            }
            case 1: {
                return "+" + string + " Slayer Points from contracts";
            }
            case 2: {
                return "+" + string + " Mastery XP from kills";
            }
            case 3: {
                return "+" + string + " Essence from souls";
            }
            case 4: {
                return string + " chance to upgrade a contract's talisman reward";
            }
            case 5: {
                return "Contracts need " + string + " fewer kills";
            }
            case 10: {
                return "+" + string + " chance for mastery passives to trigger";
            }
            case 11: {
                return "+" + DfSlayerRNV.bfy(f) + " min aura duration";
            }
            case 12: {
                return "No effect (retired)";
            }
            case 13: {
                return "+" + DfSlayerRNV.bfy(f) + " sec Gore duration between hits";
            }
            case 14: {
                return "+" + DfSlayerRNV.bfy(f) + " sec Momentum duration between hits";
            }
            case 15: {
                return "-" + DfSlayerRNV.bfy(f) + " sec Red Harvest cooldown";
            }
            case 16: {
                return "Rupture needs " + DfSlayerRNV.bfy(f) + " fewer Gore " + DfSlayerRNV.aaa(f, "stack", "stacks");
            }
            case 17: {
                return "+" + DfSlayerRNV.bfy(f) + " maximum " + DfSlayerRNV.aaa(f, "Rupture", "Ruptures");
            }
            case 18: {
                return "+" + DfSlayerRNV.bfy(f) + " m Provoke range";
            }
            case 19: {
                return "-" + DfSlayerRNV.bfy(f) + " sec Aegis cooldown";
            }
            case 20: {
                return "-" + DfSlayerRNV.bfy(f) + " sec Unbroken Line cooldown";
            }
            case 21: {
                return "-" + DfSlayerRNV.bfy(f) + "% damage from lingering monster spells";
            }
            case 22: {
                return "+" + DfSlayerRNV.bfy(f) + " Bulwark thorns damage";
            }
            case 23: {
                return "Purification removes " + DfSlayerRNV.bfy(f) + " more " + DfSlayerRNV.aaa(f, "type", "types") + " of debuff";
            }
            case 24: {
                return "-" + DfSlayerRNV.bfy(f) + " sec Sanctuary cooldown";
            }
            case 25: {
                return "Mana Blast heals your party for +" + DfSlayerRNV.bfy(f) + "% of its damage";
            }
            case 26: {
                return "Bullseye needs " + DfSlayerRNV.bfy(f) + " fewer " + DfSlayerRNV.aaa(f, "arrow", "arrows");
            }
            case 27: {
                return "+" + DfSlayerRNV.bfy(f) + " maximum Second Nature " + DfSlayerRNV.aaa(f, "stack", "stacks");
            }
            case 28: {
                return "+" + DfSlayerRNV.bfy(f) + " sec before Bullseye and Second Nature reset";
            }
            case 29: {
                return "-" + DfSlayerRNV.bfy(f) + " sec Phantom Quiver cooldown";
            }
            case 30: {
                return "Breach strips " + DfSlayerRNV.bfy(f) + " more Arrow Protection";
            }
            case 59: {
                return "+" + string + " healing done outside PvP";
            }
            case 60: {
                return "+" + string + " Bloodthirst lifesteal on Power Attacks";
            }
            case 61: {
                return "+" + string + " maximum Frenzy swing speed";
            }
            case 62: {
                return "-" + DfSlayerRNV.bfy(f) + " sec Enrage cooldown";
            }
        }
        for (n2 = 0; n2 < covr.length; ++n2) {
            if (Integer.parseInt(covr[n2][1]) != n) continue;
            return "+" + DfSlayerRNV.bfy(f) + " to your " + covr[n2][0].replace(" Protection", " damage") + " on monsters";
        }
        for (n2 = 0; n2 < covq.length; ++n2) {
            if (Integer.parseInt(covq[n2][1]) != n) continue;
            return "+" + DfSlayerRNV.bfy(f) + " " + covq[n2][0] + " against monsters";
        }
        return "+" + string;
    }

    public static String feu(int n) {
        return n < 0 || n >= cowh.length ? "" : cowh[n];
    }

    private static String bfy(float f) {
        float f2 = (float)Math.round(f * 10.0f) / 10.0f;
        return f2 == (float)((int)f2) ? Integer.toString((int)f2) : Float.toString(f2);
    }

    public static boolean fev(int n) {
        return n >= 1 && n < 100;
    }

    public static int few(int n) {
        if (n >= 13 && n <= 17) {
            return 2;
        }
        if (n >= 18 && n <= 22) {
            return 3;
        }
        if (n >= 23 && n <= 25) {
            return 5;
        }
        if (n >= 26 && n <= 30) {
            return 7;
        }
        if (n >= 60 && n <= 62) {
            return 1;
        }
        return 0;
    }

    public static boolean aab(int n, boolean bl, int n2) {
        if (n <= 0) {
            return true;
        }
        return bl && n < Math.min(3, Math.max(1, n2));
    }

    public static int fex(int n) {
        if (!DfSlayerRNV.fes(n)) {
            return 0;
        }
        String string = hsj.bvJ().getName(n);
        String string2 = string.substring(covw.length()).trim();
        for (int i = 1; i < cosx.length; ++i) {
            if (!cosx[i].equalsIgnoreCase(string2)) continue;
            return i;
        }
        return 0;
    }

    public static String aag(int n, float f, float f2) {
        boolean bl = DfSlayerRNV.feq(n);
        float f3 = bl ? 1.0f : 0.1f;
        float f4 = bl ? (float)Math.round(f) : (float)Math.round(f * 10.0f) / 10.0f;
        float f5 = bl ? (float)Math.round(f2) : (float)Math.round(f2 * 10.0f) / 10.0f;
        f4 = Math.max(f3, f4);
        f5 = Math.max(f4, f5);
        return "[" + DfSlayerRNV.bfy(f4) + " - " + DfSlayerRNV.bfy(f5) + "]";
    }

    private static String aaa(float f, String string, String string2) {
        return Math.round(f * 10.0f) == 10 ? string : string2;
    }

    public static int[][] cmd(String string) {
        if (string == null || string.length() == 0) {
            return new int[0][];
        }
        String[] stringArray = string.split("\\|");
        ArrayList<int[]> arrayList = new ArrayList<int[]>();
        for (int i = 0; i < stringArray.length; ++i) {
            String[] stringArray2 = stringArray[i].split(":");
            if (stringArray2.length != 3 && stringArray2.length != 4) continue;
            try {
                int[] nArray;
                int n = stringArray2.length == 4 ? DfSlayerRNV.cme(stringArray2[3]) : 0;
                int n2 = DfSlayerRNV.ffk(n);
                int[] nArray2 = new int[]{Integer.parseInt(stringArray2[0].trim()), Integer.parseInt(stringArray2[1].trim()), Integer.parseInt(stringArray2[2].trim()), DfSlayerRNV.ffg(n) ? 1 : 0, DfSlayerRNV.ffh(n)};
                if (DfSlayerRNV.ffl(n)) {
                    arrayList.add(new int[]{nArray2[0], nArray2[1], nArray2[2], nArray2[3], nArray2[4], DfSlayerRNV.ffi(n) ? 1 : 0, n2, 1});
                    continue;
                }
                if (n2 > 0) {
                    arrayList.add(new int[]{nArray2[0], nArray2[1], nArray2[2], nArray2[3], nArray2[4], DfSlayerRNV.ffi(n) ? 1 : 0, n2});
                    continue;
                }
                if (DfSlayerRNV.ffi(n)) {
                    int[] nArray3 = new int[6];
                    nArray3[0] = nArray2[0];
                    nArray3[1] = nArray2[1];
                    nArray3[2] = nArray2[2];
                    nArray3[3] = nArray2[3];
                    nArray3[4] = nArray2[4];
                    nArray = nArray3;
                    nArray3[5] = 1;
                } else {
                    nArray = nArray2;
                }
                arrayList.add(nArray);
                continue;
            }
            catch (NumberFormatException numberFormatException) {
                // empty catch block
            }
        }
        return (int[][])arrayList.toArray((T[])new int[arrayList.size()][]);
    }

    public static int fey(int n) {
        if (n < 0) {
            return 1;
        }
        return Math.min(5, n / 10 + 1);
    }

    public static boolean aox(int n, int n2) {
        if (n2 <= 1) {
            return true;
        }
        return n2 <= DfSlayerRNV.fey(n);
    }

    public static int fez(int n) {
        return Math.max(0, (n - 1) * 10);
    }

    public static boolean ffa(int n) {
        return n >= 1 && n <= 5;
    }

    public static String ffb(int n) {
        return n >= 0 && n < cowx.length ? cowx[n] : "Unknown";
    }

    public static boolean ffc(int n) {
        return n >= 1 && n <= 5;
    }

    public static int ffd(int n) {
        return Math.max(0, Math.min(4, n / 25));
    }

    public static int ffe(int n) {
        return n < 0 || n >= 4 ? 0 : n;
    }

    public static String fff(int n) {
        return coxd[DfSlayerRNV.ffe(n)];
    }

    public static int aap(boolean bl, int n) {
        return (bl ? 1 : 0) | DfSlayerRNV.ffe(n) << 1;
    }

    public static boolean ffg(int n) {
        return (n & 1) != 0;
    }

    public static int ffh(int n) {
        return DfSlayerRNV.ffe(n >> 1 & 3);
    }

    public static boolean ffi(int n) {
        return (n & 8) != 0;
    }

    public static int cme(String string) {
        try {
            return Math.max(0, Integer.parseInt(string.trim()));
        }
        catch (RuntimeException runtimeException) {
            return 0;
        }
    }

    public static int aec(int[] nArray) {
        return nArray == null || nArray.length <= 4 ? 0 : DfSlayerRNV.ffe(nArray[4]);
    }

    public static boolean aed(int[] nArray) {
        return nArray != null && nArray.length > 5 && nArray[5] == 1;
    }

    public static int ffj(int n) {
        return Math.max(0, Math.min(0x3FFFFFF, n)) << 4;
    }

    public static int ffk(int n) {
        return n >>> 4 & 0x3FFFFFF;
    }

    public static int aee(int[] nArray) {
        return nArray == null || nArray.length <= 6 ? 0 : Math.max(0, nArray[6]);
    }

    public static boolean ffl(int n) {
        return (n & 0x40000000) != 0;
    }

    public static boolean aef(int[] nArray) {
        return nArray != null && nArray.length > 7 && nArray[7] == 1;
    }
}

