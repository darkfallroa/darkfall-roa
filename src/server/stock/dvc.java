// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import org.w3c.dom.Document;
import org.w3c.dom.Node;

public class dvc {
    public static final hhc ly = new hhc(0, 1, 0);
    private Map eHx = kvs.cgz();
    private dux eHy = hsj.bvL();
    private dux Xl = hsj.bvK();

    public void hw(String string) {
        if (string == null) {
            throw new cml("FilePath is null.");
        }
        try {
            Document document = jqv.pK(string);
            jqv.c(document, ly);
            Node node = jqv.i("XML", document);
            node = jqv.i("Skill", node);
            big big2 = (big)this.Xl.awh();
            this.eHy.a(null, big2, null);
            this.a(node, big2);
            this.eHx.clear();
        }
        catch (iyg iyg2) {
            throw new iyg("Parsing of file '" + string + "' failed.", iyg2);
        }
    }

    private void a(Node node, big big2) {
        int n2;
        assert (node != null);
        assert (big2 != null);
        List list = jqv.h("Skill", node);
        if (list.isEmpty()) {
            return;
        }
        ArrayList arrayList = kvs.Il(list.size());
        Node node2 = null;
        big big3 = null;
        for (int i2 = 0; i2 < list.size(); ++i2) {
            try {
                node2 = (Node)list.get(i2);
                big3 = this.bf(node2);
            }
            catch (iyg iyg2) {
                throw new iyg("Parsing of node " + i2 + " failed.", iyg2);
            }
            arrayList.add(big3);
            this.eHx.put(big3, node2);
        }
        Collections.sort(arrayList);
        big big4 = null;
        for (n2 = arrayList.size() - 1; n2 >= 0; --n2) {
            big3 = (big)arrayList.get(n2);
            big4 = n2 == arrayList.size() - 1 ? null : (big)arrayList.get(n2 + 1);
            this.eHy.a((fcv)big2, big3, (fcv)big4);
        }
        for (n2 = 0; n2 < arrayList.size(); ++n2) {
            big3 = (big)arrayList.get(n2);
            node2 = (Node)this.eHx.get(big3);
            assert (node2 != null);
            this.a(node2, big3);
        }
    }

    private big bf(Node node) {
        String string = jqv.k(node, "Name");
        if (string == null || string.trim().equals("")) {
            throw new fwd("Attribute 'Name' has invalid value.");
        }
        int n2 = this.Xl.getType(string);
        if (n2 < 0) {
            throw new iyg("SkillName '" + string + "' is invalid.");
        }
        return (big)this.Xl.pi(n2);
    }
}

