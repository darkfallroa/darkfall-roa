// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Iterator;
import java.util.List;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import spenefett.util.SFDarkfallConfig;

public class lwp {
    private final String biiu = SFDarkfallConfig.bprh + "xml-files/object/animation/states/";
    private nmk abms = new nmk(0, 3);
    private lwk bihc = new lwk();
    private lrs bhqy = new lrs();

    public void aab(nni nni2) {
        lqo lqo2 = new lqo(this.biiu + nni2.lfj());
        this.aaa(nni2, lqo2);
    }

    public void aaa(nni nni2, lqo lqo2) {
        assert (nni2 != null) : "AnimationStateList is null!";
        Document document = this.bihc.qnj();
        Element element = this.bihc.aaa(document, "SFAnimationStateTemplate", this.abms);
        Element element2 = null;
        Object var6_6 = null;
        document.appendChild(element);
        nhv.aav(0, this.getClass().getName(), "Creating SFAnimationPartTemplate Node :" + String.valueOf(nni2));
        element2 = this.bhqy.aaa(document, nni2.getName(), "Name");
        element.appendChild(element2);
        element2 = document.createElement("AnimationStateList");
        element.appendChild(element2);
        List list = nni2.sow();
        for (int i = 0; i < list.size(); ++i) {
            this.aaa(document, element2, (nnh)list.get(i));
        }
        nhv.aav(0, this.getClass().getName(), "The Filename is: " + String.valueOf(lqo2));
        String string = null;
        if (lqo2 == null) {
            string = this.biiu + nni2.lfj();
            lqo2 = new lqo(string);
        }
        lrr.aaa(document, lqo2);
    }

    private Element aaa(Document document, Node node, nnh nnh2) {
        Element element;
        Element element2;
        Object object;
        Element element3 = null;
        Element element4 = document.createElement("AnimationState");
        node.appendChild(element4);
        element4.setAttribute("ID", Integer.toString(nnh2.soi()));
        element4.setAttribute("SetName", nnh2.getSetName());
        element4.setAttribute("Partial", Boolean.toString(nnh2.soj()));
        element4.setAttribute("Loop", Boolean.toString(nnh2.isLooping()));
        element4.setAttribute("RemovePartial", Boolean.toString(nnh2.som()));
        element4.setAttribute("PlaybackType", Integer.toString(nnh2.soo()));
        element4.setAttribute("Duration", Float.toString(nnh2.sok()));
        element4.setAttribute("Speed", Float.toString(nnh2.kps()));
        element4.setAttribute("StopAtPosition", Boolean.toString(nnh2.sor()));
        element4.setAttribute("StopPositionNormalized", Float.toString(nnh2.soq()));
        element4.setAttribute("FallbackState", Boolean.toString(nnh2.sou()));
        if (nnh2.son() != null && !nnh2.son().isEmpty()) {
            object = nnh2.son();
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
        if (nnh2.sop() != null && nnh2.sop().length != 0) {
            object = nnh2.sop();
            element2 = document.createElement("ChainedStates");
            for (int i = 0; i < ((Object)object).length; ++i) {
                Object object2 = object[i];
                element = document.createElement("ChainedState");
                element.setAttribute("StateID", Integer.toString((int)object2));
                element2.appendChild(element);
            }
            element4.appendChild(element2);
        }
        return element3;
    }
}

