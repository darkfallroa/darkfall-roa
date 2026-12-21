// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Locale;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.NodeList;
import spenefett.gamelogic.framework.object.bestiary.SFBestiaryConfig;
import spenefett.gamelogic.framework.object.bestiary.SFBestiaryConfig$Tier;

public final class rfn {
    private static final String cmmf = "SFBestiaryConfigParser";
    private static final nmk cmmg = new nmk(0, 1);

    private rfn() {
    }

    public static SFBestiaryConfig wpk() {
        String string = "xml-files/gamelogicinfo/bestiaryconfig.xml";
        try {
            Document document = lrq.bfw(string);
            lrq.aaa(document, cmmg);
            SFBestiaryConfig sFBestiaryConfig = rfn.aax(document);
            nhv.aav(2, cmmf, "parse() Loaded " + sFBestiaryConfig.wpf() + " Bestiary monsters from " + string);
            return sFBestiaryConfig;
        }
        catch (acf acf2) {
            nhv.aav(5, cmmf, "parse() Failed to load: " + string + " - the Bestiary is empty");
            return new SFBestiaryConfig();
        }
    }

    public static SFBestiaryConfig aax(Document document) {
        String string;
        float f;
        float f2;
        float f3;
        Object object;
        Object object2;
        SFBestiaryConfig sFBestiaryConfig = new SFBestiaryConfig();
        NodeList nodeList = document.getElementsByTagName("Thresholds");
        for (int i = 0; i < nodeList.getLength(); ++i) {
            Element element = (Element)nodeList.item(i);
            object2 = rfn.cix(element.getAttribute("Tier"));
            object = rfn.ciy(element.getAttribute("Kills"));
            if (object2 != null && object != null && sFBestiaryConfig.aaa((SFBestiaryConfig$Tier)((Object)object2), (int[])object)) continue;
            nhv.aav(4, cmmf, "parse() Ignoring Thresholds Tier='" + element.getAttribute("Tier") + "' Kills='" + element.getAttribute("Kills") + "'");
        }
        NodeList nodeList2 = document.getElementsByTagName("HitReveal");
        for (int i = 0; i < nodeList2.getLength(); ++i) {
            object2 = (Element)nodeList2.item(i);
            object = (Object)rfn.cix(object2.getAttribute("Tier"));
            int n = rfn.cbv(object2.getAttribute("Rating"));
            int n2 = rfn.cbv(object2.getAttribute("Exact"));
            if (object != null && sFBestiaryConfig.aaa((SFBestiaryConfig$Tier)((Object)object), n, n2)) continue;
            nhv.aav(4, cmmf, "parse() Ignoring HitReveal Tier='" + object2.getAttribute("Tier") + "' Rating='" + object2.getAttribute("Rating") + "' Exact='" + object2.getAttribute("Exact") + "' - needs 0 < Rating <= Exact");
        }
        NodeList nodeList3 = document.getElementsByTagName("LootReveal");
        if (nodeList3.getLength() > 0 && !sFBestiaryConfig.aaq(f3 = rfn.aaj((object2 = (Element)nodeList3.item(0)).getAttribute("MinChance"), sFBestiaryConfig.wpg()), f2 = rfn.aaj(object2.getAttribute("Stage3"), sFBestiaryConfig.wph()), f = rfn.aaj(object2.getAttribute("Stage4"), sFBestiaryConfig.wpi()))) {
            nhv.aav(4, cmmf, "parse() Ignoring LootReveal - needs 0 < MinChance <= Stage4 <= Stage3 <= 1");
        }
        object2 = document.getElementsByTagName("Secret");
        for (int i = 0; i < object2.getLength(); ++i) {
            Element element = (Element)object2.item(i);
            String string2 = element.getAttribute("Monster");
            string = element.getAttribute("Item");
            if (string2.isEmpty() || string.isEmpty()) {
                nhv.aav(4, cmmf, "parse() Secret entry needs Monster and Item, skipping");
                continue;
            }
            sFBestiaryConfig.afc(string2, string);
        }
        NodeList nodeList4 = document.getElementsByTagName("Monster");
        for (int i = 0; i < nodeList4.getLength(); ++i) {
            Element element = (Element)nodeList4.item(i);
            string = element.getAttribute("Resource");
            if (string.isEmpty()) {
                nhv.aav(4, cmmf, "parse() Monster entry without Resource, skipping");
                continue;
            }
            SFBestiaryConfig$Tier sFBestiaryConfig$Tier = null;
            if (!element.getAttribute("Tier").isEmpty() && (sFBestiaryConfig$Tier = rfn.cix(element.getAttribute("Tier"))) == null) {
                nhv.aav(4, cmmf, "parse() Monster '" + string + "' has unknown Tier '" + element.getAttribute("Tier") + "', using the derived tier");
            }
            sFBestiaryConfig.aaa(string, element.getAttribute("Variant"), sFBestiaryConfig$Tier);
        }
        return sFBestiaryConfig;
    }

    private static SFBestiaryConfig$Tier cix(String string) {
        try {
            return SFBestiaryConfig$Tier.valueOf(string.trim().toUpperCase(Locale.ROOT));
        }
        catch (IllegalArgumentException illegalArgumentException) {
            return null;
        }
    }

    private static int[] ciy(String string) {
        try {
            String[] stringArray = string.split(",");
            int[] nArray = new int[stringArray.length];
            for (int i = 0; i < stringArray.length; ++i) {
                nArray[i] = Integer.parseInt(stringArray[i].trim());
            }
            return nArray;
        }
        catch (NumberFormatException numberFormatException) {
            return null;
        }
    }

    private static int cbv(String string) {
        try {
            return Integer.parseInt(string.trim());
        }
        catch (NumberFormatException numberFormatException) {
            return -1;
        }
    }

    private static float aaj(String string, float f) {
        try {
            return string.isEmpty() ? f : Float.parseFloat(string.trim());
        }
        catch (NumberFormatException numberFormatException) {
            return f;
        }
    }
}

