// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;
import spenefett.worldbuilder.gui.darkfall.object.npc.SFVendorTrainerDialog$ServiceTypes;

public class bvc {
    private static final String path = hip.igT + "/" + "xml-files/server/vendor/";
    private hhc bA = new hhc(0, 3);
    private Node VF;
    private NodeList cmh;

    public void a(String string, List list, SFVendorTrainerDialog$ServiceTypes sFVendorTrainerDialog$ServiceTypes) {
        cuj cuj2 = new cuj();
        Document document = cuj2.ajB();
        Element element = cuj2.a(document, "Services", this.bA);
        document.appendChild(element);
        for (int i2 = 0; i2 < list.size(); ++i2) {
            try {
                Element element2 = document.createElement("ServiceTemplate");
                dxn dxn2 = (dxn)list.get(i2);
                String string2 = dxn2.eJE.getText();
                String string3 = dxn2.eJF.getSelectedItem().toString();
                String string4 = dxn2.eJG.getText();
                Element element3 = cuj2.a(document, string2, "ServiceName");
                element2.appendChild(element3);
                element3 = cuj2.a(document, string3, "ServiceTarget");
                element2.appendChild(element3);
                if (!string4.equals("") && dxn2.eJG.isEditable()) {
                    element3 = cuj2.a(document, string4, "ServiceCost");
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
                gbw.b(document, new jtz(path + "trainingtemplates/" + string));
            }
        }
    }
}

