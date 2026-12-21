// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import spenefett.gamelogic.framework.attribute.SFAttributeTypes;
import spenefett.gamelogic.framework.object.ai.util.SFAIConstants$SFAIMonsterFOV;
import spenefett.gamelogic.framework.object.ai.util.SFAIConstants$SFAIVisionType;
import spenefett.gamelogic.framework.object.ai.util.SFAIMonsterInfo;
import spenefett.gamelogic.framework.object.ai.util.SFAIMonsterInfo$SpecialTypes;
import spenefett.gamelogic.framework.object.physicalobject.SFPhysicalObject;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFListItemTree;

public class lxy {
    private final lrs bilo = new lrs();
    private final lxr bilp = new lxr();
    private lzf bilj = null;
    private final SFListItemTree bilq = SFGamelogicInfo.sbw();
    private final SFListItemTree bilr = SFGamelogicInfo.sby();
    private final SFListItemTree bils = SFGamelogicInfo.sbz();

    public lxy() {
        this.bilj = new lzf(this);
    }

    public void aaa(SFPhysicalObject sFPhysicalObject, String string, String string2) {
        this.aaa(sFPhysicalObject, string, string2, null);
    }

    public void aaa(SFPhysicalObject sFPhysicalObject, String string, String string2, SFAIMonsterInfo sFAIMonsterInfo) {
        String string3 = SFDarkfallConfig.bprh + string + string2 + ".xml";
        nhv.aav(0, "SFResourceWriter", "writeResource() FilePath: '" + string3 + "'");
        Document document = this.bilo.qnj();
        Element element = this.bilo.aaa(document, "SFResource", new nmk(0, 3, 0));
        document.appendChild(element);
        switch (sFPhysicalObject.getObjectType()) {
            case 30: {
                this.aaa(document, (Node)element, sFPhysicalObject, string);
                break;
            }
            case 111: 
            case 112: 
            case 125: {
                this.aaa(document, element, (ctn)sFPhysicalObject, string, sFAIMonsterInfo);
                break;
            }
            case 114: {
                this.aaa(document, (Node)element, (cuu)sFPhysicalObject, string);
                break;
            }
            default: {
                nhv.aav(5, "SFResourceWriter", "writeResource() Invalid ObjectType provided: " + sFPhysicalObject.getObjectType());
                assert (false);
                return;
            }
        }
        lrr.aaa(document, new lqo(string3));
    }

    private void aaa(Document document, Node node, SFPhysicalObject sFPhysicalObject, String string) {
        if (sFPhysicalObject.isInitialized()) {
            node.appendChild(this.bilo.aab(document, sFPhysicalObject.getGUID(), "SFObjectGUID"));
        }
        node.appendChild(this.aac(document, sFPhysicalObject.getObjectType(), "SFObjectName"));
        node.appendChild(this.aae(document, sFPhysicalObject.getResourceType()));
        node.appendChild(this.bilo.aaa(document, sFPhysicalObject.gvv(), "SFQuantity"));
        if (sFPhysicalObject.gdz() != null) {
            var5_5 = this.aaa(document, sFPhysicalObject.gdz());
            node.appendChild((Node)var5_5);
        } else if (sFPhysicalObject.gvw() != null) {
            var5_5 = this.aaa(document, sFPhysicalObject.gvw());
            node.appendChild((Node)var5_5);
        }
        for (afm afm2 : sFPhysicalObject.gvx().anq().values()) {
            if (!SFAttributeTypes.adq(afm2.getType())) continue;
            Element element = this.bilp.aaa(document, afm2, sFPhysicalObject);
            node.appendChild(element);
        }
    }

    private void aaa(Document document, Node node, css css2, String string) {
        this.aaa(document, node, (SFPhysicalObject)css2, string);
        String string2 = null;
        string2 = this.bilr.adz(css2.getResourceType(), SFResourceConstants.ucn) ? "inventory_monster.xml" : "Inventory_player.xml";
        Element element = document.createElement("SFInventoryManager");
        element.appendChild(this.bilo.aaa(document, string2, "SFInventoryFileName"));
        node.appendChild(element);
        for (dhf dhf2 : css2.had().itf().values()) {
            Element element2 = document.createElement("SFSkill");
            element2.appendChild(this.bilo.aaa(document, dhf2.ioq(), "SFSkillName"));
            element2.appendChild(this.bilo.aaa(document, dhf2.cce(), "SFSkillLevel"));
            node.appendChild(element2);
        }
    }

    private void aaa(Document document, Node node, ctn ctn2, String string, SFAIMonsterInfo sFAIMonsterInfo) {
        this.aaa(document, node, ctn2, string);
        String string2 = SFResourceConstants.bsh(ctn2.getResourceType());
        if (string2 != null) {
            node.appendChild(this.bilo.aaa(document, string2, "SFObjectStateManagerFileName"));
        }
        if (sFAIMonsterInfo != null) {
            Element element = document.createElement("MonsterInfo");
            this.aab(document, element, ctn2, string, sFAIMonsterInfo);
            node.appendChild(element);
        }
    }

