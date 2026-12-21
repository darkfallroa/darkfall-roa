// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import org.w3c.dom.Document;
import org.w3c.dom.NamedNodeMap;
import org.w3c.dom.Node;
import spenefett.gamelogic.framework.clientcontrol.SFSubscriptionConstants;
import spenefett.gamelogic.framework.object.ai.spawnpoint.SFAISpawnpointLimiter;
import spenefett.gamelogic.framework.object.ai.util.SFAIConstants;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.gamelogic.framework.object.skill.util.SFSkillExtension;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFListItemTree;

public class lsl {
    public static final nmk bhrt = new nmk(0, 1, 0);
    private final lwx bhru = new lwx();
    private final des bhrv = new des();
    private final SFListItemTree bhrw = SFGamelogicInfo.sby();

    public void bgd(String string) {
        if (string == null) {
            throw new ach("FileName is null.");
        }
        Document document = lrq.bfw(string);
        lrq.aaa(document, bhrt);
        try {
            Node node = lrq.aad("XML", document);
            this.ach(node);
            this.acf(node);
            this.acg(node);
            this.ace(node);
        }
        catch (acf acf2) {
            throw new acf("Parsing of file '" + string + "' failed.", acf2);
        }
    }

    private ddr aab(int n, Node node) {
        List list;
        ddr ddr2 = new ddr();
        ddr2.ResourceType = n;
        ddr2.gjm = this.aaj(node, "Quantity");
        ddr2.twr = this.aai(node, "Attach");
        if (!ddr2.twr) {
            ddr2.tws = this.aaj(node, "GroupNumber");
        }
        if (!(list = lrq.aac("SFAttribute", node)).isEmpty()) {
            try {
                ddr2.caq = this.bhru.afb(list);
            }
            catch (acf acf2) {
                throw new acf("Parsing of attributes for '" + ddr2.getResourceName() + "' failed", acf2);
            }
        }
        return ddr2;
    }

    private boolean aai(Node node, String string) {
        NamedNodeMap namedNodeMap = node.getAttributes();
        if (namedNodeMap == null || namedNodeMap.getLength() == 0) {
            return false;
        }
        Node node2 = namedNodeMap.getNamedItem(string);
        if (node2 == null) {
            return false;
        }
        String string2 = node2.getNodeValue();
        return Boolean.parseBoolean(string2);
    }

    private int aaj(Node node, String string) {
        NamedNodeMap namedNodeMap = node.getAttributes();
        if (namedNodeMap == null || namedNodeMap.getLength() == 0) {
            return 0;
        }
        Node node2 = namedNodeMap.getNamedItem(string);
        if (node2 == null) {
            return 0;
        }
        String string2 = node2.getNodeValue();
        try {
            return Integer.parseInt(string2);
        }
        catch (NumberFormatException numberFormatException) {
            return 0;
        }
    }

    private void ace(Node node) {
        List list = lrq.aac("SkillExtension", node);
        if (list.isEmpty()) {
            return;
        }
        Map map2 = SFGamelogicInfo.sde();
        lsu lsu2 = new lsu(true);
        int n = list.size();
        for (int i = 0; i < n; ++i) {
            try {
                Node node2 = (Node)list.get(i);
                SFSkillExtension sFSkillExtension = lsu2.acr(node2);
                if (map2.containsKey(sFSkillExtension.xqv)) {
                    throw new aco("SkillExtension for skill '" + sFSkillExtension.getSkillName() + "' already exists.");
                }
                map2.put(sFSkillExtension.xqv, sFSkillExtension);
                continue;
            }
            catch (acf acf2) {
                throw new acf("Parsing of skillextension " + i + " failed.", acf2);
            }
        }
    }

    private void acf(Node node) {
        List list = lrq.aac("SFUserEquipment", node);
        if (list.isEmpty()) {
            return;
        }
        Map map2 = SFGamelogicInfo.sdc();
        int n = list.size();
        for (int i = 0; i < n; ++i) {
            try {
                Node node2 = (Node)list.get(i);
                Node node3 = lrq.aad("SFUserName", node2);
                String string = lrq.aay(node3);
                if (string == null || string.trim().equals("")) {
                    throw new aci("Node 'SFUserName' has invalid value.");
                }
                List list2 = lrq.aac("SFResourceName", node2);
                if (list2.isEmpty()) continue;
                ddr[] ddrArray = this.aev(list2);
                if (map2.containsKey(string)) {
                    throw new aco("UserEquipment for user '" + string + "' has already been added.");
                }
                map2.put(string, ddrArray);
                continue;
            }
            catch (acf acf2) {
                throw new acf("Parsing of userequipment " + i + " failed.", acf2);
            }
        }
    }

