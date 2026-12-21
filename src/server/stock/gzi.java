// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.List;
import org.w3c.dom.Document;
import org.w3c.dom.NamedNodeMap;
import org.w3c.dom.Node;
import spenefett.gamelogic.framework.object.traderoutesystem.SFTradeRouteSystemType;
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public class gzi {
    public static final String rm = "SFTradeRouteSystem";
    public static final String hPr = "Name";
    public static final String hPs = "Type";
    public static final String hPt = "ElementInfoList";
    public static final String hPu = "ElementInfo";
    public static final String aAf = "ResourceTypeName";
    public static final hhc bi = new hhc(0, 1);
    private int hgO = -1;

    private SFGUID vL(int n2) {
        assert (this.hgO != -1);
        assert (n2 != -1);
        return new SFGUID(0, this.hgO, n2);
    }

    public dvv lk(String string) {
        if (!(string = string.toLowerCase()).endsWith(".xml")) {
            string = string + ".xml";
        }
        if (!kqo.qG(string = "xml-files/server/traderoutesystem/" + string)) {
            return null;
        }
        Document document = null;
        try {
            document = jqv.pK(string);
        }
        catch (kfc kfc2) {
            return null;
        }
        return this.t(document, kqo.qK(string));
    }

    private dvv t(Document document, String string) {
        dvv dvv2 = new dvv();
        Node node = jqv.f(rm, document);
        if (node == null) {
            assert (false);
            return null;
        }
        hhc hhc2 = jqv.t(document);
        if (!hhc2.equals(bi)) {
            return null;
        }
        NamedNodeMap namedNodeMap = node.getAttributes();
        Node node2 = namedNodeMap.getNamedItem(hPs);
        if (node2 != null) {
            int n2 = Integer.parseInt(node2.getNodeValue());
            dvv2.a(SFTradeRouteSystemType.getValueByOrdinal(n2));
        } else assert (false);
        dvv2.hy(string);
        node2 = namedNodeMap.getNamedItem(hPr);
        if (node2 != null) {
            String string2 = node2.getNodeValue();
            dvv2.hz(string2);
        } else assert (false);
        Node node3 = jqv.f("ObjectSpaceGuid", node);
        assert (node3 != null);
        this.hgO = jqv.dO(node3);
        Node node4 = jqv.f("Guid", node);
        assert (node4 != null);
        SFGUID sFGUID = this.vL(jqv.dO(node4));
        dvv2.fF(sFGUID);
        ArrayList arrayList = kvs.cgy();
        Node node5 = jqv.f(hPt, node);
        assert (node5 != null);
        List list = jqv.h(hPu, node5);
        for (Node node6 : list) {
            hqd hqd2 = this.ce(node6);
            assert (hqd2 != null);
            arrayList.add(hqd2);
        }
        dvv2.ab(arrayList);
        return dvv2;
    }

    private hqd ce(Node node) {
        Object object;
        hqd hqd2 = new hqd();
        NamedNodeMap namedNodeMap = node.getAttributes();
        Node node2 = namedNodeMap.getNamedItem(aAf);
        if (node2 != null) {
            object = node2.getNodeValue();
            object = ((String)object).toLowerCase();
            hqd2.di((String)object);
            hqd2.S(hsj.bvJ().getType((String)object));
        } else assert (false);
        object = jqv.f("SFPosition", node);
        SFVector3 sFVector3 = jqv.dS((Node)object);
        hqd2.P(sFVector3);
        Node node3 = jqv.f("SFRotation", node);
        jei jei2 = jqv.ea(node3);
        hqd2.l(jei2);
        Node node4 = jqv.f("Guid", node);
        assert (node4 != null);
        SFGUID sFGUID = this.vL(jqv.dO(node4));
        hqd2.c(sFGUID);
        return hqd2;
    }
}

