// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import org.w3c.dom.Document;
import org.w3c.dom.Node;
import spenefett.gamelogic.framework.clientcontrol.SFSubscriptionConstants;
import spenefett.gamelogic.framework.object.ai.util.SFAIConstants;
import spenefett.gamelogic.framework.objectspace.SFClientStateInfo;
import spenefett.util.SFDarkfallConfig;

public class lry {
    public boolean aad() {
        return this.aaa("xml-files/config/configuration.xml");
    }

    public boolean aaa(String string) {
        Document document = lrq.bfx(string);
        if (document == null) {
            return false;
        }
        try {
            this.aad(document);
        }
        catch (Exception exception) {
            return false;
        }
        return true;
    }

    private void aad(Document document) {
        String string;
        float f;
        String string2;
        String string3;
        String string4;
        String string5;
        String string6;
        String string7;
        String string8;
        Node node = lrq.aaa("SFConfiguration", (Node)document);
        if (node == null) {
            throw new acm("SFConfiguration");
        }
        Node node2 = lrq.aaa("UseSeveralObjectSpaceManagers", node);
        if (node2 != null) {
            boolean bl;
            SFDarkfallConfig.bpky = bl = lrq.abf(node2);
        }
        if ((node2 = lrq.aaa("CreateAIObjectSpaceManager", node)) != null) {
            SFDarkfallConfig.bpkz = lrq.abf(node2);
        }
        if ((node2 = lrq.aaa("CreateClientObjectSpaceManager", node)) != null) {
            SFDarkfallConfig.bpla = lrq.abf(node2);
        }
        if ((node2 = lrq.aaa("SkipGhostObject", node)) != null) {
            SFDarkfallConfig.bplb = lrq.abf(node2);
        }
        if ((node2 = lrq.aaa("DevFastBoot", node)) != null && (SFDarkfallConfig.ccgl = lrq.abf(node2))) {
            nhv.aav(3, "SFConfigParser", "parseConfigurationFile() : DevFastBoot ENABLED (run config) - distributor will skip vendors/guards/npc-cities.");
        }
        if ((node2 = lrq.aaa("ChangeSkillDirectories", node)) != null) {
            SFDarkfallConfig.bplc = lrq.abf(node2);
        }
        if ((node2 = lrq.aaa("UserName", node)) == null) {
            throw new acm("UserName Not found!");
        }
        String string9 = lrq.aay(node2);
        if (string9 == null || string9.trim().equals("")) {
            throw new acm("UserName is invalid.");
        }
        SFClientStateInfo.kaj().asr(string9);
        node2 = lrq.aaa("WorldDataFile", node);
        if (node2 == null) {
            throw new acm("WorldDataFile Not found!");
        }
        SFDarkfallConfig.bpmi = lrq.aay(node2);
        node2 = lrq.aaa("WorldDataFileAI", node);
        if (node2 == null) {
            throw new acm("WorldDataFileAI Not found!");
        }
        SFDarkfallConfig.bpmj = lrq.aay(node2);
        node2 = lrq.aaa("WorldBuilderMode", node);
        if (node2 == null) {
            throw new acm("WorldBuilderMode Not found!");
        }
        SFDarkfallConfig.bpli = lrq.abf(node2);
        node2 = lrq.aaa("WB_NormalSpeedMultiplyer", node);
        if (node2 != null) {
            float f2;
            SFDarkfallConfig.bpkl = f2 = lrq.aba(node2);
        }
        if ((node2 = lrq.aaa("WB_SuperSpeedMultiplyer", node)) != null) {
            float f3;
            SFDarkfallConfig.bpkm = f3 = lrq.aba(node2);
        }
        if ((node2 = lrq.aaa("UseDynamicLoading", node)) != null) {
            boolean bl;
            SFDarkfallConfig.bpkq = bl = lrq.abf(node2);
        }
        if ((node2 = lrq.aaa("UseLoadingScreen", node)) != null) {
            boolean bl;
            cgc.ova = bl = lrq.abf(node2);
        }
        if ((node2 = lrq.aaa("SpawnFromBindstones", node)) != null) {
            SFDarkfallConfig.bpit = true;
        }
        if ((node2 = lrq.aaa("EnableCharacterCreator", node)) != null) {
            SFDarkfallConfig.aat = lrq.abf(node2);
        }
        if ((node2 = lrq.aaa("ActiveZone", node)) != null) {
            String string10;
            SFDarkfallConfig.bpks = string10 = lrq.aay(node2);
        }
        if ((node2 = lrq.aaa("StorageNodeCount", node)) != null) {
            nju.cjmh = lrq.abd(node2);
            nhv.aav(3, "SFConfigParser", "getConfigData() StorageNodeCount = " + nju.cjmh);
        }
        if ((node2 = lrq.aaa("InstanceNode", node)) != null) {
            nju.cjmg = lrq.abf(node2);
        }
        if ((node2 = lrq.aaa("InstancePersistCharacter", node)) != null) {
            nhv.aav(3, "SFConfigParser", "getConfigData() InstancePersistCharacter = " + nju.cjvd + ((nju.cjvd = lrq.abf(node2)) ? " - what happens in this instance is written back to the character." : " - nothing done in this instance is kept."));
        }
        if ((node2 = lrq.aaa("InstancePersistItems", node)) != null) {
            nhv.aav(3, "SFConfigParser", "getConfigData() InstancePersistItems = " + nju.cyjy + ((nju.cyjy = lrq.abf(node2)) ? " - items and currency changed in this instance are written back." : " - items and currency stay behind when a character leaves this instance."));
        }
        if ((node2 = lrq.aaa("ChatRelayEnabled", node)) != null) {
            nju.cyjz = lrq.abf(node2);
            nhv.aav(3, "SFConfigParser", "getConfigData() ChatRelayEnabled = " + nju.cyjz);
        }
        if ((node2 = lrq.aaa("InstanceLeaseChecks", node)) != null) {
            nju.cjmj = lrq.abf(node2);
        }
        if ((node2 = lrq.aaa("InstanceSatelliteAddress", node)) != null && (string8 = lrq.aay(node2)) != null && !string8.trim().equals("")) {
            nju.cjmm = string8.trim();
            nhv.aav(3, "SFConfigParser", "getConfigData() InstanceSatelliteAddress = " + nju.cjmm + " - BTR arena entries will TRANSFER to this satellite instead of teleporting locally.");
        }
        if ((node2 = lrq.aaa("InstanceHomeAddress", node)) != null && (string7 = lrq.aay(node2)) != null && !string7.trim().equals("")) {
            nju.cjmn = string7.trim();
            nhv.aav(3, "SFConfigParser", "getConfigData() InstanceHomeAddress = " + nju.cjmn + " - leaving the instance will RETURN the character to this cluster.");
        }
        if ((node2 = lrq.aaa("InstanceSatelliteID", node)) != null && (string6 = lrq.aay(node2)) != null && !string6.trim().equals("")) {
            nju.cjmo = string6.trim();
            nhv.aav(3, "SFConfigParser", "getConfigData() InstanceSatelliteID = " + nju.cjmo);
        }
        if ((node2 = lrq.aaa("InstanceSatelliteTile", node)) != null && (string5 = lrq.aay(node2)) != null && !string5.trim().equals("")) {
            nju.cjmp = string5.trim();
            nhv.aav(3, "SFConfigParser", "getConfigData() InstanceSatelliteTile = " + nju.cjmp);
        }
        if ((node2 = lrq.aaa("InstanceSatelliteRegion", node)) != null && (string4 = lrq.aay(node2)) != null && !string4.trim().equals("")) {
            nju.cjmq = string4.trim().toLowerCase();
            nhv.aav(3, "SFConfigParser", "getConfigData() InstanceSatelliteRegion = " + nju.cjmq);
        }
        if ((node2 = lrq.aaa("InstanceHostMaxMatches", node)) != null) {
            nhv.aav(3, "SFConfigParser", "getConfigData() InstanceHostMaxMatches = " + nju.cjmt + ((nju.cjmt = lrq.abd(node2)) < 0 ? " - this satellite is DRAINED: it takes no new matches." : ""));
        }
        if ((node2 = lrq.aaa("InstanceSkillLevelCap", node)) != null) {
            nhv.aav(3, "SFConfigParser", "getConfigData() InstanceSkillLevelCap = " + nju.cyka + ((nju.cyka = lrq.abd(node2)) > 0 ? " - skills stop advancing at this level on this instance." : " - no skill cap."));
        }
        if ((node2 = lrq.aaa("InstanceLeaseStaleSeconds", node)) != null) {
            int n = lrq.abd(node2);
            if (n > 0) {
                nju.cjmk = (long)n * 1000L;
            } else {
                nhv.aav(5, "SFConfigParser", "getConfigData() Invalid InstanceLeaseStaleSeconds = " + n + ", keeping default " + nju.cjmk / 1000L);
            }
        }
        if ((node2 = lrq.aaa("TutorialSatelliteAddress", node)) != null && (string3 = lrq.aay(node2)) != null && !string3.trim().equals("")) {
            nju.cjqh = string3.trim();
            nhv.aav(3, "SFConfigParser", "getConfigData() TutorialSatelliteAddress = " + nju.cjqh + " - tutorial-island entrants will be REDIRECTED to this satellite at login.");
        }
        if ((node2 = lrq.aaa("TutorialSatelliteID", node)) != null && (string2 = lrq.aay(node2)) != null && !string2.trim().equals("")) {
            nju.cjqi = string2.trim();
            nhv.aav(3, "SFConfigParser", "getConfigData() TutorialSatelliteID = " + nju.cjqi);
        }
        if ((node2 = lrq.aaa("TutorialIslandReturnAllowed", node)) != null) {
            nju.clmy = lrq.abf(node2);
        }
        nhv.aav(3, "SFConfigParser", "getConfigData() TutorialIslandReturnAllowed = " + nju.clmy + (node2 != null ? " (from config)" : " (default)") + (nju.clmy ? " - the tutorial archipelago is OPEN: departed players are not ejected and may travel back." : " - the tutorial archipelago is ONE-WAY: departed players are ejected and cannot travel back."));
        node2 = lrq.aaa("InstanceGamelogicNodeCount", node);
        if (node2 != null) {
            int n = lrq.abd(node2);
            if (n > 0) {
                nju.cjmi = n;
            } else {
                nhv.aav(5, "SFConfigParser", "getConfigData() Invalid InstanceGamelogicNodeCount = " + n + ", keeping default " + nju.cjmi);
            }
        }
        if ((node2 = lrq.aaa("InstanceSpawnX", node)) != null) {
            nju.cjmu = lrq.aba(node2);
        }
        if ((node2 = lrq.aaa("InstanceSpawnY", node)) != null) {
            nju.cjmv = lrq.aba(node2);
        }
        if ((node2 = lrq.aaa("InstanceSpawnZ", node)) != null) {
            nju.cjmw = lrq.aba(node2);
        }
        if ((node2 = lrq.aaa("AIEnableThreatTable", node)) != null) {
            SFAIConstants.cdyo = lrq.abf(node2);
        }
        if ((node2 = lrq.aaa("AIEnableGroupStrategy", node)) != null) {
            SFAIConstants.cdyx = lrq.abf(node2);
        }
        if ((node2 = lrq.aaa("AIEnableMobFear", node)) != null) {
            SFAIConstants.cdyy = lrq.abf(node2);
        }
        if ((node2 = lrq.aaa("AIEnableAntiCircleTurn", node)) != null) {
            SFAIConstants.cdzd = lrq.abf(node2);
        }
        if ((node2 = lrq.aaa("UseGUI", node)) != null) {
            boolean bl;
            SFDarkfallConfig.bpye = bl = lrq.abf(node2);
        }
        if ((node2 = lrq.aaa("UseNewGUI", node)) != null) {
            boolean bl;
            SFDarkfallConfig.bpyd = bl = lrq.abf(node2);
        }
        if ((node2 = lrq.aaa("EnableGuiExtraSpam", node)) != null) {
            boolean bl;
            hpj.ammq = bl = lrq.abf(node2);
        }
        if ((node2 = lrq.aaa("StartInitManager", node)) != null) {
            boolean bl;
            SFDarkfallConfig.bplj = bl = lrq.abf(node2);
        }
        if ((node2 = lrq.aaa("UseEnvironmentSystem", node)) != null) {
            boolean bl;
            SFDarkfallConfig.bplk = bl = lrq.abf(node2);
        }
        if ((node2 = lrq.aaa("EnvironmentRealsSecondsInGametimeSeconds", node)) != null) {
            int n = lrq.abd(node2);
            SFDarkfallConfig.bpzt = n;
        }
        if ((node2 = lrq.aaa("EnvironmentDefaultConfig", node)) != null) {
            SFDarkfallConfig.bpzs = lrq.aay(node2);
        }
        if ((node2 = lrq.aaa("StartFullscreen", node)) != null) {
            boolean bl;
            SFDarkfallConfig.bpkw = bl = lrq.abf(node2);
        }
        if ((node2 = lrq.aaa("ResolutionWidth", node)) != null) {
            int n;
            SFDarkfallConfig.bpja = n = lrq.abd(node2);
        }
        if ((node2 = lrq.aaa("ResolutionHeight", node)) != null) {
            int n;
            SFDarkfallConfig.bpjb = n = lrq.abd(node2);
        }
        if ((node2 = lrq.aaa("BrowserUrlBase", node)) != null) {
            String string11;
            SFDarkfallConfig.bpyq = string11 = lrq.aay(node2);
        }
        if ((node2 = lrq.aaa("BrowserUrlBoards", node)) != null) {
            String string12;
            SFDarkfallConfig.bpyr = string12 = lrq.aay(node2);
        }
        if ((node2 = lrq.aaa("BrowserUrlClanBoards", node)) != null) {
            String string13;
            SFDarkfallConfig.bpys = string13 = lrq.aay(node2);
        }
        if ((node2 = lrq.aaa("UseBoardManager", node)) != null) {
            boolean bl;
            SFDarkfallConfig.bpln = bl = lrq.abf(node2);
        }
        if ((node2 = lrq.aaa("LoadObjectSpecialEffectFiles", node)) != null) {
            boolean bl;
            SFDarkfallConfig.bpiy = bl = lrq.abf(node2);
        }
        if ((node2 = lrq.aaa("AreaOfInterestRadius", node)) != null && (f = lrq.aba(node2)) >= 5.0f) {
            SFSubscriptionConstants.ejy = f;
        }
        if ((node2 = lrq.aaa("LandmarkAreaOfInterestRadius", node)) != null) {
            float f4 = lrq.aba(node2);
            SFSubscriptionConstants.ckaj = jtd.abd(f4, SFSubscriptionConstants.ejy);
            nhv.aav(3, "SFConfigParser", "LandmarkAreaOfInterestRadius = " + SFSubscriptionConstants.ckaj + " (configured " + f4 + ")");
        }
        if ((node2 = lrq.aaa("LoadDynamicAIFromLevel", node)) != null) {
            boolean bl;
            SFDarkfallConfig.bpku = bl = lrq.abf(node2);
        }
        if ((node2 = lrq.aaa("EnableQuickstart", node)) != null) {
            boolean bl;
            SFDarkfallConfig.bpkv = bl = lrq.abf(node2);
        }
        if ((node2 = lrq.aaa("ChangeTileCheckSeconds", node)) != null) {
            int n;
            SFDarkfallConfig.bpjo = n = lrq.abd(node2);
        }
        if ((node2 = lrq.aaa("UseNewQuestGUI", node)) != null) {
            boolean bl;
            SFDarkfallConfig.bpij = bl = lrq.abf(node2);
        }
        if ((node2 = lrq.aaa("GamelogicConfigFileName", node)) != null && (string = lrq.aay(node2)) != null && !string.trim().equals("") && !string.equalsIgnoreCase("NULL")) {
            SFDarkfallConfig.bpqo = string;
        }
    }
}

