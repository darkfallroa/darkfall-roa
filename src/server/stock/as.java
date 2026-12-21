// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import org.w3c.dom.Document;
import org.w3c.dom.NamedNodeMap;
import org.w3c.dom.Node;
import spenefett.util.SFVector3;

public class as {
    private hhc bi = new hhc(0, 1);
    private final String bj = "Could not parse Node = ";

    public void R() {
        String string = "xml-files/zones/" + hip.idY;
        Document document = null;
        Map map2 = null;
        try {
            document = jqv.pK(string);
        }
        catch (kfc kfc2) {
            // empty catch block
        }
        try {
            map2 = this.a(document, kqo.qK(string));
        }
        catch (arb arb2) {
            throw new kfc("Error Parsing SFFile [" + string + "]", arb2);
        }
        krb.iYS.clear();
        krb.iYS.putAll(map2);
    }

    private Map a(Document document, String string) {
        Map map2 = kvs.cgz();
        Node node = jqv.f("SFZoneFile", document);
        if (node == null) {
            assert (false);
            throw new arb("Could noe parse file [" + string + "]. Rootnode is invalid");
        }
        hhc hhc2 = jqv.t(document);
        if (!hhc2.equals(this.bi)) {
            assert (false);
            throw new arb("Could noe parse file [" + string + "]. Vrong Version [" + hhc2 + "]. Supported Version = " + this.bi);
        }
        String string2 = "ZoneList";
        Node node22 = jqv.f(string2, node);
        if (node22 == null) {
            assert (false);
            throw new arb("Could noe parse [" + string2 + "] Node");
        }
        string2 = "Zone";
        List list = jqv.h(string2, node22);
        if (list == null) {
            assert (false);
            throw new arb("Could noe parse [" + string2 + "] Node");
        }
        fzs fzs2 = null;
        for (Node node22 : list) {
            if (node22 != null) {
                fzs2 = this.a(node22);
            }
            if (fzs2 == null) continue;
            map2.put(fzs2.aZM(), fzs2);
        }
        return map2;
    }

    private fzs a(Node node) {
        fzs fzs2 = new fzs();
        fzs2.kd(jqv.k(node, "Name"));
        String string = "LevelList";
        Node node2 = jqv.f(string, node);
        if (node2 == null) {
            assert (false);
            throw new arb("Could noe parse [" + string + "] Node");
        }
        string = "Level";
        List list = jqv.h(string, node2);
        ArrayList arrayList = kvs.cgy();
        for (Node node3 : list) {
            NamedNodeMap namedNodeMap = node3.getAttributes();
            Node node4 = namedNodeMap.getNamedItem("Filename");
            String string2 = node4.getNodeValue();
            node4 = namedNodeMap.getNamedItem("LevelID");
            int n2 = -1;
            if (node4 != null) {
                n2 = Integer.parseInt(node4.getNodeValue());
            }
            SFVector3 sFVector3 = new SFVector3();
            SFVector3 sFVector32 = new SFVector3();
            node4 = namedNodeMap.getNamedItem("MinBBoxX");
            if (node4 != null) {
                sFVector3.x = Float.parseFloat(node4.getNodeValue());
            }
            if ((node4 = namedNodeMap.getNamedItem("MinBBoxY")) != null) {
                sFVector3.y = Float.parseFloat(node4.getNodeValue());
            }
            if ((node4 = namedNodeMap.getNamedItem("MinBBoxZ")) != null) {
                sFVector3.z = Float.parseFloat(node4.getNodeValue());
            }
            if ((node4 = namedNodeMap.getNamedItem("MaxBBoxX")) != null) {
                sFVector32.x = Float.parseFloat(node4.getNodeValue());
            }
            if ((node4 = namedNodeMap.getNamedItem("MaxBBoxY")) != null) {
                sFVector32.y = Float.parseFloat(node4.getNodeValue());
            }
            if ((node4 = namedNodeMap.getNamedItem("MaxBBoxZ")) != null) {
                sFVector32.z = Float.parseFloat(node4.getNodeValue());
            }
            kic kic2 = new kic(string2, n2);
            if (!sFVector32.isAbsoluteZero() && !sFVector3.isAbsoluteZero()) {
                jra jra2 = new jra();
                jra2.jOm = sFVector3.x;
                jra2.jOn = sFVector3.y;
                jra2.jOo = sFVector3.z;
                jra2.jOp = sFVector32.x;
                jra2.jOq = sFVector32.y;
                jra2.jOr = sFVector32.z;
                kic2.a(jra2);
            } else assert (false);
            arrayList.add(kic2);
        }
        fzs2.ax(arrayList);
        return fzs2;
    }
}

