// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import org.w3c.dom.Document;
import org.w3c.dom.Element;

public class lwc {
    private nmk abms = new nmk(0, 1);
    private lwk bihc = new lwk();
    private lrs bhqy = new lrs();

    public void aaa(List list, lqo lqo2) {
        if (list != null && !list.isEmpty() && lqo2 != null) {
            Document document = this.bihc.qnj();
            Element element = this.bihc.aaa(document, "SFObjectPalette", this.abms);
            Element element2 = null;
            document.appendChild(element);
            for (int i = 0; i < list.size(); ++i) {
                element2 = this.bhqy.aaa(document, list.get(i).toString(), "PaletteFile");
                element.appendChild(element2);
            }
            Object var6_7 = null;
            lrr.aaa(document, lqo2);
        }
    }
}