    private void acg(Node node) {
        List list = lrq.aac("SFUserFeature", node);
        if (list.isEmpty()) {
            return;
        }
        Map map2 = SFGamelogicInfo.sdd();
        int n = list.size();
        for (int i = 0; i < n; ++i) {
            try {
                int n2;
                Node node2 = (Node)list.get(i);
                Node node3 = lrq.aad("SFUserName", node2);
                String string = lrq.aay(node3);
                if (string == null || string.trim().equals("")) {
                    throw new aci("Node 'SFUserName' has invalid value.");
                }
                List list2 = lrq.aac("SFResourceName", node2);
                if (list2.isEmpty()) continue;
                ArrayList arrayList = ner.dwb(2);
                int n3 = list2.size();
                for (int j = 0; j < n3; ++j) {
                    n2 = lxn.aix((Node)list2.get(j));
                    if (n2 <= 0) {
                        throw new acf("ResourceType " + i + " is invalid.");
                    }
                    if (!this.bhrw.aak(n2, SFResourceConstants.ulw, false)) {
                        throw new acf("ResourceType " + i + " is not a visual feature.");
                    }
                    arrayList.add(n2);
                }
                int[] nArray = new int[arrayList.size()];
                n2 = nArray.length;
                for (n3 = 0; n3 < n2; ++n3) {
                    nArray[n3] = (Integer)arrayList.get(n3);
                }
                if (map2.containsKey(string)) {
                    throw new aco("UserFeature for user '" + string + "' has already been added.");
                }
                map2.put(string, nArray);
                continue;
            }
            catch (acf acf2) {
                throw new acf("Parsing of userequipment " + i + " failed.", acf2);
            }
        }
    }

