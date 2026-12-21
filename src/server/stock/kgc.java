// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import org.w3c.dom.Document;
import org.w3c.dom.Element;

public class kgc {
    private final String aca = hip.igT + "xml-files/object/animation/transitions/";
    private hhc bA = new hhc(0, 1);
    private krm aD = new krm();

    public void b(ijv ijv2) {
        jtz jtz2 = new jtz(this.aca + ijv2.bFB());
        this.a(ijv2, jtz2);
    }

    public void a(ijv ijv2, jtz jtz2) {
        Object var3_3 = null;
        Document document = this.aD.ajB();
        Element element = this.aD.a(document, "SFAnimationTransitionTemplate", this.bA);
        document.appendChild(element);
        Element element2 = this.aD.a(document, ijv2, true);
        element.appendChild(element2);
        dkh.c(0, this.getClass().getName(), "The Filename is: " + jtz2);
        String string = null;
        if (jtz2 == null) {
            string = this.aca + ijv2.bFB();
            jtz2 = new jtz(string);
        }
        gbw.b(document, jtz2);
    }
}