    private void aaa(Document document, Node node, cuu cuu2, String string) {
        this.aaa(document, node, (css)cuu2, string);
        String string2 = SFResourceConstants.bsh(cuu2.getResourceType());
        if (string2 != null) {
            node.appendChild(this.bilo.aaa(document, string2, "SFObjectStateManagerFileName"));
        }
    }

    private void aab(Document document, Node node, ctn ctn2, String string, SFAIMonsterInfo sFAIMonsterInfo) {
        boolean bl;
        float f;
        Object object;
        Object object2;
        int n;
        Element element = null;
        String string2 = sFAIMonsterInfo.dmn();
        if (string2 != null) {
            element = this.bilo.aaa(document, string2, "LevelUpName");
            node.appendChild(element);
        }
        if ((n = sFAIMonsterInfo.aqf()) != 0) {
            element = this.bilo.aaa(document, n, "Alignment");
            node.appendChild(element);
        }
        if (sFAIMonsterInfo.dmm() != null) {
            element = document.createElement("KillOnSightList");
            for (int i = 0; i < sFAIMonsterInfo.dmm().size(); ++i) {
                String string3 = null;
                object2 = sFAIMonsterInfo.dmm().iterator();
                while (object2.hasNext()) {
                    object = (Integer)object2.next();
                    string3 = SFGamelogicInfo.sby().dww((Integer)object);
                    Element element2 = this.bilo.aaa(document, string3, "SFResourceName");
                    element.appendChild(element2);
                }
            }
            node.appendChild(element);
        }
        if (sFAIMonsterInfo.dmo() != SFAIMonsterInfo$SpecialTypes.NONE) {
            element = this.bilo.aaa(document, sFAIMonsterInfo.dmo().toString(), "Type");
            node.appendChild(element);
        }
        if ((double)(f = sFAIMonsterInfo.dml()) != 30.0) {
            element = this.bilo.aaa(document, f, "HearingRange");
            node.appendChild(element);
        }
        if (bl = sFAIMonsterInfo.dmt()) {
            element = this.bilo.aaa(document, bl, "SenseOfSmell");
            node.appendChild(element);
        }
        if ((object2 = sFAIMonsterInfo.dmk()) != SFAIConstants$SFAIMonsterFOV.FOV180) {
            element = this.bilo.aaa(document, ((SFAIConstants$SFAIMonsterFOV)((Object)object2)).getAngle(), "FieldOfView");
            node.appendChild(element);
        }
        if ((object = sFAIMonsterInfo.dmp()) != SFAIConstants$SFAIVisionType.DEFAULT) {
            element = this.bilo.aaa(document, ((Enum)object).toString(), "VisionType");
            node.appendChild(element);
        }
    }

    private Element aac(Document document, int n, String string) {
        return this.bilo.aaa(document, bbi.hxo[n], string);
    }

    public Element aae(Document document, int n) {
        return this.bilo.aaa(document, this.bilr.dww(n), "SFResourceName");
    }

    private Element aaa(Document document, cjc cjc2) {
        Element element = document.createElement("SFMeshObjectInfo");
        element.appendChild(this.bilo.aaa(document, cjc2.gat().name(), "SFMeshName"));
        if (cjc2.isInitialized()) {
            element.appendChild(this.bilo.aab(document, cjc2.getGUID(), "SFObjectGUID"));
        }
        return element;
    }

    private Element aaa(Document document, cqv cqv2) {
        Element element = document.createElement("SFMeshObjectInfo");
        element.appendChild(this.bilo.aaa(document, cqv2.gat().name(), "SFMeshName"));
        if (cqv2.gtz() != null) {
            element.appendChild(this.bilo.aaa(document, cqv2.gtz(), "SFShaderName"));
        }
        if (cqv2.gvs() != null) {
            element.appendChild(this.bilo.aaa(document, cqv2.gvs(), "SFTintColor"));
        }
        return element;
    }

    private Element aaf(Document document, int n) {
        return this.bilo.aaa(document, this.bils.dww(n), "SFSkillName");
    }

    private Element aaa(Document document, azr azr2) {
        Element element = document.createElement("SFExtraAbility");
        element.appendChild(this.bilo.aaa(document, azr2.chw(), "SFExtraAbilityName"));
        switch (azr2.chu()) {
            case 5: {
                this.aaa(document, (azt)azr2, element);
                break;
            }
            default: {
                nhv.aav(5, "SFResourceWriter", "createSFExtraAbilityElement() Invalid extraabilitytype provided: '" + azr2.chw() + "'");
                return null;
            }
        }
        return element;
    }

    private void aaa(Document document, azt azt2, Element element) {
        this.aaa(document, (azr)azt2, element);
        element.appendChild(this.bilo.aaa(document, azt2.cia(), "SFFunctionName"));
    }

    private void aaa(Document document, azr azr2, Element element) {
        assert (azr2 != null);
        if (azr2.getGUID() != null) {
            element.appendChild(this.bilo.aab(document, azr2.getGUID(), "SFObjectGUID"));
        }
    }
}

