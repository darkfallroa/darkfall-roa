// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import java.util.Map;
import org.w3c.dom.Attr;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import spenefett.gamelogic.framework.object.level.SFLevelObject;
import spenefett.gamelogic.framework.object.level.SFLevelObject$Types;
import spenefett.gamelogic.framework.object.specialeffect.SFSpecialEffectConstants;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFVector3;

public class lvt {
    private static final boolean bihg = false;
    private static final String bihh = SFDarkfallConfig.bprh + "xml-files/zones/";
    private final nmk bihi = new nmk(0, 1);
    private final lwk bihj = new lwk();
    private final lrs bihk = new lrs();
    private boolean bhxk;

    public lvt() {
    }

    public lvt(boolean bl) {
        this.bhxk = bl;
    }

    private String qpp() {
        String string = "";
        if (this.bhxk) {
            string = "filtered_";
        }
        return string;
    }

    public void aaa(Map map2, SFLevelObject$Types sFLevelObject$Types) {
        lqo lqo2 = null;
        switch (sFLevelObject$Types) {
            case NPC_CITY: {
                lqo2 = new lqo(bihh + this.qpp() + "dynamic_objects_npc_cities.xml").qlw();
                break;
            }
            case BINDSTONE: {
                lqo2 = new lqo(bihh + this.qpp() + "dynamic_objects_bindstones.xml").qlw();
                break;
            }
            case GAMBLING: {
                lqo2 = new lqo(bihh + this.qpp() + "dynamic_objects_gambling.xml").qlw();
                break;
            }
            case GUARD_TOWER: {
                lqo2 = new lqo(bihh + this.qpp() + "dynamic_objects_guardtowers.xml").qlw();
                break;
            }
            case INTERACTION: {
                lqo2 = new lqo(bihh + this.qpp() + "dynamic_objects_vendors.xml").qlw();
                break;
            }
            case PORTAL: {
                lqo2 = new lqo(bihh + this.qpp() + "dynamic_objects_portals.xml").qlw();
                break;
            }
            case SPAWN_POINT: {
                lqo2 = new lqo(bihh + this.qpp() + "dynamic_objects_spawnpoints.xml").qlw();
                break;
            }
            case SPECIAL_EFFECT: {
                lqo2 = new lqo(bihh + this.qpp() + "dynamic_objects_effects.xml").qlw();
                break;
            }
            case SOUND_EMITTER: {
                lqo2 = new lqo(bihh + this.qpp() + "dynamic_objects_sound_emitters.xml").qlw();
                break;
            }
            default: {
                nhv.aav(4, this.getClass().getSimpleName(), "Cannot write dynamic file for type: " + String.valueOf((Object)sFLevelObject$Types));
                return;
            }
        }
        Document document = this.bihj.qnj();
        Object object = this.bihj.aaa(document, "SFLevelInfoFile", this.bihi);
        Element element = null;
        document.appendChild((Node)object);
        if (sFLevelObject$Types == SFLevelObject$Types.SPAWN_POINT) {
            Element element2 = document.createElement("Group");
            Object object2 = document.createAttribute("Id");
            object2.setNodeValue("1");
            element2.setAttributeNode((Attr)object2);
            object.appendChild(element2);
            object = element2;
        }
        for (Object object2 : map2.keySet()) {
            Element element3 = document.createElement("Level");
            element = this.bihk.aaa(document, (Integer)object2, "Guid");
            element3.appendChild(element);
            Element element4 = document.createElement("LevelObjectList");
            element3.appendChild(element4);
            this.aaa(document, element4, (List)map2.get(object2), sFLevelObject$Types);
            if (!element4.hasChildNodes()) continue;
            object.appendChild(element3);
        }
        lrr.aaa(document, lqo2);
    }

