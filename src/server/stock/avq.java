// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import java.util.Map;
import org.w3c.dom.Document;
import org.w3c.dom.Node;
import spenefett.gamelogic.framework.object.meshobject.SFMeshObjectConstants$MeshTypes;

public class avq {
    private final hhc bi = new hhc(0, 1);
    private final dse blc = new dse();
    private final cqs bld = new cqs();
    private final iip ble = new iip();
    private final eda blf = new eda();
    private final ebw blg = new ebw();
    private boolean blh = true;
    private static int bli = 0;

    public avq(boolean bl2) {
        this.blh = bl2;
    }

    public String cP(String string) {
        Document document = null;
        try {
            document = jqv.pK("xml-files/object/animation/" + string);
        }
        catch (kfc kfc2) {
            dkh.log("SFAnimationTemplateParser", kfc2);
            return null;
        }
        ++bli;
        Object var3_4 = null;
        Node node = jqv.f("SFAnimationTemplate", document);
        if (node == null) {
            dkh.c(5, "SFAnimationTemplateParser", "getStateFileName() Invalid file. Node [SFAnimationTemplate] not found!");
            return null;
        }
        hhc hhc2 = jqv.t(document);
        if (!hhc2.equals(this.bi)) {
            dkh.c(5, "SFAnimationTemplateParser", "getStateFileName() Cannot Load. Wrong Version: " + hhc2);
            return null;
        }
        String string2 = "SFAnimationStateTemplateReference";
        Node node2 = jqv.f(string2, node);
        if (node2 == null) {
            dkh.c(5, "SFAnimationTemplateParser", "getStateFileName() Could not find node [" + string2 + "]!");
            return null;
        }
        return jqv.dJ(node2);
    }

    public fr a(String string, SFMeshObjectConstants$MeshTypes sFMeshObjectConstants$MeshTypes) {
        Document document = null;
        try {
            document = jqv.pK("xml-files/object/animation/" + string);
        }
        catch (kfc kfc2) {
            dkh.log("SFAnimationTemplateParser", kfc2);
            return null;
        }
        ++bli;
        return this.a(document, kqo.qK(string), sFMeshObjectConstants$MeshTypes);
    }

    private fr a(Document document, String string, SFMeshObjectConstants$MeshTypes sFMeshObjectConstants$MeshTypes) {
        fr fr2 = null;
        Node node = jqv.f("SFAnimationTemplate", document);
        if (node != null) {
            hhc hhc2 = jqv.t(document);
            if (!hhc2.equals(this.bi)) {
                dkh.c(5, "SFAnimationTemplateParser", "traverseDocument() Cannot Load. Wrong Version: " + hhc2);
                return null;
            }
            if (this.blh) {
                biw biw2 = (biw)jqf.a(sFMeshObjectConstants$MeshTypes);
                this.a(node, biw2);
                biw2.B(kqo.qM(string));
                fr2 = biw2;
            } else {
                igg igg2 = (igg)pj.a(sFMeshObjectConstants$MeshTypes);
                this.a(node, igg2, string);
                igg2.B(kqo.qM(string));
                fr2 = igg2;
            }
        } else {
            dkh.c(5, "SFAnimationTemplateParser", "traverseDocument() '" + string + "' is invalid.");
        }
        return fr2;
    }

    private void a(Node node, igg igg2, String string) {
        String string2 = null;
        Node node2 = null;
        String string3 = null;
        string3 = "SFWorldMeshObject";
        node2 = jqv.f(string3, node);
        if (node2 != null) {
            string2 = jqv.dJ(node2);
            igg2.setFileName(string2);
        } else {
            dkh.c(5, "SFAnimationTemplateParser", "getClientAnimationData() Could not find node [" + string3 + "]!");
        }
        string3 = "SFAnimationTransitionTemplateReference";
        node2 = jqv.f(string3, node);
        if (node2 != null) {
            string2 = jqv.dJ(node2);
            igg2.a(this.ble.nF(string2));
        } else {
            dkh.c(5, "SFAnimationTemplateParser", "getClientAnimationData() Could not find node [" + string3 + "]!");
        }
        string3 = "SFAnimationPartTemplateReference";
        node2 = jqv.f(string3, node);
        if (node2 != null) {
            string2 = jqv.dJ(node2);
            if (string2 != null && !string2.equals("")) {
                igg2.a(this.blc.gR(string2));
            }
        } else {
            dkh.c(5, "SFAnimationTemplateParser", "getClientAnimationData() Could not find node [" + string3 + "]!");
        }
        if (igg2.bDL() != null) {
            string3 = "SFAnimationAACTemplateReference";
            node2 = jqv.f(string3, node);
            if (node2 == null) {
                igg2.bDM();
            } else {
                bhx.a(jqv.dJ(node2), igg2.bDL().ark(), igg2.bDL().arl());
            }
        }
        if ((node2 = jqv.f(string3 = "SFAnimationStateTemplateReference", node)) != null) {
            string2 = jqv.dJ(node2);
            this.bld.B(string);
            igg2.d(this.bld.fD(string2));
        } else {
            dkh.c(5, "SFAnimationTemplateParser", "getClientAnimationData() Could not find node [" + string3 + "]!");
        }
        string3 = "SFAnimationDistanceTimerTemplateReference";
        node2 = jqv.f(string3, node);
        if (node2 != null && (string2 = jqv.dJ(node2)) != null && !string2.equals("")) {
            igg2.c(this.blf.hS(string2));
        }
        if ((node2 = jqv.f(string3 = "SFAnimationEffectReference", node)) != null && (string2 = jqv.dJ(node2)) != null && !string2.equals("")) {
            Map map2 = this.blg.fF(string2);
            for (Map.Entry entry : map2.entrySet()) {
                String string4 = (String)entry.getKey();
                List list = (List)entry.getValue();
                if (list.isEmpty()) continue;
                int n2 = byg.eK(string4);
                assert (n2 > 0) : "Invalid State: " + string4;
                jny jny2 = igg2.bEa();
                hb hb2 = jny2.FF(n2);
                assert (hb2 != null) : "State " + string4 + " is invalid!";
                List list2 = hb2.ft();
                if (list2 != null) {
                    list2.addAll(list);
                    continue;
                }
                hb2.f(list);
            }
        }
    }

    private void a(Node node, biw biw2) {
        String string = "SFWorldMeshObject";
        Node node2 = jqv.f(string, node);
        if (node2 != null) {
            String string2 = jqv.dJ(node2);
            biw2.setFileName(string2);
        } else {
            dkh.c(5, "SFAnimationTemplateParser", "getServerAnimationData() Could not find node [" + string + "]!");
        }
    }
}

