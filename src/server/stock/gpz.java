// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Map;
import org.w3c.dom.Document;
import org.w3c.dom.Element;

public class gpz {
    public static final hhc ly = new hhc(0, 1, 0);
    private final cuj bB = new cuj();
    private final dux ResourceTree = hsj.bvJ();

    public void a(Map map2, float f2) {
        String string = hip.igT + "xml-files/server/gamelogicinfo/" + "weaponpropertylist.xml";
        Document document = this.bB.ajB();
        Element element = this.bB.a(document, "SFWeaponReachFile", ly);
        document.appendChild(element);
        Element element2 = this.bB.a(document, f2, "SFUnitPerMeter");
        element.appendChild(element2);
        for (Map.Entry entry : map2.entrySet()) {
            Element element3;
            Element element4;
            Element element5;
            String string2 = (String)entry.getKey();
            fmy fmy2 = (fmy)entry.getValue();
            if (this.ResourceTree.isDescendant(fmy2.ResourceType, lft.kZn) || this.ResourceTree.isDescendant(fmy2.ResourceType, lft.kZp)) {
                element5 = document.createElement("SFMeleeWeapon");
                element.appendChild(element5);
                element4 = this.bB.a(document, string2, "SFResourceName");
                element5.appendChild(element4);
                element3 = this.bB.a(document, fmy2.ghT, "SFWeaponAngle");
                element5.appendChild(element3);
                Element element6 = this.bB.a(document, fmy2.ghU, "SFWeaponRank");
                element5.appendChild(element6);
                Element element7 = this.bB.a(document, fmy2.exq, "SFWeaponReach");
                element5.appendChild(element7);
                continue;
            }
            if (this.ResourceTree.isDescendant(fmy2.ResourceType, lft.kZf) || this.ResourceTree.isDescendant(fmy2.ResourceType, lft.kZq)) {
                element5 = document.createElement("SFRangedWeapon");
                element.appendChild(element5);
                element4 = this.bB.a(document, string2, "SFResourceName");
                element5.appendChild(element4);
                element3 = this.bB.a(document, fmy2.ghU, "SFWeaponRank");
                element5.appendChild(element3);
                continue;
            }
            if (!this.ResourceTree.isDescendant(fmy2.ResourceType, lft.kZm) && !this.ResourceTree.isDescendant(fmy2.ResourceType, lft.kZo)) continue;
            element5 = document.createElement("SFMageStaff");
            element.appendChild(element5);
            element4 = this.bB.a(document, string2, "SFResourceName");
            element5.appendChild(element4);
            element3 = this.bB.a(document, fmy2.ghU, "SFWeaponRank");
            element5.appendChild(element3);
        }
        gbw.b(document, new jtz(string));
    }
}

