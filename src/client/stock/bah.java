// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import java.util.Set;
import org.w3c.dom.Document;
import org.w3c.dom.NamedNodeMap;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;
import spenefett.gamelogic.framework.attribute.SFAttributeTypes;
import spenefett.gamelogic.framework.modifier.effectmodifier.SFEffectModifierInfo;
import spenefett.gamelogic.framework.modifier.effectmodifier.SFEffectModifierInfo$ModifierSourceObject;
import spenefett.gamelogic.framework.modifier.effectmodifier.SFEffectModifierInfo$ModifierType;
import spenefett.gamelogic.framework.object.clan.SFTerritoryResourceType;
import spenefett.util.SFGamelogicInfo;

public class bah {
    private final String hkw;
    public static final String hkx = "SFEffectModifierInfosParser";
    private static final String hky = "EffectModifierInfo";
    private static final String hkz = "Id";
    private static final String hla = "Type";
    private static final String hlb = "MagnitudeModifierFlat";
    private static final String hlc = "MagnitudeModifierMultiplier";
    private static final String hld = "ModifierSourceObject";
    private static final String hle = "CauseObject";
    private static final String hlf = "TargetObject";
    private static final String hlg = "EffectModifierSource";
    private static final String hlh = "Type";
    private static final String hli = "Attribute";
    private static final String hlj = "ClanTerritorySystem";
    private static final String hlk = "AttributeTypeName";
    private static final String hll = "TerritoryResourceType";
    private static final String hlm = "CauseObject";
    private static final String hln = "TargetObject";
    private static final nmk hlo = new nmk(0, 1);
    private Set hlp = ner.rzl();

    public bah() {
        this.hkw = "xml-files/gamelogicinfo/effectmodifierinfo.xml".toLowerCase();
    }

    public void ckh() {
        Document document = this.cki();
        if (document == null) {
            return;
        }
        NodeList nodeList = document.getElementsByTagName(hky);
        for (int i = 0; i < nodeList.getLength(); ++i) {
            this.aaa(nodeList.item(i));
        }
    }

    private void aaa(Node node) {
        Node node2 = lrq.aaa(hlg, node);
        if (node2 == null) {
            nhv.acy(hkx, "Missing EffectModifierSource node");
            return;
        }
        NamedNodeMap namedNodeMap = node2.getAttributes();
        String string = namedNodeMap.getNamedItem("Type").getNodeValue();
        if (hli.equals(string)) {
            int n = this.aaa(namedNodeMap);
            if (n == -1) {
                return;
            }
            SFEffectModifierInfo sFEffectModifierInfo = this.aab(node);
            if (sFEffectModifierInfo == null) {
                return;
            }
            SFGamelogicInfo.sdl().aaa(sFEffectModifierInfo.cjv(), sFEffectModifierInfo);
            SFGamelogicInfo.sdl().aab(n, sFEffectModifierInfo);
            return;
        }
        if (hlj.equals(string)) {
            SFTerritoryResourceType sFTerritoryResourceType = this.aab(namedNodeMap);
            if (sFTerritoryResourceType == null) {
                return;
            }
            SFEffectModifierInfo sFEffectModifierInfo = this.aab(node);
            if (sFEffectModifierInfo == null) {
                return;
            }
            SFGamelogicInfo.sdl().aaa(sFEffectModifierInfo.cjv(), sFEffectModifierInfo);
            SFGamelogicInfo.sdl().aaa(sFTerritoryResourceType, sFEffectModifierInfo);
            return;
        }
        nhv.acy(hkx, "Unsupported EffectModifierSource type: " + string);
    }

    private int aaa(NamedNodeMap namedNodeMap) {
        Node node = namedNodeMap.getNamedItem(hlk);
        if (node == null) {
            nhv.acy(hkx, "Missing AttributeTypeName attribute on Attribute source");
            return -1;
        }
        return SFAttributeTypes.ace(node.getNodeValue());
    }

