// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import org.w3c.dom.Document;
import org.w3c.dom.Node;
import spenefett.util.SFDarkfallConfig;
import spenefett.worldbuilder.SFWorldbuilderGlobals;

public class pye {
    public boolean aad() {
        return this.aaa("worldbuilder/worldbuilder_configuration.xml");
    }

    public boolean aaa(String string) {
        lqo lqo2 = lqq.bfd(SFDarkfallConfig.bprh + string);
        if (!lqo2.exists()) {
            pyf pyf2 = new pyf();
            pyf2.ugz();
            return false;
        }
        Document document = lrq.bfx(string);
        if (document == null) {
            nhv.aav(5, "spenefett.io.xml.config.SFWorldbuilderConfigParser", "parseConfigurationFile() : Invalid Document: [" + string + "]");
            return false;
        }
        try {
            this.aad(document);
        }
        catch (Exception exception) {
            nhv.aad("", exception);
            return false;
        }
        return true;
    }

    private void aad(Document document) {
        Node node = lrq.aaa("SFConfiguration", (Node)document);
        if (node == null) {
            throw new acm("SFConfiguration");
        }
        String string = "OneClickObjectSelect";
        Node node2 = lrq.aaa(string, node);
        if (node2 != null) {
            SFWorldbuilderGlobals.bvwr = lrq.abf(node2);
        } else {
            nhv.aav(4, this.getClass().getName(), "getConfigData() : Could not Find Node = " + string);
        }
        string = "ShowThumbNails";
        node2 = lrq.aaa(string, node);
        if (node2 != null) {
            SFWorldbuilderGlobals.bvws = lrq.abf(node2);
        } else {
            nhv.aav(4, this.getClass().getName(), "getConfigData() : Could not Find Node = " + string);
        }
        string = "SelectFromAll";
        node2 = lrq.aaa(string, node);
        if (node2 != null) {
            SFWorldbuilderGlobals.bvwt = lrq.abf(node2);
        } else {
            nhv.aav(4, this.getClass().getName(), "getConfigData() : Could not Find Node = " + string);
        }
        string = "OptimizeMeshForFullPreprocess";
        node2 = lrq.aaa(string, node);
        if (node2 != null) {
            SFWorldbuilderGlobals.bvwu = lrq.abf(node2);
        } else {
            nhv.aav(4, this.getClass().getName(), "getConfigData() : Could not Find Node = " + string);
        }
        string = "ShowPreProcessMessages";
        node2 = lrq.aaa(string, node);
        if (node2 != null) {
            SFWorldbuilderGlobals.bvwv = lrq.abf(node2);
        } else {
            nhv.aav(4, this.getClass().getName(), "getConfigData() : Could not Find Node = " + string);
        }
        string = "SetShaderOnSelect";
        node2 = lrq.aaa(string, node);
        if (node2 != null) {
            SFWorldbuilderGlobals.bvww = lrq.abf(node2);
        } else {
            nhv.aav(4, this.getClass().getName(), "getConfigData() : Could not Find Node = " + string);
        }
        string = "SetLastLoadedObjectSelected";
        node2 = lrq.aaa(string, node);
        if (node2 != null) {
            SFWorldbuilderGlobals.bvwx = lrq.abf(node2);
        } else {
            nhv.aav(4, this.getClass().getName(), "getConfigData() : Could not Find Node = " + string);
        }
        string = "OnlyOneInstance";
        node2 = lrq.aaa(string, node);
        if (node2 != null) {
            SFWorldbuilderGlobals.bvxd = lrq.abf(node2);
        } else {
            nhv.aav(4, this.getClass().getName(), "getConfigData() : Could not Find Node = " + string);
        }
        string = "PowerUser";
        node2 = lrq.aaa(string, node);
        if (node2 != null) {
            SFWorldbuilderGlobals.bvxe = lrq.abf(node2);
        } else {
            nhv.aav(4, this.getClass().getName(), "getConfigData() : Could not Find Node = " + string);
        }
        string = "ValidateQuests";
        node2 = lrq.aaa(string, node);
        if (node2 != null) {
            SFDarkfallConfig.bple = lrq.abf(node2);
        }
        if ((node2 = lrq.aaa(string = "PreloadQuestResources", node)) != null) {
            SFDarkfallConfig.bplf = lrq.abf(node2);
        }
        if ((node2 = lrq.aaa(string = "MouseWheelSensitivity", node)) != null) {
            SFWorldbuilderGlobals.bvwz = lrq.aba(node2);
        } else {
            nhv.aav(4, this.getClass().getName(), "getConfigData() : Could not Find Node = " + string);
        }
        string = "FrameDelay";
        node2 = lrq.aaa(string, node);
        if (node2 != null) {
            SFWorldbuilderGlobals.bvwy = lrq.abd(node2);
        } else {
            nhv.aav(4, this.getClass().getName(), "getConfigData() : Could not Find Node = " + string);
        }
        string = "RandomRotateNatureObjects";
        node2 = lrq.aaa(string, node);
        if (node2 != null) {
            SFWorldbuilderGlobals.bvxb = lrq.abf(node2);
        } else {
            nhv.aav(4, this.getClass().getName(), "getConfigData() : Could not Find Node = " + string);
        }
    }
}

