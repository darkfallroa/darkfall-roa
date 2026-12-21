// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;

public class nz {
    private hhc bA = new hhc(0, 1);
    private krm aD = new krm();
    private cuj bB = new cuj();

    public void a(String string, alr alr2) {
        assert (alr2 != null);
        assert (string != null);
        jtz jtz2 = new jtz(hip.igT + "xml-files/server/city/" + string);
        Document document = this.aD.ajB();
        Element element = this.aD.a(document, "SFCity", this.bA);
        document.appendChild(element);
        element.setAttribute("Name", alr2.pe());
        element.setAttribute("Radius", Float.toString(alr2.zn()));
        element.setAttribute("PowerLevel", Integer.toString(alr2.pd()));
        element.setAttribute("Type", Integer.toString(alr2.pf()));
        element.appendChild(this.bB.a(document, alr2.zl(), "SFPosition"));
        List list = alr2.zk();
        int n2 = 0;
        Element element2 = document.createElement("ElementInfoList");
        element.appendChild(element2);
        for (gfh gfh2 : list) {
            Element element3 = this.a(document, element2, gfh2);
            element2.appendChild(element3);
            ++n2;
        }
        dkh.c(0, this.getClass().getName(), "The Filename is: " + jtz2);
        Object object = null;
        object = jtz2.getAbsolutePath();
        jtz2 = new jtz((String)object);
        gbw.b(document, jtz2);
    }

    private Element a(Document document, Node node, gfh gfh2) {
        Element element = document.createElement("ElementInfo");
        element.setAttribute("Category", gfh2.bcK().name());
        element.setAttribute("ResourceTypeName", gfh2.bcM());
        element.setAttribute("RacialReqs", Boolean.toString(gfh2.bcO()));
        element.setAttribute("NPCName", gfh2.mN());
        element.appendChild(this.bB.a(document, gfh2.getPosition(), "SFPosition"));
        element.appendChild(this.bB.a(document, gfh2.getRotation(), "SFRotation"));
        element.appendChild(this.bB.b(document, gfh2.bdb(), "GUID"));
        List list = gfh2.bcV();
        Element element2 = document.createElement("PreReqList");
        element.appendChild(element2);
        if (list != null) {
            for (gms gms2 : list) {
                Element element3 = document.createElement("SFPair");
                element2.appendChild(element3);
                element3.setAttribute("Resource", (String)gms2.getFirst());
                element3.setAttribute("Level", Integer.toString((Integer)gms2.bfS()));
            }
        } else {
            dkh.c(0, this.getClass().getSimpleName(), "createCityElementInfo() : Element has not PreReq!! -> " + gfh2.bcM());
        }
        return element;
    }
}

