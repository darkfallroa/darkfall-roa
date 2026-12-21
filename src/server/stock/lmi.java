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
import spenefett.gamelogic.framework.object.level.SFLevelObject$Types;
import spenefett.util.SFVector3;

public class lmi {
    private static final boolean bX = false;
    private static final String lnB = hip.igT + "xml-files/zones/";
    private final hhc bA = new hhc(0, 1);
    private final krm aD = new krm();
    private final cuj bB = new cuj();
    private boolean cSa;

    public lmi() {
    }

    public lmi(boolean bl2) {
        this.cSa = bl2;
    }

    private String cnz() {
        String string = "";
        if (this.cSa) {
            string = "filtered_";
        }
        return string;
    }

    public void a(Map map2, SFLevelObject$Types sFLevelObject$Types) {
        jtz jtz2 = null;
        switch (sFLevelObject$Types) {
            case BINDSTONE: {
                jtz2 = new jtz(lnB + this.cnz() + "dynamic_objects_bindstones.xml").bUE();
                break;
            }
            case GUARD_TOWER: {
                jtz2 = new jtz(lnB + this.cnz() + "dynamic_objects_guardtowers.xml").bUE();
                break;
            }
            case INTERACTION: {
                jtz2 = new jtz(lnB + this.cnz() + "dynamic_objects_vendors.xml").bUE();
                break;
            }
            case PORTAL: {
                jtz2 = new jtz(lnB + this.cnz() + "dynamic_objects_portals.xml").bUE();
                break;
            }
            case SPAWN_POINT: {
                jtz2 = new jtz(lnB + this.cnz() + "dynamic_objects_spawnpoints.xml").bUE();
                break;
            }
            case SPECIAL_EFFECT: {
                jtz2 = new jtz(lnB + this.cnz() + "dynamic_objects_effects.xml").bUE();
                break;
            }
            case SOUND_EMITTER: {
                jtz2 = new jtz(lnB + this.cnz() + "dynamic_objects_sound_emitters.xml").bUE();
                break;
            }
            default: {
                dkh.c(4, this.getClass().getSimpleName(), "Cannot write dynamic file for type: " + (Object)((Object)sFLevelObject$Types));
                return;
            }
        }
        Document document = this.aD.ajB();
        Object object = this.aD.a(document, "SFLevelInfoFile", this.bA);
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
            element = this.bB.c(document, (Integer)object2, "Guid");
            element3.appendChild(element);
            Element element4 = document.createElement("LevelObjectList");
            element3.appendChild(element4);
            this.a(document, element4, (List)map2.get(object2), sFLevelObject$Types);
            if (!element4.hasChildNodes()) continue;
            object.appendChild(element3);
        }
        gbw.b(document, jtz2);
    }

    private void a(Document document, Node node, List list, SFLevelObject$Types sFLevelObject$Types) {
        if (list == null) {
            dkh.c(4, this.getClass().getSimpleName(), "createDynamicObjectNodesForLevel() : Objects is null for Type = " + (Object)((Object)sFLevelObject$Types));
            return;
        }
        for (ckm ckm2 : list) {
            switch (sFLevelObject$Types) {
                case SPECIAL_EFFECT: {
                    this.a(document, node, ckm2);
                    break;
                }
                case INTERACTION: {
                    this.b(document, node, ckm2);
                    break;
                }
                case SPAWN_POINT: {
                    this.f(document, node, ckm2);
                    break;
                }
                case BINDSTONE: {
                    this.c(document, node, ckm2);
                    break;
                }
                case GUARD_TOWER: {
                    this.d(document, node, ckm2);
                    break;
                }
                case PORTAL: {
                    this.e(document, node, ckm2);
                    break;
                }
                case SOUND_EMITTER: {
                    this.g(document, node, ckm2);
                    break;
                }
            }
        }
    }

    private void a(Document document, Node node, ckm ckm2) {
        if (ckm2 instanceof kjv) {
            Element element = document.createElement("SFLevelObjectSpecialEffect");
            node.appendChild(element);
            kjv kjv2 = (kjv)ckm2;
            int n2 = kjv2.es();
            String string = lut.N(n2);
            if (string == null) {
                dkh.c(5, this.getClass().getSimpleName(), "createEffectNode() : Invalid EffectType. Could not save SpecialEffect  =" + n2);
                return;
            }
            Element element2 = this.bB.a(document, string, "SFEffectType");
            element.appendChild(element2);
            if (kjv2.getSourcePosition() != null) {
                element2 = this.bB.a(document, kjv2.getSourcePosition(), "SourcePosition");
                element.appendChild(element2);
            }
            if (kjv2.getTargetPosition() != null) {
                element2 = this.bB.a(document, kjv2.getTargetPosition(), "TargetPosition");
                element.appendChild(element2);
            }
        }
    }

    private void b(Document document, Node node, ckm ckm2) {
        if (ckm2 instanceof git) {
            Element element = document.createElement("SFLevelObjectInteraction");
            node.appendChild(element);
            git git2 = (git)ckm2;
            Element element2 = this.bB.c(document, git2.getGUID());
            element.appendChild(element2);
            element2 = this.bB.a(document, git2.getPosition(), "Position");
            element.appendChild(element2);
            element2 = this.bB.a(document, git2.getRotation(), "Rotation");
            element.appendChild(element2);
            element2 = this.bB.a(document, git2.bi(), "DescriptionFilename");
            element.appendChild(element2);
        }
    }

    private void c(Document document, Node node, ckm ckm2) {
        if (ckm2 instanceof dzy) {
            Element element = document.createElement("SFLevelObjectBindstone");
            node.appendChild(element);
            dzy dzy2 = (dzy)ckm2;
            Element element2 = this.bB.a(document, dzy2.getPosition(), "Position");
            element.appendChild(element2);
            element2 = this.bB.a(document, dzy2.getRotation(), "Rotation");
            element.appendChild(element2);
            element2 = this.bB.a(document, dzy2.getResourceName(), "SFResourceName");
            element.appendChild(element2);
            element2 = this.bB.a(document, dzy2.getName(), "SFName");
            element.appendChild(element2);
        }
    }

    private void d(Document document, Node node, ckm ckm2) {
        if (ckm2 instanceof bgt) {
            Element element = document.createElement("SFLevelObjectGuardTower");
            node.appendChild(element);
            bgt bgt2 = (bgt)ckm2;
            Element element2 = this.bB.a(document, bgt2.getPosition(), "Position");
            element.appendChild(element2);
            element2 = this.bB.a(document, bgt2.getRotation(), "Rotation");
            element.appendChild(element2);
            element2 = this.bB.a(document, bgt2.getResourceName(), "SFResourceName");
            element.appendChild(element2);
        }
    }

    private void e(Document document, Node node, ckm ckm2) {
        if (ckm2 instanceof kjx) {
            SFVector3[] sFVector3Array;
            Element element = document.createElement("SFLevelObjectPortal");
            node.appendChild(element);
            kjx kjx2 = (kjx)ckm2;
            Element element2 = this.bB.a(document, kjx2.Position, "Position");
            element.appendChild(element2);
            element2 = this.bB.a(document, kjx2.Rotation, "Rotation");
            element.appendChild(element2);
            element2 = this.bB.a(document, kjx2.ResourceName, "SFResourceName");
            element.appendChild(element2);
            element2 = this.bB.a(document, kjx2.DisplayName, "DisplayName");
            element.appendChild(element2);
            element2 = this.bB.a(document, kjx2.dc, "KeyResource");
            element.appendChild(element2);
            element2 = this.bB.a(document, kjx2.db, "NeedsKey");
            element.appendChild(element2);
            element2 = document.createElement("Targets");
            element.appendChild(element2);
            for (SFVector3 sFVector3 : sFVector3Array = kjx2.da) {
                Element element3 = this.bB.a(document, sFVector3, "Target");
                element2.appendChild(element3);
            }
        }
    }

    private void f(Document document, Node node, ckm ckm2) {
        if (ckm2 instanceof dhi) {
            Element element = document.createElement("SFLevelObjectSpawnPoint");
            node.appendChild(element);
            dhi dhi2 = (dhi)ckm2;
            Element element2 = this.bB.c(document, dhi2.getGUID());
            element.appendChild(element2);
            element2 = this.bB.a(document, dhi2.getPosition(), "Position");
            element.appendChild(element2);
            element2 = this.bB.a(document, dhi2.bi(), "DescriptionFilename");
            element.appendChild(element2);
        }
    }

    private void g(Document document, Node node, ckm ckm2) {
        if (ckm2 instanceof bia) {
            bia bia2 = (bia)ckm2;
            node.appendChild(bia2.a(document, this.bB));
        }
    }
}

