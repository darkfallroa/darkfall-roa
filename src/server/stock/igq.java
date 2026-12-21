// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Iterator;
import java.util.List;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;

public class igq {
    private final String aca = hip.igT + "xml-files/object/animation/states/";
    private hhc bA = new hhc(0, 3);
    private krm aD = new krm();
    private cuj bB = new cuj();

    public void e(jny jny2) {
        jtz jtz2 = new jtz(this.aca + jny2.ms());
        this.a(jny2, jtz2);
    }

    public void a(jny jny2, jtz jtz2) {
        assert (jny2 != null) : "AnimationStateList is null!";
        Document document = this.aD.ajB();
        Element element = this.aD.a(document, "SFAnimationStateTemplate", this.bA);
        Element element2 = null;
        Object var6_6 = null;
        document.appendChild(element);
        dkh.c(0, this.getClass().getName(), "Creating SFAnimationPartTemplate Node :" + jny2);
        element2 = this.bB.a(document, jny2.getName(), "Name");
        element.appendChild(element2);
        element2 = document.createElement("AnimationStateList");
        element.appendChild(element2);
        List list = jny2.bSQ();
        for (int i2 = 0; i2 < list.size(); ++i2) {
            this.a(document, element2, (hb)list.get(i2));
        }
        dkh.c(0, this.getClass().getName(), "The Filename is: " + jtz2);
        String string = null;
        if (jtz2 == null) {
            string = this.aca + jny2.ms();
            jtz2 = new jtz(string);
        }
        gbw.b(document, jtz2);
    }

    private Element a(Document document, Node node, hb hb2) {
        Element element;
        Element element2;
        Object object;
        Element element3 = null;
        Element element4 = document.createElement("AnimationState");
        node.appendChild(element4);
        element4.setAttribute("ID", Integer.toString(hb2.fk()));
        element4.setAttribute("SetName", hb2.getSetName());
        element4.setAttribute("Partial", Boolean.toString(hb2.isPartial()));
        element4.setAttribute("Loop", Boolean.toString(hb2.isLooping()));
        element4.setAttribute("RemovePartial", Boolean.toString(hb2.fn()));
        element4.setAttribute("PlaybackType", Integer.toString(hb2.fp()));
        element4.setAttribute("Duration", Float.toString(hb2.fl()));
        element4.setAttribute("Speed", Float.toString(hb2.dP()));
        element4.setAttribute("StopAtPosition", Boolean.toString(hb2.fs()));
        element4.setAttribute("StopPositionNormalized", Float.toString(hb2.fr()));
        element4.setAttribute("FallbackState", Boolean.toString(hb2.fv()));
        if (hb2.fo() != null && !hb2.fo().isEmpty()) {
            object = hb2.fo();
            element2 = document.createElement("AlternativeSets");
            Iterator iterator = object.iterator();
            while (iterator.hasNext()) {
                String string = (String)iterator.next();
                element = document.createElement("AlternativeSet");
                element.setAttribute("SetName", string);
                element2.appendChild(element);
            }
            element4.appendChild(element2);
        }
        if (hb2.fq() != null && hb2.fq().length != 0) {
            object = hb2.fq();
            element2 = document.createElement("ChainedStates");
            for (int i2 = 0; i2 < ((Object)object).length; ++i2) {
                Object object2 = object[i2];
                element = document.createElement("ChainedState");
                element.setAttribute("StateID", Integer.toString((int)object2));
                element2.appendChild(element);
            }
            element4.appendChild(element2);
        }
        return element3;
    }
}

