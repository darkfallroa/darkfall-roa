// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.NodeList;

public class beh {
    private static final String azz = hip.igT + "/" + "xml-files/server/vendor/";
    private hhc bA = new hhc(0, 3);
    private NodeList cmh;

    public void a(String string, String string2, String string3, String string4, List list, List list2, List list3, List list4, String string5, String string6, boolean bl2) {
        Element element;
        int n2;
        int n3 = 0;
        cuj cuj2 = new cuj();
        Document document = cuj2.ajB();
        Element element2 = cuj2.a(document, "SFInteractionTemplate", this.bA);
        document.appendChild(element2);
        Element element3 = document.createElement("SFInteraction");
        element2.appendChild(element3);
        string = kqo.qR(string);
        Element element4 = cuj2.a(document, string, "InteractionResourceFile");
        element3.appendChild(element4);
        element4 = cuj2.a(document, string2, "InteractionName");
        element3.appendChild(element4);
        element4 = cuj2.a(document, string6, "NPCTypeName");
        element3.appendChild(element4);
        if (!string3.equals("")) {
            element4 = cuj2.a(document, Float.parseFloat(string3), "InteractionSellAdjustValue");
            element3.appendChild(element4);
        }
        if (!string4.equals("")) {
            element4 = cuj2.a(document, Float.parseFloat(string4), "InteractionBuyAdjustValue");
            element3.appendChild(element4);
        }
        if (bl2) {
            n3 |= 1;
        }
        element4 = document.createElement("VendorBehaviorList");
        element3.appendChild(element4);
        for (n2 = 0; n2 < list4.size(); ++n2) {
            element = cuj2.a(document, list4.get(n2).toString(), "VendorBehaviorTemplate");
            element4.appendChild(element);
        }
        element4 = document.createElement("InteractionBuySellInventoryList");
        element3.appendChild(element4);
        for (n2 = 0; n2 < list.size(); ++n2) {
            element = cuj2.a(document, list.get(n2).toString(), "InteractionBuySellInventoryFile");
            element4.appendChild(element);
            n3 |= 2;
        }
        element4 = document.createElement("TrainingList");
        element3.appendChild(element4);
        for (n2 = 0; n2 < list2.size(); ++n2) {
            element = cuj2.a(document, list2.get(n2).toString(), "TrainingItem");
            element4.appendChild(element);
            n3 |= 8;
        }
        element4 = document.createElement("InteractionQuestList");
        element3.appendChild(element4);
        for (n2 = 0; n2 < list3.size(); ++n2) {
            element = cuj2.a(document, list3.get(n2).toString(), "InteractionQuestFile");
            element4.appendChild(element);
            n3 |= 4;
        }
        element4 = cuj2.c(document, n3, "InteractionType");
        element3.appendChild(element4);
        gbw.b(document, new jtz(azz + "vendors/" + string5));
    }
}