    private void ach(Node node) {
        float f;
        String string;
        dnc dnc2;
        int n;
        String string2;
        int n2;
        Node node2 = lrq.aaa("UseEditorSocket", node);
        if (node2 != null) {
            SFDarkfallConfig.bplm = n2 = lrq.abf(node2);
        }
        if ((node2 = lrq.aaa("FailureSkillName", node)) != null && (string2 = lrq.aay(node2)) != null && !string2.trim().equals("") && !string2.equalsIgnoreCase("NULL") && (n = SFGamelogicInfo.sbz().arm(string2)) > 0) {
            dnc2 = new dnc();
            dnc2.SkillType = n;
            dnc2.xqd = true;
            dho.aaa(dnc2);
        }
        if ((node2 = lrq.aaa("SuccessSkillName", node)) != null && (string = lrq.aay(node2)) != null && !string.trim().equals("") && !string.equalsIgnoreCase("NULL") && (n = SFGamelogicInfo.sbz().arm(string)) >= 0) {
            dnc2 = new dnc();
            dnc2.SkillType = n;
            dnc2.xqd = false;
            dho.aaa(dnc2);
        }
        if ((node2 = lrq.aaa("ValidateQuests", node)) != null) {
            SFDarkfallConfig.bple = lrq.abf(node2);
        }
        if ((node2 = lrq.aaa("PreloadQuestResources", node)) != null) {
            SFDarkfallConfig.bplf = lrq.abf(node2);
        }
        if ((node2 = lrq.aaa("TradeRouteGlobalChat", node)) != null) {
            SFDarkfallConfig.cxif = lrq.abf(node2);
        }
        if ((node2 = lrq.aaa("DevFastBoot", node)) != null) {
            SFDarkfallConfig.ccgl = lrq.abf(node2);
        }
        if ((node2 = lrq.aaa("UseProxyForMessages", node)) != null) {
            SFDarkfallConfig.bpld = lrq.abf(node2);
        }
        if ((node2 = lrq.aaa("TryToConvertRequests", node)) != null) {
            SFDarkfallConfig.bplg = lrq.abf(node2);
        }
        if ((node2 = lrq.aaa("ContinueOnProxyError", node)) != null) {
            SFDarkfallConfig.bplh = lrq.abf(node2);
        }
        if ((node2 = lrq.aaa("DoDecapitate", node)) != null) {
            ddt.twy = n2 = lrq.abf(node2);
        }
        if ((node2 = lrq.aaa("DoHeadbash", node)) != null) {
            ddt.twz = n2 = lrq.abf(node2);
        }
        if ((node2 = lrq.aaa("EnableGlobalRegeneration", node)) != null) {
            ddt.txb = n2 = lrq.abf(node2);
        }
        if ((node2 = lrq.aaa("EnableNewbieProtection", node)) != null) {
            ddt.txc = n2 = lrq.abf(node2);
        }
        if ((node2 = lrq.aaa("EnableMonstersEnterGankMode", node)) != null) {
            SFAIConstants.jae = n2 = lrq.abf(node2);
        }
        if ((node2 = lrq.aaa("EnableIdle", node)) != null) {
            SFAIConstants.jac = n2 = lrq.abf(node2);
        }
        if ((node2 = lrq.aaa("EnableGlobalSpawning", node)) != null) {
            SFAIConstants.jab = n2 = lrq.abf(node2);
        }
        if ((node2 = lrq.aaa("EnableBattleRoyal", node)) != null) {
            SFAIConstants.izz = n2 = lrq.abf(node2);
        }
        if ((node2 = lrq.aaa("MonstersHardCap", node)) != null) {
            SFAISpawnpointLimiter.iyo = n2 = lrq.abd(node2);
        }
        if ((node2 = lrq.aaa("EnableSelfDamageAffectingAlignmentSuspicious", node)) != null) {
            n2 = lrq.abf(node2) ? 1 : 0;
            ddt.txd = n2;
        }
        if ((node2 = lrq.aaa("EnableSpellIngredientConstraints", node)) != null) {
            n2 = lrq.abf(node2) ? 1 : 0;
            ddt.txe = n2;
        }
        if ((node2 = lrq.aaa("EnterDeath", node)) != null) {
            n2 = lrq.abf(node2) ? 1 : 0;
            ddt.txf = n2;
        }
        if ((node2 = lrq.aaa("EnterGankMode", node)) != null) {
            n2 = lrq.abf(node2) ? 1 : 0;
            ddt.txg = n2;
        }
        if ((node2 = lrq.aaa("OverrideChargingTimers", node)) != null) {
            n2 = lrq.abf(node2) ? 1 : 0;
            ddt.txh = n2;
        }
        if ((node2 = lrq.aaa("OverrideCraftingTimers", node)) != null) {
            n2 = lrq.abf(node2) ? 1 : 0;
            ddt.txi = n2;
        }
        if ((node2 = lrq.aaa("OverrideEnchantmentTimer", node)) != null) {
            n2 = lrq.abf(node2) ? 1 : 0;
            ddt.txj = n2;
        }
        if ((node2 = lrq.aaa("OverrideRestartBlockingTimers", node)) != null) {
            n2 = lrq.abf(node2) ? 1 : 0;
            ddt.txl = n2;
        }
        if ((node2 = lrq.aaa("OverrideTeleportTimers", node)) != null) {
            n2 = lrq.abf(node2) ? 1 : 0;
            ddt.txm = n2;
        }
        if ((node2 = lrq.aaa("SetupWorld", node)) != null) {
            n2 = lrq.abf(node2) ? 1 : 0;
            ddt.txq = n2;
        }
        if ((node2 = lrq.aaa("ShowNaturalSkillsOnHotbar", node)) != null) {
            n2 = lrq.abf(node2) ? 1 : 0;
            ddt.txr = n2;
        }
        if ((node2 = lrq.aaa("SkipCheckingConstraints", node)) != null) {
            n2 = lrq.abf(node2) ? 1 : 0;
            ddt.txs = n2;
        }
        if ((node2 = lrq.aaa("SkipConsumingAttributes", node)) != null) {
            n2 = lrq.abf(node2) ? 1 : 0;
            ddt.txt = n2;
        }
        if ((node2 = lrq.aaa("SkipConsumingResources", node)) != null) {
            n2 = lrq.abf(node2) ? 1 : 0;
            ddt.txu = n2;
        }
        if ((node2 = lrq.aaa("SkipInvulnerabilityAfterSpawning", node)) != null) {
            n2 = lrq.abf(node2) ? 1 : 0;
            ddt.txw = n2;
        }
        if ((node2 = lrq.aaa("TargetSelf", node)) != null) {
            n2 = lrq.abf(node2) ? 1 : 0;
            ddt.txx = n2;
        }
        if ((node2 = lrq.aaa("UseShortCorpseTimer", node)) != null) {
            n2 = lrq.abf(node2) ? 1 : 0;
            ddt.tya = n2;
        }
        if ((node2 = lrq.aaa("UseShortGankModeTimer", node)) != null) {
            n2 = lrq.abf(node2) ? 1 : 0;
            ddt.tyb = n2;
        }
        if ((node2 = lrq.aaa("AreaOfInterestRadius", node)) != null && (f = lrq.aba(node2)) >= 5.0f) {
            SFSubscriptionConstants.ejy = f;
        }
        if ((node2 = lrq.aaa("LandmarkAreaOfInterestRadius", node)) != null) {
            float f2 = lrq.aba(node2);
            SFSubscriptionConstants.ckaj = jtd.abd(f2, SFSubscriptionConstants.ejy);
            nhv.aav(3, "SFGamelogicConfigParser", "LandmarkAreaOfInterestRadius = " + SFSubscriptionConstants.ckaj + " (configured " + f2 + ")");
        }
        if ((node2 = lrq.aaa("PlayerSkillLevel", node)) != null) {
            float f3 = lrq.aba(node2);
            if (f3 < 1.0f || f3 > 100.0f) {
                nhv.aav(5, "SFGamelogicConfigParser", "parseConfigData() PlayerSkillLevel " + f3 + " is invalid.");
            } else {
                ddt.tyl = f3;
            }
        }
    }

