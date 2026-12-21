// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import java.util.Map;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import spenefett.util.SFDarkfallConfig;

public class lwl {
    private final String biin = SFDarkfallConfig.bprh + "xml-files/zones/";
    private nmk abms = new nmk(0, 1);
    private lwk bihc = new lwk();

    public void abd(Map map2) {
        lqo lqo2 = new lqo(this.biin + SFDarkfallConfig.bpkr);
        this.aaa(map2, lqo2);
    }

    private void aaa(Map map2, lqo lqo2) {
        Document document = this.bihc.qnj();
        Element element = this.bihc.aaa(document, "SFZoneFile", this.abms);
        document.appendChild(element);
        Element element2 = document.createElement("ZoneList");
        for (cgb cgb2 : map2.values()) {
            Element element3 = document.createElement("Zone");
            element3.setAttribute("Name", cgb2.fuy());
            element2.appendChild(element3);
            Element element4 = document.createElement("LevelList");
            List list = cgb2.fux();
            for (cfp cfp2 : list) {
                String string = cfp2.fuc();
                Element element5 = document.createElement("Level");
                element5.setAttribute("Filename", string);
                element5.setAttribute("LevelID", Integer.toString(cfp2.fud()));
                if (cfp2.fue() != null) {
                    cfo cfo2 = cfp2.fue();
                    element5.setAttribute("MinBBoxX", Float.toString(cfo2.osx));
                    element5.setAttribute("MinBBoxY", Float.toString(cfo2.osy));
                    element5.setAttribute("MinBBoxZ", Float.toString(cfo2.osz));
                    element5.setAttribute("MaxBBoxX", Float.toString(cfo2.ota));
                    element5.setAttribute("MaxBBoxY", Float.toString(cfo2.otb));
                    element5.setAttribute("MaxBBoxZ", Float.toString(cfo2.otc));
                }
                element4.appendChild(element5);
            }
            element3.appendChild(element4);
        }
        element.appendChild(element2);
        if (lqo2 == null) assert (false);
        lrr.aaa(document, lqo2);
    }
}

