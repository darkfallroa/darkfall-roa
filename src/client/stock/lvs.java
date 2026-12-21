// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import spenefett.util.SFDarkfallConfig;

public class lvs {
    private nmk abms = new nmk(0, 1);
    private lwk bihc = new lwk();
    private lrs bhqy = new lrs();

    public void aaa(String string, bml bml2) {
        assert (bml2 != null);
        assert (string != null);
        lqo lqo2 = new lqo(SFDarkfallConfig.bprh + "xml-files/server/city/" + string);
        Document document = this.bihc.qnj();
        Element element = this.bihc.aaa(document, "SFCity", this.abms);
        document.appendChild(element);
        element.setAttribute("Name", bml2.dxa());
        element.setAttribute("Radius", Float.toString(bml2.dxb()));
        element.setAttribute("PowerLevel", Integer.toString(bml2.dxg()));
        element.setAttribute("Type", Integer.toString(bml2.dzz()));
        element.appendChild(this.bhqy.aaa(document, bml2.dxc(), "SFPosition"));
        List list = bml2.dzu();
        int n = 0;
        Element element2 = document.createElement("ElementInfoList");
        element.appendChild(element2);
        for (bmk bmk2 : list) {
            Element element3 = this.aaa(document, element2, bmk2);
            element2.appendChild(element3);
            ++n;
        }
        nhv.aav(0, this.getClass().getName(), "The Filename is: " + String.valueOf(lqo2));
        Object object = null;
        object = lqo2.getAbsolutePath();
        lqo2 = new lqo((String)object);
        lrr.aaa(document, lqo2);
    }

    private Element aaa(Document document, Node node, bmk bmk2) {
        Element element = document.createElement("ElementInfo");
        element.setAttribute("Category", bmk2.dyw().name());
        element.setAttribute("ResourceTypeName", bmk2.dyy());
        element.setAttribute("RacialReqs", Boolean.toString(bmk2.dza()));
        element.setAttribute("NPCName", bmk2.dyz());
        element.appendChild(this.bhqy.aaa(document, bmk2.getPosition(), "SFPosition"));
        element.appendChild(this.bhqy.aaa(document, bmk2.getRotation(), "SFRotation"));
        element.appendChild(this.bhqy.aab(document, bmk2.dzm(), "GUID"));
        List list = bmk2.dzj();
        Element element2 = document.createElement("PreReqList");
        element.appendChild(element2);
        if (list != null) {
            for (nhz nhz2 : list) {
                Element element3 = document.createElement("SFPair");
                element2.appendChild(element3);
                element3.setAttribute("Resource", (String)nhz2.getFirst());
                element3.setAttribute("Level", Integer.toString((Integer)nhz2.shb()));
            }
        } else {
            nhv.aav(0, this.getClass().getSimpleName(), "createCityElementInfo() : Element has not PreReq!! -> " + bmk2.dyy());
        }
        return element;
    }
}

