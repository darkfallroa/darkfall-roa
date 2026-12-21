// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import org.w3c.dom.Document;
import org.w3c.dom.Element;

public class jsk {
    private krm aD = new krm();
    private cuj bB = new cuj();

    public void a(String string, dpt dpt2) {
        assert (string != null);
        assert (!string.isEmpty());
        assert (dpt2 != null);
        jtz jtz2 = new jtz(hip.igT + "xml-files/server/playervillage/" + string);
        Document document = this.aD.ajB();
        Element element = this.aD.a(document, "SFPlayerVillage", gep.bi);
        document.appendChild(element);
        element.setAttribute("Name", dpt2.Zv());
        element.setAttribute("Type", Integer.toString(dpt2.asD().ordinal()));
        Element element2 = document.createElement("ObjectSpaceGuid");
        element2.appendChild(this.bB.d(document, dpt2.asC().getObjectSpaceGUID()));
        element.appendChild(element2);
        element2 = document.createElement("Guid");
        element2.appendChild(this.bB.d(document, dpt2.asC().getObjectGUID()));
        element.appendChild(element2);
        Element element3 = document.createElement("ElementInfoList");
        element.appendChild(element3);
        for (azv azv2 : dpt2.asE()) {
            Element element4 = document.createElement("ElementInfo");
            element4.setAttribute("ResourceTypeName", hsj.bvJ().getName(azv2.br()));
            element2 = document.createElement("Guid");
            element2.appendChild(this.bB.d(document, azv2.aj().getObjectGUID()));
            element4.appendChild(element2);
            element4.appendChild(this.bB.a(document, azv2.Hl(), "SFPosition"));
            element4.appendChild(this.bB.a(document, azv2.Hm(), "SFRotation"));
            element3.appendChild(element4);
        }
        Object object = null;
        object = jtz2.getAbsolutePath();
        jtz2 = new jtz((String)object);
        gbw.b(document, jtz2);
    }
}

