// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFVector3;

public class lvq {
    public static final String bigx = "CameraPath";
    public static final String bigy = "Duration";
    public static final String bigz = "RotationStart";
    public static final String biha = "RotationEnd";
    public static final String bihb = "DoRotation";
    private nmk abms = new nmk(0, 1);
    private lwk bihc = new lwk();
    private lrs bhqy = new lrs();

    public void aaa(String string, nnq nnq2) {
        assert (nnq2 != null);
        assert (string != null);
        lqo lqo2 = new lqo(SFDarkfallConfig.bprh + "worldbuilder/camera paths/" + string);
        Document document = this.bihc.qnj();
        Element element = this.bihc.aaa(document, bigx, this.abms);
        document.appendChild(element);
        element.appendChild(this.bhqy.aaa(document, nnq2.getDuration(), bigy));
        element.appendChild(this.bhqy.aaa(document, nnq2.sqc(), bigz));
        element.appendChild(this.bhqy.aaa(document, nnq2.sqb(), biha));
        element.appendChild(this.bhqy.aaa(document, nnq2.sqd(), bihb));
        int n = 0;
        for (SFVector3 sFVector3 : nnq2.sqa()) {
            Element element2 = this.bhqy.aaa(document, sFVector3, "SFPosition");
            element2.setAttribute("Index", Integer.toString(n));
            element.appendChild(element2);
            ++n;
        }
        nhv.aav(0, this.getClass().getName(), "The Filename is: " + String.valueOf(lqo2));
        Object object = null;
        object = lqo2.getAbsolutePath();
        lqo2 = new lqo((String)object);
        lrr.aaa(document, lqo2);
    }
}

