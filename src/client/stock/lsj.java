// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import java.util.Map;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import spenefett.util.SFGamelogicInfo;

public class lsj {
    public static final nmk bhrr = new nmk(0, 1, 0);

    public void bgj(String string) {
        if (string == null) {
            throw new ach("FilePath is null.");
        }
        Document document = lrq.bfw(string);
        lrq.aaa(document, bhrr);
        try {
            Node node = lrq.aad("XML", document);
            List list = lrq.aac("Emote", node);
            if (list.isEmpty()) {
                return;
            }
            Map map2 = SFGamelogicInfo.sdf();
            int n = 1;
            for (int i = 0; i < list.size(); ++i) {
                try {
                    nfm nfm2 = this.aaa(n++, (Node)list.get(i));
                    for (Object v : map2.values()) {
                        nfm nfm3 = (nfm)v;
                        if (nfm3.bsyt.equalsIgnoreCase(nfm2.bsyt)) {
                            throw new acf("Duplicate emote command: " + nfm2.bsyt);
                        }
                        if (nfm3.bsyu != nfm2.bsyu || nfm3.clld.equals(nfm2.clld)) continue;
                        throw new acf("Emote animation has conflicting unlock requirements: " + nfm2.bsyt);
                    }
                    map2.put(nfm2.bsys, nfm2);
                    continue;
                }
                catch (acf acf2) {
                    throw new acf("Parsing of emotenode " + i + " failed.", acf2);
                }
            }
        }
        catch (acf acf3) {
            throw new acf("Parsing of file '" + string + "' failed.", acf3);
        }
    }

    private nfm aaa(int n, Node node) {
        Node node2 = lrq.aad("CommandName", node);
        String string = lrq.aag(node2, "Value");
        if (string == null || string.trim().equals("")) {
            throw new aci("Node 'CommandName' has invalid value.");
        }
        node2 = lrq.aad("AnimationStateName", node);
        String string2 = lrq.aag(node2, "Value");
        if (string2 == null || string2.trim().equals("")) {
            throw new aci("Node 'AnimationStateName' has invalid value.");
        }
        int n2 = nnk.btt(string2);
        if (n2 <= 0) {
            throw new aci("AnimationStateName '" + string2 + "' is invalid.");
        }
        Element element = (Element)node;
        String string3 = element.getAttribute("RequiredCosmetic");
        if (element.hasAttribute("RequiredCosmetic") && !string3.matches("[A-Za-z0-9_ -]{1,50}")) {
            throw new aci("Invalid emote cosmetic name.");
        }
        if (string3.length() > 0 && rcs.esu(n2)) {
            throw new aci("Ambient idle animations cannot require a cosmetic unlock.");
        }
        return new nfm(n, string, n2, string3);
    }
}

