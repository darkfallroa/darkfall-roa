// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFGamelogicInfo;

public class lwd {
    private lwk bihc = new lwk();
    private lrs bhqy = new lrs();

    public void aaa(String string, czt czt2) {
        assert (string != null);
        assert (!string.isEmpty());
        assert (czt2 != null);
        lqo lqo2 = new lqo(SFDarkfallConfig.bprh + "xml-files/server/playervillage/" + string);
        Document document = this.bihc.qnj();
        Element element = this.bihc.aaa(document, "SFPlayerVillage", lur.bicl);
        document.appendChild(element);
        element.setAttribute("Name", czt2.hxo());
        element.setAttribute("Type", Integer.toString(czt2.hxr().ordinal()));
        Element element2 = document.createElement("ObjectSpaceGuid");
        element2.appendChild(this.bhqy.aaa(document, czt2.hxq().getObjectSpaceGUID()));
        element.appendChild(element2);
        element2 = document.createElement("Guid");
        element2.appendChild(this.bhqy.aaa(document, czt2.hxq().getObjectGUID()));
        element.appendChild(element2);
        Element element3 = document.createElement("ElementInfoList");
        element.appendChild(element3);
        for (czr czr2 : czt2.hxs()) {
            Element element4 = document.createElement("ElementInfo");
            element4.setAttribute("ResourceTypeName", SFGamelogicInfo.sby().dww(czr2.hxb()));
            element2 = document.createElement("Guid");
            element2.appendChild(this.bhqy.aaa(document, czr2.hxa().getObjectGUID()));
            element4.appendChild(element2);
            element4.appendChild(this.bhqy.aaa(document, czr2.hxc(), "SFPosition"));
            element4.appendChild(this.bhqy.aaa(document, czr2.hxd(), "SFRotation"));
            element3.appendChild(element4);
        }
        Object object = null;
        object = lqo2.getAbsolutePath();
        lqo2 = new lqo((String)object);
        lrr.aaa(document, lqo2);
    }
}

