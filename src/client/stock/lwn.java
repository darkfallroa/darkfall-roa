// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import java.util.Map;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import spenefett.gamelogic.framework.object.specialeffect.SFSpecialEffectConstants;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFVector3;

public class lwn {
    private final String biir = SFDarkfallConfig.bprh + "xml-files/object/animation/effects/";
    private nmk abms = new nmk(0, 1);
    private lwk bihc = new lwk();
    private lrs bhqy = new lrs();

    public void aaf(Map map2, String string) {
        assert (map2 != null) : "AnimationEffects is null!";
        assert (string != null) : "SFFile is null!";
        Document document = this.bihc.qnj();
        Element element = this.bihc.aaa(document, "SFAnimationEffects", this.abms);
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
            for (nnf nnf2 : list) {
                this.aaa(document, element2, string2, nnf2);
            }
        }
        String string3 = this.biir + string;
        lrr.aaa(document, new lqo(string3));
    }

    private Element aaa(Document document, Node node, String string, nnf nnf2) {
        SFVector3 sFVector3;
        Element element = document.createElement("Effect");
        node.appendChild(element);
        String string2 = SFSpecialEffectConstants.cch(nnf2.soh());
        assert (!string2.equals(""));
        element.setAttribute("EffectName", string2);
        element.setAttribute("StartTime", Float.toString(nnf2.getStartTime()));
        if (nnf2.rzg() != null) {
            element.setAttribute("BoneName", nnf2.rzg());
        }
        if ((sFVector3 = nnf2.getOffset()) != null && !sFVector3.isZero()) {
            element.appendChild(this.bhqy.aaa(document, nnf2.getOffset(), "Offset"));
        }
        return element;
    }
}

