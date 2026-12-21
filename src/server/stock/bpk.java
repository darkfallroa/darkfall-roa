// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import spenefett.gamelogic.framework.object.ai.util.SFAIConstants$SFAIMonsterFOV;
import spenefett.gamelogic.framework.object.ai.util.SFAIConstants$SFAIVisionType;
import spenefett.gamelogic.framework.object.ai.util.SFAIMonsterInfo$SpecialTypes;

public class bpk {
    private final cuj bB = new cuj();
    private final aex cKx = new aex();
    private lkf cKy = null;
    private final dux Oz = hsj.bvH();
    private final dux ResourceTree = hsj.bvJ();
    private final dux Xl = hsj.bvK();

    public bpk() {
        this.cKy = new lkf(this);
    }

    public void a(gcu gcu2, String string, String string2) {
        this.a(gcu2, string, string2, null);
    }

    public void a(gcu gcu2, String string, String string2, auo auo2) {
        String string3 = hip.igT + string + string2 + ".xml";
        dkh.c(0, "SFResourceWriter", "writeResource() FilePath: '" + string3 + "'");
        Document document = this.bB.ajB();
        Element element = this.bB.a(document, "SFResource", new hhc(0, 3, 0));
        document.appendChild(element);
        switch (gcu2.getObjectType()) {
            case 30: {
                this.a(document, (Node)element, gcu2, string);
                break;
            }
            case 111: 
            case 112: 
            case 125: {
                this.a(document, element, (cgv)gcu2, string, auo2);
                break;
            }
            case 114: {
                this.a(document, (Node)element, (knc)gcu2, string);
                break;
            }
            default: {
                dkh.c(5, "SFResourceWriter", "writeResource() Invalid ObjectType provided: " + gcu2.getObjectType());
                assert (false);
                return;
            }
        }
        gbw.b(document, new jtz(string3));
    }

    private void a(Document document, Node node, gcu gcu2, String string) {
        Object object;
        if (gcu2.isInitialized()) {
            node.appendChild(this.bB.b(document, gcu2.getGUID(), "SFObjectGUID"));
        }
        node.appendChild(this.b(document, gcu2.getObjectType(), "SFObjectName"));
        node.appendChild(this.b(document, gcu2.br()));
        node.appendChild(this.bB.c(document, gcu2.eo(), "SFQuantity"));
        if (gcu2.bu() != null) {
            object = this.a(document, gcu2.bu());
            node.appendChild((Node)object);
        } else if (gcu2.baX() != null) {
            object = this.a(document, gcu2.baX());
            node.appendChild((Node)object);
        }
        for (dsy dsy2 : gcu2.aup().getAttributeMap().values()) {
            if (!nc.aZ(dsy2.getType())) continue;
            Element element = this.cKx.a(document, dsy2, gcu2);
            node.appendChild(element);
        }
    }

    private void a(Document document, Node node, drx drx2, String string) {
        this.a(document, node, (gcu)drx2, string);
        String string2 = null;
        string2 = this.ResourceTree.isDescendant(drx2.br(), lft.kYd) ? "inventory_monster.xml" : "Inventory_player.xml";
        Element element = document.createElement("SFInventoryManager");
        element.appendChild(this.bB.a(document, string2, "SFInventoryFileName"));
        node.appendChild(element);
        for (kor kor2 : drx2.aty().bWP().values()) {
            Element element2 = document.createElement("SFSkill");
            element2.appendChild(this.bB.a(document, kor2.getName(), "SFSkillName"));
            element2.appendChild(this.bB.a(document, kor2.NM(), "SFSkillLevel"));
            node.appendChild(element2);
        }
    }

    private void a(Document document, Node node, cgv cgv2, String string, auo auo2) {
        this.a(document, node, cgv2, string);
        String string2 = lft.Jx(cgv2.br());
        if (string2 != null) {
            node.appendChild(this.bB.a(document, string2, "SFObjectStateManagerFileName"));
        }
        if (auo2 != null) {
            Element element = document.createElement("MonsterInfo");
            this.b(document, element, cgv2, string, auo2);
            node.appendChild(element);
        }
    }

    private void a(Document document, Node node, knc knc2, String string) {
        this.a(document, node, (drx)knc2, string);
        String string2 = lft.Jx(knc2.br());
        if (string2 != null) {
            node.appendChild(this.bB.a(document, string2, "SFObjectStateManagerFileName"));
        }
    }

