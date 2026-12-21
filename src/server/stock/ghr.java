// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import org.w3c.dom.Attr;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;

public class ghr {
    private jtz eCX;
    private Document pf;

    public void bey() {
        this.kt(hip.igT + "xml-files/config/" + "gamelogic_configuration_dflauncher.xml");
    }

    public void kt(String string) {
        this.eCX = new jtz(string);
        try {
            this.pf = jqv.al(this.eCX);
        }
        catch (kfc kfc2) {
            kfc2.printStackTrace();
        }
        if (this.pf == null) {
            return;
        }
    }

    public void kj(boolean bl2) {
        if (this.pf == null) assert (false) : "Document not parsed!";
        Node node = jqv.f("XML", this.pf);
        if (node == null) assert (false);
        Node node2 = jqv.f("EnableIdle", node);
        if (node2 != null) {
            if ((node2 = kqo.eD(node2)) == null) {
                assert (false);
                return;
            }
            node2.setNodeValue(Boolean.toString(bl2));
        }
    }

    public void kk(boolean bl2) {
        if (this.pf == null) assert (false) : "Document not parsed!";
        Node node = jqv.f("XML", this.pf);
        if (node == null) assert (false);
        Node node2 = jqv.f("EnableGlobalSpawning", node);
        if (node2 != null) {
            if ((node2 = kqo.eD(node2)) == null) {
                assert (false);
                return;
            }
            node2.setNodeValue(Boolean.toString(bl2));
        }
    }

    public void kl(boolean bl2) {
        if (this.pf == null) assert (false) : "Document not parsed!";
        Node node = jqv.f("XML", this.pf);
        if (node == null) assert (false);
        Node node2 = jqv.f("EnableBattleRoyal", node);
        if (node2 != null) {
            if ((node2 = kqo.eD(node2)) == null) {
                assert (false);
                return;
            }
            node2.setNodeValue(Boolean.toString(bl2));
        }
    }

    public void a(String string, ft[] ftArray) {
        Object object3;
        if (this.pf == null || this.eCX == null) assert (false) : "Document not parsed, or ConfigFile == null !";
        Node node = jqv.f("XML", this.pf);
        if (node == null) {
            assert (false);
            return;
        }
        List list = jqv.h("SFUserEquipment", node);
        Object object2 = null;
        if (!list.isEmpty()) {
            for (Object object3 : list) {
                ft[] ftArray2 = jqv.f("SFUserName", (Node)object3);
                if (ftArray2 == null) {
                    assert (false) : "Invalid Document!";
                    return;
                }
                String string2 = jqv.dJ((Node)ftArray2);
                if (!string2.equalsIgnoreCase(string)) continue;
                object2 = object3;
                break;
            }
        }
        Element element = this.pf.createElement("SFUserEquipment");
        if (object2 != null) {
            node.replaceChild(element, (Node)object2);
        } else {
            node.appendChild(element);
        }
        object3 = new cuj();
        element.appendChild(((cuj)object3).a(this.pf, string, "SFUserName"));
        if (ftArray != null) {
            for (ft ft2 : ftArray) {
                Element element2 = ((cuj)object3).a(this.pf, ft2.getResourceName(), "SFResourceName");
                if (ft2.jX) {
                    Attr attr = this.pf.createAttribute("Attach");
                    attr.setNodeValue("true");
                    element2.setAttributeNode(attr);
                }
                element.appendChild(element2);
            }
        }
    }

    public void km(boolean bl2) {
        if (this.pf == null || this.eCX == null) assert (false) : "Document not parsed, or ConfigFile == null !";
        Node node = jqv.f("XML", this.pf);
        if (node == null) assert (false);
        Node node2 = jqv.f("EnableGlobalRegeneration", node);
        if (node2 != null) {
            if ((node2 = kqo.eD(node2)) == null) {
                assert (false);
                return;
            }
            node2.setNodeValue(Boolean.toString(bl2));
        }
    }

    public void auh() {
        if (this.pf == null || this.eCX == null) {
            assert (false) : "Document not parsed, or config is null!";
            return;
        }
        gbw.b(this.pf, this.eCX);
    }
}

