// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import org.w3c.dom.Document;
import org.w3c.dom.NamedNodeMap;
import org.w3c.dom.Node;
import spenefett.util.SFDarkfallConfig;

public class aac {
    private lqo abg;
    private Document abh;

    public boolean aad() {
        return this.aaa(SFDarkfallConfig.bprh + "xml-files/config/configuration_standalone_dflauncher.xml");
    }

    public boolean aaa(String string) {
        this.abg = new lqo(string);
        this.abh = null;
        try {
            this.abh = lrq.aan(this.abg);
        }
        catch (acn acn2) {
            acn2.printStackTrace();
        }
        if (this.abh == null) {
            nhv.aav(5, "SFConfigParser", "parseConfigurationFile() Invalid Document: [" + string + "]");
            return false;
        }
        return true;
    }

    public void aab(String string) {
        if (this.abh == null || this.abg == null) assert (false) : "Document not parsed, or ConfigFile == null !";
        Node node = lrq.aaa("SFConfiguration", (Node)this.abh);
        if (node == null) assert (false);
        Node node2 = lrq.aaa("ActiveZone", node);
        if (node2 != null) {
            if ((node2 = lqq.aas(node2)) == null) {
                assert (false);
                return;
            }
            node2.setNodeValue(string);
        }
    }

    public void aac(String string) {
        if (this.abh == null) assert (false) : "Document not parsed!";
        Node node = lrq.aaa("SFConfiguration", (Node)this.abh);
        if (node == null) assert (false);
        Node node2 = lrq.aaa("UserName", node);
        if (node2 != null) {
            if ((node2 = lqq.aas(node2)) == null) {
                assert (false);
                return;
            }
            node2.setNodeValue(string);
        }
    }

    public void aaa(boolean bl) {
        if (this.abh == null) assert (false) : "Document not parsed!";
        Node node = lrq.aaa("SFConfiguration", (Node)this.abh);
        if (node == null) assert (false);
        Node node2 = lrq.aaa("ChangeSkillDirectories", node);
        if (node2 != null) {
            if ((node2 = lqq.aat(node2)) == null) {
                assert (false);
                return;
            }
            node2.setNodeValue(Boolean.toString(bl));
        }
    }

    public void aad(String string) {
        if (this.abh == null) assert (false) : "Document not parsed!";
        Node node = lrq.aaa("SFConfiguration", (Node)this.abh);
        if (node == null) assert (false);
        Node node2 = lrq.aaa("WorldDataFile", node);
        if (node2 != null) {
            if ((node2 = lqq.aas(node2)) == null) {
                assert (false);
                return;
            }
            node2.setNodeValue(string);
        }
    }

    public void aab(boolean bl) {
        if (this.abh == null || this.abg == null) assert (false) : "Document not parsed, or ConfigFile == null !";
        Node node = lrq.aaa("SFConfiguration", (Node)this.abh);
        if (node == null) {
            assert (false);
            return;
        }
        Node node2 = lrq.aaa("EnableCharacterCreator", node);
        if (node2 != null) {
            if ((node2 = lqq.aat(node2)) == null) {
                assert (false);
                return;
            }
            node2.setNodeValue(Boolean.toString(bl));
        } else {
            nhv.aav(0, this.getClass().getName(), "setStartCharacterCreator : Creating new Node");
            lrs lrs2 = new lrs();
            node2 = lrs2.aaa(this.abh, bl, "EnableCharacterCreator");
            node.appendChild(node2);
        }
    }

    public void aac(boolean bl) {
        if (this.abh == null || this.abg == null) assert (false) : "Document not parsed, or ConfigFile == null !";
        Node node = lrq.aaa("SFConfiguration", (Node)this.abh);
        if (node == null) {
            assert (false);
            return;
        }
        Node node2 = lrq.aaa("UseEnvironmentSystem", node);
        if (node2 != null) {
            if ((node2 = lqq.aat(node2)) == null) {
                assert (false);
                return;
            }
            node2.setNodeValue(Boolean.toString(bl));
        } else {
            nhv.aav(0, this.getClass().getName(), "setStartCharacterCreator : Creating new Node");
            lrs lrs2 = new lrs();
            node2 = lrs2.aaa(this.abh, bl, "UseEnvironmentSystem");
            node.appendChild(node2);
        }
    }

