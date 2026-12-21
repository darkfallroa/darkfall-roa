// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import spenefett.util.SFDarkfallConfig;

public class lvr {
    private nmk abms = new nmk(0, 1);
    private lwk bihc = new lwk();

    public void aex(List list) {
        this.aad(list, "filtered_cities.xml");
    }

    public void aey(List list) {
        this.aad(list, "cities.xml");
    }

    private void aad(List list, String string) {
        assert (list != null);
        lqo lqo2 = new lqo(SFDarkfallConfig.bprh + "xml-files/zones/" + string);
        Document document = this.bihc.qnj();
        Element element = this.bihc.aaa(document, "SFCityList", this.abms);
        document.appendChild(element);
        for (String string2 : list) {
            Element element2 = document.createElement("City");
            element.appendChild(element2);
            element2.setAttribute("Filename", string2.toLowerCase());
        }
        Object object = null;
        object = lqo2.getAbsolutePath();
        lqo2 = new lqo((String)object);
        lrr.aaa(document, lqo2);
    }

    public void bjj(String string) {
        lts lts2 = new lts();
        string = string.toLowerCase();
        List list = lts2.qoq();
        if (list == null) {
            nhv.aav(5, this.getClass().getSimpleName(), "addCity() : Cities array is null! Could not parse list of cities.");
            return;
        }
        if (!list.contains(string)) {
            list.add(string);
            this.aey(list);
        }
    }
}

