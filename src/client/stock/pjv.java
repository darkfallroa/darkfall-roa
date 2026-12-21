// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;
import spenefett.util.SFDarkfallConfig;
import spenefett.worldbuilder.gui.darkfall.object.npc.SFVendorTrainerDialog$ServiceTypes;

public class pjv {
    private static final String caja = SFDarkfallConfig.bprh + "/xml-files/server/vendor/";
    private nmk abms = new nmk(0, 3);
    private Node abmu;
    private NodeList caix;

    public void aaa(String string, List list, SFVendorTrainerDialog$ServiceTypes sFVendorTrainerDialog$ServiceTypes) {
        lrs lrs2 = new lrs();
        Document document = lrs2.qnj();
        Element element = lrs2.aaa(document, "Services", this.abms);
        document.appendChild(element);
        for (int i = 0; i < list.size(); ++i) {
            try {
                Element element2 = document.createElement("ServiceTemplate");
                plo plo2 = (plo)list.get(i);
                String string2 = plo2.caog.getText();
                String string3 = plo2.caoh.getSelectedItem().toString();
                String string4 = plo2.caoi.getText();
                Element element3 = lrs2.aaa(document, string2, "ServiceName");
                element2.appendChild(element3);
                element3 = lrs2.aaa(document, string3, "ServiceTarget");
                element2.appendChild(element3);
                if (!string4.equals("") && plo2.caoi.isEditable()) {
                    element3 = lrs2.aaa(document, string4, "ServiceCost");
                    element2.appendChild(element3);
                }
                element.appendChild(element2);
                continue;
            }
            catch (Exception exception) {
                exception.printStackTrace();
            }
        }
        switch (sFVendorTrainerDialog$ServiceTypes) {
            case TRAINING: {
                lrr.aaa(document, new lqo(caja + "trainingtemplates/" + string));
            }
        }
    }
}

