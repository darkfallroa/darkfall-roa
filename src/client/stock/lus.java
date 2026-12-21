// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;
import spenefett.gamelogic.framework.attribute.SFAttributeTypes;
import spenefett.gamelogic.framework.enchantment.SFEnchantmentConstants;
import spenefett.gamelogic.framework.object.resource.SFRecipeEnchantment;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFGamelogicInfo;

public class lus {
    private static final lwx bicn = new lwx();
    private static final nmk bico = new nmk(1, 0);
    private static final String bicp = "player_village_rewards";
    private static final String bicq = "gold_reward";
    private static final String bicr = "item_rewards";
    private static final String bics = "reward";
    private static final String bict = "random_reward";
    private static final String bicu = "random_player_reward";
    private static final String bicv = "version_major";
    private static final String bicw = "version_minor";
    private static final String bicx = "value";
    private static final String bicy = "village";
    private static final String bicz = "resource";
    private static final String bida = "probability";
    private static final String bidb = "quantity";
    private static final String bidc = "quantity_max";

    private lus() {
    }

    public static void qpd() {
        NodeList nodeList;
        Object object;
        Object object2;
        String string = SFDarkfallConfig.bprh + "/xml-files/server/playervillage/playervillage_rewards.xml";
        File file = new File(string);
        if (!file.exists()) {
            nhv.aav(5, lus.class.getSimpleName(), "parseRewardsFile() : XML-File Cannot Be Found!!! File Path = " + string);
            assert (false);
            return;
        }
        Document document = null;
        try {
            object2 = DocumentBuilderFactory.newInstance();
            object = ((DocumentBuilderFactory)object2).newDocumentBuilder();
            document = ((DocumentBuilder)object).parse(file);
        }
        catch (Exception exception) {
            nhv.aav(5, lus.class.getSimpleName(), "parseRewardsFile() : Exception encountered while creating XML document object!!! Exception Message = " + exception.getMessage());
            assert (false);
            return;
        }
        object2 = document.getDocumentElement();
        object = object2.getAttribute(bicv);
        String string2 = object2.getAttribute(bicw);
        int n = 0;
        int n2 = 0;
        try {
            n = Integer.parseInt((String)object);
            n2 = Integer.parseInt(string2);
        }
        catch (NumberFormatException numberFormatException) {
            nhv.aav(5, lus.class.getSimpleName(), "parseRewardsFile() : Error parsing version number from document! Document Version[" + (String)object + "," + string2 + "]");
            assert (false);
            return;
        }
        nmk nmk2 = new nmk(n, n2);
        if (!nmk2.aab(bico)) {
            nhv.aav(5, lus.class.getSimpleName(), "parseRewardsFile() : Version number mismatch! Parser " + bico.toString() + ", Document " + nmk2.toString());
            assert (false);
            return;
        }
        NodeList nodeList2 = object2.getElementsByTagName(bicq);
        if (nodeList2 != null && nodeList2.getLength() > 0) {
            try {
                csj.bif(Integer.parseInt(((Element)nodeList2.item(0)).getAttribute(bicx)));
            }
            catch (Exception exception) {
                // empty catch block
            }
        }
        if ((nodeList = object2.getElementsByTagName(bicr)) != null) {
            for (int i = 0; i < nodeList.getLength(); ++i) {
                try {
                    float f;
                    Object object3;
                    int n3;
                    Element element = (Element)nodeList.item(i);
                    String string3 = element.getAttribute(bicy);
                    NodeList nodeList3 = element.getElementsByTagName(bics);
                    for (n3 = 0; n3 < nodeList3.getLength(); ++n3) {
                        try {
                            Element element2 = (Element)nodeList3.item(n3);
                            object3 = element2.getAttribute(bicz);
                            f = Float.parseFloat(element2.getAttribute(bida));
                            int n4 = Integer.parseInt(element2.getAttribute(bidb));
                            int n5 = Integer.parseInt(element2.getAttribute(bidc));
                            czn.aaa(string3, (String)object3, f, n4, n5);
                            continue;
                        }
                        catch (Exception exception) {
                            // empty catch block
                        }
                    }
                    nodeList3 = element.getElementsByTagName(bict);
                    int n6 = nodeList3.getLength();
                    for (n3 = 0; n3 < n6; ++n3) {
                        try {
                            object3 = (Element)nodeList3.item(n3);
                            f = Float.parseFloat(object3.getAttribute(bida));
                            List list = lus.agi((Node)object3);
                            float f2 = 0.0f;
                            for (dea dea2 : list) {
                                f2 += dea2.Probability;
                            }
                            if ((double)f2 <= 0.0 || (double)f2 > 1.0000049999998737) {
                                throw new acf("ProbabilitySum is invalid: " + f2);
                            }
                            czn.aaa(string3, list, f);
                            continue;
                        }
                        catch (acf acf2) {
                            // empty catch block
                        }
                    }
                    nodeList3 = element.getElementsByTagName(bicu);
                    n6 = nodeList3.getLength();
                    for (n3 = 0; n3 < n6; ++n3) {
                        try {
                            object3 = (Element)nodeList3.item(n3);
                            f = Float.parseFloat(object3.getAttribute(bida));
                            List list = lus.agi((Node)object3);
                            float f3 = 0.0f;
                            for (dea dea2 : list) {
                                f3 += dea2.Probability;
                            }
                            if ((double)f3 <= 0.0 || (double)f3 > 1.0000049999998737) {
                                throw new acf("ProbabilitySum is invalid: " + f3);
                            }
                            czn.aab(string3, list, f);
                            continue;
                        }
                        catch (acf acf3) {
                            // empty catch block
                        }
                    }
                    continue;
                }
                catch (Exception exception) {
                    // empty catch block
                }
            }
        }
    }

