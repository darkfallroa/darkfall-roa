// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Iterator;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFGamelogicInfo;

public class lzh {
    public static final String bitf = SFDarkfallConfig.bprh + "xml-files/gamelogicinfo/watervesselinfolist.xml";
    public static final nmk bitg = lyv.bird;
    private lrs bhqy = new lrs();

    public void qqd() {
        Document document = this.bhqy.qnj();
        Element element = this.bhqy.aaa(document, "SFXML", bitg);
        document.appendChild(element);
        Iterator iterator = SFGamelogicInfo.sdu().keySet().iterator();
        bbm bbm2 = null;
        while (iterator.hasNext()) {
            Integer n = (Integer)iterator.next();
            bbm2 = (bbm)SFGamelogicInfo.sdu().get(n);
            element.appendChild(this.aaa(document, bbm2));
        }
        lrr.aaa(document, new lqo(bitf));
    }

    private Element aaa(Document document, bbm bbm2) {
        assert (false) : "NOT SUPPORTED ANYMORE!";
        return null;
    }
}

