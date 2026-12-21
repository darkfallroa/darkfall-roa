// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package dfhost.loot;

import dfhost.loot.TalismanRolls;
import java.io.InputStream;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import javax.xml.parsers.DocumentBuilderFactory;
import org.w3c.dom.Element;
import org.w3c.dom.NodeList;

public final class TalismanCombatRules {
    public static final String[] PROTECTIONS = new String[]{"Slashing Protection", "Piercing Protection", "Bludgeoning Protection", "Impact Protection", "Arrow Protection", "Fire Protection", "Cold Protection", "Lightning Protection", "Acid Protection", "Holy Protection", "Unholy Protection", "Arcane Protection", "Poison Protection", "Bleeding Protection"};
    private final float[] top = new float[63];
    private final float[] caps = new float[63];
    private final float[] weights;
    private final boolean[] unique = new boolean[63];
    public final long pvpMillis;

    public TalismanCombatRules(InputStream inputStream) throws Exception {
        String[] stringArray;
        DocumentBuilderFactory documentBuilderFactory = DocumentBuilderFactory.newInstance();
        documentBuilderFactory.setFeature("http://apache.org/xml/features/disallow-doctype-decl", true);
        documentBuilderFactory.setExpandEntityReferences(false);
        Element element = documentBuilderFactory.newDocumentBuilder().parse(inputStream).getDocumentElement();
        Arrays.fill(this.caps, -1.0f);
        boolean[] blArray = new boolean[63];
        for (String string : TalismanCombatRules.text(element, "TalismanBands").split(";")) {
            String[] stringArray2 = string.trim().split("\\|", -1);
            int string2 = Integer.parseInt(stringArray2[0]);
            if (stringArray2.length != 6 || string2 < 0 || string2 >= 63 || blArray[string2]) {
                throw new IllegalArgumentException("Invalid combat bands");
            }
            blArray[string2] = true;
            stringArray = stringArray2[5].split(",", -1);
            if (stringArray.length != 2) {
                throw new IllegalArgumentException("Invalid top band");
            }
            this.top[string2] = TalismanCombatRules.positive(stringArray[1], true);
        }
        boolean[] blArray2 = blArray;
        int n = blArray2.length;
        for (int i = 0; i < n; ++i) {
            boolean f2 = blArray2[i];
            if (f2) continue;
            throw new IllegalArgumentException("Incomplete combat bands");
        }
        String[] stringArray3 = TalismanCombatRules.text(element, "TalismanStackWeights").split(",");
        this.weights = new float[stringArray3.length];
        if (this.weights.length == 0 || this.weights.length > 3) {
            throw new IllegalArgumentException("Invalid stack weights");
        }
        for (n = 0; n < this.weights.length; ++n) {
            this.weights[n] = TalismanCombatRules.positive(stringArray3[n], true);
            if (!(this.weights[n] > 1.0f)) continue;
            throw new IllegalArgumentException("Invalid stack weight");
        }
        float f = TalismanCombatRules.positive(TalismanCombatRules.text(element, "TalismanStackCapMultiplier"), false);
        Arrays.fill(blArray, false);
        for (String string : TalismanCombatRules.text(element, "TalismanStackCaps").split(";")) {
            stringArray = string.trim().split("\\|", -1);
            if (stringArray.length != 2) {
                throw new IllegalArgumentException("Invalid stack cap");
            }
            int n2 = Integer.parseInt(stringArray[0]);
            if (n2 < 0 || n2 >= 63 || blArray[n2]) {
                throw new IllegalArgumentException("Duplicate stack cap");
            }
            this.caps[n2] = TalismanCombatRules.positive(stringArray[1], true);
            blArray[n2] = true;
        }
        for (String string : TalismanCombatRules.text(element, "TalismanUniqueStats").split(";")) {
            int n3 = Integer.parseInt(string.trim());
            if (n3 < 0 || n3 >= 63 || this.unique[n3]) {
                throw new IllegalArgumentException("Invalid unique stat");
            }
            this.unique[n3] = true;
        }
        for (int i = 0; i < 63; ++i) {
            if (this.caps[i] < 0.0f) {
                float f2 = this.top[i] * Math.max(1.0f, f);
                this.caps[i] = TalismanRolls.integral(i) ? (float)Math.floor(f2 + 1.0E-4f) : (float)Math.floor(f2 * 10.0f + 0.001f) / 10.0f;
            }
            this.caps[i] = Math.max(this.caps[i], this.top[i]);
        }
        this.pvpMillis = Math.round(TalismanCombatRules.positive(TalismanCombatRules.text(element, "PvpSuppressionSeconds"), true) * 1000.0f);
        if (this.pvpMillis > 3600000L) {
            throw new IllegalArgumentException("Unbounded PvP suppression");
        }
    }

