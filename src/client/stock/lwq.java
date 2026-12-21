// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import java.util.Map;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import spenefett.gamelogic.framework.object.meshobject.client.SFAnimatedMeshObjectClient;
import spenefett.util.SFDarkfallConfig;

public class lwq {
    private final String biiw = SFDarkfallConfig.bprh + "xml-files/object/animation/";
    private nmk abms = new nmk(0, 1);
    private lwk bihc = new lwk();
    private lrs bhqy = new lrs();
    private final String biix = "DefaultName";
    private final String biiy = "partfile_default.xml";
    private final String biiz = "statefile_default.xml";
    private final String bija = "transitionfile_default.xml";
    private final String bijb = "xml/animations/".substring("xml/".length());

    public void aaa(SFAnimatedMeshObjectClient sFAnimatedMeshObjectClient, lqo lqo2, boolean bl) {
        if (sFAnimatedMeshObjectClient != null) {
            Object object;
            Object object2;
            Object object3;
            Document document = this.bihc.qnj();
            Element element = this.bihc.aaa(document, "SFAnimationTemplate", this.abms);
            Element element2 = null;
            document.appendChild(element);
            element2 = this.bhqy.aaa(document, sFAnimatedMeshObjectClient.getObjectDescriptionFilename(), "SFWorldMeshObject");
            element.appendChild(element2);
            element2 = this.bhqy.aaa(document, sFAnimatedMeshObjectClient.gci().spz(), "SFAnimationTransitionTemplateReference");
            element.appendChild(element2);
            element2 = sFAnimatedMeshObjectClient.gcr() != null ? this.bhqy.aaa(document, sFAnimatedMeshObjectClient.gcr().lfj(), "SFAnimationPartTemplateReference") : this.bhqy.aaa(document, "", "SFAnimationPartTemplateReference");
            element.appendChild(element2);
            element2 = this.bhqy.aaa(document, sFAnimatedMeshObjectClient.gcj().lfj(), "SFAnimationStateTemplateReference");
            element.appendChild(element2);
            if (sFAnimatedMeshObjectClient.gcq() != null) {
                element2 = this.bhqy.aaa(document, sFAnimatedMeshObjectClient.gcq().lfj(), "SFAnimationDistanceTimerTemplateReference");
                element.appendChild(element2);
            }
            Object object4 = ner.rzk();
            Object object5 = sFAnimatedMeshObjectClient.gcj().sow();
            Object object6 = object5.iterator();
            while (object6.hasNext()) {
                object3 = (nnh)object6.next();
                object2 = ((nnh)object3).sos();
                if (object2 == null || object2.isEmpty()) continue;
                object = nnk.dzk(((nnh)object3).soi());
                object4.put(object, object2);
            }
            if (!object4.isEmpty()) {
                object6 = lqq.bfj(lqo2.getName()) + "_effects.xml";
                element2 = this.bhqy.aaa(document, (String)object6, "SFAnimationEffectReference");
                element.appendChild(element2);
            }
            object4 = null;
            if (lqo2 == null) {
                object4 = this.biiw + sFAnimatedMeshObjectClient.gar();
                lqo2 = new lqo((String)object4);
            }
            lrr.aaa(document, lqo2);
            if (bl) {
                if (sFAnimatedMeshObjectClient.gci().spz() != null) {
                    object5 = new lwi();
                    ((lwi)object5).aab(sFAnimatedMeshObjectClient.gci());
                }
                if (sFAnimatedMeshObjectClient.gcr() != null) {
                    object5 = new lwo();
                    ((lwo)object5).aab(sFAnimatedMeshObjectClient.gcr());
                }
                if (sFAnimatedMeshObjectClient.gcj().lfj() != null) {
                    object5 = new lwp();
                    ((lwp)object5).aab(sFAnimatedMeshObjectClient.gcj());
                }
                if (sFAnimatedMeshObjectClient.gcq() != null && sFAnimatedMeshObjectClient.gcq().lfj() != null) {
                    object5 = new lwm();
                    ((lwm)object5).aab(sFAnimatedMeshObjectClient.gcq());
                }
                if (sFAnimatedMeshObjectClient.gcq() != null && sFAnimatedMeshObjectClient.gcq().lfj() != null) {
                    object5 = new lwm();
                    ((lwm)object5).aab(sFAnimatedMeshObjectClient.gcq());
                }
                object5 = new lwn();
                object6 = ner.rzk();
                object3 = sFAnimatedMeshObjectClient.gcj().sow();
                object2 = object3.iterator();
                while (object2.hasNext()) {
                    object = (nnh)object2.next();
                    List list = ((nnh)object).sos();
                    if (list == null || list.isEmpty()) continue;
                    String string = nnk.dzk(((nnh)object).soi());
                    object6.put(string, list);
                }
                object2 = lqq.bfj(lqo2.getName()) + "_effects.xml";
                if (!object6.isEmpty()) {
                    ((lwn)object5).aaf((Map)object6, (String)object2);
                }
            }
        }
    }

    public void ach(String string, String string2) {
        if (string2 == null) {
            string2 = "partfile_default.xml";
        }
        Document document = this.bihc.qnj();
        Element element = this.bihc.aaa(document, "SFAnimationTemplate", this.abms);
        Element element2 = null;
        document.appendChild(element);
        element2 = this.bhqy.aaa(document, "DefaultName", "Name");
        element.appendChild(element2);
        element2 = this.bhqy.aaa(document, this.bijb + string, "SFWorldMeshObject");
        element.appendChild(element2);
        element2 = this.bhqy.aaa(document, "transitionfile_default.xml", "SFAnimationTransitionTemplateReference");
        element.appendChild(element2);
        element2 = this.bhqy.aaa(document, string2, "SFAnimationPartTemplateReference");
        element.appendChild(element2);
        element2 = this.bhqy.aaa(document, "statefile_default.xml", "SFAnimationStateTemplateReference");
        element.appendChild(element2);
        element2 = this.bhqy.aaa(document, "statefile_default.xml", "SFAnimationStateTemplateReference");
        element.appendChild(element2);
        lqo lqo2 = new lqo(this.biiw + string);
        lrr.aaa(document, lqo2);
    }
}

