// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import org.w3c.dom.Document;
import org.w3c.dom.Element;

public class bev {
    private hhc bA = new hhc(0, 1);
    private krm aD = new krm();

    public void a(gqn gqn2, String string) {
        Document document = this.aD.ajB();
        Element element = null;
        Element element2 = null;
        if (gqn2 instanceof jxm) {
            element = document.createElement("SFObjectModuleCollectionTemplate");
            document.appendChild(element);
            element.appendChild(this.aD.a(document, this.bA));
            element2 = this.aD.a(document, (jxm)gqn2, true);
        } else {
            element = this.aD.a(document, "SFObjectCollectionTemplate", this.bA);
            document.appendChild(element);
            element2 = this.aD.b(document, gqn2, true);
        }
        if (element2 == null) {
            dkh.c(5, this.getClass().getName(), "ObjectCollectionElement is null!");
            return;
        }
        element.appendChild(element2);
        dkh.c(0, this.getClass().getName(), "The Filename is: " + string);
        if (string == null) {
            assert (false) : "Filename is null!";
            return;
        }
        jtz jtz2 = new jtz(string);
        gbw.b(document, jtz2);
    }
}

