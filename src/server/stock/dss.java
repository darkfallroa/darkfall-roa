// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import org.w3c.dom.Document;
import org.w3c.dom.NamedNodeMap;
import org.w3c.dom.Node;

public class dss {
    private jtz eCX;
    private Document pf;

    public boolean dq() {
        return this.A(hip.igT + "xml-files/config/" + "configuration_standalone_dflauncher.xml");
    }

    public boolean A(String string) {
        this.eCX = new jtz(string);
        this.pf = null;
        try {
            this.pf = jqv.al(this.eCX);
        }
        catch (kfc kfc2) {
            kfc2.printStackTrace();
        }
        if (this.pf == null) {
            dkh.c(5, "SFConfigParser", "parseConfigurationFile() Invalid Document: [" + string + "]");
            return false;
        }
        return true;
    }

    public void gS(String string) {
        if (this.pf == null || this.eCX == null) assert (false) : "Document not parsed, or ConfigFile == null !";
        Node node = jqv.f("SFConfiguration", this.pf);
        if (node == null) assert (false);
        Node node2 = jqv.f("ActiveZone", node);
        if (node2 != null) {
            if ((node2 = kqo.m(node2)) == null) {
                assert (false);
                return;
            }
            node2.setNodeValue(string);
        }
    }

    public void gT(String string) {
        if (this.pf == null) assert (false) : "Document not parsed!";
        Node node = jqv.f("SFConfiguration", this.pf);
        if (node == null) assert (false);
        Node node2 = jqv.f("UserName", node);
        if (node2 != null) {
            if ((node2 = kqo.m(node2)) == null) {
                assert (false);
                return;
            }
            node2.setNodeValue(string);
        }
    }

    public void fE(boolean bl2) {
        if (this.pf == null) assert (false) : "Document not parsed!";
        Node node = jqv.f("SFConfiguration", this.pf);
        if (node == null) assert (false);
        Node node2 = jqv.f("ChangeSkillDirectories", node);
        if (node2 != null) {
            if ((node2 = kqo.eD(node2)) == null) {
                assert (false);
                return;
            }
            node2.setNodeValue(Boolean.toString(bl2));
        }
    }

    public void gU(String string) {
        if (this.pf == null) assert (false) : "Document not parsed!";
        Node node = jqv.f("SFConfiguration", this.pf);
        if (node == null) assert (false);
        Node node2 = jqv.f("WorldDataFile", node);
        if (node2 != null) {
            if ((node2 = kqo.m(node2)) == null) {
                assert (false);
                return;
            }
            node2.setNodeValue(string);
        }
    }

    public void fF(boolean bl2) {
        if (this.pf == null || this.eCX == null) assert (false) : "Document not parsed, or ConfigFile == null !";
        Node node = jqv.f("SFConfiguration", this.pf);
        if (node == null) {
            assert (false);
            return;
        }
        Node node2 = jqv.f("EnableCharacterCreator", node);
        if (node2 != null) {
            if ((node2 = kqo.eD(node2)) == null) {
                assert (false);
                return;
            }
            node2.setNodeValue(Boolean.toString(bl2));
        } else {
            dkh.c(0, this.getClass().getName(), "setStartCharacterCreator : Creating new Node");
            cuj cuj2 = new cuj();
            node2 = cuj2.a(this.pf, bl2, "EnableCharacterCreator");
            node.appendChild(node2);
        }
    }

    public void fG(boolean bl2) {
        if (this.pf == null || this.eCX == null) assert (false) : "Document not parsed, or ConfigFile == null !";
        Node node = jqv.f("SFConfiguration", this.pf);
        if (node == null) {
            assert (false);
            return;
        }
        Node node2 = jqv.f("UseEnvironmentSystem", node);
        if (node2 != null) {
            if ((node2 = kqo.eD(node2)) == null) {
                assert (false);
                return;
            }
            node2.setNodeValue(Boolean.toString(bl2));
        } else {
            dkh.c(0, this.getClass().getName(), "setStartCharacterCreator : Creating new Node");
            cuj cuj2 = new cuj();
            node2 = cuj2.a(this.pf, bl2, "UseEnvironmentSystem");
            node.appendChild(node2);
        }
    }

    public void oK(int n2) {
        if (this.pf == null || this.eCX == null) assert (false) : "Document not parsed, or ConfigFile == null !";
        Node node = jqv.f("SFConfiguration", this.pf);
        if (node == null) {
            assert (false);
            return;
        }
        Node node2 = jqv.f("EnvironmentRealsSecondsInGametimeSeconds", node);
        if (node2 != null) {
            if ((node2 = kqo.bm(node2)) == null) {
                assert (false);
                return;
            }
            node2.setNodeValue(Integer.toString(n2));
        } else {
            dkh.c(0, this.getClass().getName(), "setStartCharacterCreator : Creating new Node");
            cuj cuj2 = new cuj();
            node2 = cuj2.c(this.pf, n2, "EnvironmentRealsSecondsInGametimeSeconds");
            node.appendChild(node2);
        }
    }

    public void gV(String string) {
        if (this.pf == null) assert (false) : "Document not parsed!";
        Node node = jqv.f("SFConfiguration", this.pf);
        if (node == null) {
            assert (false);
            return;
        }
        Node node2 = jqv.f("EnvironmentDefaultConfig", node);
        if (node2 != null) {
            if ((node2 = kqo.m(node2)) == null) {
                assert (false);
                return;
            }
            node2.setNodeValue(string);
            return;
        }
        cuj cuj2 = new cuj();
        node2 = cuj2.a(this.pf, string, "EnvironmentDefaultConfig");
        node.appendChild(node2);
    }

    public void auh() {
        if (this.pf == null || this.eCX == null) {
            assert (false) : "Document not parsed, or config is null!";
            return;
        }
        gbw.b(this.pf, this.eCX);
    }

    public boolean gW(String string) {
        String string2 = hip.igT + "xml-files/zones/" + "zones_distributor_config.xml";
        jtz jtz2 = new jtz(string2);
        Document document = null;
        try {
            document = jqv.al(jtz2);
        }
        catch (kfc kfc2) {
            kfc2.printStackTrace();
        }
        if (document == null) {
            dkh.c(5, "SFConfigParser", "setActiveZoneInZonesDistributorConfig() Invalid Document: [" + string2 + "]");
            return false;
        }
        try {
            String string3 = "SFZoneConfig";
            Node node = jqv.f(string3, document);
            if (node == null) {
                dkh.c(5, "SFDarkfallConfigManipulator", "setActiveZoneInZonesDistributorConfig() Could not find node: " + string3);
                return false;
            }
            string3 = "ActiveZones";
            Node node2 = jqv.f(string3, node);
            if (node2 == null) {
                dkh.c(5, "SFDarkfallConfigManipulator", "setActiveZoneInZonesDistributorConfig() Could not find node: " + string3);
            }
            if ((node2 = jqv.f(string3 = "Zone", node2)) == null) {
                dkh.c(5, "SFDarkfallConfigManipulator", "setActiveZoneInZonesDistributorConfig() Could not find node: " + string3);
                return false;
            }
            string3 = "Name";
            NamedNodeMap namedNodeMap = node2.getAttributes();
            if ((node2 = namedNodeMap.getNamedItem(string3)) == null) {
                dkh.c(5, "SFDarkfallConfigManipulator", "setActiveZoneInZonesDistributorConfig() Could not find node: " + string3);
                return false;
            }
            node2.setNodeValue(string);
            gbw.b(document, jtz2);
        }
        catch (Exception exception) {
            dkh.log("", exception);
            return false;
        }
        return true;
    }
}

