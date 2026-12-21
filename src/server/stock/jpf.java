// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;

public class jpf {
    private hhc bBo = new hhc(0, 3);
    private Node VF;
    private Document pf = null;

    public void pH(String string) {
        if (string != null && !string.equals("")) {
            cuj cuj2 = new cuj();
            this.pf = cuj2.ajB();
            Element element = cuj2.a(this.pf, "SFInteractionInventory", this.bBo);
            this.pf.appendChild(element);
            gbw.b(this.pf, new jtz(string));
        }
    }

    public void b(String string, List list) {
        if (this.aj(new jtz(string))) {
            cuj cuj2 = new cuj();
            this.pf = cuj2.ajB();
            Element element = cuj2.a(this.pf, "SFInteractionInventory", this.bBo);
            this.pf.appendChild(element);
            for (int i2 = 0; i2 < list.size(); ++i2) {
                String string2 = (String)list.get(i2);
                Element element2 = this.pf.createElement("SFItemRepresentation");
                Element element3 = cuj2.a(this.pf, string2, "SFResourceName");
                element2.appendChild(element3);
                element.appendChild(element2);
            }
            gbw.b(this.pf, new jtz(string));
        }
    }

    private boolean aj(jtz jtz2) {
        try {
            this.pf = jqv.al(jtz2);
            this.VF = jqv.f("SFInteractionInventory", this.pf);
            if (this.VF != null) {
                return true;
            }
        }
        catch (Exception exception) {
            // empty catch block
        }
        return false;
    }
}