    private void aaa(Document document, Node node, List list, SFLevelObject$Types sFLevelObject$Types) {
        if (list == null) {
            nhv.aav(4, this.getClass().getSimpleName(), "createDynamicObjectNodesForLevel() : Objects is null for Type = " + String.valueOf((Object)sFLevelObject$Types));
            return;
        }
        for (SFLevelObject sFLevelObject : list) {
            switch (sFLevelObject$Types) {
                case SPECIAL_EFFECT: {
                    this.aaa(document, node, sFLevelObject);
                    break;
                }
                case INTERACTION: {
                    this.aab(document, node, sFLevelObject);
                    break;
                }
                case SPAWN_POINT: {
                    this.aah(document, node, sFLevelObject);
                    break;
                }
                case BINDSTONE: {
                    this.aac(document, node, sFLevelObject);
                    break;
                }
                case NPC_CITY: {
                    this.aad(document, node, sFLevelObject);
                    break;
                }
                case GAMBLING: {
                    this.aae(document, node, sFLevelObject);
                    break;
                }
                case GUARD_TOWER: {
                    this.aaf(document, node, sFLevelObject);
                    break;
                }
                case PORTAL: {
                    this.aag(document, node, sFLevelObject);
                    break;
                }
                case SOUND_EMITTER: {
                    this.aai(document, node, sFLevelObject);
                    break;
                }
            }
        }
    }

    private void aaa(Document document, Node node, SFLevelObject sFLevelObject) {
        if (sFLevelObject instanceof cga) {
            Element element = document.createElement("SFLevelObjectSpecialEffect");
            node.appendChild(element);
            cga cga2 = (cga)sFLevelObject;
            int n = cga2.fuu();
            String string = SFSpecialEffectConstants.cch(n);
            if (string == null) {
                nhv.aav(5, this.getClass().getSimpleName(), "createEffectNode() : Invalid EffectType. Could not save SpecialEffect  =" + n);
                return;
            }
            Element element2 = this.bihk.aaa(document, string, "SFEffectType");
            element.appendChild(element2);
            if (cga2.fuv() != null) {
                element2 = this.bihk.aaa(document, cga2.fuv(), "SourcePosition");
                element.appendChild(element2);
            }
            if (cga2.fuw() != null) {
                element2 = this.bihk.aaa(document, cga2.fuw(), "TargetPosition");
                element.appendChild(element2);
            }
        }
    }

    private void aab(Document document, Node node, SFLevelObject sFLevelObject) {
        if (sFLevelObject instanceof cfv) {
            Element element = document.createElement("SFLevelObjectInteraction");
            node.appendChild(element);
            cfv cfv2 = (cfv)sFLevelObject;
            Element element2 = this.bihk.aac(document, cfv2.getGUID());
            element.appendChild(element2);
            element2 = this.bihk.aaa(document, cfv2.getPosition(), "Position");
            element.appendChild(element2);
            element2 = this.bihk.aaa(document, cfv2.getRotation(), "Rotation");
            element.appendChild(element2);
            element2 = this.bihk.aaa(document, cfv2.fum(), "DescriptionFilename");
            element.appendChild(element2);
        }
    }

    private void aac(Document document, Node node, SFLevelObject sFLevelObject) {
        if (sFLevelObject instanceof cfs) {
            Element element = document.createElement("SFLevelObjectBindstone");
            node.appendChild(element);
            cfs cfs2 = (cfs)sFLevelObject;
            Element element2 = this.bihk.aaa(document, cfs2.getPosition(), "Position");
            element.appendChild(element2);
            element2 = this.bihk.aaa(document, cfs2.getRotation(), "Rotation");
            element.appendChild(element2);
            element2 = this.bihk.aaa(document, cfs2.getResourceName(), "SFResourceName");
            element.appendChild(element2);
            element2 = this.bihk.aaa(document, cfs2.getName(), "SFName");
            element.appendChild(element2);
        }
    }

