// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFListItemTree;

public class lsb {
    private lrs bhqy = new lrs();
    private SFListItemTree nht = SFGamelogicInfo.sbw();

    public void aac(List list, String string) {
        Document document = this.bhqy.qnj();
        Element element = this.bhqy.aaa(document, "SFObjectFunctionMappings", new nmk(0, 3, 0));
        document.appendChild(element);
        bvx bvx2 = null;
        for (int i = 0; i < list.size(); ++i) {
            bvx2 = (bvx)list.get(i);
            Element element2 = this.aaa(document, bvx2.abn(), bvx2.cia(), bvx2.fct(), bvx2.fcu());
            element.appendChild(element2);
        }
        lrr.aaa(document, string);
    }

    private Element aaa(Document document, String string, String string2, String string3, String string4) {
        Element element = document.createElement("SFMapping");
        element.appendChild(this.bhqy.aaa(document, string, "SFObjectName"));
        element.appendChild(this.bhqy.aaa(document, string2, "SFFunctionName"));
        element.appendChild(this.bhqy.aaa(document, string3, "SFFunctionObjectName"));
        element.appendChild(this.bhqy.aaa(document, string4, "SFReactionFunctionName"));
        return element;
    }
}

