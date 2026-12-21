// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import java.util.Map;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import spenefett.util.SFVector3;

public class cno {
    private final String aca = hip.igT + "xml-files/object/animation/effects/";
    private hhc bA = new hhc(0, 1);
    private krm aD = new krm();
    private cuj bB = new cuj();

    public void b(Map map2, String string) {
        assert (map2 != null) : "AnimationEffects is null!";
        assert (string != null) : "SFFile is null!";
        Document document = this.aD.ajB();
        Element element = this.aD.a(document, "SFAnimationEffects", this.bA);
        Element element2 = null;
        Object var6_6 = null;
        document.appendChild(element);
        Element element3 = document.createElement("EffectList");
        element.appendChild(element3);
        for (Map.Entry entry : map2.entrySet()) {
            String string2 = (String)entry.getKey();
            List list = (List)entry.getValue();
            element2 = document.createElement("AnimationState");
            element2.setAttribute("StateName", string2);
            element3.appendChild(element2);
            for (eyb eyb2 : list) {
                this.a(document, element2, string2, eyb2);
            }
        }
        String string3 = this.aca + string;
        gbw.b(document, new jtz(string3));
    }

    private Element a(Document document, Node node, String string, eyb eyb2) {
        SFVector3 sFVector3;
        Element element = document.createElement("Effect");
        node.appendChild(element);
        String string2 = lut.N(eyb2.aKq());
        assert (!string2.equals(""));
        element.setAttribute("EffectName", string2);
        element.setAttribute("StartTime", Float.toString(eyb2.getStartTime()));
        if (eyb2.aKr() != null) {
            element.setAttribute("BoneName", eyb2.aKr());
        }
        if ((sFVector3 = eyb2.getOffset()) != null && !sFVector3.isZero()) {
            element.appendChild(this.bB.a(document, eyb2.getOffset(), "Offset"));
        }
        return element;
    }
}

