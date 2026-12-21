// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.NodeList;
import spenefett.util.SFDarkfallConfig;

public class pln {
    private static final String caof = SFDarkfallConfig.bprh + "/xml-files/server/vendor/";
    private nmk abms = new nmk(0, 3);
    private NodeList caix;

    public void aaa(String string, String string2, String string3, String string4, List list, List list2, List list3, List list4, String string5, String string6, boolean bl) {
        Element element;
        int n;
        int n2 = 0;
        lrs lrs2 = new lrs();
        Document document = lrs2.qnj();
        Element element2 = lrs2.aaa(document, "SFInteractionTemplate", this.abms);
        document.appendChild(element2);
        Element element3 = document.createElement("SFInteraction");
        element2.appendChild(element3);
        string = lqq.bfj(string);
        Element element4 = lrs2.aaa(document, string, "InteractionResourceFile");
        element3.appendChild(element4);
        element4 = lrs2.aaa(document, string2, "InteractionName");
        element3.appendChild(element4);
        element4 = lrs2.aaa(document, string6, "NPCTypeName");
        element3.appendChild(element4);
        if (!string3.equals("")) {
            element4 = lrs2.aaa(document, Float.parseFloat(string3), "InteractionSellAdjustValue");
            element3.appendChild(element4);
        }
        if (!string4.equals("")) {
            element4 = lrs2.aaa(document, Float.parseFloat(string4), "InteractionBuyAdjustValue");
            element3.appendChild(element4);
        }
        if (bl) {
            n2 |= 1;
        }
        element4 = document.createElement("VendorBehaviorList");
        element3.appendChild(element4);
        for (n = 0; n < list4.size(); ++n) {
            element = lrs2.aaa(document, list4.get(n).toString(), "VendorBehaviorTemplate");
            element4.appendChild(element);
        }
        element4 = document.createElement("InteractionBuySellInventoryList");
        element3.appendChild(element4);
        for (n = 0; n < list.size(); ++n) {
            element = lrs2.aaa(document, list.get(n).toString(), "InteractionBuySellInventoryFile");
            element4.appendChild(element);
            n2 |= 2;
        }
        element4 = document.createElement("TrainingList");
        element3.appendChild(element4);
        for (n = 0; n < list2.size(); ++n) {
            element = lrs2.aaa(document, list2.get(n).toString(), "TrainingItem");
            element4.appendChild(element);
            n2 |= 8;
        }
        element4 = document.createElement("InteractionQuestList");
        element3.appendChild(element4);
        for (n = 0; n < list3.size(); ++n) {
            element = lrs2.aaa(document, list3.get(n).toString(), "InteractionQuestFile");
            element4.appendChild(element);
            n2 |= 4;
        }
        element4 = lrs2.aaa(document, n2, "InteractionType");
        element3.appendChild(element4);
        lrr.aaa(document, new lqo(caof + "vendors/" + string5));
    }
}

