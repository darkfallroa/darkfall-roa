// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Set;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import spenefett.util.SFGUID;

public class bgk {
    private hhc bA = new hhc(0, 1);
    private krm aD = new krm();
    private cuj bB = new cuj();

    public void i(Set set) {
        jtz jtz2 = new jtz(hip.igT + "xml-files/worldbuilder/used_os_guids.xml");
        Document document = this.aD.ajB();
        Element element = this.aD.a(document, "SFOSGUIDUsedList", this.bA);
        Element element2 = null;
        document.appendChild(element);
        for (SFGUID sFGUID : set) {
            element2 = this.bB.c(document, sFGUID.getObjectSpaceGUID(), "OSGUID");
            element.appendChild(element2);
        }
        dkh.c(0, this.getClass().getName(), "The Filename is: " + jtz2);
        Object object = null;
        object = jtz2.getAbsolutePath();
        jtz2 = new jtz((String)object);
        gbw.b(document, jtz2);
    }
}