    private void b(Document document, Node node, cgv cgv2, String string, auo auo2) {
        boolean bl2;
        float f2;
        Object object;
        Object object2;
        int n2;
        Element element = null;
        String string2 = auo2.EI();
        if (string2 != null) {
            element = this.bB.a(document, string2, "LevelUpName");
            node.appendChild(element);
        }
        if ((n2 = auo2.getAlignment()) != 0) {
            element = this.bB.c(document, n2, "Alignment");
            node.appendChild(element);
        }
        if (auo2.EH() != null) {
            element = document.createElement("KillOnSightList");
            for (int i2 = 0; i2 < auo2.EH().size(); ++i2) {
                String string3 = null;
                object2 = auo2.EH().iterator();
                while (object2.hasNext()) {
                    object = (Integer)object2.next();
                    string3 = hsj.bvJ().getName((Integer)object);
                    Element element2 = this.bB.a(document, string3, "SFResourceName");
                    element.appendChild(element2);
                }
            }
            node.appendChild(element);
        }
        if (auo2.EJ() != SFAIMonsterInfo$SpecialTypes.NONE) {
            element = this.bB.a(document, auo2.EJ().toString(), "Type");
            node.appendChild(element);
        }
        if ((double)(f2 = auo2.EG()) != 30.0) {
            element = this.bB.a(document, f2, "HearingRange");
            node.appendChild(element);
        }
        if (bl2 = auo2.EP()) {
            element = this.bB.a(document, bl2, "SenseOfSmell");
            node.appendChild(element);
        }
        if ((object2 = auo2.EF()) != SFAIConstants$SFAIMonsterFOV.FOV180) {
            element = this.bB.c(document, ((SFAIConstants$SFAIMonsterFOV)((Object)object2)).getAngle(), "FieldOfView");
            node.appendChild(element);
        }
        if ((object = auo2.EK()) != SFAIConstants$SFAIVisionType.DEFAULT) {
            element = this.bB.a(document, ((Enum)object).toString(), "VisionType");
            node.appendChild(element);
        }
    }

    private Element b(Document document, int n2, String string) {
        return this.bB.a(document, kiv.kxa[n2], string);
    }

    public Element b(Document document, int n2) {
        return this.bB.a(document, this.ResourceTree.getName(n2), "SFResourceName");
    }

    private Element a(Document document, bdf bdf2) {
        Element element = document.createElement("SFMeshObjectInfo");
        element.appendChild(this.bB.a(document, bdf2.Jq().name(), "SFMeshName"));
        if (bdf2.isInitialized()) {
            element.appendChild(this.bB.b(document, bdf2.getGUID(), "SFObjectGUID"));
        }
        return element;
    }

    private Element a(Document document, ljh ljh2) {
        Element element = document.createElement("SFMeshObjectInfo");
        element.appendChild(this.bB.a(document, ljh2.Jq().name(), "SFMeshName"));
        if (ljh2.kG() != null) {
            element.appendChild(this.bB.a(document, ljh2.kG(), "SFShaderName"));
        }
        if (ljh2.LA() != null) {
            element.appendChild(this.bB.a(document, ljh2.LA(), "SFTintColor"));
        }
        return element;
    }

    private Element c(Document document, int n2) {
        return this.bB.a(document, this.Xl.getName(n2), "SFSkillName");
    }

    private Element a(Document document, ilc ilc2) {
        Element element = document.createElement("SFExtraAbility");
        element.appendChild(this.bB.a(document, ilc2.bFR(), "SFExtraAbilityName"));
        switch (ilc2.getType()) {
            case 5: {
                this.a(document, (fgp)ilc2, element);
                break;
            }
            default: {
                dkh.c(5, "SFResourceWriter", "createSFExtraAbilityElement() Invalid extraabilitytype provided: '" + ilc2.bFR() + "'");
                return null;
            }
        }
        return element;
    }

    private void a(Document document, fgp fgp2, Element element) {
        this.a(document, (ilc)fgp2, element);
        element.appendChild(this.bB.a(document, fgp2.getFunctionName(), "SFFunctionName"));
    }

    private void a(Document document, ilc ilc2, Element element) {
        assert (ilc2 != null);
        if (ilc2.getGUID() != null) {
            element.appendChild(this.bB.b(document, ilc2.getGUID(), "SFObjectGUID"));
        }
    }
}

