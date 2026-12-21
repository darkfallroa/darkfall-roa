// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Map;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFListItemTree;

public class lzi {
    public static final nmk biti = new nmk(0, 1, 0);
    private final lrs bitj = new lrs();
    private final SFListItemTree bitk = SFGamelogicInfo.sby();

    public void aaa(Map map2, float f) {
        String string = SFDarkfallConfig.bprh + "xml-files/gamelogicinfo/weaponpropertylist.xml";
        Document document = this.bitj.qnj();
        Element element = this.bitj.aaa(document, "SFWeaponReachFile", biti);
        document.appendChild(element);
        Element element2 = this.bitj.aaa(document, f, "SFUnitPerMeter");
        element.appendChild(element2);
        for (Map.Entry entry : map2.entrySet()) {
            Element element3;
            Element element4;
            Element element5;
            String string2 = (String)entry.getKey();
            dex dex2 = (dex)entry.getValue();
            if (this.bitk.adz(dex2.vkp, SFResourceConstants.ugo) || this.bitk.adz(dex2.vkp, SFResourceConstants.ugq)) {
                element5 = document.createElement("SFMeleeWeapon");
                element.appendChild(element5);
                element4 = this.bitj.aaa(document, string2, "SFResourceName");
                element5.appendChild(element4);
                element3 = this.bitj.aaa(document, dex2.vkq, "SFWeaponAngle");
                element5.appendChild(element3);
                Element element6 = this.bitj.aaa(document, dex2.vkr, "SFWeaponRank");
                element5.appendChild(element6);
                Element element7 = this.bitj.aaa(document, dex2.ikd, "SFWeaponReach");
                element5.appendChild(element7);
                continue;
            }
            if (this.bitk.adz(dex2.vkp, SFResourceConstants.uge) || this.bitk.adz(dex2.vkp, SFResourceConstants.ugr)) {
                element5 = document.createElement("SFRangedWeapon");
                element.appendChild(element5);
                element4 = this.bitj.aaa(document, string2, "SFResourceName");
                element5.appendChild(element4);
                element3 = this.bitj.aaa(document, dex2.vkr, "SFWeaponRank");
                element5.appendChild(element3);
                continue;
            }
            if (!this.bitk.adz(dex2.vkp, SFResourceConstants.ugn) && !this.bitk.adz(dex2.vkp, SFResourceConstants.ugp)) continue;
            element5 = document.createElement("SFMageStaff");
            element.appendChild(element5);
            element4 = this.bitj.aaa(document, string2, "SFResourceName");
            element5.appendChild(element4);
            element3 = this.bitj.aaa(document, dex2.vkr, "SFWeaponRank");
            element5.appendChild(element3);
        }
        lrr.aaa(document, new lqo(string));
    }
}

