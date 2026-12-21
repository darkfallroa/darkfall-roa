// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFGamelogicInfo;

public class lwh {
    private lwk bihc = new lwk();
    private lrs bhqy = new lrs();

    public void aaa(String string, dra dra2) {
        assert (string != null);
        assert (!string.isEmpty());
        assert (dra2 != null);
        lqo lqo2 = new lqo(SFDarkfallConfig.bprh + "xml-files/server/traderoutesystem/" + string);
        Document document = this.bihc.qnj();
        Element element = this.bihc.aaa(document, "SFTradeRouteSystem", lvc.bieb);
        document.appendChild(element);
        element.setAttribute("Name", dra2.jlr());
        element.setAttribute("Type", Integer.toString(dra2.jln().ordinal()));
        Element element2 = document.createElement("ObjectSpaceGuid");
        element2.appendChild(this.bhqy.aaa(document, dra2.jlq().getObjectSpaceGUID()));
        element.appendChild(element2);
        element2 = document.createElement("Guid");
        element2.appendChild(this.bhqy.aaa(document, dra2.jlq().getObjectGUID()));
        element.appendChild(element2);
        Element element3 = document.createElement("ElementInfoList");
        element.appendChild(element3);
        for (dqz dqz2 : dra2.jlo()) {
            Element element4 = document.createElement("ElementInfo");
            element4.setAttribute("ResourceTypeName", SFGamelogicInfo.sby().dww(dqz2.jle()));
            element2 = document.createElement("Guid");
            element2.appendChild(this.bhqy.aaa(document, dqz2.jlc().getObjectGUID()));
            element4.appendChild(element2);
            element4.appendChild(this.bhqy.aaa(document, dqz2.jlf(), "SFPosition"));
            element4.appendChild(this.bhqy.aaa(document, dqz2.jlg(), "SFRotation"));
            element3.appendChild(element4);
        }
        Object object = null;
        object = lqo2.getAbsolutePath();
        lqo2 = new lqo((String)object);
        lrr.aaa(document, lqo2);
    }
}

