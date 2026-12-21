// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import java.util.Set;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;

public class jgf {
    private final String aca = hip.igT + "xml-files/object/animation/parts/";
    private hhc bA = new hhc(0, 1);
    private krm aD = new krm();
    private cuj bB = new cuj();

    public void b(iyb iyb2) {
        jtz jtz2 = new jtz(this.aca + iyb2.ms());
        this.a(iyb2, jtz2);
    }

    public void a(iyb iyb2, jtz jtz2) {
        Document document = this.aD.ajB();
        Element element = this.aD.a(document, "SFAnimationPartTemplate", this.bA);
        Element element2 = null;
        document.appendChild(element);
        dkh.c(0, this.getClass().getName(), "Creating SFAnimationPartTemplate Node :" + iyb2);
        element2 = this.bB.c(document, iyb2.bLI(), "NumberOfParts");
        element.appendChild(element2);
        element2 = this.bB.a(document, iyb2.bLK(), "AnimationFilename");
        element.appendChild(element2);
        element2 = this.bB.a(document, iyb2.getName(), "Name");
        element.appendChild(element2);
        element2 = this.bB.a(document, iyb2.getDirectory(), "Directory");
        element.appendChild(element2);
        String[] stringArray = iyb2.bLJ();
        for (int i2 = 0; i2 < stringArray.length; ++i2) {
            element2 = this.bB.a(document, stringArray[i2], "AnimationPart" + i2);
            element.appendChild(element2);
        }
        Element element3 = document.createElement("SFASFileList");
        element.appendChild(element3);
        Set set = iyb2.bLL().keySet();
        for (String string : set) {
            List list = (List)iyb2.bLL().get(string);
            element3.appendChild(this.a(document, string, list));
        }
        dkh.c(0, this.getClass().getName(), "The Filename is: " + jtz2);
        Object object = null;
        if (jtz2 == null) {
            object = this.aca + iyb2.ms();
            jtz2 = new jtz((String)object);
        }
        gbw.b(document, jtz2);
    }

    private Node a(Document document, String string, List list) {
        Element element = document.createElement("SFASFile");
        Element element2 = this.bB.a(document, string, "Filename");
        element.appendChild(element2);
        for (String string2 : list) {
            element2 = this.bB.a(document, string2, "PSAFile");
            element.appendChild(element2);
        }
        return element;
    }
}