    private ddr[] aev(List list) {
        assert (list != null);
        assert (!list.isEmpty());
        ArrayList arrayList = ner.dwb(list.size());
        int n = 0;
        boolean bl = false;
        int n2 = list.size();
        for (int i = 0; i < n2; ++i) {
            try {
                Comparable comparable;
                Node node = (Node)list.get(i);
                String string = lrq.aay(node);
                if (string == null || string.trim().equals("")) {
                    throw new aci("Node '" + node.getNodeName() + "' has invalid value.");
                }
                n = this.bhrw.arm(string);
                if (n <= 0) {
                    throw new acf("Resource " + i + " with Name='" + string + "' and Type=" + n + " is invalid.");
                }
                bl = this.bhrw.adz(n, SFResourceConstants.uja) ? true : (this.bhrw.adz(n, SFResourceConstants.uiz) ? true : (this.bhrw.adz(n, SFResourceConstants.ukc) ? true : (this.bhrw.adz(n, SFResourceConstants.utb) ? true : (this.bhrw.adz(n, SFResourceConstants.ulr) ? true : (this.bhrw.adz(n, SFResourceConstants.urk) ? true : this.bhrw.adz(n, SFResourceConstants.ugx))))));
                if (bl) {
                    comparable = (njb)this.bhrw.dxj(n);
                    if (this.bhrw.aag((ngx)comparable) == null) {
                        if (!this.bhrv.aac((njb)comparable)) continue;
                        ddr ddr2 = this.aab(n, node);
                        arrayList.add(ddr2);
                        continue;
                    }
                    int n3 = this.aaj(node, "Quantity");
                    if (n3 < 0) {
                        throw new acf("Resource '" + string + "' has invalid quantity.");
                    }
                    int n4 = this.aaj(node, "GroupNumber");
                    if (n4 < 0) {
                        throw new acf("Resource '" + string + "' has invalid groupnumber.");
                    }
                    this.bhrv.aaa((njb)comparable, arrayList, n3, false, n4);
                    continue;
                }
                comparable = this.aab(n, node);
                arrayList.add(comparable);
                continue;
            }
            catch (acf acf2) {
                nhv.aav(5, "SFGamelogicConfigParser", "parseSFResourceNameNodes() Cause: " + acf2.getMessage());
                throw new acf("Parsing of resourcetype " + i + " (" + n + ") failed.", acf2);
            }
        }
        Collections.sort(arrayList);
        return arrayList.toArray(new ddr[arrayList.size()]);
    }
}

