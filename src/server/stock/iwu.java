// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.List;
import org.w3c.dom.Document;
import org.w3c.dom.NamedNodeMap;
import org.w3c.dom.Node;
import spenefett.gamelogic.framework.object.fortresssystem.SFFortressSystemType;
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public class iwu {
    public static final String rm = "SFFortressSystem";
    public static final String erf = "Name";
    public static final String jkI = "Type";
    public static final String jkJ = "ElementInfoList";
    public static final String jkK = "ElementInfo";
    public static final String aAf = "ResourceTypeName";
    public static final hhc bi = new hhc(0, 1);
    private int hgO = -1;

    private SFGUID vL(int n2) {
        assert (this.hgO != -1);
        assert (n2 != -1);
        return new SFGUID(0, this.hgO, n2);
    }

    public au oO(String string) {
        if (!(string = string.toLowerCase()).endsWith(".xml")) {
            string = string + ".xml";
        }
        if (!kqo.qG(string = "xml-files/server/fortresssystem/" + string)) {
            return null;
        }
        Document document = null;
        try {
            document = jqv.pK(string);
        }
        catch (kfc kfc2) {
            return null;
        }
        return this.v(document, kqo.qK(string));
    }

    private au v(Document document, String string) {
        au au2 = new au();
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
        Node node2 = namedNodeMap.getNamedItem(jkI);
        if (node2 != null) {
            int n2 = Integer.parseInt(node2.getNodeValue());
            au2.a(SFFortressSystemType.getValueByOrdinal(n2));
        } else assert (false);
        au2.j(string);
        node2 = namedNodeMap.getNamedItem(erf);
        if (node2 != null) {
            String string2 = node2.getNodeValue();
            au2.i(string2);
        } else assert (false);
        Node node3 = jqv.f("ObjectSpaceGuid", node);
        assert (node3 != null);
        this.hgO = jqv.dO(node3);
        Node node4 = jqv.f("Guid", node);
        assert (node4 != null);
        SFGUID sFGUID = this.vL(jqv.dO(node4));
        au2.b(sFGUID);
        ArrayList arrayList = kvs.cgy();
        Node node5 = jqv.f(jkJ, node);
        assert (node5 != null);
        List list = jqv.h(jkK, node5);
        for (Node node6 : list) {
            gyu gyu2 = this.dp(node6);
            assert (gyu2 != null);
            arrayList.add(gyu2);
        }
        au2.a(arrayList);
        return au2;
    }

    private gyu dp(Node node) {
        Object object;
        gyu gyu2 = new gyu();
        NamedNodeMap namedNodeMap = node.getAttributes();
        Node node2 = namedNodeMap.getNamedItem(aAf);
        if (node2 != null) {
            object = node2.getNodeValue();
            object = ((String)object).toLowerCase();
            gyu2.di((String)object);
            gyu2.S(hsj.bvJ().getType((String)object));
        } else assert (false);
        object = jqv.f("SFPosition", node);
        SFVector3 sFVector3 = jqv.dS((Node)object);
        gyu2.P(sFVector3);
        Node node3 = jqv.f("SFRotation", node);
        jei jei2 = jqv.ea(node3);
        gyu2.l(jei2);
        Node node4 = jqv.f("Guid", node);
        assert (node4 != null);
        SFGUID sFGUID = this.vL(jqv.dO(node4));
        gyu2.c(sFGUID);
        return gyu2;
    }
}