    private static String text(Element element, String string) {
        NodeList nodeList = element.getElementsByTagName(string);
        if (nodeList.getLength() != 1) {
            throw new IllegalArgumentException("Expected one " + string);
        }
        return nodeList.item(0).getTextContent().trim();
    }

    private static float positive(String string, boolean bl) {
        float f = Float.parseFloat(string.trim());
        if (!Float.isFinite(f) || f < 0.0f || !bl && f == 0.0f || f > 100000.0f) {
            throw new IllegalArgumentException("Invalid combat setting");
        }
        return f;
    }

    public float stack(int n, float[] fArray) {
        float[] fArray2;
        if (n < 0 || n >= 63) {
            throw new IllegalArgumentException("Unknown talisman stat");
        }
        if (fArray == null || fArray.length == 0) {
            return 0.0f;
        }
        if (fArray.length > 3) {
            throw new IllegalArgumentException("Too many equipped talismans");
        }
        float[] fArray3 = fArray2 = (float[])fArray.clone();
        int n2 = fArray3.length;
        for (int i = 0; i < n2; ++i) {
            float f = fArray3[i];
            if (Float.isFinite(f) && !(f < 0.0f) && !(f > 100000.0f)) continue;
            throw new IllegalArgumentException("Invalid talisman roll");
        }
        Arrays.sort(fArray2);
        if (this.unique[n]) {
            return fArray2[fArray2.length - 1];
        }
        float f = 0.0f;
        for (n2 = 0; n2 < fArray2.length && n2 < this.weights.length; ++n2) {
            f += fArray2[fArray2.length - 1 - n2] * this.weights[n2];
        }
        f = TalismanRolls.integral(n) ? (float)Math.round(f) : (float)Math.round(f * 10.0f) / 10.0f;
        return Math.min(f, this.caps[n]);
    }

    public static int protectionIndex(String string) {
        for (int i = 0; i < PROTECTIONS.length; ++i) {
            if (!PROTECTIONS[i].equals(string)) continue;
            return i;
        }
        return -1;
    }

    public static float magnitude(float f, boolean bl, boolean bl2, boolean bl3, boolean bl4, boolean bl5, float f2, float f3) {
        if (!bl || bl4 || !Float.isFinite(f)) {
            return f;
        }
        if (bl2 && bl3) {
            return f + Math.max(0.0f, f2);
        }
        if (bl5) {
            return f * (1.0f + Math.max(0.0f, f3) / 100.0f);
        }
        return f;
    }

    public static float protection(float f, boolean bl, boolean bl2, boolean bl3, float f2) {
        return bl && bl2 && !bl3 ? f + Math.max(0.0f, f2) : f;
    }

    public static final class Suppression {
        private final Map<Integer, Long> until = new HashMap<Integer, Long>();

        public boolean active(int n, long l) {
            Long l2 = this.until.get(n);
            if (l2 == null) {
                return false;
            }
            if (l2 <= l) {
                this.until.remove(n);
                return false;
            }
            return true;
        }

        public boolean touch(int n, long l, long l2) {
            if (n <= 0 || l < 0L || l2 < 0L || l2 > 3600000L) {
                throw new IllegalArgumentException("Invalid suppression identity/time");
            }
            boolean bl = this.active(n, l);
            if (l2 > 0L) {
                this.until.put(n, l + l2);
            }
            if (this.until.size() > 4096) {
                Iterator<Long> iterator = this.until.values().iterator();
                while (iterator.hasNext()) {
                    if (iterator.next() > l) continue;
                    iterator.remove();
                }
            }
            return !bl && l2 > 0L;
        }
    }
}

