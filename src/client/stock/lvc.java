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
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFVector3;

public class lvc {
    public static final String bidv = "SFTradeRouteSystem";
    public static final String bidw = "Name";
    public static final String bidx = "Type";
    public static final String bidy = "ElementInfoList";
    public static final String bidz = "ElementInfo";
    public static final String biea = "ResourceTypeName";
    public static final nmk bieb = new nmk(0, 1);
    private int bhyv = -1;

    private SFGUID dlv(int n) {
        assert (this.bhyv != -1);
        assert (n != -1);
        return new SFGUID(0, this.bhyv, n);
    }

    public dra bja(String object) {
        if (!((String)(object = ((String)object).toLowerCase())).endsWith(".xml")) {
            object = (String)object + ".xml";
        }
        if (!lqq.bey((String)(object = "xml-files/server/traderoutesystem/" + (String)object))) {
            return null;
        }
        Document document = null;
        try {
            document = lrq.bfw((String)object);
        }
        catch (acn acn2) {
            return null;
        }
        return this.aar(document, lqq.bfc((String)object));
    }

    private dra aar(Document document, String string) {
        dra dra2 = new dra();
        Node node = lrq.aaa(bidv, (Node)document);
        if (node == null) {
            assert (false);
            return null;
        }
        nmk nmk2 = lrq.aab(document);
        if (!nmk2.equals(bieb)) {
            return null;
        }
        NamedNodeMap namedNodeMap = node.getAttributes();
        Node node2 = namedNodeMap.getNamedItem(bidx);
        if (node2 != null) {
            int n = Integer.parseInt(node2.getNodeValue());
            dra2.aaa(SFTradeRouteSystemType.getValueByOrdinal(n));
        } else assert (false);
        dra2.arr(string);
        node2 = namedNodeMap.getNamedItem(bidw);
        if (node2 != null) {
            String string2 = node2.getNodeValue();
            dra2.ars(string2);
        } else assert (false);
        Node node3 = lrq.aaa("ObjectSpaceGuid", node);
        assert (node3 != null);
        this.bhyv = lrq.abd(node3);
        Node node4 = lrq.aaa("Guid", node);
        assert (node4 != null);
        SFGUID sFGUID = this.dlv(lrq.abd(node4));
        dra2.bcs(sFGUID);
        ArrayList arrayList = ner.rzj();
        Node node5 = lrq.aaa(bidy, node);
        assert (node5 != null);
        List list = lrq.aac(bidz, node5);
        for (Node node6 : list) {
            dqz dqz2 = this.agm(node6);
            assert (dqz2 != null);
            arrayList.add(dqz2);
        }
        dra2.adc(arrayList);
        return dra2;
    }

    private dqz agm(Node node) {
        Object object;
        dqz dqz2 = new dqz();
        NamedNodeMap namedNodeMap = node.getAttributes();
        Node node2 = namedNodeMap.getNamedItem(biea);
        if (node2 != null) {
            object = node2.getNodeValue();
            object = ((String)object).toLowerCase();
            dqz2.arq((String)object);
            dqz2.cdi(SFGamelogicInfo.sby().arm((String)object));
        } else assert (false);
        object = lrq.aaa("SFPosition", node);
        SFVector3 sFVector3 = lrq.abh((Node)object);
        dqz2.afy(sFVector3);
        Node node3 = lrq.aaa("SFRotation", node);
        nir nir2 = lrq.abp(node3);
        dqz2.abo(nir2);
        Node node4 = lrq.aaa("Guid", node);
        assert (node4 != null);
        SFGUID sFGUID = this.dlv(lrq.abd(node4));
        dqz2.bcr(sFGUID);
        return dqz2;
    }
}

