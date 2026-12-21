// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Iterator;
import java.util.List;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import spenefett.util.SFDarkfallConfig;

public class lvz {
    private nmk abms = new nmk(0, 1);
    private lwk bihc = new lwk();

    public void aez(List list) {
        String string = "env_music_settings.xml";
        this.aad(list, string);
    }

    public void afa(List list) {
        String string = "env_weather_settings.xml";
        this.aad(list, string);
    }

    private void aad(List list, String string) {
        assert (list != null);
        lqo lqo2 = new lqo(SFDarkfallConfig.bprh + "xml-files/zones/" + string);
        Document document = this.bihc.qnj();
        Element element = this.bihc.aaa(document, "AreaSettings", this.abms);
        document.appendChild(element);
        for (dvf dvf2 : list) {
            Element element2 = document.createElement("Area");
            element.appendChild(element2);
            element2.setAttribute("Name", dvf2.Name);
            element2.setAttribute("RandomEffect", Integer.toString(dvf2.zoi));
            Object object = "";
            List list2 = dvf2.zoj;
            Iterator iterator = list2.iterator();
            while (iterator.hasNext()) {
                String string2 = (String)iterator.next();
                object = (String)object + string2;
                if (!iterator.hasNext()) continue;
                object = (String)object + ",";
            }
            element2.setAttribute("Tiles", (String)object);
            element2.appendChild(this.aaa(document, dvf2.mop, "Sunrise"));
            element2.appendChild(this.aaa(document, dvf2.moq, "Midday"));
            element2.appendChild(this.aaa(document, dvf2.mor, "Sunset"));
            element2.appendChild(this.aaa(document, dvf2.mos, "Midnight"));
        }
        Object object = null;
        object = lqo2.getAbsolutePath();
        lqo2 = new lqo((String)object);
        lrr.aaa(document, lqo2);
    }

    private Node aaa(Document document, List list, String string) {
        Element element = document.createElement(string);
        for (String string2 : list) {
            Element element2 = document.createElement("Music");
            element2.setAttribute("File", string2);
            element.appendChild(element2);
        }
        return element;
    }
}

