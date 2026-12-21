// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;
import spenefett.gamelogic.framework.object.specialeffect.SFSpecialEffectConstants;
import spenefett.gamelogic.framework.object.specialeffect.effects.SFSpecialEffect;
import spenefett.util.SFGamelogicInfo;

public final class rly {
    public static final String cnzj = "SFFootprints";
    public static final String cnzk = "footprints";
    public static final int cnzl = 8;
    public static final int cnzm = 8;
    public static final float cnzn = 5.0f;
    public final String cnzo;
    public final String cnzp;
    final String[] cnzq;
    final float[] cnzr;
    final float[][] cnzs;
    final float[][] cnzt;
    final float[][] cnzu;
    int EffectType = -1;
    boolean cnzv = false;
    double cnzw = 0.0;
    private static final Map cnzx = new HashMap();

    private rly(String string, String string2, String[] stringArray, float[] fArray, float[][] fArray2, float[][] fArray3, float[][] fArray4) {
        this.cnzo = string;
        this.cnzp = string2;
        this.cnzq = stringArray;
        this.cnzr = fArray;
        this.cnzs = fArray2;
        this.cnzt = fArray3;
        this.cnzu = fArray4;
    }

    public int xbk() {
        return this.cnzq.length;
    }

    public String fae(int n) {
        return this.cnzq[n];
    }

    public float faf(int n) {
        return this.cnzr[n];
    }

    public int fag(int n) {
        return this.cnzs[n].length;
    }

    public float anq(int n, int n2) {
        return this.cnzs[n][n2];
    }

    public float anr(int n, int n2) {
        return this.cnzt[n][n2];
    }

    public float ans(int n, int n2) {
        return this.cnzu[n][n2];
    }

    public int clh(String string) {
        if (string == null) {
            return -1;
        }
        for (int i = 0; i < this.cnzq.length; ++i) {
            if (!this.cnzq[i].equals(string)) continue;
            return i;
        }
        return -1;
    }

    public static rly aaz(Document document, String string) {
        if (document == null || document.getDocumentElement() == null) {
            throw new IllegalArgumentException("empty document");
        }
        Element element = document.getDocumentElement();
        if (!cnzj.equals(element.getTagName())) {
            throw new IllegalArgumentException("root element is <" + element.getTagName() + ">, not <SFFootprints>");
        }
        String string2 = element.getAttribute("Effect").trim();
        if (string2.length() == 0) {
            throw new IllegalArgumentException("no Effect");
        }
        List list = rly.aag(element, "State");
        if (list.isEmpty()) {
            throw new IllegalArgumentException("no <State>");
        }
        if (list.size() > 8) {
            throw new IllegalArgumentException(list.size() + " states, at most 8");
        }
        String[] stringArray = new String[list.size()];
        float[] fArray = new float[list.size()];
        float[][] fArrayArray = new float[list.size()][];
        float[][] fArrayArray2 = new float[list.size()][];
        float[][] fArrayArray3 = new float[list.size()][];
        for (int i = 0; i < list.size(); ++i) {
            Element element2 = (Element)list.get(i);
            String string3 = element2.getAttribute("Name").trim();
            if (string3.length() == 0) {
                throw new IllegalArgumentException("a <State> has no Name");
            }
            for (int j = 0; j < i; ++j) {
                if (!stringArray[j].equals(string3)) continue;
                throw new IllegalArgumentException("state " + string3 + " appears twice");
            }
            stringArray[i] = string3;
            fArray[i] = rly.aab(element2, "Length", string3);
            if (!(fArray[i] > 0.0f)) {
                throw new IllegalArgumentException(string3 + " Length must be above 0");
            }
            List list2 = rly.aag(element2, "Step");
            if (list2.isEmpty() || list2.size() > 8) {
                throw new IllegalArgumentException(string3 + " has " + list2.size() + " steps, 1 to 8 allowed");
            }
            float[] fArray2 = new float[list2.size()];
            float[] fArray3 = new float[list2.size()];
            float[] fArray4 = new float[list2.size()];
            for (int j = 0; j < list2.size(); ++j) {
                Element element3 = (Element)list2.get(j);
                fArray2[j] = rly.aab(element3, "Phase", string3);
                fArray3[j] = rly.aab(element3, "Right", string3);
                fArray4[j] = rly.aab(element3, "Forward", string3);
                if (!(fArray2[j] >= 0.0f) || !(fArray2[j] < 1.0f)) {
                    throw new IllegalArgumentException(string3 + " step Phase " + fArray2[j] + " is outside [0, 1)");
                }
                if (!(Math.abs(fArray3[j]) > 5.0f) && !(Math.abs(fArray4[j]) > 5.0f)) continue;
                throw new IllegalArgumentException(string3 + " step offset is more than 5.0 m from the mount");
            }
            rly.aaa(fArray2, fArray3, fArray4);
            fArrayArray[i] = fArray2;
            fArrayArray2[i] = fArray3;
            fArrayArray3[i] = fArray4;
        }
        return new rly(string, string2, stringArray, fArray, fArrayArray, fArrayArray2, fArrayArray3);
    }

