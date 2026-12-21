// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import org.w3c.dom.Document;
import org.w3c.dom.Element;

public class dwo {
    private krm aD = new krm();
    private cuj bB = new cuj();

    public void a(String string, dvv dvv2) {
        assert (string != null);
        assert (!string.isEmpty());
        assert (dvv2 != null);
        jtz jtz2 = new jtz(hip.igT + "xml-files/server/traderoutesystem/" + string);
        Document document = this.aD.ajB();
        Element element = this.aD.a(document, "SFTradeRouteSystem", gzi.bi);
        document.appendChild(element);
        element.setAttribute("Name", dvv2.awC());
        element.setAttribute("Type", Integer.toString(dvv2.awy().ordinal()));
        Element element2 = document.createElement("ObjectSpaceGuid");
        element2.appendChild(this.bB.d(document, dvv2.awB().getObjectSpaceGUID()));
        element.appendChild(element2);
        element2 = document.createElement("Guid");
        element2.appendChild(this.bB.d(document, dvv2.awB().getObjectGUID()));
        element.appendChild(element2);
        Element element3 = document.createElement("ElementInfoList");
        element.appendChild(element3);
        for (hqd hqd2 : dvv2.awz()) {
            Element element4 = document.createElement("ElementInfo");
            element4.setAttribute("ResourceTypeName", hsj.bvJ().getName(hqd2.br()));
            element2 = document.createElement("Guid");
            element2.appendChild(this.bB.d(document, hqd2.aj().getObjectGUID()));
            element4.appendChild(element2);
            element4.appendChild(this.bB.a(document, hqd2.Hl(), "SFPosition"));
            element4.appendChild(this.bB.a(document, hqd2.Hm(), "SFRotation"));
            element3.appendChild(element4);
        }
        Object object = null;
        object = jtz2.getAbsolutePath();
        jtz2 = new jtz((String)object);
        gbw.b(document, jtz2);
    }
}