    private SFTerritoryResourceType aab(NamedNodeMap namedNodeMap) {
        Node node = namedNodeMap.getNamedItem(hll);
        if (node == null) {
            nhv.acy(hkx, "Missing TerritoryResourceType attribute on ClanTerritorySystem source");
            return null;
        }
        String string = node.getNodeValue();
        SFTerritoryResourceType sFTerritoryResourceType = SFTerritoryResourceType.fromName(string);
        if (sFTerritoryResourceType == null) {
            nhv.acy(hkx, "Unknown TerritoryResourceType: " + string);
        }
        return sFTerritoryResourceType;
    }

    private SFEffectModifierInfo aab(Node node) {
        SFEffectModifierInfo sFEffectModifierInfo = new SFEffectModifierInfo();
        NamedNodeMap namedNodeMap = node.getAttributes();
        int n = this.aae(namedNodeMap);
        sFEffectModifierInfo.apo(n);
        SFEffectModifierInfo$ModifierSourceObject sFEffectModifierInfo$ModifierSourceObject = this.aac(namedNodeMap);
        if (sFEffectModifierInfo$ModifierSourceObject == null) {
            nhv.acy(hkx, "Null modifier source object");
            return null;
        }
        sFEffectModifierInfo.aaa(sFEffectModifierInfo$ModifierSourceObject);
        SFEffectModifierInfo$ModifierType sFEffectModifierInfo$ModifierType = this.aad(namedNodeMap);
        if (sFEffectModifierInfo$ModifierType == null) {
            nhv.acy(hkx, "Null modifier type");
            return null;
        }
        sFEffectModifierInfo.aaa(sFEffectModifierInfo$ModifierType);
        bai bai2 = bal.aac(node);
        if (bai2 == null) {
            nhv.acy(hkx, "Null value calculator");
            return null;
        }
        sFEffectModifierInfo.aaa(bai2);
        List list = bau.aag(node);
        if (list == null) {
            nhv.acy(hkx, "Null skill matchers");
            return null;
        }
        sFEffectModifierInfo.aay(list);
        Node node2 = lrq.aaa("CauseObject", node);
        List list2 = ner.rzj();
        if (node2 != null && (list2 = baq.aad(node2)) == null) {
            nhv.acy(hkx, "Null cause object resource type matchers");
            return null;
        }
        sFEffectModifierInfo.aba(list2);
        Node node3 = lrq.aaa("TargetObject", node);
        List list3 = ner.rzj();
        if (node3 != null && (list3 = baq.aad(node3)) == null) {
            nhv.acy(hkx, "Null target object resource type matchers");
            return null;
        }
        sFEffectModifierInfo.aaz(list3);
        return sFEffectModifierInfo;
    }

    private SFEffectModifierInfo$ModifierSourceObject aac(NamedNodeMap namedNodeMap) {
        String string = namedNodeMap.getNamedItem(hld).getNodeValue();
        if ("CauseObject".equals(string)) {
            return SFEffectModifierInfo$ModifierSourceObject.CAUSE_OBJECT;
        }
        if ("TargetObject".equals(string)) {
            return SFEffectModifierInfo$ModifierSourceObject.TARGET_OBJECT;
        }
        return null;
    }

    private SFEffectModifierInfo$ModifierType aad(NamedNodeMap namedNodeMap) {
        String string = namedNodeMap.getNamedItem("Type").getNodeValue();
        if (hlb.equals(string)) {
            return SFEffectModifierInfo$ModifierType.MAGNITUDE_MODIFIER_FLAT;
        }
        if (hlc.equals(string)) {
            return SFEffectModifierInfo$ModifierType.MAGNITUDE_MODIFIER_MULTIPLIER;
        }
        return null;
    }

    private Integer aae(NamedNodeMap namedNodeMap) {
        Integer n = Integer.parseInt(namedNodeMap.getNamedItem(hkz).getNodeValue());
        if (this.hlp.contains(n)) {
            nhv.acy(hkx, String.format("Duplicate EffectModifierInfo ID: %d", n));
            return null;
        }
        this.hlp.add(n);
        return n;
    }

    private Document cki() {
        try {
            Document document = lrq.bfw(this.hkw);
            lrq.aaa(document, hlo);
            return document;
        }
        catch (acf acf2) {
            nhv.acy(hkx, "openDocument() Failed in finding the file: " + this.hkw);
            return null;
        }
    }
}

