// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import org.w3c.dom.Document;
import org.w3c.dom.Element;

public class gfm {
    private hhc bA = new hhc(0, 1);
    private krm aD = new krm();
    private cuj bB = new cuj();

    public void a(List list, jtz jtz2) {
        if (list != null && !list.isEmpty() && jtz2 != null) {
            Document document = this.aD.ajB();
            Element element = this.aD.a(document, "SFObjectPalette", this.bA);
            Element element2 = null;
            document.appendChild(element);
            for (int i2 = 0; i2 < list.size(); ++i2) {
                element2 = this.bB.a(document, list.get(i2).toString(), "PaletteFile");
                element.appendChild(element2);
            }
            Object var6_7 = null;
            gbw.b(document, jtz2);
        }
    }
}

