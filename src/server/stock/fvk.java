// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import org.w3c.dom.Document;
import org.w3c.dom.Node;

public class fvk {
    public boolean dq() {
        return this.A("xml-files/config/configuration.xml");
    }

    public boolean A(String string) {
        Document document = jqv.pL(string);
        if (document == null) {
            return false;
        }
        try {
            this.a(document);
        }
        catch (Exception exception) {
            return false;
        }
        return true;
    }

    private void a(Document document) {
        String string;
        float f2;
        Node node = jqv.f("SFConfiguration", document);
        if (node == null) {
            throw new ely("SFConfiguration");
        }
        Node node2 = jqv.f("UseSeveralObjectSpaceManagers", node);
        if (node2 != null) {
            boolean bl2;
            hip.ief = bl2 = jqv.dQ(node2);
        }
        if ((node2 = jqv.f("CreateAIObjectSpaceManager", node)) != null) {
            hip.ieg = jqv.dQ(node2);
        }
        if ((node2 = jqv.f("CreateClientObjectSpaceManager", node)) != null) {
            hip.ieh = jqv.dQ(node2);
        }
        if ((node2 = jqv.f("SkipGhostObject", node)) != null) {
            hip.iei = jqv.dQ(node2);
        }
        if ((node2 = jqv.f("ChangeSkillDirectories", node)) != null) {
            hip.iej = jqv.dQ(node2);
        }
        if ((node2 = jqv.f("UserName", node)) == null) {
            throw new ely("UserName Not found!");
        }
        String string2 = jqv.dJ(node2);
        if (string2 == null || string2.trim().equals("")) {
            throw new ely("UserName is invalid.");
        }
        ltp.cqN().oT(string2);
        node2 = jqv.f("WorldDataFile", node);
        if (node2 == null) {
            throw new ely("WorldDataFile Not found!");
        }
        hip.ieP = jqv.dJ(node2);
        node2 = jqv.f("WorldDataFileAI", node);
        if (node2 == null) {
            throw new ely("WorldDataFileAI Not found!");
        }
        hip.ieQ = jqv.dJ(node2);
        node2 = jqv.f("WorldBuilderMode", node);
        if (node2 == null) {
            throw new ely("WorldBuilderMode Not found!");
        }
        hip.iep = jqv.dQ(node2);
        node2 = jqv.f("WB_NormalSpeedMultiplyer", node);
        if (node2 != null) {
            float f3;
            hip.idS = f3 = jqv.dL(node2);
        }
        if ((node2 = jqv.f("WB_SuperSpeedMultiplyer", node)) != null) {
            float f4;
            hip.idT = f4 = jqv.dL(node2);
        }
        if ((node2 = jqv.f("UseDynamicLoading", node)) != null) {
            boolean bl3;
            hip.idX = bl3 = jqv.dQ(node2);
        }
        if ((node2 = jqv.f("UseLoadingScreen", node)) != null) {
            boolean bl4;
            erm.fyj = bl4 = jqv.dQ(node2);
        }
        if ((node2 = jqv.f("SpawnFromBindstones", node)) != null) {
            hip.idd = true;
        }
        if ((node2 = jqv.f("EnableCharacterCreator", node)) != null) {
            hip.fHv = jqv.dQ(node2);
        }
        if ((node2 = jqv.f("ActiveZone", node)) != null) {
            String string3;
            hip.idZ = string3 = jqv.dJ(node2);
        }
        if ((node2 = jqv.f("UseGUI", node)) != null) {
            boolean bl5;
            hip.ikb = bl5 = jqv.dQ(node2);
        }
        if ((node2 = jqv.f("UseNewGUI", node)) != null) {
            boolean bl6;
            hip.ika = bl6 = jqv.dQ(node2);
        }
        if ((node2 = jqv.f("EnableGuiExtraSpam", node)) != null) {
            boolean bl7;
            kcc.jZi = bl7 = jqv.dQ(node2);
        }
        if ((node2 = jqv.f("StartInitManager", node)) != null) {
            boolean bl8;
            hip.ieq = bl8 = jqv.dQ(node2);
        }
        if ((node2 = jqv.f("UseEnvironmentSystem", node)) != null) {
            boolean bl9;
            hip.ier = bl9 = jqv.dQ(node2);
        }
        if ((node2 = jqv.f("EnvironmentRealsSecondsInGametimeSeconds", node)) != null) {
            int n2 = jqv.dO(node2);
            hip.ikP = n2;
        }
        if ((node2 = jqv.f("EnvironmentDefaultConfig", node)) != null) {
            hip.ikO = jqv.dJ(node2);
        }
        if ((node2 = jqv.f("StartFullscreen", node)) != null) {
            boolean bl10;
            hip.ied = bl10 = jqv.dQ(node2);
        }
        if ((node2 = jqv.f("ResolutionWidth", node)) != null) {
            int n3;
            hip.idk = n3 = jqv.dO(node2);
        }
        if ((node2 = jqv.f("ResolutionHeight", node)) != null) {
            int n4;
            hip.idl = n4 = jqv.dO(node2);
        }
        if ((node2 = jqv.f("BrowserUrlBase", node)) != null) {
            String string4;
            hip.ikn = string4 = jqv.dJ(node2);
        }
        if ((node2 = jqv.f("BrowserUrlBoards", node)) != null) {
            String string5;
            hip.iko = string5 = jqv.dJ(node2);
        }
        if ((node2 = jqv.f("BrowserUrlClanBoards", node)) != null) {
            String string6;
            hip.ikp = string6 = jqv.dJ(node2);
        }
        if ((node2 = jqv.f("UseBoardManager", node)) != null) {
            boolean bl11;
            hip.ieu = bl11 = jqv.dQ(node2);
        }
        if ((node2 = jqv.f("LoadObjectSpecialEffectFiles", node)) != null) {
            boolean bl12;
            hip.idi = bl12 = jqv.dQ(node2);
        }
        if ((node2 = jqv.f("AreaOfInterestRadius", node)) != null && (f2 = jqv.dL(node2)) >= 5.0f) {
            ilx.iVK = f2;
        }
        if ((node2 = jqv.f("LoadDynamicAIFromLevel", node)) != null) {
            boolean bl13;
            hip.ieb = bl13 = jqv.dQ(node2);
        }
        if ((node2 = jqv.f("EnableQuickstart", node)) != null) {
            boolean bl14;
            hip.iec = bl14 = jqv.dQ(node2);
        }
        if ((node2 = jqv.f("ChangeTileCheckSeconds", node)) != null) {
            int n5;
            hip.idv = n5 = jqv.dO(node2);
        }
        if ((node2 = jqv.f("UseNewQuestGUI", node)) != null) {
            boolean bl15;
            hip.icT = bl15 = jqv.dQ(node2);
        }
        if ((node2 = jqv.f("GamelogicConfigFileName", node)) != null && (string = jqv.dJ(node2)) != null && !string.trim().equals("") && !string.equalsIgnoreCase("NULL")) {
            hip.igE = string;
        }
    }
}

