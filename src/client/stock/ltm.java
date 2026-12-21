// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.List;
import org.w3c.dom.Document;
import org.w3c.dom.Node;
import spenefett.util.SFVector3;

public class ltm {
    nmk hlo = new nmk(0, 1);

    public nnq bho(String object) {
        if (!((String)(object = ((String)object).toLowerCase())).endsWith(".xml")) {
            object = (String)object + ".xml";
        }
        Document document = null;
        try {
            document = lrq.bfw("worldbuilder/camera paths/" + (String)object);
        }
        catch (acn acn2) {
            return null;
        }
        return this.aah(document, (String)object);
    }

    public nnq aap(lqo lqo2) {
        Document document = null;
        try {
            document = lrq.aan(lqo2);
        }
        catch (acn acn2) {
            return null;
        }
        return this.aah(document, lqo2.getName());
    }

    private nnq aah(Document document, String string) {
        nnq nnq2 = null;
        Node node = lrq.aaa("CameraPath", (Node)document);
        if (node == null) {
            assert (false);
            return null;
        }
        nmk nmk2 = lrq.aab(document);
        if (nmk2.equals(this.hlo)) {
            nnq2 = this.aaa(node, nmk2);
        }
        return nnq2;
    }

    private nnq aaa(Node node, nmk nmk2) {
        Object object;
        Object object2;
        nnq nnq2 = new nnq();
        List list = lrq.aac("SFPosition", node);
        ArrayList arrayList = ner.dwb(list.size());
        for (Node node2 : list) {
            object2 = node2.getAttributes();
            object = object2.getNamedItem("Index");
            if (object == null) {
                assert (false);
                return nnq2;
            }
            int bl = Integer.parseInt(object.getNodeValue());
            SFVector3 sFVector3 = lrq.abh(node2);
            arrayList.add(bl, sFVector3);
        }
        nnq2.aad(arrayList);
        Object object3 = lrq.aaa("Duration", node);
        float f = lrq.aba((Node)object3);
        nnq2.setDuration(f);
        object3 = lrq.aaa("RotationStart", node);
        object2 = lrq.abh((Node)object3);
        nnq2.aki((SFVector3)object2);
        object3 = lrq.aaa("RotationEnd", node);
        object = lrq.abh((Node)object3);
        nnq2.akh((SFVector3)object);
        object3 = lrq.aaa("DoRotation", node);
        boolean bl = lrq.abf((Node)object3);
        nnq2.bqb(bl);
        return nnq2;
    }
}

