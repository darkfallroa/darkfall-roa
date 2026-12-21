// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.NamedNodeMap;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;
import spenefett.gamelogic.framework.attribute.SFAttributeTypes;
import spenefett.gamelogic.framework.enchantment.SFEnchantmentConstants;
import spenefett.gamelogic.framework.object.resource.SFRecipeEnchantment;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.util.SFGamelogicInfo;

public class lve {
    private static final lwx bieh = new lwx();
    public static final String biei = "TradeRouteTypeInfo";
    public static final String biej = "Name";
    public static final String biek = "SFTradeRouteResourceType";
    public static final String biel = "SFTradeRouteItemResourceType";
    public static final String biem = "ResourceType";
    public static final String bien = "SFTradeRouteExchangeRates";
    public static final String bieo = "ExchangeRate";
    public static final String biep = "ExchangeRateMax";
    public static final String bieq = "ReimburcementRate";
    public static final String bier = "LogoutReimurcementRate";
    public static final String bies = "SFTradeRouteItemCounts";
    public static final String biet = "MaxCount";
    public static final String bieu = "MinimumAnte";
    public static final String biev = "SFTradeRoutePrimaryReward";
    public static final String biew = "SFTradeRouteSecondaryRewards";
    public static final String biex = "item_rewards";
    public static final String biey = "Reward";
    public static final String biez = "random_reward";
    public static final String bifa = "random_player_reward";
    private static final String bifb = "FactionName";
    private static final String bifc = "resource";
    private static final String bifd = "probability";
    private static final String bife = "quantity";
    private static final String biff = "quantity_max";
    private static final String bifg = "min_reward_tier";
    private static final String bifh = "max_reward_tier";
    public static final String bifi = "FactionName";
    public static final String bifj = "SFTradeRouteOperationTimers";
    public static final String bifk = "SFTradeRouteDeliveryTimers";
    public static final String bifl = "OpenTime";
    public static final String bifm = "ClosedTime";
    public static final String bifn = "MinClosedTime";
    public static final String bifo = "MinTime";
    public static final String bifp = "MaxTime";
    public static final String bifq = "LowTime";
    public static final String bifr = "MediumTime";
    public static final nmk bifs = new nmk(0, 1);

    public void bjb(String string) {
        if (string == null) {
            throw new ach("FilePath is null.");
        }
        Document document = lrq.bfw(string);
        lrq.aaa(document, bifs);
        try {
            NodeList nodeList = document.getElementsByTagName(biei);
            if (nodeList.getLength() == 0) {
                return;
            }
            Map map2 = SFGamelogicInfo.ser();
            Map map3 = SFGamelogicInfo.ses();
            dre dre2 = null;
            for (int i = 0; i < nodeList.getLength(); ++i) {
                dre2 = null;
                dre2 = this.agn(nodeList.item(i));
                assert (dre2 != null);
                assert (!map2.containsKey(dre2.jml()));
                map2.put(dre2.jml(), dre2);
                map3.put(dre2.jmm(), dre2);
                dre2.aaa(2750.0, 5, 4);
                dre2.aaa(2750.0, 5, 4);
                dre2.aaa(2750.0, 5, 4);
                dre2.aaa(2750.0, 5, 4);
            }
        }
        catch (acf acf2) {
            throw new acf("Parsing of file '" + string + "' failed.", acf2);
        }
    }

