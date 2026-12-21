// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import spenefett.util.SFColor;
import spenefett.util.SFDarkfallConfig;

public class pxv {
    private nhv ajf = nhv.sgx();
    private final String cbtt = SFDarkfallConfig.bprh + "xml-files/object/spawnpoint/";
    private nmk abms = new nmk(0, 1);
    private lwk bihc = new lwk();

    public void aaa(ojt ojt2, lqo lqo2) {
        Object var3_3 = null;
        Document document = this.bihc.qnj();
        Element element = this.bihc.aaa(document, "SFScatterConfig", this.abms);
        document.appendChild(element);
        Element element2 = null;
        element2 = this.bihc.aaa(document, ojt2.getDescription(), "ScatterDescription");
        element.appendChild(element2);
        element2 = this.bihc.aaa(document, ojt2.tlp(), "NumberOfObjects");
        element.appendChild(element2);
        element2 = this.bihc.aaa(document, ojt2.tlq(), "ScatterImageFilename");
        element.appendChild(element2);
        element2 = this.bihc.aaa(document, ojt2.tlr(), "AreaSize");
        element.appendChild(element2);
        Element element3 = document.createElement("ScatterObjectList");
        element.appendChild(element3);
        List list = ojt2.tls();
        int n = list.size();
        for (int i = 0; i < n; ++i) {
            element2 = this.aaa((oju)list.get(i), document);
            element3.appendChild(element2);
        }
        nhv.aav(0, this.getClass().getName(), "The Filename is: " + String.valueOf(lqo2));
        if (lqo2 != null) {
            lrr.aaa(document, lqo2);
        } else {
            nhv.aav(0, "spenefett.worldbuilder.io.xml.SFScatterConfigWriter", "WriteScatterConfig() : The Filename is null! Cannot save ScatterConfig");
        }
    }

    private Element aaa(oju oju2, Document document) {
        Element element = document.createElement("SFScatterObject");
        Element element2 = null;
        element2 = this.bihc.aaa(document, oju2.tly(), "MinDistanceToNextObject");
        element.appendChild(element2);
        element2 = this.bihc.aaa(document, oju2.tma(), "WeightingPercent");
        element.appendChild(element2);
        element2 = this.bihc.aaa(document, oju2.tlx(), "DescriptionFilename");
        element.appendChild(element2);
        element2 = this.bihc.aaa(document, new SFColor(oju2.tlz()), "TypeColor");
        element.appendChild(element2);
        return element;
    }
}

