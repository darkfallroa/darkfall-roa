// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.List;
import org.w3c.dom.Document;
import org.w3c.dom.Node;

public class glx {
    dkh Ua = dkh.aqz();

    public gal Y(jtz jtz2) {
        gal gal2 = new gal();
        Document document = null;
        try {
            document = jqv.al(jtz2);
        }
        catch (kfc kfc2) {
            dkh.c(5, this.getClass().getName(), "Document Parse Exception: " + kfc2);
        }
        if (document != null) {
            gal2 = new gal();
            this.a(document, gal2);
        } else {
            dkh.c(5, "spenefett.worldbuilder.io.xml.SFScatterConfigParser", "parseScatterConfigurationFile() : Invalid Document! [" + jtz2 + "]");
        }
        return gal2;
    }

    private void a(Document document, gal gal2) {
        Node node = jqv.f("SFScatterConfig", document);
        if (node == null) {
            return;
        }
        String string = "ScatterDescription";
        Node node2 = jqv.f(string, node);
        assert (node2 != null) : "Node [" + string + "] was not found";
        gal2.setDescription(jqv.dJ(node2));
        string = "NumberOfObjects";
        node2 = jqv.f(string, node);
        assert (node2 != null) : "Node [" + string + "] was not found";
        gal2.uY(jqv.dO(node2));
        string = "ScatterImageFilename";
        node2 = jqv.f(string, node);
        assert (node2 != null) : "Node [" + string + "] was not found";
        gal2.ke(jqv.dJ(node2));
        string = "AreaSize";
        node2 = jqv.f(string, node);
        assert (node2 != null) : "Node [" + string + "] was not found";
        gal2.e(jqv.dU(node2));
        string = "ScatterObjectList";
        node2 = jqv.f(string, node);
        assert (node2 != null) : "Node [" + string + "] was not found";
        List list = jqv.h("SFScatterObject", node2);
        ArrayList arrayList = kvs.cgy();
        assert (!list.isEmpty()) : "ScatterObjectList has no SFScatterObject!";
        int n2 = list.size();
        for (int i2 = 0; i2 < n2; ++i2) {
            arrayList.add(this.bD((Node)list.get(i2)));
        }
        gal2.ay(arrayList);
    }

    private cpp bD(Node node) {
        cpp cpp2 = new cpp();
        String string = "MinDistanceToNextObject";
        Node node2 = jqv.f(string, node);
        assert (node2 != null) : "Node [" + string + "] was not found";
        cpp2.dL(jqv.dL(node2));
        string = "WeightingPercent";
        node2 = jqv.f(string, node);
        assert (node2 != null) : "Node [" + string + "] was not found";
        cpp2.me(jqv.dO(node2));
        string = "DescriptionFilename";
        node2 = jqv.f(string, node);
        assert (node2 != null) : "Node [" + string + "] was not found";
        cpp2.fC(jqv.dJ(node2));
        string = "TypeColor";
        node2 = jqv.f(string, node);
        assert (node2 != null) : "Node [" + string + "] was not found";
        cpp2.d(jqv.dV(node2).getColorObject());
        return cpp2;
    }
}

