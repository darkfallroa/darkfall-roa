// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import spenefett.gamelogic.framework.object.environment.SFEnvironment$AllowedEffects;

public class gds {
    private hhc bA = new hhc(0, 1);
    private krm aD = new krm();

    public void a(String string, List list, SFEnvironment$AllowedEffects sFEnvironment$AllowedEffects) {
        assert (list != null);
        assert (string != null);
        jtz jtz2 = new jtz(hip.igT + "xml-files/object/environment/" + string);
        Document document = this.aD.ajB();
        Element element = this.aD.a(document, "EnvironmentConfig", this.bA);
        element.setAttribute("AllowedEffect", Integer.toString(sFEnvironment$AllowedEffects.ordinal()));
        document.appendChild(element);
        for (ch ch2 : list) {
            Element element2 = document.createElement("EnvironmentOS");
            element2.setAttribute("File", ch2.Filename);
            element2.setAttribute("StartTime", Integer.toString(ch2.dr));
            element2.setAttribute("InterpolationTime", Integer.toString(ch2.ds));
            element.appendChild(element2);
        }
        dkh.c(0, this.getClass().getName(), "The Filename is: " + jtz2);
        Object object = null;
        object = jtz2.getAbsolutePath();
        jtz2 = new jtz((String)object);
        gbw.b(document, jtz2);
    }
}

