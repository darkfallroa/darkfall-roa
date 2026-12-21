// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import java.util.Map;
import org.w3c.dom.Document;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;
import spenefett.util.SFVector3;

public class jsn {
    public static final hhc ly = new hhc(0, 1, 0);

    public void R() {
        String string = "xml-files/gamelogicinfo/attachpoints.xml";
        Document document = jqv.pK(string);
        jqv.c(document, ly);
        try {
            Node node = jqv.i("SFAttachpointFile", document);
            List list = jqv.h("SFAttachPointSet", node);
            if (list.isEmpty()) {
                dkh.c(3, "SFAttachPointFileParser", "parseFile() No 'SFAttachPointSet' nodes found.");
                return;
            }
            hsj.bwc().clear();
            Node node22 = null;
            String string2 = null;
            for (Node node22 : list) {
                Node node3 = jqv.i("DescriptionFilename", node22);
                string2 = jqv.dJ(node3);
                if (string2 == null || string2.trim().equals("")) {
                    throw new fwd("Node 'DescriptionFilename' has invalid value.");
                }
                List list2 = jqv.h("SFAttachPoint", node22);
                if (list2.isEmpty()) {
                    throw new fwd("No 'SFAttachPoint' nodes found for descriptionfile '" + string2 + "'");
                }
                Map map2 = ezk.iG(string2);
                if (map2 != null) {
                    throw new iyg("AttachPointMap already mapped to descriptionfile '" + string2 + "'");
                }
                map2 = kvs.cgz();
                ezk.c(string2, map2);
                dqc dqc2 = null;
                int n2 = list2.size();
                for (int i2 = 0; i2 < n2; ++i2) {
                    try {
                        dqc2 = this.ef((Node)list2.get(i2));
                        if (map2.containsKey(dqc2.getName())) {
                            throw new iyg("AttachPoint '" + dqc2.getName() + "' is already added.");
                        }
                        map2.put(dqc2.getName(), dqc2);
                        continue;
                    }
                    catch (Exception exception) {
                        throw new iyg("Parsing of attachpointnode " + i2 + " for descriptionfilename " + string2 + " failed.", exception);
                    }
                }
            }
        }
        catch (iyg iyg2) {
            throw new iyg("Parsing of file '" + string + "' failed.", iyg2);
        }
    }

    private dqc ef(Node node) {
        int n2 = 0;
        String string = null;
        String string2 = null;
        SFVector3 sFVector3 = null;
        SFVector3 sFVector32 = null;
        Node node2 = null;
        NodeList nodeList = node.getChildNodes();
        for (int i2 = 0; i2 < nodeList.getLength(); ++i2) {
            node2 = nodeList.item(i2);
            if (node2.getNodeName().equals("SFAttachPointType")) {
                n2 = jqv.dO(node2);
                continue;
            }
            if (node2.getNodeName().equals("SFAttachPointName")) {
                string = jqv.dJ(node2);
                continue;
            }
            if (node2.getNodeName().equals("SFFrameName")) {
                string2 = jqv.dJ(node2);
                continue;
            }
            if (node2.getNodeName().equals("SFTranslation")) {
                sFVector3 = jqv.dS(node2);
                continue;
            }
            if (!node2.getNodeName().equals("SFRotation")) continue;
            sFVector32 = jqv.dS(node2);
        }
        if (string == null || string.trim().isEmpty()) {
            throw new fwd("Node 'SFAttachPointName' has invalid value.");
        }
        if (string2 == null || string2.trim().isEmpty()) {
            throw new fwd("Node 'SFFrameName' has invalid value.");
        }
        if (sFVector3 == null) {
            throw new fwd("Node 'SFTranslation' has invalid value.");
        }
        if (sFVector32 == null) {
            throw new fwd("Node 'SFRotation' has invalid value.");
        }
        dqc dqc2 = new dqc();
        dqc2.cj(n2);
        dqc2.setName(string);
        dqc2.bd(string2);
        dqc2.s(sFVector3);
        dqc2.setRotation(sFVector32);
        return dqc2;
    }
}

