// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import org.w3c.dom.Document;
import org.w3c.dom.Element;

public class gdw {
    private hhc bA = new hhc(0, 1);
    private krm aD = new krm();
    private cuj bB = new cuj();

    public void bck() {
        jtz jtz2 = new jtz(hip.igT + "worldbuilder/" + "worldbuilder_configuration.xml");
        Document document = this.aD.ajB();
        Element element = this.aD.a(document, "SFConfiguration", this.bA);
        Element element2 = null;
        document.appendChild(element);
        dkh.c(0, this.getClass().getName(), "Writing Worldbuilder Config file: " + jtz2);
        element2 = this.bB.a(document, act.agx, "OneClickObjectSelect");
        element.appendChild(element2);
        element2 = this.bB.a(document, act.agy, "ShowThumbNails");
        element.appendChild(element2);
        element2 = this.bB.a(document, act.agz, "SelectFromAll");
        element.appendChild(element2);
        element2 = this.bB.a(document, act.agA, "OptimizeMeshForFullPreprocess");
        element.appendChild(element2);
        element2 = this.bB.a(document, act.agB, "ShowPreProcessMessages");
        element.appendChild(element2);
        element2 = this.bB.a(document, act.agC, "SetShaderOnSelect");
        element.appendChild(element2);
        element2 = this.bB.a(document, act.agD, "SetLastLoadedObjectSelected");
        element.appendChild(element2);
        element2 = this.bB.a(document, act.agJ, "OnlyOneInstance");
        element.appendChild(element2);
        element2 = this.bB.a(document, act.agK, "PowerUser");
        element.appendChild(element2);
        element2 = this.bB.a(document, act.agF, "MouseWheelSensitivity");
        element.appendChild(element2);
        element2 = this.bB.c(document, (int)act.agE, "FrameDelay");
        element.appendChild(element2);
        element2 = this.bB.a(document, act.agH, "RandomRotateNatureObjects");
        element.appendChild(element2);
        dkh.c(0, this.getClass().getName(), "The Filename is: " + jtz2);
        gbw.b(document, jtz2);
    }
}

