// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import org.w3c.dom.Document;
import org.w3c.dom.Element;

public class duh {
    private krm aD = new krm();
    private cuj bB = new cuj();

    public void a(String string, au au2) {
        assert (string != null);
        assert (!string.isEmpty());
        assert (au2 != null);
        jtz jtz2 = new jtz(hip.igT + "xml-files/server/fortresssystem/" + string);
        Document document = this.aD.ajB();
        Element element = this.aD.a(document, "SFFortressSystem", iwu.bi);
        document.appendChild(element);
        element.setAttribute("Name", au2.X());
        element.setAttribute("Type", Integer.toString(au2.aa().ordinal()));
        Element element2 = document.createElement("ObjectSpaceGuid");
        element2.appendChild(this.bB.d(document, au2.Z().getObjectSpaceGUID()));
        element.appendChild(element2);
        element2 = document.createElement("Guid");
        element2.appendChild(this.bB.d(document, au2.Z().getObjectGUID()));
        element.appendChild(element2);
        Element element3 = document.createElement("ElementInfoList");
        element.appendChild(element3);
        for (gyu gyu2 : au2.ab()) {
            Element element4 = document.createElement("ElementInfo");
            element4.setAttribute("ResourceTypeName", hsj.bvJ().getName(gyu2.br()));
            element2 = document.createElement("Guid");
            element2.appendChild(this.bB.d(document, gyu2.aj().getObjectGUID()));
            element4.appendChild(element2);
            element4.appendChild(this.bB.a(document, gyu2.Hl(), "SFPosition"));
            element4.appendChild(this.bB.a(document, gyu2.Hm(), "SFRotation"));
            element3.appendChild(element4);
        }
        Object object = null;
        object = jtz2.getAbsolutePath();
        jtz2 = new jtz((String)object);
        gbw.b(document, jtz2);
    }
}

