// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import spenefett.util.SFDarkfallConfig;

public class lwm {
    private final String biip = SFDarkfallConfig.bprh + "xml-files/object/animation/transitions/";
    private nmk abms = new nmk(0, 1);
    private lrs bhqy = new lrs();

    public void aab(nmv nmv2) {
        lqo lqo2 = new lqo(SFDarkfallConfig.bprh + "xml-files/object/animation/distancetimers/" + nmv2.lfj());
        this.aaa(nmv2, lqo2);
    }

    public void aaa(nmv nmv2, lqo lqo2) {
        assert (nmv2 != null) : "AnimationdistanceTimerManager is null!";
        Document document = this.bhqy.qnj();
        Element element = this.bhqy.aaa(document, "SFAnimationDistanceTimerTemplate", this.abms);
        Element element2 = null;
        Object var6_6 = null;
        document.appendChild(element);
        nhv.aav(0, this.getClass().getName(), "Creating SFAnimationDistanceTimerManager Node :" + String.valueOf(nmv2));
        element2 = document.createElement("AnimationDistanceTimerList");
        element.appendChild(element2);
        List list = nmv2.sng();
        for (nmu nmu2 : list) {
            this.aaa(document, element2, nmu2);
        }
        nhv.aav(0, this.getClass().getName(), "The Filename is: " + String.valueOf(lqo2));
        Object object = null;
        if (lqo2 == null) {
            object = this.biip + nmv2.lfj();
            lqo2 = new lqo((String)object);
        }
        lrr.aaa(document, lqo2);
    }

    private Element aaa(Document document, Node node, nmu nmu2) {
        Element element = null;
        Element element2 = document.createElement("AnimationDistanceTimer");
        node.appendChild(element2);
        Element element3 = this.bhqy.aaa(document, nmu2.qzr(), "AnimationDistanceTimerType");
        element2.appendChild(element3);
        element3 = this.bhqy.aaa(document, nmu2.ral(), "AnimationDistanceTimerSetName");
        element2.appendChild(element3);
        element3 = this.bhqy.aaa(document, nmu2.qzs(), "AnimationDistanceTimerDeltaTimePerUnit");
        element2.appendChild(element3);
        return element;
    }
}

