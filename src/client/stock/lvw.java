// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFGamelogicInfo;

public class lvw {
    private lwk bihc = new lwk();
    private lrs bhqy = new lrs();

    public void aaa(String string, bvn bvn2) {
        assert (string != null);
        assert (!string.isEmpty());
        assert (bvn2 != null);
        lqo lqo2 = new lqo(SFDarkfallConfig.bprh + "xml-files/server/fortresssystem/" + string);
        Document document = this.bihc.qnj();
        Element element = this.bihc.aaa(document, "SFFortressSystem", lua.bhyu);
        document.appendChild(element);
        element.setAttribute("Name", bvn2.faw());
        element.setAttribute("Type", Integer.toString(bvn2.faz().ordinal()));
        Element element2 = document.createElement("ObjectSpaceGuid");
        element2.appendChild(this.bhqy.aaa(document, bvn2.fay().getObjectSpaceGUID()));
        element.appendChild(element2);
        element2 = document.createElement("Guid");
        element2.appendChild(this.bhqy.aaa(document, bvn2.fay().getObjectGUID()));
        element.appendChild(element2);
        Element element3 = document.createElement("ElementInfoList");
        element.appendChild(element3);
        for (bvl bvl2 : bvn2.fba()) {
            Element element4 = document.createElement("ElementInfo");
            element4.setAttribute("ResourceTypeName", SFGamelogicInfo.sby().dww(bvl2.fal()));
            element2 = document.createElement("Guid");
            element2.appendChild(this.bhqy.aaa(document, bvl2.faj().getObjectGUID()));
            element4.appendChild(element2);
            element4.appendChild(this.bhqy.aaa(document, bvl2.fam(), "SFPosition"));
            element4.appendChild(this.bhqy.aaa(document, bvl2.fan(), "SFRotation"));
            element3.appendChild(element4);
        }
        Object object = null;
        object = lqo2.getAbsolutePath();
        lqo2 = new lqo((String)object);
        lrr.aaa(document, lqo2);
    }
}

