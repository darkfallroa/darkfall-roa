// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import java.util.Map;
import org.w3c.dom.Document;
import org.w3c.dom.Node;
import spenefett.gamelogic.framework.object.meshobject.SFMeshObjectConstants$MeshTypes;
import spenefett.gamelogic.framework.object.meshobject.client.SFAnimatedMeshObjectClient;

public class lvo {
    private final nmk bigp = new nmk(0, 1);
    private final lvm bigq = new lvm();
    private final lvn bigr = new lvn();
    private final lvp bigs = new lvp();
    private final lvk bigt = new lvk();
    private final lvl bigu = new lvl();
    private boolean bigv = true;
    private static int ainp = 0;

    public lvo(boolean bl) {
        this.bigv = bl;
    }

    public String bjh(String string) {
        Document document = null;
        try {
            document = lrq.bfw("xml-files/object/animation/" + string);
        }
        catch (acn acn2) {
            nhv.aad("SFAnimationTemplateParser", acn2);
            return null;
        }
        ++ainp;
        Object var3_4 = null;
        Node node = lrq.aaa("SFAnimationTemplate", (Node)document);
        if (node == null) {
            nhv.aav(5, "SFAnimationTemplateParser", "getStateFileName() Invalid file. Node [SFAnimationTemplate] not found!");
            return null;
        }
        nmk nmk2 = lrq.aab(document);
        if (!nmk2.equals(this.bigp)) {
            nhv.aav(5, "SFAnimationTemplateParser", "getStateFileName() Cannot Load. Wrong Version: " + String.valueOf(nmk2));
            return null;
        }
        String string2 = "SFAnimationStateTemplateReference";
        Node node2 = lrq.aaa(string2, node);
        if (node2 == null) {
            nhv.aav(5, "SFAnimationTemplateParser", "getStateFileName() Could not find node [" + string2 + "]!");
            return null;
        }
        return lrq.aay(node2);
    }

    public cjb aad(String string, SFMeshObjectConstants$MeshTypes sFMeshObjectConstants$MeshTypes) {
        Document document = null;
        try {
            document = lrq.bfw("xml-files/object/animation/" + string);
        }
        catch (acn acn2) {
            nhv.aad("SFAnimationTemplateParser", acn2);
            return null;
        }
        ++ainp;
        return this.aaa(document, lqq.bfc(string), sFMeshObjectConstants$MeshTypes);
    }

    private cjb aaa(Document document, String string, SFMeshObjectConstants$MeshTypes sFMeshObjectConstants$MeshTypes) {
        cjb cjb2 = null;
        Node node = lrq.aaa("SFAnimationTemplate", (Node)document);
        if (node != null) {
            nmk nmk2 = lrq.aab(document);
            if (!nmk2.equals(this.bigp)) {
                nhv.aav(5, "SFAnimationTemplateParser", "traverseDocument() Cannot Load. Wrong Version: " + String.valueOf(nmk2));
                return null;
            }
            if (this.bigv) {
                cjt cjt2 = (cjt)cjx.aad(sFMeshObjectConstants$MeshTypes);
                this.aaa(node, cjt2);
                cjt2.amq(lqq.bfe(string));
                cjb2 = cjt2;
            } else {
                SFAnimatedMeshObjectClient sFAnimatedMeshObjectClient = (SFAnimatedMeshObjectClient)cjo.aac(sFMeshObjectConstants$MeshTypes);
                this.aaa(node, sFAnimatedMeshObjectClient, string);
                sFAnimatedMeshObjectClient.amq(lqq.bfe(string));
                cjb2 = sFAnimatedMeshObjectClient;
            }
        } else {
            nhv.aav(5, "SFAnimationTemplateParser", "traverseDocument() '" + string + "' is invalid.");
        }
        return cjb2;
    }

    private void aaa(Node node, SFAnimatedMeshObjectClient sFAnimatedMeshObjectClient, String string) {
        String string2 = null;
        Node node2 = null;
        String string3 = null;
        string3 = "SFWorldMeshObject";
        node2 = lrq.aaa(string3, node);
        if (node2 != null) {
            string2 = lrq.aay(node2);
            sFAnimatedMeshObjectClient.amr(string2);
        } else {
            nhv.aav(5, "SFAnimationTemplateParser", "getClientAnimationData() Could not find node [" + string3 + "]!");
        }
        string3 = "SFAnimationTransitionTemplateReference";
        node2 = lrq.aaa(string3, node);
        if (node2 != null) {
            string2 = lrq.aay(node2);
            sFAnimatedMeshObjectClient.aaa(this.bigs.bji(string2));
        } else {
            nhv.aav(5, "SFAnimationTemplateParser", "getClientAnimationData() Could not find node [" + string3 + "]!");
        }
        string3 = "SFAnimationPartTemplateReference";
        node2 = lrq.aaa(string3, node);
        if (node2 != null) {
            string2 = lrq.aay(node2);
            if (string2 != null && !string2.equals("")) {
                sFAnimatedMeshObjectClient.aaa(this.bigq.bjf(string2));
            }
        } else {
            nhv.aav(5, "SFAnimationTemplateParser", "getClientAnimationData() Could not find node [" + string3 + "]!");
        }
        if (sFAnimatedMeshObjectClient.gbq() != null) {
            string3 = "SFAnimationAACTemplateReference";
            node2 = lrq.aaa(string3, node);
            if (node2 == null) {
                sFAnimatedMeshObjectClient.gbr();
            } else {
                lvj.aaa(lrq.aay(node2), sFAnimatedMeshObjectClient.gbq().smy(), sFAnimatedMeshObjectClient.gbq().smz());
            }
        }
        if ((node2 = lrq.aaa(string3 = "SFAnimationStateTemplateReference", node)) != null) {
            string2 = lrq.aay(node2);
            this.bigr.aet(string);
            sFAnimatedMeshObjectClient.aaa(this.bigr.bjg(string2));
        } else {
            nhv.aav(5, "SFAnimationTemplateParser", "getClientAnimationData() Could not find node [" + string3 + "]!");
        }
        string3 = "SFAnimationDistanceTimerTemplateReference";
        node2 = lrq.aaa(string3, node);
        if (node2 != null && (string2 = lrq.aay(node2)) != null && !string2.equals("")) {
            sFAnimatedMeshObjectClient.aaa(this.bigt.bje(string2));
        }
        if ((node2 = lrq.aaa(string3 = "SFAnimationEffectReference", node)) != null && (string2 = lrq.aay(node2)) != null && !string2.equals("")) {
            Map map2 = this.bigu.bhp(string2);
            for (Map.Entry entry : map2.entrySet()) {
                String string4 = (String)entry.getKey();
                List list = (List)entry.getValue();
                if (list.isEmpty()) continue;
                int n = nnk.bts(string4);
                assert (n > 0) : "Invalid State: " + string4;
                nni nni2 = sFAnimatedMeshObjectClient.gcj();
                nnh nnh2 = nni2.dzd(n);
                assert (nnh2 != null) : "State " + string4 + " is invalid!";
                List list2 = nnh2.sos();
                if (list2 != null) {
                    list2.addAll(list);
                    continue;
                }
                nnh2.afm(list);
            }
        }
    }

    private void aaa(Node node, cjt cjt2) {
        String string = "SFWorldMeshObject";
        Node node2 = lrq.aaa(string, node);
        if (node2 != null) {
            String string2 = lrq.aay(node2);
            cjt2.amr(string2);
        } else {
            nhv.aav(5, "SFAnimationTemplateParser", "getServerAnimationData() Could not find node [" + string + "]!");
        }
    }
}