    private void aad(Document document, Node node, SFLevelObject sFLevelObject) {
        if (sFLevelObject instanceof cfw) {
            Element element = document.createElement("SFLevelObjectNpcCity");
            node.appendChild(element);
            cfw cfw2 = (cfw)sFLevelObject;
            Element element2 = this.bihk.aaa(document, cfw2.getPosition(), "Position");
            element.appendChild(element2);
            element2 = this.bihk.aaa(document, cfw2.dxa(), "CityName");
            element.appendChild(element2);
            element2 = this.bihk.aaa(document, cfw2.getRadius(), "SFRadius");
            element.appendChild(element2);
        }
    }

    private void aae(Document document, Node node, SFLevelObject sFLevelObject) {
        if (sFLevelObject instanceof cft) {
            Element element = document.createElement("SFLevelObjectGambling");
            node.appendChild(element);
            cft cft2 = (cft)sFLevelObject;
            Element element2 = this.bihk.aaa(document, cft2.Position, "Position");
            element.appendChild(element2);
            element2 = this.bihk.aaa(document, cft2.Rotation, "Rotation");
            element.appendChild(element2);
            element2 = this.bihk.aaa(document, cft2.ResourceName, "SFResourceName");
            element.appendChild(element2);
        }
    }

    private void aaf(Document document, Node node, SFLevelObject sFLevelObject) {
        if (sFLevelObject instanceof cfu) {
            Element element = document.createElement("SFLevelObjectGuardTower");
            node.appendChild(element);
            cfu cfu2 = (cfu)sFLevelObject;
            Element element2 = this.bihk.aaa(document, cfu2.getPosition(), "Position");
            element.appendChild(element2);
            element2 = this.bihk.aaa(document, cfu2.getRotation(), "Rotation");
            element.appendChild(element2);
            element2 = this.bihk.aaa(document, cfu2.getResourceName(), "SFResourceName");
            element.appendChild(element2);
        }
    }

    private void aag(Document document, Node node, SFLevelObject sFLevelObject) {
        if (sFLevelObject instanceof cfx) {
            SFVector3[] sFVector3Array;
            Element element = document.createElement("SFLevelObjectPortal");
            node.appendChild(element);
            cfx cfx2 = (cfx)sFLevelObject;
            Element element2 = this.bihk.aaa(document, cfx2.Position, "Position");
            element.appendChild(element2);
            element2 = this.bihk.aaa(document, cfx2.Rotation, "Rotation");
            element.appendChild(element2);
            element2 = this.bihk.aaa(document, cfx2.ResourceName, "SFResourceName");
            element.appendChild(element2);
            element2 = this.bihk.aaa(document, cfx2.DisplayName, "DisplayName");
            element.appendChild(element2);
            element2 = this.bihk.aaa(document, cfx2.oup, "KeyResource");
            element.appendChild(element2);
            element2 = this.bihk.aaa(document, cfx2.ouo, "NeedsKey");
            element.appendChild(element2);
            element2 = document.createElement("Targets");
            element.appendChild(element2);
            for (SFVector3 sFVector3 : sFVector3Array = cfx2.oun) {
                Element element3 = this.bihk.aaa(document, sFVector3, "Target");
                element2.appendChild(element3);
            }
        }
    }

    private void aah(Document document, Node node, SFLevelObject sFLevelObject) {
        if (sFLevelObject instanceof cfz) {
            Element element = document.createElement("SFLevelObjectSpawnPoint");
            node.appendChild(element);
            cfz cfz2 = (cfz)sFLevelObject;
            Element element2 = this.bihk.aac(document, cfz2.getGUID());
            element.appendChild(element2);
            element2 = this.bihk.aaa(document, cfz2.getPosition(), "Position");
            element.appendChild(element2);
            element2 = this.bihk.aaa(document, cfz2.fum(), "DescriptionFilename");
            element.appendChild(element2);
        }
    }

    private void aai(Document document, Node node, SFLevelObject sFLevelObject) {
        if (sFLevelObject instanceof cfy) {
            cfy cfy2 = (cfy)sFLevelObject;
            node.appendChild(cfy2.aaa(document, this.bihk));
        }
    }
}

