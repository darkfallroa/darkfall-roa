// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import spenefett.util.SFVector3;

public class ay {
    public static final String bv = "CameraPath";
    public static final String bw = "Duration";
    public static final String bx = "RotationStart";
    public static final String by = "RotationEnd";
    public static final String bz = "DoRotation";
    private hhc bA = new hhc(0, 1);
    private krm aD = new krm();
    private cuj bB = new cuj();

    public void a(String string, lk lk2) {
        assert (lk2 != null);
        assert (string != null);
        jtz jtz2 = new jtz(hip.igT + "worldbuilder/camera paths/" + string);
        Document document = this.aD.ajB();
        Element element = this.aD.a(document, bv, this.bA);
        document.appendChild(element);
        element.appendChild(this.bB.a(document, lk2.getDuration(), bw));
        element.appendChild(this.bB.a(document, lk2.hM(), bx));
        element.appendChild(this.bB.a(document, lk2.hL(), by));
        element.appendChild(this.bB.a(document, lk2.hN(), bz));
        int n2 = 0;
        for (SFVector3 sFVector3 : lk2.hK()) {
            Element element2 = this.bB.a(document, sFVector3, "SFPosition");
            element2.setAttribute("Index", Integer.toString(n2));
            element.appendChild(element2);
            ++n2;
        }
        dkh.c(0, this.getClass().getName(), "The Filename is: " + jtz2);
        Object object = null;
        object = jtz2.getAbsolutePath();
        jtz2 = new jtz((String)object);
        gbw.b(document, jtz2);
    }
}

