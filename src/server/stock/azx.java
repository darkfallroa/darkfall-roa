// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import org.w3c.dom.Document;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;
import spenefett.gamelogic.framework.object.functionobject.SFFunctionConstants$FunctionObjectTypes;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public class azx {
    private static azx brZ = new azx();
    private boolean bsa = false;
    private List bsb = kvs.Il(20);

    private azx() {
    }

    public static azx Hp() {
        return brZ;
    }

    public boolean Hq() {
        return this.bsa;
    }

    public List Hr() {
        return this.bsb;
    }

    public void do(String string) {
        try {
            Document document = jqv.pK(string);
            jqv.c(document, new hhc(0, 3, 0));
            NodeList nodeList = document.getElementsByTagName("SFMapping");
            if (nodeList.getLength() == 0) {
                throw new ely("Node SFMapping was not found.");
            }
            Node node = null;
            for (int i2 = 0; i2 < nodeList.getLength(); ++i2) {
                node = nodeList.item(i2);
                csb csb2 = this.A(node);
                this.bsb.add(csb2);
            }
        }
        catch (iyg iyg2) {
            throw new iyg("Parsing of file '" + string + "' failed.", iyg2);
        }
        this.bsa = true;
    }

    private csb A(Node node) {
        assert (node != null) : "MappingNode is null!";
        Node node2 = jqv.i("SFObjectName", node);
        String string = jqv.dJ(node2);
        if (string == null || string.trim().equals("")) {
            throw new fwd("Node 'SFObjectName' has invalid value.");
        }
        int n2 = kiv.aB(string);
        if (n2 <= 0) {
            throw new fwd("ObjectName '" + string + "' is invalid.");
        }
        node2 = jqv.i("SFFunctionName", node);
        int n3 = gwn.bK(node2);
        if (n3 <= 0) {
            throw new fwd("Node 'SFFunctionName' has invalid value.");
        }
        node2 = jqv.i("SFFunctionObjectName", node);
        String string2 = jqv.dJ(node2);
        if (string2 == null || string2.trim().equals("")) {
            throw new fwd("Node 'SFFunctionObjectName' has invalid value.");
        }
        SFFunctionConstants$FunctionObjectTypes sFFunctionConstants$FunctionObjectTypes = SFFunctionConstants$FunctionObjectTypes.getFunctionObjectType(string2);
        if (sFFunctionConstants$FunctionObjectTypes == null) {
            throw new fwd("FunctionObjectName '" + string2 + "' is invalid.");
        }
        node2 = jqv.i("SFReactionFunctionName", node);
        int n4 = gwn.bK(node2);
        if (n4 < 0) {
            throw new fwd("Node 'SFReactionFunctionName' has invalid value.");
        }
        csb csb2 = new csb();
        csb2.ObjectType = n2;
        csb2.bt = n3;
        csb2.dYu = sFFunctionConstants$FunctionObjectTypes;
        csb2.dYv = n4;
        return csb2;
    }
}

