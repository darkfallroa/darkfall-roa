// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import org.w3c.dom.Document;
import org.w3c.dom.Element;

public class lwa {
    private nmk abms = new nmk(0, 1);
    private lwk bihc = new lwk();

    public void aaa(bps bps2, String string) {
        Document document = this.bihc.qnj();
        Element element = null;
        Element element2 = null;
        if (bps2 instanceof bpv) {
            element = document.createElement("SFObjectModuleCollectionTemplate");
            document.appendChild(element);
            element.appendChild(this.bihc.aab(document, this.abms));
            element2 = this.bihc.aaa(document, (bpv)bps2, true);
        } else {
            element = this.bihc.aaa(document, "SFObjectCollectionTemplate", this.abms);
            document.appendChild(element);
            element2 = this.bihc.aab(document, bps2, true);
        }
        if (element2 == null) {
            nhv.aav(5, this.getClass().getName(), "ObjectCollectionElement is null!");
            return;
        }
        element.appendChild(element2);
        nhv.aav(0, this.getClass().getName(), "The Filename is: " + string);
        if (string == null) {
            assert (false) : "Filename is null!";
            return;
        }
        lqo lqo2 = new lqo(string);
        lrr.aaa(document, lqo2);
    }
}

