// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.List;
import org.w3c.dom.Document;
import org.w3c.dom.NamedNodeMap;
import org.w3c.dom.Node;
import spenefett.gamelogic.framework.object.playervillage.SFPlayerVillageType;
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public class gep {
    public static final String rm = "SFPlayerVillage";
    public static final String hgK = "Name";
    public static final String hgL = "Type";
    public static final String hgM = "ElementInfoList";
    public static final String hgN = "ElementInfo";
    public static final String aAf = "ResourceTypeName";
    public static final hhc bi = new hhc(0, 1);
    private int hgO = -1;

    private SFGUID vL(int n2) {
        assert (this.hgO != -1);
        assert (n2 != -1);
        return new SFGUID(0, this.hgO, n2);
    }

    public dpt ko(String string) {
        if (!(string = string.toLowerCase()).endsWith(".xml")) {
            string = string + ".xml";
        }
        if (!kqo.qG(string = "xml-files/server/playervillage/" + string)) {
            dkh.c(5, "SFPlayerVillageParser", "parsePlayerVillageInfo() This villagefile does not exist: " + string);
            return null;
        }
        Document document = null;
        try {
            document = jqv.pK(string);
        }
        catch (kfc kfc2) {
            return null;
        }
        return this.s(document, kqo.qK(string));
    }

    private dpt s(Document document, String string) {
        dpt dpt2 = new dpt();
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
        Node node2 = namedNodeMap.getNamedItem(hgL);
        if (node2 != null) {
            int n2 = Integer.parseInt(node2.getNodeValue());
            dpt2.a(SFPlayerVillageType.getValueByOrdinal(n2));
        } else assert (false);
        dpt2.gN(string);
        node2 = namedNodeMap.getNamedItem(hgK);
        if (node2 != null) {
            String string2 = node2.getNodeValue();
            dpt2.eN(string2);
        } else assert (false);
        Node node3 = jqv.f("ObjectSpaceGuid", node);
        assert (node3 != null);
        this.hgO = jqv.dO(node3);
        Node node4 = jqv.f("Guid", node);
        assert (node4 != null);
        SFGUID sFGUID = this.vL(jqv.dO(node4));
        dpt2.fD(sFGUID);
        ArrayList arrayList = kvs.cgy();
        Node node5 = jqv.f(hgM, node);
        assert (node5 != null);
        List list = jqv.h(hgN, node5);
        for (Node node6 : list) {
            azv azv2 = this.by(node6);
            assert (azv2 != null);
            arrayList.add(azv2);
        }
        dpt2.X(arrayList);
        return dpt2;
    }

    private azv by(Node node) {
        Object object;
        azv azv2 = new azv();
        NamedNodeMap namedNodeMap = node.getAttributes();
        Node node2 = namedNodeMap.getNamedItem(aAf);
        if (node2 != null) {
            object = node2.getNodeValue();
            object = ((String)object).toLowerCase();
            azv2.di((String)object);
            azv2.S(hsj.bvJ().getType((String)object));
        } else assert (false);
        object = jqv.f("SFPosition", node);
        SFVector3 sFVector3 = jqv.dS((Node)object);
        azv2.P(sFVector3);
        Node node3 = jqv.f("SFRotation", node);
        jei jei2 = jqv.ea(node3);
        azv2.l(jei2);
        Node node4 = jqv.f("Guid", node);
        assert (node4 != null);
        SFGUID sFGUID = this.vL(jqv.dO(node4));
        azv2.c(sFGUID);
        return azv2;
    }
}