    public void aaa(int n) {
        if (this.abh == null || this.abg == null) assert (false) : "Document not parsed, or ConfigFile == null !";
        Node node = lrq.aaa("SFConfiguration", (Node)this.abh);
        if (node == null) {
            assert (false);
            return;
        }
        Node node2 = lrq.aaa("EnvironmentRealsSecondsInGametimeSeconds", node);
        if (node2 != null) {
            if ((node2 = lqq.aau(node2)) == null) {
                assert (false);
                return;
            }
            node2.setNodeValue(Integer.toString(n));
        } else {
            nhv.aav(0, this.getClass().getName(), "setStartCharacterCreator : Creating new Node");
            lrs lrs2 = new lrs();
            node2 = lrs2.aaa(this.abh, n, "EnvironmentRealsSecondsInGametimeSeconds");
            node.appendChild(node2);
        }
    }

    public void aae(String string) {
        if (this.abh == null) assert (false) : "Document not parsed!";
        Node node = lrq.aaa("SFConfiguration", (Node)this.abh);
        if (node == null) {
            assert (false);
            return;
        }
        Node node2 = lrq.aaa("EnvironmentDefaultConfig", node);
        if (node2 != null) {
            if ((node2 = lqq.aas(node2)) == null) {
                assert (false);
                return;
            }
            node2.setNodeValue(string);
            return;
        }
        lrs lrs2 = new lrs();
        node2 = lrs2.aaa(this.abh, string, "EnvironmentDefaultConfig");
        node.appendChild(node2);
    }

    public void aae() {
        if (this.abh == null || this.abg == null) {
            assert (false) : "Document not parsed, or config is null!";
            return;
        }
        lrr.aaa(this.abh, this.abg);
    }

    public boolean aaf(String string) {
        String string2 = SFDarkfallConfig.bprh + "xml-files/zones/zones_distributor_config.xml";
        lqo lqo2 = new lqo(string2);
        Document document = null;
        try {
            document = lrq.aan(lqo2);
        }
        catch (acn acn2) {
            acn2.printStackTrace();
        }
        if (document == null) {
            nhv.aav(5, "SFConfigParser", "setActiveZoneInZonesDistributorConfig() Invalid Document: [" + string2 + "]");
            return false;
        }
        try {
            String string3 = "SFZoneConfig";
            Node node = lrq.aaa(string3, (Node)document);
            if (node == null) {
                nhv.aav(5, "SFDarkfallConfigManipulator", "setActiveZoneInZonesDistributorConfig() Could not find node: " + string3);
                return false;
            }
            string3 = "ActiveZones";
            Node node2 = lrq.aaa(string3, node);
            if (node2 == null) {
                nhv.aav(5, "SFDarkfallConfigManipulator", "setActiveZoneInZonesDistributorConfig() Could not find node: " + string3);
            }
            if ((node2 = lrq.aaa(string3 = "Zone", node2)) == null) {
                nhv.aav(5, "SFDarkfallConfigManipulator", "setActiveZoneInZonesDistributorConfig() Could not find node: " + string3);
                return false;
            }
            string3 = "Name";
            NamedNodeMap namedNodeMap = node2.getAttributes();
            if ((node2 = namedNodeMap.getNamedItem(string3)) == null) {
                nhv.aav(5, "SFDarkfallConfigManipulator", "setActiveZoneInZonesDistributorConfig() Could not find node: " + string3);
                return false;
            }
            node2.setNodeValue(string);
            lrr.aaa(document, lqo2);
        }
        catch (Exception exception) {
            nhv.aad("", exception);
            return false;
        }
        return true;
    }
}

