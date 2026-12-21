// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;

public class kah {
    private final String aca = hip.igT + "xml-files/object/animation/transitions/";
    private hhc bA = new hhc(0, 1);
    private cuj bB = new cuj();

    public void d(acx acx2) {
        jtz jtz2 = new jtz(hip.igT + "xml-files/object/animation/distancetimers/" + acx2.ms());
        this.a(acx2, jtz2);
    }

    public void a(acx acx2, jtz jtz2) {
        assert (acx2 != null) : "AnimationdistanceTimerManager is null!";
        Document document = this.bB.ajB();
        Element element = this.bB.a(document, "SFAnimationDistanceTimerTemplate", this.bA);
        Element element2 = null;
        Object var6_6 = null;
        document.appendChild(element);
        dkh.c(0, this.getClass().getName(), "Creating SFAnimationDistanceTimerManager Node :" + acx2);
        element2 = document.createElement("AnimationDistanceTimerList");
        element.appendChild(element2);
        List list = acx2.sX();
        for (cuh cuh2 : list) {
            this.a(document, element2, cuh2);
        }
        dkh.c(0, this.getClass().getName(), "The Filename is: " + jtz2);
        Object object = null;
        if (jtz2 == null) {
            object = this.aca + acx2.ms();
            jtz2 = new jtz((String)object);
        }
        gbw.b(document, jtz2);
    }

    private Element a(Document document, Node node, cuh cuh2) {
        Element element = null;
        Element element2 = document.createElement("AnimationDistanceTimer");
        node.appendChild(element2);
        Element element3 = this.bB.c(document, cuh2.Ib(), "AnimationDistanceTimerType");
        element2.appendChild(element3);
        element3 = this.bB.a(document, cuh2.Lv(), "AnimationDistanceTimerSetName");
        element2.appendChild(element3);
        element3 = this.bB.a(document, cuh2.Id(), "AnimationDistanceTimerDeltaTimePerUnit");
        element2.appendChild(element3);
        return element;
    }
}

