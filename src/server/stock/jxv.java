// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import java.util.Map;
import org.w3c.dom.Document;
import org.w3c.dom.Element;

public class jxv {
    private final String aca = hip.igT + "xml-files/object/animation/";
    private hhc bA = new hhc(0, 1);
    private krm aD = new krm();
    private cuj bB = new cuj();
    private final String jUb = "DefaultName";
    private final String jUc = "partfile_default.xml";
    private final String jUd = "statefile_default.xml";
    private final String jUe = "transitionfile_default.xml";
    private final String jUf = "xml/animations/".substring("xml/".length());

    public void a(igg igg2, jtz jtz2, boolean bl2) {
        if (igg2 != null) {
            Object object;
            Object object2;
            Object object3;
            Document document = this.aD.ajB();
            Element element = this.aD.a(document, "SFAnimationTemplate", this.bA);
            Element element2 = null;
            document.appendChild(element);
            element2 = this.bB.a(document, igg2.getObjectDescriptionFilename(), "SFWorldMeshObject");
            element.appendChild(element2);
            element2 = this.bB.a(document, igg2.bDZ().bFB(), "SFAnimationTransitionTemplateReference");
            element.appendChild(element2);
            element2 = igg2.bEi() != null ? this.bB.a(document, igg2.bEi().ms(), "SFAnimationPartTemplateReference") : this.bB.a(document, "", "SFAnimationPartTemplateReference");
            element.appendChild(element2);
            element2 = this.bB.a(document, igg2.bEa().ms(), "SFAnimationStateTemplateReference");
            element.appendChild(element2);
            if (igg2.bEh() != null) {
                element2 = this.bB.a(document, igg2.bEh().ms(), "SFAnimationDistanceTimerTemplateReference");
                element.appendChild(element2);
            }
            Object object4 = kvs.cgz();
            Object object5 = igg2.bEa().bSQ();
            Object object6 = object5.iterator();
            while (object6.hasNext()) {
                object3 = (hb)object6.next();
                object2 = ((hb)object3).ft();
                if (object2 == null || object2.isEmpty()) continue;
                object = byg.ku(((hb)object3).fk());
                object4.put(object, object2);
            }
            if (!object4.isEmpty()) {
                object6 = kqo.qR(jtz2.getName()) + "_effects.xml";
                element2 = this.bB.a(document, (String)object6, "SFAnimationEffectReference");
                element.appendChild(element2);
            }
            object4 = null;
            if (jtz2 == null) {
                object4 = this.aca + igg2.dX();
                jtz2 = new jtz((String)object4);
            }
            gbw.b(document, jtz2);
            if (bl2) {
                if (igg2.bDZ().bFB() != null) {
                    object5 = new kgc();
                    ((kgc)object5).b(igg2.bDZ());
                }
                if (igg2.bEi() != null) {
                    object5 = new jgf();
                    ((jgf)object5).b(igg2.bEi());
                }
                if (igg2.bEa().ms() != null) {
                    object5 = new igq();
                    ((igq)object5).e(igg2.bEa());
                }
                if (igg2.bEh() != null && igg2.bEh().ms() != null) {
                    object5 = new kah();
                    ((kah)object5).d(igg2.bEh());
                }
                if (igg2.bEh() != null && igg2.bEh().ms() != null) {
                    object5 = new kah();
                    ((kah)object5).d(igg2.bEh());
                }
                object5 = new cno();
                object6 = kvs.cgz();
                object3 = igg2.bEa().bSQ();
                object2 = object3.iterator();
                while (object2.hasNext()) {
                    object = (hb)object2.next();
                    List list = ((hb)object).ft();
                    if (list == null || list.isEmpty()) continue;
                    String string = byg.ku(((hb)object).fk());
                    object6.put(string, list);
                }
                object2 = kqo.qR(jtz2.getName()) + "_effects.xml";
                if (!object6.isEmpty()) {
                    ((cno)object5).b((Map)object6, (String)object2);
                }
            }
        }
    }

    public void ab(String string, String string2) {
        if (string2 == null) {
            string2 = "partfile_default.xml";
        }
        Document document = this.aD.ajB();
        Element element = this.aD.a(document, "SFAnimationTemplate", this.bA);
        Element element2 = null;
        document.appendChild(element);
        element2 = this.bB.a(document, "DefaultName", "Name");
        element.appendChild(element2);
        element2 = this.bB.a(document, this.jUf + string, "SFWorldMeshObject");
        element.appendChild(element2);
        element2 = this.bB.a(document, "transitionfile_default.xml", "SFAnimationTransitionTemplateReference");
        element.appendChild(element2);
        element2 = this.bB.a(document, string2, "SFAnimationPartTemplateReference");
        element.appendChild(element2);
        element2 = this.bB.a(document, "statefile_default.xml", "SFAnimationStateTemplateReference");
        element.appendChild(element2);
        element2 = this.bB.a(document, "statefile_default.xml", "SFAnimationStateTemplateReference");
        element.appendChild(element2);
        jtz jtz2 = new jtz(this.aca + string);
        gbw.b(document, jtz2);
    }
}

