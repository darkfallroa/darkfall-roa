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
import spenefett.util.SFVector3;

public class aie {
    public static final String rm = "SFCity";
    public static final String azW = "Name";
    public static final String azX = "Radius";
    public static final String azY = "PowerLevel";
    public static final String azZ = "Type";
    public static final String aAa = "StoneElementInfo";
    public static final String aAb = "ElementInfoList";
    public static final String aAc = "ElementInfo";
    public static final String aAd = "PreReqList";
    public static final String aAe = "Category";
    public static final String aAf = "ResourceTypeName";
    public static final String aAg = "RubbleResourceName";
    public static final String aAh = "RacialReqs";
    public static final String aAi = "NPCName";
    public static final String aAj = "SFPair";
    public static final String aAk = "Resource";
    public static final String aAl = "Level";
    public static final String aAm = "GUID";
    hhc bi = new hhc(0, 1);

    public alr cd(String string) {
        if (!(string = string.toLowerCase()).endsWith(".xml")) {
            string = string + ".xml";
        }
        if (!kqo.qG(string = "xml-files/server/city/" + string)) {
            return null;
        }
        Document document = null;
        try {
            document = jqv.pK(string);
        }
        catch (kfc kfc2) {
            return null;
        }
        return this.d(document, kqo.qK(string));
    }

    private alr d(Document document, String string) {
        alr alr2 = new alr();
        Node node = jqv.f(rm, document);
        if (node == null) {
            assert (false);
            return null;
        }
        hhc hhc2 = jqv.t(document);
        if (!hhc2.equals(this.bi)) {
            return alr2;
        }
        NamedNodeMap namedNodeMap = node.getAttributes();
        Node node2 = namedNodeMap.getNamedItem(azW);
        if (node2 != null) {
            alr2.bp(node2.getNodeValue());
        } else assert (false);
        node2 = namedNodeMap.getNamedItem(azX);
        if (node2 != null) {
            float f2 = Float.parseFloat(node2.getNodeValue());
            alr2.bp(f2);
        } else assert (false);
        node2 = namedNodeMap.getNamedItem(azY);
        if (node2 != null) {
            int n2 = Integer.parseInt(node2.getNodeValue());
            alr2.ct(n2);
        } else assert (false);
        node2 = namedNodeMap.getNamedItem(azZ);
        if (node2 != null) {
            int n3 = Integer.parseInt(node2.getNodeValue());
            alr2.cu(n3);
        }
        Node node3 = jqv.f("SFPosition", node);
        SFVector3 sFVector3 = jqv.dS(node3);
        alr2.E(sFVector3);
        ArrayList arrayList = kvs.cgy();
        Node node4 = jqv.f(aAb, node);
        List list = jqv.h(aAc, node4);
        boolean bl2 = false;
        if (string.toLowerCase().contains("_default_")) {
            bl2 = true;
        }
        for (Node node5 : list) {
            gfh gfh2 = this.a(node5, bl2);
            assert (gfh2 != null);
            arrayList.add(gfh2);
        }
        alr2.v(arrayList);
        return alr2;
    }

    private gfh a(Node node, boolean bl2) {
        Cloneable cloneable;
        Object object;
        gfh gfh2 = new gfh();
        NamedNodeMap namedNodeMap = node.getAttributes();
        Node node2 = namedNodeMap.getNamedItem(aAe);
        if (node2 != null) {
            object = Enum.valueOf(SFCityElementCategory.class, node2.getNodeValue());
            if (object != null) {
                gfh2.a((SFCityElementCategory)((Object)object));
            } else assert (false);
        } else assert (false);
        if ((node2 = namedNodeMap.getNamedItem(aAf)) != null) {
            object = node2.getNodeValue();
            object = ((String)object).toLowerCase();
            gfh2.kq((String)object);
            gfh2.vR(hsj.bvJ().getType((String)object));
        } else assert (false);
        node2 = namedNodeMap.getNamedItem(aAi);
        if (node2 != null) {
            gfh2.kr(node2.getNodeValue());
        }
        if ((node2 = namedNodeMap.getNamedItem(aAh)) != null) {
            boolean bl3 = Boolean.parseBoolean(node2.getNodeValue());
            gfh2.ka(bl3);
        } else assert (false);
        Node node3 = jqv.f("SFPosition", node);
        SFVector3 sFVector3 = jqv.dS(node3);
        gfh2.setPosition(sFVector3);
        Node node4 = jqv.f("SFRotation", node);
        jei jei2 = jqv.ea(node4);
        gfh2.setRotation(jei2);
        Node node5 = jqv.f(aAm, node);
        if (node5 != null) {
            cloneable = jqv.dZ(node5);
            gfh2.hP((SFGUID)cloneable);
        } else if (!bl2) {
            // empty if block
        }
        cloneable = kvs.cgy();
        Node node6 = jqv.f(aAd, node);
        List list = jqv.h(aAj, node6);
        for (Node node7 : list) {
            NamedNodeMap namedNodeMap2 = node7.getAttributes();
            gms gms2 = new gms();
            Node node8 = namedNodeMap2.getNamedItem(aAk);
            if (node8 != null) {
                gms2.fGI = node8.getNodeValue().toLowerCase();
            } else assert (false);
            node8 = namedNodeMap2.getNamedItem(aAl);
            if (node8 != null) {
                int n2 = Integer.parseInt(node8.getNodeValue());
                gms2.fGJ = n2;
            } else assert (false);
            cloneable.add(gms2);
        }
        gfh2.aF((List)((Object)cloneable));
        gfh2.akg();
        return gfh2;
    }
}

