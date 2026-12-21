// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Set;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFGUID;

public class pxp {
    private nmk abms = new nmk(0, 1);
    private lwk bihc = new lwk();
    private lrs bhqy = new lrs();

    public void abh(Set set2) {
        lqo lqo2 = new lqo(SFDarkfallConfig.bprh + "xml-files/worldbuilder/used_os_guids.xml");
        Document document = this.bihc.qnj();
        Element element = this.bihc.aaa(document, "SFOSGUIDUsedList", this.abms);
        Element element2 = null;
        document.appendChild(element);
        for (SFGUID sFGUID : set2) {
            element2 = this.bhqy.aaa(document, sFGUID.getObjectSpaceGUID(), "OSGUID");
            element.appendChild(element2);
        }
        nhv.aav(0, this.getClass().getName(), "The Filename is: " + String.valueOf(lqo2));
        Object object = null;
        object = lqo2.getAbsolutePath();
        lqo2 = new lqo((String)object);
        lrr.aaa(document, lqo2);
    }
}

