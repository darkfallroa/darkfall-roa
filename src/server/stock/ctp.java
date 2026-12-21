// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.List;
import org.w3c.dom.Document;
import org.w3c.dom.Node;
import spenefett.util.SFVector3;

public class ctp {
    hhc bi = new hhc(0, 1);

    public lk fL(String string) {
        if (!(string = string.toLowerCase()).endsWith(".xml")) {
            string = string + ".xml";
        }
        Document document = null;
        try {
            document = jqv.pK("worldbuilder/camera paths/" + string);
        }
        catch (kfc kfc2) {
            return null;
        }
        return this.i(document, string);
    }

    public lk F(jtz jtz2) {
        Document document = null;
        try {
            document = jqv.al(jtz2);
        }
        catch (kfc kfc2) {
            return null;
        }
        return this.i(document, jtz2.getName());
    }

    private lk i(Document document, String string) {
        lk lk2 = null;
        Node node = jqv.f("CameraPath", document);
        if (node == null) {
            assert (false);
            return null;
        }
        hhc hhc2 = jqv.t(document);
        if (hhc2.equals(this.bi)) {
            lk2 = this.b(node, hhc2);
        }
        return lk2;
    }

    private lk b(Node node, hhc hhc2) {
        Object object;
        Object object2;
        lk lk2 = new lk();
        List list = jqv.h("SFPosition", node);
        ArrayList arrayList = kvs.Il(list.size());
        for (Node node2 : list) {
            object2 = node2.getAttributes();
            object = object2.getNamedItem("Index");
            if (object == null) {
                assert (false);
                return lk2;
            }
            int bl2 = Integer.parseInt(object.getNodeValue());
            SFVector3 sFVector3 = jqv.dS(node2);
            arrayList.add(bl2, sFVector3);
        }
        lk2.j(arrayList);
        Object object3 = jqv.f("Duration", node);
        float f2 = jqv.dL((Node)object3);
        lk2.setDuration(f2);
        object3 = jqv.f("RotationStart", node);
        object2 = jqv.dS((Node)object3);
        lk2.l((SFVector3)object2);
        object3 = jqv.f("RotationEnd", node);
        object = jqv.dS((Node)object3);
        lk2.k((SFVector3)object);
        object3 = jqv.f("DoRotation", node);
        boolean bl2 = jqv.dQ((Node)object3);
        lk2.H(bl2);
        return lk2;
    }
}

