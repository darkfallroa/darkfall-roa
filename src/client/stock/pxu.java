// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.List;
import org.w3c.dom.Document;
import org.w3c.dom.Node;

public class pxu {
    nhv ajf = nhv.sgx();

    public ojt act(lqo lqo2) {
        ojt ojt2 = new ojt();
        Document document = null;
        try {
            document = lrq.aan(lqo2);
        }
        catch (acn acn2) {
            nhv.aav(5, this.getClass().getName(), "Document Parse Exception: " + String.valueOf(acn2));
        }
        if (document != null) {
            ojt2 = new ojt();
            this.aaa(document, ojt2);
        } else {
            nhv.aav(5, "spenefett.worldbuilder.io.xml.SFScatterConfigParser", "parseScatterConfigurationFile() : Invalid Document! [" + String.valueOf(lqo2) + "]");
        }
        return ojt2;
    }

    private void aaa(Document document, ojt ojt2) {
        Node node = lrq.aaa("SFScatterConfig", (Node)document);
        if (node == null) {
            return;
        }
        String string = "ScatterDescription";
        Node node2 = lrq.aaa(string, node);
        assert (node2 != null) : "Node [" + string + "] was not found";
        ojt2.abg(lrq.aay(node2));
        string = "NumberOfObjects";
        node2 = lrq.aaa(string, node);
        assert (node2 != null) : "Node [" + string + "] was not found";
        ojt2.eco(lrq.abd(node2));
        string = "ScatterImageFilename";
        node2 = lrq.aaa(string, node);
        assert (node2 != null) : "Node [" + string + "] was not found";
        ojt2.bwd(lrq.aay(node2));
        string = "AreaSize";
        node2 = lrq.aaa(string, node);
        assert (node2 != null) : "Node [" + string + "] was not found";
        ojt2.aam(lrq.abj(node2));
        string = "ScatterObjectList";
        node2 = lrq.aaa(string, node);
        assert (node2 != null) : "Node [" + string + "] was not found";
        List list = lrq.aac("SFScatterObject", node2);
        ArrayList arrayList = ner.rzj();
        assert (!list.isEmpty()) : "ScatterObjectList has no SFScatterObject!";
        int n = list.size();
        for (int i = 0; i < n; ++i) {
            arrayList.add(this.amv((Node)list.get(i)));
        }
        ojt2.agg(arrayList);
    }

    private oju amv(Node node) {
        oju oju2 = new oju();
        String string = "MinDistanceToNextObject";
        Node node2 = lrq.aaa(string, node);
        assert (node2 != null) : "Node [" + string + "] was not found";
        oju2.baf(lrq.aba(node2));
        string = "WeightingPercent";
        node2 = lrq.aaa(string, node);
        assert (node2 != null) : "Node [" + string + "] was not found";
        oju2.ecp(lrq.abd(node2));
        string = "DescriptionFilename";
        node2 = lrq.aaa(string, node);
        assert (node2 != null) : "Node [" + string + "] was not found";
        oju2.bwe(lrq.aay(node2));
        string = "TypeColor";
        node2 = lrq.aaa(string, node);
        assert (node2 != null) : "Node [" + string + "] was not found";
        oju2.aac(lrq.abk(node2).getColorObject());
        return oju2;
    }
}

