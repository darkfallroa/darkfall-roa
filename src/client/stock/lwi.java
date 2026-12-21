// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import spenefett.util.SFDarkfallConfig;

public class lwi {
    private final String biif = SFDarkfallConfig.bprh + "xml-files/object/animation/transitions/";
    private nmk abms = new nmk(0, 1);
    private lwk bihc = new lwk();

    public void aab(nno nno2) {
        lqo lqo2 = new lqo(this.biif + nno2.spz());
        this.aaa(nno2, lqo2);
    }

    public void aaa(nno nno2, lqo lqo2) {
        Object var3_3 = null;
        Document document = this.bihc.qnj();
        Element element = this.bihc.aaa(document, "SFAnimationTransitionTemplate", this.abms);
        document.appendChild(element);
        Element element2 = this.bihc.aaa(document, nno2, true);
        element.appendChild(element2);
        nhv.aav(0, this.getClass().getName(), "The Filename is: " + String.valueOf(lqo2));
        String string = null;
        if (lqo2 == null) {
            string = this.biif + nno2.spz();
            lqo2 = new lqo(string);
        }
        lrr.aaa(document, lqo2);
    }
}

