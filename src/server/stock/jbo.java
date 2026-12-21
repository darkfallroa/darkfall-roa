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

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public class jbo {
    public static final hhc ly = new hhc(0, 1, 0);
    private final kkn sh = new kkn();
    private final fve hTX = new fve();
    private final dux ResourceTree = hsj.bvJ();

    public void do(String string) {
        if (string == null) {
            throw new cml("FileName is null.");
        }
        Document document = jqv.pK(string);
        jqv.c(document, ly);
        try {
            Node node = jqv.i("XML", document);
            this.dw(node);
            this.du(node);
            this.dv(node);
            this.dt(node);
        }
        catch (iyg iyg2) {
            throw new iyg("Parsing of file '" + string + "' failed.", iyg2);
        }
    }

    private ft b(int n2, Node node) {
        List list;
        ft ft2 = new ft();
        ft2.ResourceType = n2;
        ft2.jW = this.d(node, "Quantity");
        ft2.jX = this.c(node, "Attach");
        if (!ft2.jX) {
            ft2.jY = this.d(node, "GroupNumber");
        }
        if (!(list = jqv.h("SFAttribute", node)).isEmpty()) {
            try {
                ft2.jZ = this.sh.bf(list);
            }
            catch (iyg iyg2) {
                throw new iyg("Parsing of attributes for '" + ft2.getResourceName() + "' failed", iyg2);
            }
        }
        return ft2;
    }

    private boolean c(Node node, String string) {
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

    private int d(Node node, String string) {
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

    private void dt(Node node) {
        List list = jqv.h("SkillExtension", node);
        if (list.isEmpty()) {
            return;
        }
        Map map2 = hsj.bwq();
        giq giq2 = new giq(true);
        int n2 = list.size();
        for (int i2 = 0; i2 < n2; ++i2) {
            try {
                Node node2 = (Node)list.get(i2);
                efc efc2 = giq2.bz(node2);
                if (map2.containsKey(efc2.SkillType)) {
                    throw new arb("SkillExtension for skill '" + efc2.getSkillName() + "' already exists.");
                }
                map2.put(efc2.SkillType, efc2);
                continue;
            }
            catch (iyg iyg2) {
                throw new iyg("Parsing of skillextension " + i2 + " failed.", iyg2);
            }
        }
    }

    private void du(Node node) {
        List list = jqv.h("SFUserEquipment", node);
        if (list.isEmpty()) {
            return;
        }
        Map map2 = hsj.bwo();
        int n2 = list.size();
        for (int i2 = 0; i2 < n2; ++i2) {
            try {
                Node node2 = (Node)list.get(i2);
                Node node3 = jqv.i("SFUserName", node2);
                String string = jqv.dJ(node3);
                if (string == null || string.trim().equals("")) {
                    throw new fwd("Node 'SFUserName' has invalid value.");
                }
                List list2 = jqv.h("SFResourceName", node2);
                if (list2.isEmpty()) continue;
                ft[] ftArray = this.ba(list2);
                if (map2.containsKey(string)) {
                    throw new arb("UserEquipment for user '" + string + "' has already been added.");
                }
                map2.put(string, ftArray);
                continue;
            }
            catch (iyg iyg2) {
                throw new iyg("Parsing of userequipment " + i2 + " failed.", iyg2);
            }
        }
    }

    private void dv(Node node) {
        List list = jqv.h("SFUserFeature", node);
        if (list.isEmpty()) {
            return;
        }
        Map map2 = hsj.bwp();
        int n2 = list.size();
        for (int i2 = 0; i2 < n2; ++i2) {
            try {
                int n3;
                Node node2 = (Node)list.get(i2);
                Node node3 = jqv.i("SFUserName", node2);
                String string = jqv.dJ(node3);
                if (string == null || string.trim().equals("")) {
                    throw new fwd("Node 'SFUserName' has invalid value.");
                }
                List list2 = jqv.h("SFResourceName", node2);
                if (list2.isEmpty()) continue;
                ArrayList arrayList = kvs.Il(2);
                int n4 = list2.size();
                for (int i3 = 0; i3 < n4; ++i3) {
                    n3 = keo.es((Node)list2.get(i3));
                    if (n3 <= 0) {
                        throw new iyg("ResourceType " + i2 + " is invalid.");
                    }
                    if (!this.ResourceTree.b(n3, lft.laO, false)) {
                        throw new iyg("ResourceType " + i2 + " is not a visual feature.");
                    }
                    arrayList.add(n3);
                }
                int[] nArray = new int[arrayList.size()];
                n3 = nArray.length;
                for (n4 = 0; n4 < n3; ++n4) {
                    nArray[n4] = (Integer)arrayList.get(n4);
                }
                if (map2.containsKey(string)) {
                    throw new arb("UserFeature for user '" + string + "' has already been added.");
                }
                map2.put(string, nArray);
                continue;
            }
            catch (iyg iyg2) {
                throw new iyg("Parsing of userequipment " + i2 + " failed.", iyg2);
            }
        }
    }

    private void dw(Node node) {
        float f2;
        String string;
        ikj ikj2;
        int n2;
        String string2;
        int n3;
        Node node2 = jqv.f("UseEditorSocket", node);
        if (node2 != null) {
            hip.iet = n3 = jqv.dQ(node2);
        }
        if ((node2 = jqv.f("FailureSkillName", node)) != null && (string2 = jqv.dJ(node2)) != null && !string2.trim().equals("") && !string2.equalsIgnoreCase("NULL") && (n2 = hsj.bvK().getType(string2)) > 0) {
            ikj2 = new ikj();
            ikj2.SkillType = n2;
            ikj2.iUD = true;
            lji.a(ikj2);
        }
        if ((node2 = jqv.f("SuccessSkillName", node)) != null && (string = jqv.dJ(node2)) != null && !string.trim().equals("") && !string.equalsIgnoreCase("NULL") && (n2 = hsj.bvK().getType(string)) >= 0) {
            ikj2 = new ikj();
            ikj2.SkillType = n2;
            ikj2.iUD = false;
            lji.a(ikj2);
        }
        if ((node2 = jqv.f("ValidateQuests", node)) != null) {
            hip.iel = jqv.dQ(node2);
        }
        if ((node2 = jqv.f("PreloadQuestResources", node)) != null) {
            hip.iem = jqv.dQ(node2);
        }
        if ((node2 = jqv.f("UseProxyForMessages", node)) != null) {
            hip.iek = jqv.dQ(node2);
        }
        if ((node2 = jqv.f("TryToConvertRequests", node)) != null) {
            hip.ien = jqv.dQ(node2);
        }
        if ((node2 = jqv.f("ContinueOnProxyError", node)) != null) {
            hip.ieo = jqv.dQ(node2);
        }
        if ((node2 = jqv.f("DoDecapitate", node)) != null) {
            knm.kBI = n3 = jqv.dQ(node2);
        }
        if ((node2 = jqv.f("DoHeadbash", node)) != null) {
            knm.kBJ = n3 = jqv.dQ(node2);
        }
        if ((node2 = jqv.f("EnableGlobalRegeneration", node)) != null) {
            knm.kBL = n3 = jqv.dQ(node2);
        }
        if ((node2 = jqv.f("EnableNewbieProtection", node)) != null) {
            knm.kBM = n3 = jqv.dQ(node2);
        }
        if ((node2 = jqv.f("EnableMonstersEnterGankMode", node)) != null) {
            hpf.iuh = n3 = jqv.dQ(node2);
        }
        if ((node2 = jqv.f("EnableIdle", node)) != null) {
            hpf.iuf = n3 = jqv.dQ(node2);
        }
        if ((node2 = jqv.f("EnableGlobalSpawning", node)) != null) {
            hpf.iue = n3 = jqv.dQ(node2);
        }
        if ((node2 = jqv.f("EnableBattleRoyal", node)) != null) {
            hpf.iuc = n3 = jqv.dQ(node2);
        }
        if ((node2 = jqv.f("MonstersHardCap", node)) != null) {
            glo.hsr = n3 = jqv.dO(node2);
        }
        if ((node2 = jqv.f("EnableSelfDamageAffectingAlignmentSuspicious", node)) != null) {
            n3 = jqv.dQ(node2) ? 1 : 0;
            knm.kBN = n3;
        }
        if ((node2 = jqv.f("EnableSpellIngredientConstraints", node)) != null) {
            n3 = jqv.dQ(node2) ? 1 : 0;
            knm.kBO = n3;
        }
        if ((node2 = jqv.f("EnterDeath", node)) != null) {
            n3 = jqv.dQ(node2) ? 1 : 0;
            knm.kBP = n3;
        }
        if ((node2 = jqv.f("EnterGankMode", node)) != null) {
            n3 = jqv.dQ(node2) ? 1 : 0;
            knm.kBQ = n3;
        }
        if ((node2 = jqv.f("OverrideChargingTimers", node)) != null) {
            n3 = jqv.dQ(node2) ? 1 : 0;
            knm.kBR = n3;
        }
        if ((node2 = jqv.f("OverrideCraftingTimers", node)) != null) {
            n3 = jqv.dQ(node2) ? 1 : 0;
            knm.kBS = n3;
        }
        if ((node2 = jqv.f("OverrideEnchantmentTimer", node)) != null) {
            n3 = jqv.dQ(node2) ? 1 : 0;
            knm.kBT = n3;
        }
        if ((node2 = jqv.f("OverrideRestartBlockingTimers", node)) != null) {
            n3 = jqv.dQ(node2) ? 1 : 0;
            knm.kBV = n3;
        }
        if ((node2 = jqv.f("OverrideTeleportTimers", node)) != null) {
            n3 = jqv.dQ(node2) ? 1 : 0;
            knm.kBW = n3;
        }
        if ((node2 = jqv.f("SetupWorld", node)) != null) {
            n3 = jqv.dQ(node2) ? 1 : 0;
            knm.kCa = n3;
        }
        if ((node2 = jqv.f("ShowNaturalSkillsOnHotbar", node)) != null) {
            n3 = jqv.dQ(node2) ? 1 : 0;
            knm.kCb = n3;
        }
        if ((node2 = jqv.f("SkipCheckingConstraints", node)) != null) {
            n3 = jqv.dQ(node2) ? 1 : 0;
            knm.kCc = n3;
        }
        if ((node2 = jqv.f("SkipConsumingAttributes", node)) != null) {
            n3 = jqv.dQ(node2) ? 1 : 0;
            knm.kCd = n3;
        }
        if ((node2 = jqv.f("SkipConsumingResources", node)) != null) {
            n3 = jqv.dQ(node2) ? 1 : 0;
            knm.kCe = n3;
        }
        if ((node2 = jqv.f("SkipInvulnerabilityAfterSpawning", node)) != null) {
            n3 = jqv.dQ(node2) ? 1 : 0;
            knm.kCg = n3;
        }
        if ((node2 = jqv.f("TargetSelf", node)) != null) {
            n3 = jqv.dQ(node2) ? 1 : 0;
            knm.kCh = n3;
        }
        if ((node2 = jqv.f("UseShortCorpseTimer", node)) != null) {
            n3 = jqv.dQ(node2) ? 1 : 0;
            knm.kCj = n3;
        }
        if ((node2 = jqv.f("UseShortGankModeTimer", node)) != null) {
            n3 = jqv.dQ(node2) ? 1 : 0;
            knm.kCk = n3;
        }
        if ((node2 = jqv.f("AreaOfInterestRadius", node)) != null && (f2 = jqv.dL(node2)) >= 5.0f) {
            ilx.iVK = f2;
        }
        if ((node2 = jqv.f("PlayerSkillLevel", node)) != null) {
            float f3 = jqv.dL(node2);
            if (f3 < 1.0f || f3 > 100.0f) {
                dkh.c(5, "SFGamelogicConfigParser", "parseConfigData() PlayerSkillLevel " + f3 + " is invalid.");
            } else {
                knm.kCu = f3;
            }
        }
    }

    private ft[] ba(List list) {
        assert (list != null);
        assert (!list.isEmpty());
        ArrayList arrayList = kvs.Il(list.size());
        int n2 = 0;
        boolean bl2 = false;
        int n3 = list.size();
        for (int i2 = 0; i2 < n3; ++i2) {
            try {
                Comparable comparable;
                Node node = (Node)list.get(i2);
                String string = jqv.dJ(node);
                if (string == null || string.trim().equals("")) {
                    throw new fwd("Node '" + node.getNodeName() + "' has invalid value.");
                }
                n2 = this.ResourceTree.getType(string);
                if (n2 <= 0) {
                    throw new iyg("Resource " + i2 + " with Name='" + string + "' and Type=" + n2 + " is invalid.");
                }
                bl2 = this.ResourceTree.isDescendant(n2, lft.kZT) ? true : (this.ResourceTree.isDescendant(n2, lft.kZS) ? true : (this.ResourceTree.isDescendant(n2, lft.laj) ? true : (this.ResourceTree.isDescendant(n2, lft.lcN) ? true : (this.ResourceTree.isDescendant(n2, lft.laJ) ? true : (this.ResourceTree.isDescendant(n2, lft.lcr) ? true : this.ResourceTree.isDescendant(n2, lft.kZw))))));
                if (bl2) {
                    comparable = (cex)this.ResourceTree.pi(n2);
                    if (this.ResourceTree.d((fcv)comparable) == null) {
                        if (!this.hTX.d((cex)comparable)) continue;
                        ft ft2 = this.b(n2, node);
                        arrayList.add(ft2);
                        continue;
                    }
                    int n4 = this.d(node, "Quantity");
                    if (n4 < 0) {
                        throw new iyg("Resource '" + string + "' has invalid quantity.");
                    }
                    int n5 = this.d(node, "GroupNumber");
                    if (n5 < 0) {
                        throw new iyg("Resource '" + string + "' has invalid groupnumber.");
                    }
                    this.hTX.a((cex)comparable, arrayList, n4, false, n5);
                    continue;
                }
                comparable = this.b(n2, node);
                arrayList.add(comparable);
                continue;
            }
            catch (iyg iyg2) {
                dkh.c(5, "SFGamelogicConfigParser", "parseSFResourceNameNodes() Cause: " + iyg2.getMessage());
                throw new iyg("Parsing of resourcetype " + i2 + " (" + n2 + ") failed.", iyg2);
            }
        }
        Collections.sort(arrayList);
        return arrayList.toArray(new ft[arrayList.size()]);
    }
}

