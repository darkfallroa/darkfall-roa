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
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFListItemTree;

public class lsw {
    public static final nmk bhtf = new nmk(0, 1, 0);
    private Map bhsc = ner.rzk();
    private SFListItemTree bhtg = SFGamelogicInfo.sca();
    private SFListItemTree kps = SFGamelogicInfo.sbz();

    public void bha(String string) {
        if (string == null) {
            throw new ach("FilePath is null.");
        }
        try {
            Document document = lrq.bfw(string);
            lrq.aaa(document, bhtf);
            Node node = lrq.aad("XML", document);
            node = lrq.aad("Skill", node);
            njq njq2 = (njq)this.kps.sgl();
            this.bhtg.aaa(null, njq2, null);
            this.aaa(node, njq2);
            this.bhsc.clear();
        }
        catch (acf acf2) {
            throw new acf("Parsing of file '" + string + "' failed.", acf2);
        }
    }

    private void aaa(Node node, njq njq2) {
        int n;
        assert (node != null);
        assert (njq2 != null);
        List list = lrq.aac("Skill", node);
        if (list.isEmpty()) {
            return;
        }
        ArrayList arrayList = ner.dwb(list.size());
        Node node2 = null;
        njq njq3 = null;
        for (int i = 0; i < list.size(); ++i) {
            try {
                node2 = (Node)list.get(i);
                njq3 = this.acu(node2);
            }
            catch (acf acf2) {
                throw new acf("Parsing of node " + i + " failed.", acf2);
            }
            arrayList.add(njq3);
            this.bhsc.put(njq3, node2);
        }
        Collections.sort(arrayList);
        njq njq4 = null;
        for (n = arrayList.size() - 1; n >= 0; --n) {
            njq3 = (njq)arrayList.get(n);
            njq4 = n == arrayList.size() - 1 ? null : (njq)arrayList.get(n + 1);
            this.bhtg.aaa((ngx)njq2, njq3, (ngx)njq4);
        }
        for (n = 0; n < arrayList.size(); ++n) {
            njq3 = (njq)arrayList.get(n);
            node2 = (Node)this.bhsc.get(njq3);
            assert (node2 != null);
            this.aaa(node2, njq3);
        }
    }

    private njq acu(Node node) {
        String string = lrq.aag(node, "Name");
        if (string == null || string.trim().equals("")) {
            throw new aci("Attribute 'Name' has invalid value.");
        }
        int n = this.kps.arm(string);
        if (n < 0) {
            throw new acf("SkillName '" + string + "' is invalid.");
        }
        return (njq)this.kps.dxj(n);
    }
}