    private dre agn(Node node) {
        dre dre2 = new dre();
        NamedNodeMap namedNodeMap = node.getAttributes();
        Node node2 = namedNodeMap.getNamedItem(biej);
        assert (node2 != null);
        dre2.aru(node2.getNodeValue());
        Node node3 = namedNodeMap.getNamedItem("FactionName");
        assert (node3 != null);
        dre2.art(node3.getNodeValue());
        Node node4 = null;
        Node node5 = null;
        node4 = lrq.aaa(biek, node);
        assert (node4 != null);
        namedNodeMap = node4.getAttributes();
        node5 = namedNodeMap.getNamedItem(biem);
        assert (node5 != null);
        int n = SFGamelogicInfo.sby().arm(node5.getNodeValue());
        assert (n > 0);
        dre2.cdo(n);
        node4 = lrq.aaa(biel, node);
        assert (node4 != null);
        namedNodeMap = node4.getAttributes();
        node5 = namedNodeMap.getNamedItem(biem);
        assert (node5 != null);
        n = SFGamelogicInfo.sby().arm(node5.getNodeValue());
        assert (n > 0);
        dre2.cdk(n);
        node4 = lrq.aaa(bien, node);
        assert (node4 != null);
        namedNodeMap = node4.getAttributes();
        assert (namedNodeMap != null);
        float f = Float.parseFloat(namedNodeMap.getNamedItem(bieo).getNodeValue());
        dre2.aon(f);
        float f2 = Float.parseFloat(namedNodeMap.getNamedItem(biep).getNodeValue());
        dre2.aop(f2);
        float f3 = Float.parseFloat(namedNodeMap.getNamedItem(bieq).getNodeValue());
        dre2.aoo(f3);
        float f4 = Float.parseFloat(namedNodeMap.getNamedItem(bier).getNodeValue());
        dre2.aoq(f4);
        node4 = lrq.aaa(bies, node);
        assert (node4 != null);
        namedNodeMap = node4.getAttributes();
        assert (namedNodeMap != null);
        int n2 = Integer.parseInt(namedNodeMap.getNamedItem(biet).getNodeValue());
        dre2.cdl(n2);
        int n3 = Integer.parseInt(namedNodeMap.getNamedItem(bieu).getNodeValue());
        dre2.cdm(n3);
        node4 = lrq.aaa(bifj, node);
        assert (node4 != null);
        namedNodeMap = node4.getAttributes();
        assert (namedNodeMap != null);
        dre2.afp(Double.parseDouble(namedNodeMap.getNamedItem(bifl).getNodeValue()));
        dre2.afq(Double.parseDouble(namedNodeMap.getNamedItem(bifm).getNodeValue()));
        dre2.afr(Double.parseDouble(namedNodeMap.getNamedItem(bifn).getNodeValue()));
        node4 = lrq.aaa(bifk, node);
        assert (node4 != null);
        namedNodeMap = node4.getAttributes();
        assert (namedNodeMap != null);
        dre2.afs(Double.parseDouble(namedNodeMap.getNamedItem(bifo).getNodeValue()));
        dre2.aft(Double.parseDouble(namedNodeMap.getNamedItem(bifp).getNodeValue()));
        dre2.afu(Double.parseDouble(namedNodeMap.getNamedItem(bifq).getNodeValue()));
        dre2.afv(Double.parseDouble(namedNodeMap.getNamedItem(bifr).getNodeValue()));
        node4 = lrq.aaa(biev, node);
        assert (node4 != null);
        namedNodeMap = node4.getAttributes();
        assert (namedNodeMap != null);
        int n4 = SFGamelogicInfo.sby().arm(namedNodeMap.getNamedItem(biem).getNodeValue());
        assert (n4 > 0);
        dre2.cdn(n4);
        node4 = lrq.aaa(biew, node);
        List list = null;
        if (node4 != null) {
            list = lrq.aac(biex, node4);
            for (int i = 0; i < list.size(); ++i) {
                try {
                    List list2 = lrq.aac(biez, (Node)list.get(i));
                    int n5 = list2.size();
                    for (int j = 0; j < n5; ++j) {
                        try {
                            Element element = (Element)list2.get(j);
                            float f5 = Float.parseFloat(element.getAttribute(bifd));
                            List list3 = lve.agi(element);
                            int n6 = 0;
                            if (element.hasAttribute(bifg)) {
                                n6 = Integer.parseInt(element.getAttribute(bifg));
                            }
                            int n7 = SFResourceConstants.uas;
                            if (element.hasAttribute(bifh)) {
                                n7 = Integer.parseInt(element.getAttribute(bifh));
                            }
                            float f6 = 0.0f;
                            for (dea dea2 : list3) {
                                f6 += dea2.Probability;
                            }
                            if ((double)f6 <= 0.0 || (double)f6 > 1.0000049999998737) {
                                throw new acf("ProbabilitySum is invalid: " + f6);
                            }
                            dre2.aaa(list3, f5, n6, n7);
                            continue;
                        }
                        catch (acf acf2) {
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
        return dre2;
    }

    private static List agi(Node node) {
        ArrayList arrayList = ner.dwb(2);
        List list = lrq.aac("random_item", node);
        if (!list.isEmpty()) {
            int n = list.size();
            for (int i = 0; i < n; ++i) {
                try {
                    dea dea2 = lve.aad((Node)list.get(i), false);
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
        String string = lrq.aaa(node, bifc);
        if (string == null || string.trim().equals("")) {
            throw new aci("Attribute 'resource' has invalid value.");
        }
        int n = SFGamelogicInfo.sby().arm(string);
        if (n <= 0) {
            throw new aci("ResourceName '" + string + "' is invalid.");
        }
        dea dea2 = new dea();
        dea2.ResourceType = n;
        if (lrq.aae(node, biff)) {
            var5_5 = lrq.aab(node, biff);
            if (var5_5 <= 0) {
                throw new aci("Attribute 'quantity_max' for resource '" + string + "' has invalid value.");
            }
            int n2 = lrq.aab(node, bife);
            if (n2 < 0) {
                throw new aci("Attribute 'quantity' for resource '" + string + "' has invalid value.");
            }
            if (n2 > var5_5) {
                throw new aci("MinQuantity > MaxQuantity.");
            }
            dea2.ngp = var5_5;
            dea2.ngo = n2;
        } else if (lrq.aae(node, bife)) {
            var5_5 = lrq.aab(node, bife);
            if (var5_5 < 1) {
                throw new aci("Attribute 'quantity' for resource '" + string + "' has invalid value.");
            }
            dea2.gjm = var5_5;
        }
        if (!bl && lrq.aae(node, bifd)) {
            float f = lrq.aac(node, bifd);
            if (f <= 0.0f || f > 1.0f) {
                throw new aci("Attribute 'probability' for resource '" + string + "' has invalid value.");
            }
            dea2.Probability = f;
        }
        if (lrq.aae(node, bifg)) {
            dea2.uar = lrq.aab(node, bifg);
        }
        if (lrq.aae(node, bifh)) {
            dea2.bqh(lrq.aab(node, bifh));
        }
        dea2.caq = lve.aak(node, string);
        dea2.uap = lve.aal(node, string);
        return dea2;
    }

    private static afm[] aak(Node node, String string) {
        List list = lrq.aac("SFAttribute", node);
        if (list.isEmpty()) {
            return null;
        }
        try {
            afm[] afmArray = bieh.afb(list);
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
                ddqArray[i] = lve.aaa((Node)list.get(i), n2);
                continue;
            }
            catch (acf acf2) {
                throw new acf("Parsing of enchantment " + i + " for resource '" + string + "' failed.", acf2);
            }
        }
        return ddqArray;
    }
}

