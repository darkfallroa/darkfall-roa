// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.List;
import org.w3c.dom.Document;
import org.w3c.dom.NamedNodeMap;
import org.w3c.dom.Node;
import spenefett.gamelogic.framework.object.city.SFCityElementCategory;
import spenefett.util.SFGUID;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFVector3;

public class ltt {
    public static final String bhvu = "SFCity";
    public static final String bhvv = "Name";
    public static final String bhvw = "Radius";
    public static final String bhvx = "PowerLevel";
    public static final String bhvy = "Type";
    public static final String bhvz = "StoneElementInfo";
    public static final String bhwa = "ElementInfoList";
    public static final String bhwb = "ElementInfo";
    public static final String bhwc = "PreReqList";
    public static final String bhwd = "Category";
    public static final String bhwe = "ResourceTypeName";
    public static final String bhwf = "RubbleResourceName";
    public static final String bhwg = "RacialReqs";
    public static final String bhwh = "NPCName";
    public static final String bhwi = "SFPair";
    public static final String bhwj = "Resource";
    public static final String bhwk = "Level";
    public static final String bhwl = "GUID";
    nmk hlo = new nmk(0, 1);

    public bml bhr(String object) {
        if (!((String)(object = ((String)object).toLowerCase())).endsWith(".xml")) {
            object = (String)object + ".xml";
        }
        if (!lqq.bey((String)(object = "xml-files/server/city/" + (String)object))) {
            return null;
        }
        Document document = null;
        try {
            document = lrq.bfw((String)object);
        }
        catch (acn acn2) {
            return null;
        }
        return this.aal(document, lqq.bfc((String)object));
    }

    private bml aal(Document document, String string) {
        bml bml2 = new bml();
        Node node = lrq.aaa(bhvu, (Node)document);
        if (node == null) {
            assert (false);
            return null;
        }
        nmk nmk2 = lrq.aab(document);
        if (!nmk2.equals(this.hlo)) {
            return bml2;
        }
        NamedNodeMap namedNodeMap = node.getAttributes();
        Node node2 = namedNodeMap.getNamedItem(bhvv);
        if (node2 != null) {
            bml2.aev(node2.getNodeValue());
        } else assert (false);
        node2 = namedNodeMap.getNamedItem(bhvw);
        if (node2 != null) {
            float f = Float.parseFloat(node2.getNodeValue());
            bml2.abo(f);
        } else assert (false);
        node2 = namedNodeMap.getNamedItem(bhvx);
        if (node2 != null) {
            int n = Integer.parseInt(node2.getNodeValue());
            bml2.atu(n);
        } else assert (false);
        node2 = namedNodeMap.getNamedItem(bhvy);
        if (node2 != null) {
            int n = Integer.parseInt(node2.getNodeValue());
            bml2.aug(n);
        }
        Node node3 = lrq.aaa("SFPosition", node);
        SFVector3 sFVector3 = lrq.abh(node3);
        bml2.abs(sFVector3);
        ArrayList arrayList = ner.rzj();
        Node node4 = lrq.aaa(bhwa, node);
        List list = lrq.aac(bhwb, node4);
        boolean bl = false;
        if (string.toLowerCase().contains("_default_")) {
            bl = true;
        }
        for (Node node5 : list) {
            bmk bmk2 = this.aab(node5, bl);
            assert (bmk2 != null);
            arrayList.add(bmk2);
        }
        bml2.abk(arrayList);
        return bml2;
    }

    private bmk aab(Node node, boolean bl) {
        Cloneable cloneable;
        Object object;
        bmk bmk2 = new bmk();
        NamedNodeMap namedNodeMap = node.getAttributes();
        Node node2 = namedNodeMap.getNamedItem(bhwd);
        if (node2 != null) {
            object = Enum.valueOf(SFCityElementCategory.class, node2.getNodeValue());
            if (object != null) {
                bmk2.aaa((SFCityElementCategory)((Object)object));
            } else assert (false);
        } else assert (false);
        if ((node2 = namedNodeMap.getNamedItem(bhwe)) != null) {
            object = node2.getNodeValue();
            object = ((String)object).toLowerCase();
            bmk2.ajl((String)object);
            bmk2.aub(SFGamelogicInfo.sby().arm((String)object));
        } else assert (false);
        node2 = namedNodeMap.getNamedItem(bhwh);
        if (node2 != null) {
            bmk2.ajm(node2.getNodeValue());
        }
        if ((node2 = namedNodeMap.getNamedItem(bhwg)) != null) {
            boolean bl2 = Boolean.parseBoolean(node2.getNodeValue());
            bmk2.ahv(bl2);
        } else assert (false);
        Node node3 = lrq.aaa("SFPosition", node);
        SFVector3 sFVector3 = lrq.abh(node3);
        bmk2.setPosition(sFVector3);
        Node node4 = lrq.aaa("SFRotation", node);
        nir nir2 = lrq.abp(node4);
        bmk2.setRotation(nir2);
        Node node5 = lrq.aaa(bhwl, node);
        if (node5 != null) {
            cloneable = lrq.abo(node5);
            bmk2.aka((SFGUID)cloneable);
        } else if (!bl) {
            // empty if block
        }
        cloneable = ner.rzj();
        Node node6 = lrq.aaa(bhwc, node);
        List list = lrq.aac(bhwi, node6);
        for (Node node7 : list) {
            NamedNodeMap namedNodeMap2 = node7.getAttributes();
            nhz nhz2 = new nhz();
            Node node8 = namedNodeMap2.getNamedItem(bhwj);
            if (node8 != null) {
                nhz2.bszv = node8.getNodeValue().toLowerCase();
            } else assert (false);
            node8 = namedNodeMap2.getNamedItem(bhwk);
            if (node8 != null) {
                int n = Integer.parseInt(node8.getNodeValue());
                nhz2.bszw = n;
            } else assert (false);
            cloneable.add(nhz2);
        }
        bmk2.abj((List)((Object)cloneable));
        bmk2.clj();
        return bmk2;
    }
}