    private static List aag(Element element, String string) {
        ArrayList<Element> arrayList = new ArrayList<Element>();
        NodeList nodeList = element.getChildNodes();
        for (int i = 0; i < nodeList.getLength(); ++i) {
            Node node = nodeList.item(i);
            if (node.getNodeType() != 1 || !string.equals(((Element)node).getTagName())) continue;
            arrayList.add((Element)node);
        }
        return arrayList;
    }

    private static float aab(Element element, String string, String string2) {
        float f;
        String string3 = element.getAttribute(string).trim();
        try {
            f = Float.parseFloat(string3);
        }
        catch (NumberFormatException numberFormatException) {
            throw new IllegalArgumentException(string2 + " " + string + " '" + string3 + "' is not a number");
        }
        if (Float.isNaN(f) || Float.isInfinite(f)) {
            throw new IllegalArgumentException(string2 + " " + string + " '" + string3 + "' is not a finite number");
        }
        return f;
    }

    private static void aaa(float[] fArray, float[] fArray2, float[] fArray3) {
        for (int i = 1; i < fArray.length; ++i) {
            for (int j = i; j > 0 && fArray[j - 1] > fArray[j]; --j) {
                rly.aab(fArray, j);
                rly.aab(fArray2, j);
                rly.aab(fArray3, j);
            }
        }
    }

    private static void aab(float[] fArray, int n) {
        float f = fArray[n - 1];
        fArray[n - 1] = fArray[n];
        fArray[n] = f;
    }

    public static String cli(String string) {
        return "xml-files/object/animation/footprints/" + string + ".xml";
    }

    public static rly clj(String string) {
        String string2 = res.cip(string);
        if (string2 == null) {
            return null;
        }
        if (cnzx.containsKey(string2)) {
            return (rly)cnzx.get(string2);
        }
        rly rly2 = rly.clk(string2);
        cnzx.put(string2, rly2);
        return rly2;
    }

    private static rly clk(String string) {
        String string2 = rly.cli(string);
        try {
            if (!lqq.bey(string2)) {
                nhv.aav(2, "SFMountFootprintTable", "No footprint table " + string2 + " - mounts wearing '" + string + "' leave no prints.");
                return null;
            }
            rly rly2 = rly.aaz(lrq.bfw(string2), string);
            String string3 = rly2.xbl();
            if (string3 != null) {
                nhv.aav(5, "SFMountFootprintTable", "Footprint table " + string2 + " " + string3 + " - '" + string + "' leaves no prints. Logged once.");
                return null;
            }
            return rly2;
        }
        catch (Throwable throwable) {
            nhv.aav(5, "SFMountFootprintTable", "Footprint table " + string2 + " is unreadable (" + String.valueOf(throwable) + ") - '" + string + "' leaves no prints. Logged once.");
            return null;
        }
    }

    private String xbl() {
        int n = SFSpecialEffectConstants.ago(this.cnzp);
        if (n <= 0) {
            return "names effect '" + this.cnzp + "', which the client has not loaded";
        }
        SFSpecialEffect sFSpecialEffect = (SFSpecialEffect)SFGamelogicInfo.jde().get(n);
        if (sFSpecialEffect == null) {
            return "names effect '" + this.cnzp + "', which has no loaded definition";
        }
        if (sFSpecialEffect.hasInfiniteDuration() || !(sFSpecialEffect.getDuration() > 0.0)) {
            return "names effect '" + this.cnzp + "', whose SFDuration is not a finite time";
        }
        this.EffectType = n;
        this.cnzv = sFSpecialEffect.isMainEffect();
        this.cnzw = sFSpecialEffect.getDuration() + (double)sFSpecialEffect.getEffectDelayTime();
        return null;
    }
}