    private static List agi(Node node) {
        ArrayList arrayList = ner.dwb(2);
        List list = lrq.aac("random_item", node);
        if (!list.isEmpty()) {
            int n = list.size();
            for (int i = 0; i < n; ++i) {
                try {
                    dea dea2 = lus.aad((Node)list.get(i), false);
                    arrayList.add(dea2);
                    continue;
                }
                catch (acf acf2) {
                    throw new acf("Parsing of randomitem " + i + " failed.", acf2);
                }
            }
        }
        return arrayList;
    }

    private static dea aad(Node node, boolean bl) {
        String string = lrq.aaa(node, bicz);
        if (string == null || string.trim().equals("")) {
            throw new aci("Attribute 'resource' has invalid value.");
        }
        int n = SFGamelogicInfo.sby().arm(string);
        if (n <= 0) {
            throw new aci("ResourceName '" + string + "' is invalid.");
        }
        dea dea2 = new dea();
        dea2.ResourceType = n;
        if (lrq.aae(node, bidc)) {
            var5_5 = lrq.aab(node, bidc);
            if (var5_5 <= 0) {
                throw new aci("Attribute 'quantity_max' for resource '" + string + "' has invalid value.");
            }
            int n2 = lrq.aab(node, bidb);
            if (n2 < 0) {
                throw new aci("Attribute 'quantity' for resource '" + string + "' has invalid value.");
            }
            if (n2 > var5_5) {
                throw new aci("MinQuantity > MaxQuantity.");
            }
            dea2.ngp = var5_5;
            dea2.ngo = n2;
        } else if (lrq.aae(node, bidb)) {
            var5_5 = lrq.aab(node, bidb);
            if (var5_5 < 1) {
                throw new aci("Attribute 'quantity' for resource '" + string + "' has invalid value.");
            }
            dea2.gjm = var5_5;
        }
        if (!bl && lrq.aae(node, bida)) {
            float f = lrq.aac(node, bida);
            if (f <= 0.0f || f > 1.0f) {
                throw new aci("Attribute 'probability' for resource '" + string + "' has invalid value.");
            }
            dea2.Probability = f;
        }
        dea2.caq = lus.aak(node, string);
        dea2.uap = lus.aal(node, string);
        return dea2;
    }

    private static afm[] aak(Node node, String string) {
        List list = lrq.aac("SFAttribute", node);
        if (list.isEmpty()) {
            return null;
        }
        try {
            afm[] afmArray = bicn.afb(list);
            return afmArray;
        }
        catch (acf acf2) {
            throw new acf("Parsing of attributes for '" + string + "' failed", acf2);
        }
    }

    private static ddq aaa(Node node, int n) {
        String string = lrq.aaa(node, "RecipeName");
        if (string == null || string.trim().equals("")) {
            throw new aci("Attribute 'RecipeName' has invalid value.");
        }
        SFRecipeEnchantment sFRecipeEnchantment = SFEnchantmentConstants.afc(string);
        if (sFRecipeEnchantment == null) {
            throw new aci("RecipeName '" + string + "' is invalid.");
        }
        int n2 = lrq.aab(node, "MagnitudeMultiplier");
        if ((float)n2 > 100.0f) {
            throw new acf("MagnitudeMultiplier is too large for attribute '" + SFAttributeTypes.adx(n) + "'");
        }
        if ((float)n2 < 10.0f) {
            throw new acf("MagnitudeMultiplier is too small for attribute '" + SFAttributeTypes.adx(n) + "'");
        }
        azm azm2 = sFRecipeEnchantment.getEnchantmentInfo();
        float f = azm2.getEnchantmentMagnitude() * (float)n2 / 100.0f;
        ddq ddq2 = new ddq();
        ddq2.AttributeType = n;
        ddq2.twq = sFRecipeEnchantment.Type;
        ddq2.cxh = f;
        return ddq2;
    }

    private static ddq[] aal(Node node, String string) {
        assert (node != null);
        assert (string != null);
        List list = lrq.aac("SFEnchantment", node);
        if (list.isEmpty()) {
            return null;
        }
        ddq[] ddqArray = new ddq[list.size()];
        int n = list.size();
        for (int i = 0; i < n; ++i) {
            try {
                int n2 = 0;
                switch (i) {
                    case 0: {
                        n2 = 1584;
                        break;
                    }
                    case 1: {
                        n2 = 1600;
                        break;
                    }
                    default: {
                        throw new acf("Too many 'SFEnchantment' nodes defined.");
                    }
                }
                ddqArray[i] = lus.aaa((Node)list.get(i), n2);
                continue;
            }
            catch (acf acf2) {
                throw new acf("Parsing of enchantment " + i + " for resource '" + string + "' failed.", acf2);
            }
        }
        return ddqArray;
    }
}

