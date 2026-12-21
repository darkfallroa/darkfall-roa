// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import org.w3c.dom.Document;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;
import spenefett.gamelogic.framework.object.functionobject.SFFunctionConstants$FunctionObjectTypes;

public class lsa {
    private static lsa bhqv = new lsa();
    private boolean bhqw = false;
    private List nhr = ner.dwb(20);

    private lsa() {
    }

    public static lsa qnk() {
        return bhqv;
    }

    public boolean qnl() {
        return this.bhqw;
    }

    public List qnm() {
        return this.nhr;
    }

    public void bgd(String string) {
        try {
            Document document = lrq.bfw(string);
            lrq.aaa(document, new nmk(0, 3, 0));
            NodeList nodeList = document.getElementsByTagName("SFMapping");
            if (nodeList.getLength() == 0) {
                throw new acm("Node SFMapping was not found.");
            }
            Node node = null;
            for (int i = 0; i < nodeList.getLength(); ++i) {
                node = nodeList.item(i);
                bvx bvx2 = this.abt(node);
                this.nhr.add(bvx2);
            }
        }
        catch (acf acf2) {
            throw new acf("Parsing of file '" + string + "' failed.", acf2);
        }
        this.bhqw = true;
    }

    private bvx abt(Node node) {
        assert (node != null) : "MappingNode is null!";
        Node node2 = lrq.aad("SFObjectName", node);
        String string = lrq.aay(node2);
        if (string == null || string.trim().equals("")) {
            throw new aci("Node 'SFObjectName' has invalid value.");
        }
        int n = bbi.agj(string);
        if (n <= 0) {
            throw new aci("ObjectName '" + string + "' is invalid.");
        }
        node2 = lrq.aad("SFFunctionName", node);
        int n2 = lyt.aln(node2);
        if (n2 <= 0) {
            throw new aci("Node 'SFFunctionName' has invalid value.");
        }
        node2 = lrq.aad("SFFunctionObjectName", node);
        String string2 = lrq.aay(node2);
        if (string2 == null || string2.trim().equals("")) {
            throw new aci("Node 'SFFunctionObjectName' has invalid value.");
        }
        SFFunctionConstants$FunctionObjectTypes sFFunctionConstants$FunctionObjectTypes = SFFunctionConstants$FunctionObjectTypes.getFunctionObjectType(string2);
        if (sFFunctionConstants$FunctionObjectTypes == null) {
            throw new aci("FunctionObjectName '" + string2 + "' is invalid.");
        }
        node2 = lrq.aad("SFReactionFunctionName", node);
        int n3 = lyt.aln(node2);
        if (n3 < 0) {
            throw new aci("Node 'SFReactionFunctionName' has invalid value.");
        }
        bvx bvx2 = new bvx();
        bvx2.ObjectType = n;
        bvx2.hig = n2;
        bvx2.nhw = sFFunctionConstants$FunctionObjectTypes;
        bvx2.nhx = n3;
        return bvx2;
    }
}

