// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import java.util.Set;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import spenefett.util.SFDarkfallConfig;

public class lwo {
    private final String biit = SFDarkfallConfig.bprh + "xml-files/object/animation/parts/";
    private nmk abms = new nmk(0, 1);
    private lwk bihc = new lwk();
    private lrs bhqy = new lrs();

    public void aab(nna nna2) {
        lqo lqo2 = new lqo(this.biit + nna2.lfj());
        this.aaa(nna2, lqo2);
    }

    public void aaa(nna nna2, lqo lqo2) {
        Document document = this.bihc.qnj();
        Element element = this.bihc.aaa(document, "SFAnimationPartTemplate", this.abms);
        Element element2 = null;
        document.appendChild(element);
        nhv.aav(0, this.getClass().getName(), "Creating SFAnimationPartTemplate Node :" + String.valueOf(nna2));
        element2 = this.bhqy.aaa(document, nna2.snt(), "NumberOfParts");
        element.appendChild(element2);
        element2 = this.bhqy.aaa(document, nna2.snv(), "AnimationFilename");
        element.appendChild(element2);
        element2 = this.bhqy.aaa(document, nna2.getName(), "Name");
        element.appendChild(element2);
        element2 = this.bhqy.aaa(document, nna2.qwg(), "Directory");
        element.appendChild(element2);
        String[] stringArray = nna2.snu();
        for (int i = 0; i < stringArray.length; ++i) {
            element2 = this.bhqy.aaa(document, stringArray[i], "AnimationPart" + i);
            element.appendChild(element2);
        }
        Element element3 = document.createElement("SFASFileList");
        element.appendChild(element3);
        Set set2 = nna2.snw().keySet();
        for (String string : set2) {
            List list = (List)nna2.snw().get(string);
            element3.appendChild(this.aaa(document, string, list));
        }
        nhv.aav(0, this.getClass().getName(), "The Filename is: " + String.valueOf(lqo2));
        Object object = null;
        if (lqo2 == null) {
            object = this.biit + nna2.lfj();
            lqo2 = new lqo((String)object);
        }
        lrr.aaa(document, lqo2);
    }

    private Node aaa(Document document, String string, List list) {
        Element element = document.createElement("SFASFile");
        Element element2 = this.bhqy.aaa(document, string, "Filename");
        element.appendChild(element2);
        for (String string2 : list) {
            element2 = this.bhqy.aaa(document, string2, "PSAFile");
            element.appendChild(element2);
        }
        return element;
    }
}

