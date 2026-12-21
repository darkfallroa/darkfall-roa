// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Map;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import spenefett.util.SFDarkfallConfig;

public class lxq {
    private nmk abms = new nmk(0, 1, 0);
    private final String bile = SFDarkfallConfig.bprh + "xml-files/gamelogicinfo/attachpoints.xml";
    protected lwk bilf = new lwk();

    public void abe(Map map2) {
        Document document = this.bilf.qnj();
        Element element = document.createElement("SFAttachpointFile");
        document.appendChild(element);
        element.appendChild(this.bilf.aab(document, this.abms));
        for (Map.Entry entry : map2.entrySet()) {
            String string = (String)entry.getKey();
            Element element2 = document.createElement("SFAttachPointSet");
            element.appendChild(element2);
            Element element3 = this.bilf.aaa(document, string, "DescriptionFilename");
            element2.appendChild(element3);
            Map map3 = (Map)entry.getValue();
            for (Map.Entry entry2 : map3.entrySet()) {
                String string2 = (String)entry2.getKey();
                afk afk2 = (afk)entry2.getValue();
                Element element4 = document.createElement("SFAttachPoint");
                element2.appendChild(element4);
                element3 = this.bilf.aaa(document, afk2.getName(), "SFAttachPointName");
                element4.appendChild(element3);
                element3 = this.bilf.aaa(document, afk2.amx(), "SFFrameName");
                element4.appendChild(element3);
                element3 = this.bilf.aaa(document, afk2.amy(), "SFTranslation");
                element4.appendChild(element3);
                element3 = this.bilf.aaa(document, afk2.getRotation(), "SFRotation");
                element4.appendChild(element3);
                if (afk2.getScale() != null) {
                    element3 = this.bilf.aaa(document, afk2.getScale(), "SFScale");
                    element4.appendChild(element3);
                }
                element3 = this.bilf.aaa(document, afk2.amw(), "SFAttachPointType");
                element4.appendChild(element3);
            }
        }
        lrr.aaa(document, this.bile);
    }
}

