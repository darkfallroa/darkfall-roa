// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.List;
import org.w3c.dom.Document;
import org.w3c.dom.NamedNodeMap;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;
import spenefett.gamelogic.framework.object.resource.dynamicloot.SFDynamicLootConstraint;

public class bor {
    private static final String cIZ = "SFDynamicLootInfo";
    private static final String cJa = "ResourceType";
    private static final String cJb = "AmountInWorld";
    private static final String cJc = "LootAliveTime";
    private static final String cJd = "MinimumTimeBetweenLoot";
    private static final String cJe = "Constraint";
    private static final hhc bi = new hhc(0, 1);

    public List Ug() {
        ArrayList arrayList = kvs.cgy();
        String string = "xml-files/server/dynamicloot/dynamiclootinfo.xml";
        string.toLowerCase();
        Document document = null;
        try {
            document = jqv.pK(string);
            jqv.c(document, bi);
        }
        catch (iyg iyg2) {
            assert (false);
            return arrayList;
        }
        NodeList nodeList = document.getElementsByTagName(cIZ);
        if (nodeList.getLength() == 0) {
            return arrayList;
        }
        bjq bjq2 = null;
        for (int i2 = 0; i2 < nodeList.getLength(); ++i2) {
            Node node = nodeList.item(i2);
            bjq2 = new bjq();
            NamedNodeMap namedNodeMap = node.getAttributes();
            Node node2 = null;
            node2 = namedNodeMap.getNamedItem(cJa);
            assert (node2 != null);
            int n2 = hsj.bvJ().getType(node2.getNodeValue());
            assert (n2 > 0);
            bjq2.S(n2);
            node2 = namedNodeMap.getNamedItem(cJb);
            assert (node2 != null);
            int n3 = Integer.parseInt(node2.getNodeValue());
            assert (n3 >= 0);
            bjq2.ia(n3);
            node2 = namedNodeMap.getNamedItem(cJc);
            assert (node2 != null);
            float f2 = Float.parseFloat(node2.getNodeValue());
            assert (f2 > 0.0f);
            bjq2.cy(f2);
            node2 = namedNodeMap.getNamedItem(cJd);
            assert (node2 != null);
            float f3 = Float.parseFloat(node2.getNodeValue());
            assert (f3 > 0.0f);
            bjq2.cA(f3);
            node2 = namedNodeMap.getNamedItem(cJe);
            assert (node2 != null);
            SFDynamicLootConstraint sFDynamicLootConstraint = SFDynamicLootConstraint.getDynamicLootConstraintFromString(node2.getNodeValue());
            assert (sFDynamicLootConstraint != null);
            bjq2.a(sFDynamicLootConstraint);
            arrayList.add(bjq2);
        }
        return arrayList;
    }
}

