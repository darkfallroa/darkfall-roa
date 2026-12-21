// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package dfhost.loot;

import java.io.InputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;
import javax.xml.parsers.DocumentBuilderFactory;
import org.w3c.dom.Element;
import org.w3c.dom.NodeList;

public final class TalismanRolls {
    public static final int[] TYPES = new int[]{7200, 7152, 7120, 7136, 7168, 7184, 4848, 4864, 4880, 5024, 5104, 5168, 5216, 14704, 14720, 14736, 14752, 14768, 14784, 14800, 14816, 14832, 14848, 14864, 14880, 14896, 14912, 14928, 14944, 14960, 14976, 14992, 15008, 15024, 15040, 15056, 15072, 15088, 15104, 15120, 15136, 15152, 15168, 15184, 15200, 15216, 15232, 15248, 15264, 15280, 15296, 15312, 15328, 15344, 15360, 15376, 15392, 15408, 15424, 15440, 15520, 15536, 15552};
    public static final String[] NAMES = new String[]{"Slayer Task XP", "Slayer Point Gain", "Slayer Mastery MP Gain", "Slayer Essence Gain", "Slayer Talisman Luck", "Slayer Swift Contract", "Slayer Ward Unbowed", "Slayer Ward Bloodproof", "Slayer Ward Steadfast", "Slayer Ward Unspent", "Slayer Mastery Proc", "Slayer Mastery Aura", "Slayer Mastery Essence", "Slayer Patient Blade", "Slayer Persistence", "Slayer Harvest", "Slayer Rupture Sooner", "Slayer Rupture Deeper", "Slayer Bellow", "Slayer Ready", "Slayer Rally", "Slayer Weathered", "Slayer Barbs", "Slayer Cleanse", "Slayer Devotion", "Slayer Communion", "Slayer Keen Eye", "Slayer Ingrained", "Slayer Steady", "Slayer Spectral", "Slayer Sunder", "Slayer Slashing Ward", "Slayer Piercing Ward", "Slayer Bludgeoning Ward", "Slayer Impact Ward", "Slayer Arrow Ward", "Slayer Fire Ward", "Slayer Cold Ward", "Slayer Lightning Ward", "Slayer Acid Ward", "Slayer Holy Ward", "Slayer Unholy Ward", "Slayer Arcane Ward", "Slayer Poison Ward", "Slayer Bleeding Ward", "Slayer Slashing Bane", "Slayer Piercing Bane", "Slayer Bludgeoning Bane", "Slayer Impact Bane", "Slayer Arrow Bane", "Slayer Fire Bane", "Slayer Cold Bane", "Slayer Lightning Bane", "Slayer Acid Bane", "Slayer Holy Bane", "Slayer Unholy Bane", "Slayer Arcane Bane", "Slayer Poison Bane", "Slayer Bleeding Bane", "Slayer Mending", "Slayer Bloodlust", "Slayer Frenzied", "Slayer Relentless"};
    private static final int[] COUNTS = new int[]{0, 2, 2, 3, 3, 4};
    private final float[][][] bands = new float[63][6][2];
    private final int[] minTier = new int[63];
    private final int[] weight = new int[63];
    private final int[] bias = new int[63];

