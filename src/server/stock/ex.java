// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import org.w3c.dom.Document;
import org.w3c.dom.Node;

public class ex {
    public boolean dq() {
        return this.A("worldbuilder/worldbuilder_configuration.xml");
    }

    public boolean A(String string) {
        jtz jtz2 = kqo.qL(hip.igT + string);
        if (!jtz2.exists()) {
            gdw gdw2 = new gdw();
            gdw2.bck();
            return false;
        }
        Document document = jqv.pL(string);
        if (document == null) {
            dkh.c(5, "spenefett.io.xml.config.SFWorldbuilderConfigParser", "parseConfigurationFile() : Invalid Document: [" + string + "]");
            return false;
        }
        try {
            this.a(document);
        }
        catch (Exception exception) {
            dkh.log("", exception);
            return false;
        }
        return true;
    }

    private void a(Document document) {
        Node node = jqv.f("SFConfiguration", document);
        if (node == null) {
            throw new ely("SFConfiguration");
        }
        String string = "OneClickObjectSelect";
        Node node2 = jqv.f(string, node);
        if (node2 != null) {
            act.agx = jqv.dQ(node2);
        } else {
            dkh.c(4, this.getClass().getName(), "getConfigData() : Could not Find Node = " + string);
        }
        string = "ShowThumbNails";
        node2 = jqv.f(string, node);
        if (node2 != null) {
            act.agy = jqv.dQ(node2);
        } else {
            dkh.c(4, this.getClass().getName(), "getConfigData() : Could not Find Node = " + string);
        }
        string = "SelectFromAll";
        node2 = jqv.f(string, node);
        if (node2 != null) {
            act.agz = jqv.dQ(node2);
        } else {
            dkh.c(4, this.getClass().getName(), "getConfigData() : Could not Find Node = " + string);
        }
        string = "OptimizeMeshForFullPreprocess";
        node2 = jqv.f(string, node);
        if (node2 != null) {
            act.agA = jqv.dQ(node2);
        } else {
            dkh.c(4, this.getClass().getName(), "getConfigData() : Could not Find Node = " + string);
        }
        string = "ShowPreProcessMessages";
        node2 = jqv.f(string, node);
        if (node2 != null) {
            act.agB = jqv.dQ(node2);
        } else {
            dkh.c(4, this.getClass().getName(), "getConfigData() : Could not Find Node = " + string);
        }
        string = "SetShaderOnSelect";
        node2 = jqv.f(string, node);
        if (node2 != null) {
            act.agC = jqv.dQ(node2);
        } else {
            dkh.c(4, this.getClass().getName(), "getConfigData() : Could not Find Node = " + string);
        }
        string = "SetLastLoadedObjectSelected";
        node2 = jqv.f(string, node);
        if (node2 != null) {
            act.agD = jqv.dQ(node2);
        } else {
            dkh.c(4, this.getClass().getName(), "getConfigData() : Could not Find Node = " + string);
        }
        string = "OnlyOneInstance";
        node2 = jqv.f(string, node);
        if (node2 != null) {
            act.agJ = jqv.dQ(node2);
        } else {
            dkh.c(4, this.getClass().getName(), "getConfigData() : Could not Find Node = " + string);
        }
        string = "PowerUser";
        node2 = jqv.f(string, node);
        if (node2 != null) {
            act.agK = jqv.dQ(node2);
        } else {
            dkh.c(4, this.getClass().getName(), "getConfigData() : Could not Find Node = " + string);
        }
        string = "ValidateQuests";
        node2 = jqv.f(string, node);
        if (node2 != null) {
            hip.iel = jqv.dQ(node2);
        }
        if ((node2 = jqv.f(string = "PreloadQuestResources", node)) != null) {
            hip.iem = jqv.dQ(node2);
        }
        if ((node2 = jqv.f(string = "MouseWheelSensitivity", node)) != null) {
            act.agF = jqv.dL(node2);
        } else {
            dkh.c(4, this.getClass().getName(), "getConfigData() : Could not Find Node = " + string);
        }
        string = "FrameDelay";
        node2 = jqv.f(string, node);
        if (node2 != null) {
            act.agE = jqv.dO(node2);
        } else {
            dkh.c(4, this.getClass().getName(), "getConfigData() : Could not Find Node = " + string);
        }
        string = "RandomRotateNatureObjects";
        node2 = jqv.f(string, node);
        if (node2 != null) {
            act.agH = jqv.dQ(node2);
        } else {
            dkh.c(4, this.getClass().getName(), "getConfigData() : Could not Find Node = " + string);
        }
    }
}

