// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import java.util.Map;
import org.w3c.dom.Document;
import org.w3c.dom.NamedNodeMap;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;

public class ipu {
    public static final String jdj = "TradeRouteTypeInfo";
    public static final String NAME = "Name";
    public static final String jdk = "SFTradeRouteResourceType";
    public static final String jdl = "SFTradeRouteItemResourceType";
    public static final String cJa = "ResourceType";
    public static final String jdm = "SFTradeRouteExchangeRates";
    public static final String jdn = "ExchangeRate";
    public static final String jdo = "ExchangeRateMax";
    public static final String jdp = "ReimburcementRate";
    public static final String jdq = "LogoutReimurcementRate";
    public static final String jdr = "SFTradeRouteItemCounts";
    public static final String jds = "MaxCount";
    public static final String jdt = "MinimumAnte";
    public static final String jdu = "SFTradeRoutePrimaryReward";
    public static final String jdv = "SFTradeRouteSecondaryRewards";
    public static final String cdB = "Reward";
    public static final String hZG = "Probability";
    public static final String bTK = "Quantity";
    public static final String jdw = "FactionName";
    public static final String jdx = "SFTradeRouteOperationTimers";
    public static final String jdy = "SFTradeRouteDeliveryTimers";
    public static final String jdz = "OpenTime";
    public static final String jdA = "ClosedTime";
    public static final String jdB = "MinClosedTime";
    public static final String jdC = "MinTime";
    public static final String jdD = "MaxTime";
    public static final String jdE = "LowTime";
    public static final String jdF = "MediumTime";
    public static final hhc bi = new hhc(0, 1);

    public void oe(String string) {
        if (string == null) {
            throw new cml("FilePath is null.");
        }
        Document document = jqv.pK(string);
        jqv.c(document, bi);
        try {
            NodeList nodeList = document.getElementsByTagName(jdj);
            if (nodeList.getLength() == 0) {
                return;
            }
            Map map2 = hsj.bwP();
            Map map3 = hsj.bwQ();
            hxb hxb2 = null;
            for (int i2 = 0; i2 < nodeList.getLength(); ++i2) {
                hxb2 = null;
                hxb2 = this.dn(nodeList.item(i2));
                assert (hxb2 != null);
                assert (!map2.containsKey(hxb2.ahr()));
                map2.put(hxb2.ahr(), hxb2);
                map3.put(hxb2.byI(), hxb2);
            }
        }
        catch (iyg iyg2) {
            throw new iyg("Parsing of file '" + string + "' failed.", iyg2);
        }
    }

    private hxb dn(Node node) {
        hxb hxb2 = new hxb();
        NamedNodeMap namedNodeMap = node.getAttributes();
        Node node2 = namedNodeMap.getNamedItem(NAME);
        assert (node2 != null);
        hxb2.fr(node2.getNodeValue());
        Node node3 = namedNodeMap.getNamedItem(jdw);
        assert (node3 != null);
        hxb2.mU(node3.getNodeValue());
        Node node4 = null;
        Node node5 = null;
        node4 = jqv.f(jdk, node);
        assert (node4 != null);
        namedNodeMap = node4.getAttributes();
        node5 = namedNodeMap.getNamedItem(cJa);
        assert (node5 != null);
        int n2 = hsj.bvJ().getType(node5.getNodeValue());
        assert (n2 > 0);
        hxb2.Bm(n2);
        node4 = jqv.f(jdl, node);
        assert (node4 != null);
        namedNodeMap = node4.getAttributes();
        node5 = namedNodeMap.getNamedItem(cJa);
        assert (node5 != null);
        n2 = hsj.bvJ().getType(node5.getNodeValue());
        assert (n2 > 0);
        hxb2.Bi(n2);
        node4 = jqv.f(jdm, node);
        assert (node4 != null);
        namedNodeMap = node4.getAttributes();
        assert (namedNodeMap != null);
        float f2 = Float.parseFloat(namedNodeMap.getNamedItem(jdn).getNodeValue());
        hxb2.dB(f2);
        float f3 = Float.parseFloat(namedNodeMap.getNamedItem(jdo).getNodeValue());
        hxb2.dD(f3);
        float f4 = Float.parseFloat(namedNodeMap.getNamedItem(jdp).getNodeValue());
        hxb2.dC(f4);
        float f5 = Float.parseFloat(namedNodeMap.getNamedItem(jdq).getNodeValue());
        hxb2.dE(f5);
        node4 = jqv.f(jdr, node);
        assert (node4 != null);
        namedNodeMap = node4.getAttributes();
        assert (namedNodeMap != null);
        int n3 = Integer.parseInt(namedNodeMap.getNamedItem(jds).getNodeValue());
        hxb2.Bj(n3);
        int n4 = Integer.parseInt(namedNodeMap.getNamedItem(jdt).getNodeValue());
        hxb2.Bk(n4);
        node4 = jqv.f(jdx, node);
        assert (node4 != null);
        namedNodeMap = node4.getAttributes();
        assert (namedNodeMap != null);
        hxb2.bc(Double.parseDouble(namedNodeMap.getNamedItem(jdz).getNodeValue()));
        hxb2.bd(Double.parseDouble(namedNodeMap.getNamedItem(jdA).getNodeValue()));
        hxb2.be(Double.parseDouble(namedNodeMap.getNamedItem(jdB).getNodeValue()));
        node4 = jqv.f(jdy, node);
        assert (node4 != null);
        namedNodeMap = node4.getAttributes();
        assert (namedNodeMap != null);
        hxb2.bf(Double.parseDouble(namedNodeMap.getNamedItem(jdC).getNodeValue()));
        hxb2.bg(Double.parseDouble(namedNodeMap.getNamedItem(jdD).getNodeValue()));
        hxb2.bh(Double.parseDouble(namedNodeMap.getNamedItem(jdE).getNodeValue()));
        hxb2.bi(Double.parseDouble(namedNodeMap.getNamedItem(jdF).getNodeValue()));
        node4 = jqv.f(jdu, node);
        assert (node4 != null);
        namedNodeMap = node4.getAttributes();
        assert (namedNodeMap != null);
        int n5 = hsj.bvJ().getType(namedNodeMap.getNamedItem(cJa).getNodeValue());
        assert (n5 > 0);
        hxb2.Bl(n5);
        node4 = jqv.f(jdv, node);
        List list = null;
        if (node4 != null && (list = jqv.h(cdB, node4)) != null && !list.isEmpty()) {
            int[] nArray = new int[list.size()];
            int[] nArray2 = new int[list.size()];
            float[] fArray = new float[list.size()];
            int n6 = 0;
            for (Node node6 : list) {
                namedNodeMap = node6.getAttributes();
                nArray[n6] = hsj.bvJ().getType(namedNodeMap.getNamedItem(cJa).getNodeValue());
                assert (nArray[n6] > 0);
                nArray2[n6] = Integer.parseInt(namedNodeMap.getNamedItem(bTK).getNodeValue());
                fArray[n6] = Float.parseFloat(namedNodeMap.getNamedItem(hZG).getNodeValue());
                ++n6;
            }
            hxb2.Q(nArray);
            hxb2.R(nArray2);
            hxb2.h(fArray);
        }
        return hxb2;
    }
}