    /*
     * WARNING - void declaration
     */
    public TalismanRolls(InputStream inputStream) throws Exception {
        void var5_9;
        int n;
        String[] stringArray;
        Arrays.fill(this.minTier, 1);
        Arrays.fill(this.weight, 10);
        Arrays.fill(this.bias, 1);
        DocumentBuilderFactory documentBuilderFactory = DocumentBuilderFactory.newInstance();
        documentBuilderFactory.setFeature("http://apache.org/xml/features/disallow-doctype-decl", true);
        documentBuilderFactory.setExpandEntityReferences(false);
        Element element = documentBuilderFactory.newDocumentBuilder().parse(inputStream).getDocumentElement();
        boolean[] blArray = new boolean[63];
        for (String string : TalismanRolls.text(element, "TalismanBands").split(";")) {
            stringArray = string.trim().split("\\|", -1);
            n = Integer.parseInt(stringArray[0]);
            if (n < 0 || n >= 63 || blArray[n] || stringArray.length != 6) {
                throw new IllegalArgumentException("Invalid talisman bands");
            }
            blArray[n] = true;
            for (int i = 1; i <= 5; ++i) {
                String[] stringArray2 = stringArray[i].split(",", -1);
                if (stringArray2.length != 2) {
                    throw new IllegalArgumentException("Invalid talisman band");
                }
                float f = Float.parseFloat(stringArray2[0]);
                float f2 = Float.parseFloat(stringArray2[1]);
                if (!Float.isFinite(f) || !Float.isFinite(f2) || f < 0.0f || f2 < f || f2 > 100000.0f) {
                    throw new IllegalArgumentException("Invalid talisman band range");
                }
                this.bands[n][i][0] = f;
                this.bands[n][i][1] = f2;
            }
        }
        for (boolean bl : blArray) {
            if (bl) continue;
            throw new IllegalArgumentException("Incomplete talisman bands");
        }
        Arrays.fill(blArray, false);
        for (String string : TalismanRolls.text(element, "TalismanStatRules").split(";")) {
            stringArray = string.trim().split("\\|", -1);
            if (stringArray.length != 4) {
                throw new IllegalArgumentException("Invalid talisman stat rule");
            }
            n = Integer.parseInt(stringArray[0]);
            if (n < 0 || n >= 63 || blArray[n]) {
                throw new IllegalArgumentException("Duplicate/invalid stat rule");
            }
            blArray[n] = true;
            this.minTier[n] = Integer.parseInt(stringArray[1]);
            this.weight[n] = Integer.parseInt(stringArray[2]);
            this.bias[n] = Integer.parseInt(stringArray[3]);
            if (this.minTier[n] >= 1 && this.minTier[n] <= 5 && this.weight[n] >= 0 && this.weight[n] <= 10000 && this.bias[n] >= 1 && this.bias[n] <= 100) continue;
            throw new IllegalArgumentException("Invalid stat rule bounds");
        }
        boolean bl = true;
        while (var5_9 <= 5) {
            if (this.candidates((int)var5_9).size() < COUNTS[var5_9]) {
                throw new IllegalArgumentException("Too few stats for tier " + (int)var5_9);
            }
            ++var5_9;
        }
    }

    private static String text(Element element, String string) {
        NodeList nodeList = element.getElementsByTagName(string);
        if (nodeList.getLength() != 1) {
            throw new IllegalArgumentException("Expected one " + string);
        }
        return nodeList.item(0).getTextContent().trim();
    }

    public static boolean integral(int n) {
        return n == 0 || n == 2 || n == 3 || n == 11 || n == 12 || n >= 60 || n >= 13 && n <= 30 && n != 18 && n != 21;
    }

    private static boolean pooled(int n) {
        return n == 0 || n == 2 || n == 3 || n == 11 || n >= 13;
    }

    private static float rounded(int n, float f) {
        return TalismanRolls.integral(n) ? (float)Math.round(f) : (float)Math.round(f * 10.0f) / 10.0f;
    }

    private List<Integer> candidates(int n) {
        ArrayList<Integer> arrayList = new ArrayList<Integer>();
        for (int i = 0; i < 63; ++i) {
            if (!TalismanRolls.pooled(i) || n < this.minTier[i] || this.weight[i] <= 0 || !(this.bands[i][n][1] > 0.0f)) continue;
            float f = TalismanRolls.rounded(i, this.bands[i][n][1]);
            float f2 = TalismanRolls.integral(i) ? 1.0f : 0.1f;
            if (!(f >= f2)) continue;
            arrayList.add(i);
        }
        return arrayList;
    }

    public Map<Integer, Float> roll(int n, Random random) {
        if (n < 1 || n > 5) {
            throw new IllegalArgumentException("Invalid talisman tier");
        }
        List<Integer> list = this.candidates(n);
        LinkedHashMap<Integer, Float> linkedHashMap = new LinkedHashMap<Integer, Float>();
        for (int i = 0; i < COUNTS[n]; ++i) {
            int n2;
            int n32;
            int n4 = 0;
            for (int n32 : list) {
                n4 += this.weight[n32];
            }
            int n5 = random.nextInt(n4);
            n32 = -1;
            for (n2 = 0; n2 < list.size(); ++n2) {
                if ((n5 -= this.weight[list.get(n2)]) >= 0) continue;
                n32 = n2;
                break;
            }
            n2 = list.remove(n32);
            float f = this.bands[n2][n][0];
            float f2 = this.bands[n2][n][1];
            float f3 = f + random.nextFloat() * (f2 - f);
            for (int j = 1; j < this.bias[n2]; ++j) {
                f3 = Math.min(f3, f + random.nextFloat() * (f2 - f));
            }
            linkedHashMap.put(TYPES[n2], Float.valueOf(Math.max(TalismanRolls.integral(n2) ? 1.0f : 0.1f, TalismanRolls.rounded(n2, f3))));
        }
        return linkedHashMap;
    }
}

