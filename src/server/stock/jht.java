// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import java.util.Map;
import org.w3c.dom.Document;
import org.w3c.dom.Node;

public class jht {
    public static final hhc ly = new hhc(0, 1, 0);

    public void pu(String string) {
        if (string == null) {
            throw new cml("FilePath is null.");
        }
        Document document = jqv.pK(string);
        jqv.c(document, ly);
        try {
            Node node = jqv.i("XML", document);
            List list = jqv.h("Emote", node);
            if (list.isEmpty()) {
                return;
            }
            Map map2 = hsj.bwr();
            int n2 = 1;
            for (int i2 = 0; i2 < list.size(); ++i2) {
                try {
                    kgp kgp2 = this.c(n2++, (Node)list.get(i2));
                    if (map2.containsKey(kgp2.gUW)) {
                        throw new iyg("EmoteCommand with commandname '" + kgp2.gUW + "' already exists.");
                    }
                    map2.put(kgp2.fdK, kgp2);
                    continue;
                }
                catch (iyg iyg2) {
                    throw new iyg("Parsing of emotenode " + i2 + " failed.", iyg2);
                }
            }
        }
        catch (iyg iyg3) {
            throw new iyg("Parsing of file '" + string + "' failed.", iyg3);
        }
    }

    private kgp c(int n2, Node node) {
        Node node2 = jqv.i("CommandName", node);
        String string = jqv.k(node2, "Value");
        if (string == null || string.trim().equals("")) {
            throw new fwd("Node 'CommandName' has invalid value.");
        }
        node2 = jqv.i("AnimationStateName", node);
        String string2 = jqv.k(node2, "Value");
        if (string2 == null || string2.trim().equals("")) {
            throw new fwd("Node 'AnimationStateName' has invalid value.");
        }
        int n3 = byg.eL(string2);
        if (n3 <= 0) {
            throw new fwd("AnimationStateName '" + string2 + "' is invalid.");
        }
        return new kgp(n2, string, n3);
    }
}

