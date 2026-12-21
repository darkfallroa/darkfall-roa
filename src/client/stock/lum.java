// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import com.thoughtworks.xstream.XStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;
import spenefett.gamelogic.framework.object.SFObject;
import spenefett.gamelogic.framework.object.ai.spawnpoint.SFAISpawnpoint;
import spenefett.gamelogic.framework.object.environment.SFEnvironment;
import spenefett.gamelogic.framework.object.environment.SFEnvironmentObjectTypes;
import spenefett.gamelogic.framework.object.event.SFGlobalEvent;
import spenefett.gamelogic.framework.object.inventory.SFInventoryConstants;
import spenefett.gamelogic.framework.object.meshobject.SFMeshObjectConstants;
import spenefett.gamelogic.framework.object.meshobject.SFMeshObjectConstants$MeshTypes;
import spenefett.gamelogic.framework.object.meshobject.client.SFAnimatedMeshObjectClient$RandomAnimationTypes;
import spenefett.gamelogic.framework.object.physicalobject.SFPhysicalObject;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.gamelogic.framework.object.specialeffect.SFSpecialEffectConstants;
import spenefett.gamelogic.framework.object.trigger.SFTriggerVolumeDefinition;
import spenefett.gamelogic.framework.object.worldobject.representation.SFSphereShapeRepresentationObject;
import spenefett.io.SFIOManager;
import spenefett.util.SFColor;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFGUID;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFVector3;

public class lum {
    private static final boolean bibf = false;
    private SFGUID pdx = null;
    private final luh bibg = new luh();
    private final lul bibh = new lul();
    private dep ewf = null;
    private lvo vji = null;
    private final nga bibi;
    private final nga bibj;
    private SFIOManager beml = null;
    private boolean bibk;

    public lum(SFGUID sFGUID) {
        this.pdx = sFGUID;
        this.bibi = ngb.sbn().ajt(this.pdx.getNodeID(), this.pdx.getObjectSpaceGUID());
        this.bibj = ngb.sbn().dwy(0);
    }

    public void aaa(dep dep2) {
        this.ewf = dep2;
    }

    private SFGUID dlw(int n) {
        return this.bibj.dlu(n);
    }

    private SFGUID dlu(int n) {
        return this.bibi.dlu(n);
    }

    public SFObject aeq(Node node) {
        Node node2 = node;
        if (node2.getNodeName().equals("SFWorldMeshObject")) {
            return this.aer(node);
        }
        if (node2.getNodeName().equals("SFWorldModuleObject")) {
            return this.aet(node);
        }
        if (node2.getNodeName().equals("SFWorldAnimatedMeshObject")) {
            return this.aes(node);
        }
        if (node2.getNodeName().equals("SFPhysicalObject")) {
            return this.afe(node);
        }
        if (node2.getNodeName().equals("SFDirectionalLight")) {
            return this.aev(node);
        }
        if (node2.getNodeName().equals("SFPointLight")) {
            return this.aeu(node);
        }
        if (node2.getNodeName().equals("SFSpotLight")) {
            return this.aew(node);
        }
        if (node2.getNodeName().equals("SFSphericalLight")) {
            return this.agb(node);
        }
        if (node2.getNodeName().equals("SFAudio")) {
            return this.aex(node);
        }
        if (node2.getNodeName().equals("SFWorldParticleSystemObject")) {
            return this.afa(node);
        }
        if (node2.getNodeName().equals("SFWorldModuleObject")) {
            return this.aet(node);
        }
        if (node2.getNodeName().equals("SFResource")) {
            try {
                return this.aff(node);
            }
            catch (acf acf2) {
                nhv.aad("SFObjectNodeParser", acf2);
                return null;
            }
        }
        if (node2.getNodeName().equals("SFAIMonster")) {
            assert (false) : "Not supported!";
        } else {
            if (node2.getNodeName().equals("SFPlanet")) {
                return this.afx(node);
            }
            if (node2.getNodeName().equals("SFAtmosphere")) {
                return this.afu(node);
            }
            if (node2.getNodeName().equals("SFHemisphere")) {
                return this.afv(node);
            }
            if (node2.getNodeName().equals("SFWind")) {
                return this.afw(node);
            }
            if (node2.getNodeName().equals("SFLightManagerSetup")) {
                return this.aga(node);
            }
            if (node2.getNodeName().equals("SFLogicObject")) {
                return this.afd(node);
            }
            if (node2.getNodeName().equals("SFWorldAnimatedMeshObject")) {
                return this.aes(node);
            }
            if (node2.getNodeName().equals("SFRelation")) {
                return this.afg(node);
            }
            if (node2.getNodeName().equals("SFCamera")) {
                return this.afc(node);
            }
            if (node2.getNodeName().equals("SFSpecialEffect")) {
                return this.agc(node);
            }
            if (node2.getNodeName().equals("SFSpawnPoint")) {
                return this.afq(node);
            }
            if (node2.getNodeName().equals("SFWorldGlobalLinearFogObject")) {
                return this.aey(node);
            }
            if (node2.getNodeName().equals("SFWorldParticleSystemObject")) {
                return this.afa(node);
            }
            if (node2.getNodeName().equals("SFWorldTri1ParticleSystemObject")) {
                return this.afb(node);
            }
            if (node2.getNodeName().equals("SFInteraction")) {
                return this.afz(node);
            }
            if (node2.getNodeName().equals("SFEnvironment")) {
                return this.agd(node);
            }
            if (node2.getNodeName().equals("SFObjectModuleCollectionDescription") || node2.getNodeName().equals("SFObjectCollectionDescription")) {
                return this.afh(node);
            }
            if (node2.getNodeName().equals("SFBindstone")) {
                return this.afm(node);
            }
            if (node2.getNodeName().equals("SFNpcCity")) {
                return this.afl(node);
            }
            if (node2.getNodeName().equals("SFGambling")) {
                return this.afn(node);
            }
            if (node2.getNodeName().equals("SFGuardTower")) {
                return this.afo(node);
            }
            if (node2.getNodeName().equals("SFPortal")) {
                return this.afp(node);
            }
            if (node2.getNodeName().equals("SFRoad")) {
                return this.afr(node);
            }
            if (node2.getNodeName().equals("SFObjectCollection")) {
                return this.afh(node);
            }
            if (node2.getNodeName().equals("SpawnPointTemplateReference")) {
                return this.afk(node);
            }
            if (node2.getNodeName().equals("SFInteractionTemplateReferance")) {
                return this.afy(node);
            }
            if (node2.getNodeName().equals("SFElevator")) {
                return this.age(node);
            }
            if (node2.getNodeName().equals("SphereShape")) {
                return this.agf(node);
            }
            if (node2.getNodeName().equals("SpawnTileTemplateReference")) {
                return this.afj(node);
            }
            if (node2.getNodeName().equals("SFGlobalEventRep")) {
                return this.aft(node);
            }
            if (node2.getNodeName().equals("SFRoad")) {
                return this.afr(node);
            }
            if (node2.getNodeName().equals("SFSoundEmitterRep")) {
                return this.afs(node);
            }
            if (node2.getNodeName().equals("SFTriggerVolumeRep")) {
                return this.anc(node);
            }
        }
        return null;
    }

    public duw aer(Node node) {
        int n;
        duw duw2 = null;
        NodeList nodeList = node.getChildNodes();
        Node node2 = null;
        SFGUID sFGUID = null;
        SFVector3 sFVector3 = null;
        SFVector3 sFVector32 = null;
        String string = null;
        float f = 1.0f;
        boolean bl = false;
        boolean bl2 = true;
        dza dza2 = null;
        int n2 = 0;
        String string2 = null;
        for (n = 0; n < nodeList.getLength(); ++n) {
            node2 = nodeList.item(n);
            if (node2.getNodeName().equals("LocalID")) {
                sFGUID = this.dlw(lrq.abd(node2));
                continue;
            }
            if (node2.getNodeName().equals("Guid")) {
                sFGUID = this.dlu(lrq.abd(node2));
                continue;
            }
            if (node2.getNodeName().equals("Position")) {
                sFVector3 = lrq.abh(node2);
                continue;
            }
            if (node2.getNodeName().equals("Rotation")) {
                sFVector32 = lrq.abh(node2);
                continue;
            }
            if (node2.getNodeName().equals("DescriptionFilename")) {
                string = lrq.aay(node2);
                continue;
            }
            if (node2.getNodeName().equals("Scale")) {
                f = lrq.aba(node2);
                continue;
            }
            if (node2.getNodeName().equals("ShadowShader")) {
                bl = lrq.abf(node2);
                continue;
            }
            if (node2.getNodeName().equals("ShaderList")) {
                dza2 = this.afi(node2);
                continue;
            }
            if (node2.getNodeName().equals("Visible")) {
                bl2 = lrq.abf(node2);
                continue;
            }
            if (node2.getNodeName().equals("ResourceType")) {
                n2 = lrq.abd(node2);
                continue;
            }
            if (!node2.getNodeName().equals("GLResourceType")) continue;
            string2 = lrq.aay(node2);
        }
        if (sFGUID != null && sFVector3 != null && sFVector32 != null && string != null) {
            String string3;
            dux dux2;
            if (!sFVector3.isWithinBounds()) {
                // empty if block
            }
            duw2 = new duw();
            duw2.setGUID(sFGUID);
            duw2.setPosition(sFVector3);
            duw2.aab(sFVector32);
            string = lqq.bfe(string);
            duw2.setScale(f);
            duw2.asw(bl);
            duw2.aaa(dza2);
            duw2.setObjectDescriptionFilename(string);
            duw2.setVisible(bl2);
            if (n2 != 0) {
                duw2.setObjectType(n2);
            }
            if (string2 != null) {
                n = SFGamelogicInfo.sby().arm(string2);
                duw2.aai(n);
            }
            if ((dux2 = this.bibh.bii(string3 = "xml/" + string)) != null) {
                duw2.atf(true);
                duw2.aaa(dux2);
            }
            if (string != null) {
                duw2.asb(this.bibh.big(string3));
            } else {
                nhv.aav(4, "spenefett.io.xml.objectdescparser.SFObjectNodeParser", "parseWorldMeshObjectNode() : No Description filename!");
            }
        } else {
            nhv.aav(4, this.getClass().getName(), "Could not create new SFWorldMeshObject. A variable was null!");
            nhv.brk("Pos=" + String.valueOf(sFVector3) + ", Rot=" + String.valueOf(sFVector32) + ", DescFilename=" + string);
        }
        return duw2;
    }

    private SFObject aes(Node node) {
        if (this.vji == null) {
            this.vji = SFDarkfallConfig.sam() || SFDarkfallConfig.sag() ? new lvo(false) : new lvo(true);
        }
        cjb cjb2 = null;
        NodeList nodeList = node.getChildNodes();
        Node node2 = null;
        SFGUID sFGUID = null;
        SFVector3 sFVector3 = null;
        SFVector3 sFVector32 = null;
        String string = null;
        for (int i = 0; i < nodeList.getLength(); ++i) {
            node2 = nodeList.item(i);
            if (node2.getNodeName().equals("LocalID")) {
                sFGUID = this.dlw(lrq.abd(node2));
                continue;
            }
            if (node2.getNodeName().equals("Guid")) {
                sFGUID = this.dlu(lrq.abd(node2));
                continue;
            }
            if (node2.getNodeName().equals("Position")) {
                sFVector3 = lrq.abh(node2);
                continue;
            }
            if (node2.getNodeName().equals("Rotation")) {
                sFVector32 = lrq.abh(node2);
                sFVector32.modtoPI();
                continue;
            }
            if (!node2.getNodeName().equals("DescriptionFilename")) continue;
            string = lrq.aay(node2);
        }
        if (sFGUID != null && sFVector3 != null && sFVector32 != null && string != null) {
            if (SFDarkfallConfig.sah()) {
                adb adb2 = new adb();
                Object object = string;
                String[] stringArray = new String[]{"horse.xml", "garmin.xml", "death_pig.xml"};
                List<String> list = Arrays.asList(stringArray);
                if (((String)object).endsWith("_rider.xml")) {
                    object = lqq.bfj(string);
                    object = ((String)object).substring(0, ((String)object).lastIndexOf("_rider")) + ".xml";
                    adb2.aaa(SFAnimatedMeshObjectClient$RandomAnimationTypes.RANDOM_RIDER);
                } else if (((String)object).endsWith("_dead.xml")) {
                    object = lqq.bfj(string);
                    object = ((String)object).substring(0, ((String)object).lastIndexOf("_dead")) + ".xml";
                    adb2.aaa(SFAnimatedMeshObjectClient$RandomAnimationTypes.RANDOM_DEATH);
                } else if (list.contains(object)) {
                    adb2.aaa(SFAnimatedMeshObjectClient$RandomAnimationTypes.RANDOM_MOUNT);
                }
                int n = SFResourceConstants.aqe((String)object);
                if (n > 0) {
                    adb2.setGUID(sFGUID);
                    adb2.setPosition(sFVector3);
                    adb2.aab(sFVector32);
                    adb2.aai(n);
                    adb2.aab(ltr.qon());
                    adb2.aac(ltr.qoo());
                    return adb2;
                }
                adb2.setGUID(sFGUID);
                adb2.setPosition(sFVector3);
                adb2.aab(sFVector32);
                adb2.aai(n);
                adb2.aao(string);
                return adb2;
            }
            cjb2 = this.vji.aad(string, SFMeshObjectConstants$MeshTypes.GENERIC_ANIMATED_MESH);
            cjb2.setGUID(sFGUID);
            cjb2.ado(sFVector3);
            cjb2.adq(sFVector32);
        } else {
            nhv.aav(4, this.getClass().getName(), "Could not create new SFWorldMeshObject. A variable was null!");
        }
        return cjb2;
    }

    private duy aet(Node node) {
        duy duy2 = null;
        NodeList nodeList = node.getChildNodes();
        Node node2 = null;
        SFGUID sFGUID = null;
        ngl ngl2 = null;
        SFObject sFObject = null;
        for (int i = 0; i < nodeList.getLength(); ++i) {
            node2 = nodeList.item(i);
            if (node2.getNodeName().equals("LocalID")) {
                sFGUID = this.dlw(lrq.abd(node2));
                continue;
            }
            if (node2.getNodeName().equals("Guid")) {
                sFGUID = this.dlu(lrq.abd(node2));
                continue;
            }
            if (node2.getNodeName().equals("CellPosition")) {
                ngl2 = lrq.abi(node2);
                continue;
            }
            if (sFObject != null) continue;
            sFObject = this.aeq(node2);
        }
        if (sFObject != null && sFObject.getGUID() != null && ngl2 != null) {
            duy2 = new duy();
            duy2.setGUID(sFObject.getGUID());
            duy2.aak(sFObject);
            duy2.setObjectDescriptionFilename(sFObject.getObjectDescriptionFilename());
            duy2.aaf(ngl2);
        } else {
            nhv.aav(4, this.getClass().getName(), "Could not create new SFWorldModuleWrapperObject. A variable was null!");
            nhv.brk("WrappedObject:" + String.valueOf(sFObject));
        }
        return duy2;
    }

    private dwg aeu(Node node) {
        dwg dwg2 = null;
        NodeList nodeList = node.getChildNodes();
        Node node2 = null;
        SFVector3 sFVector3 = null;
        SFColor sFColor = null;
        SFColor sFColor2 = null;
        SFColor sFColor3 = null;
        SFVector3 sFVector32 = null;
        float f = 0.0f;
        float f2 = 0.0f;
        SFGUID sFGUID = null;
        for (int i = 0; i < nodeList.getLength(); ++i) {
            node2 = nodeList.item(i);
            if (node2.getNodeName().equals("LocalID")) {
                sFGUID = this.dlw(lrq.abd(node2));
                continue;
            }
            if (node2.getNodeName().equals("Guid")) {
                sFGUID = this.dlu(lrq.abd(node2));
                continue;
            }
            if (node2.getNodeName().equals("Position")) {
                sFVector3 = lrq.abh(node2);
                continue;
            }
            if (node2.getNodeName().equals("Ambient")) {
                sFColor = lrq.abk(node2);
                continue;
            }
            if (node2.getNodeName().equals("Diffuse")) {
                sFColor2 = lrq.abk(node2);
                continue;
            }
            if (node2.getNodeName().equals("Specular")) {
                sFColor3 = lrq.abk(node2);
                continue;
            }
            if (node2.getNodeName().equals("Attenuation")) {
                sFVector32 = lrq.abh(node2);
                continue;
            }
            if (node2.getNodeName().equals("Falloff")) {
                f = lrq.aba(node2);
                continue;
            }
            if (!node2.getNodeName().equals("Range")) continue;
            f2 = lrq.aba(node2);
        }
        if (sFGUID != null && sFVector3 != null && sFColor != null && sFColor2 != null && sFColor3 != null && sFVector32 != null) {
            dwg2 = new dwg();
            dwg2.setGUID(sFGUID);
            dwg2.setPosition(sFVector3);
            dwg2.aaa(sFColor);
            dwg2.aab(sFColor2);
            dwg2.aac(sFColor3);
            dwg2.agm(sFVector32);
            dwg2.apx(f);
            dwg2.setRange(f2);
            dwg2.setOn(true);
        } else {
            nhv.aav(0, this.getClass().getName(), "Atten: " + String.valueOf(sFVector32) + ", Pos: " + String.valueOf(sFVector3));
            nhv.aav(5, this.getClass().getName(), "Could not create new PointLight object. A variable was null!");
        }
        return dwg2;
    }

    private dwd aev(Node node) {
        dwd dwd2 = null;
        NodeList nodeList = node.getChildNodes();
        Node node2 = null;
        SFGUID sFGUID = null;
        SFVector3 sFVector3 = null;
        SFColor sFColor = null;
        SFColor sFColor2 = null;
        SFColor sFColor3 = null;
        for (int i = 0; i < nodeList.getLength(); ++i) {
            node2 = nodeList.item(i);
            if (node2.getNodeName().equals("LocalID")) {
                sFGUID = this.dlw(lrq.abd(node2));
                continue;
            }
            if (node2.getNodeName().equals("Guid")) {
                sFGUID = this.dlu(lrq.abd(node2));
                continue;
            }
            if (node2.getNodeName().equals("Direction")) {
                sFVector3 = lrq.abh(node2);
                continue;
            }
            if (node2.getNodeName().equals("Ambient")) {
                sFColor = lrq.abk(node2);
                continue;
            }
            if (node2.getNodeName().equals("Diffuse")) {
                sFColor2 = lrq.abk(node2);
                continue;
            }
            if (!node2.getNodeName().equals("Specular")) continue;
            sFColor3 = lrq.abk(node2);
        }
        if (sFGUID != null && sFVector3 != null && sFColor != null && sFColor2 != null && sFColor3 != null) {
            dwd2 = new dwd();
            dwd2.setGUID(sFGUID);
            dwd2.agl(sFVector3);
            dwd2.aaa(sFColor);
            dwd2.aab(sFColor2);
            dwd2.aac(sFColor3);
            dwd2.setOn(true);
        } else {
            nhv.aav(4, this.getClass().getName(), "Could not create new DirectionalLight object. A variable was null!");
        }
        return dwd2;
    }

    private dwi aew(Node node) {
        dwi dwi2 = null;
        nhv.aav(4, this.getClass().getName(), "getSpotLightData *NOT IMPLEMENTED*!");
        return dwi2;
    }

    private duv aex(Node node) {
        duv duv2 = null;
        NodeList nodeList = node.getChildNodes();
        Node node2 = null;
        SFGUID sFGUID = null;
        SFVector3 sFVector3 = null;
        SFVector3 sFVector32 = null;
        String string = null;
        boolean bl = false;
        for (int i = 0; i < nodeList.getLength(); ++i) {
            node2 = nodeList.item(i);
            if (node2.getNodeName().equals("LocalID")) {
                sFGUID = this.dlw(lrq.abd(node2));
                continue;
            }
            if (node2.getNodeName().equals("Guid")) {
                sFGUID = this.dlu(lrq.abd(node2));
                continue;
            }
            if (node2.getNodeName().equals("Position")) {
                sFVector3 = lrq.abh(node2);
                continue;
            }
            if (node2.getNodeName().equals("Rotation")) {
                sFVector32 = lrq.abh(node2);
                sFVector32.modtoPI();
                continue;
            }
            if (node2.getNodeName().equals("DescriptionFilename")) {
                string = lrq.aay(node2);
                continue;
            }
            if (!node2.getNodeName().equals("Active")) continue;
            bl = lrq.abf(node2);
        }
        if (sFGUID != null && sFVector3 != null && sFVector32 != null && string != null) {
            duv2 = new duv();
            duv2.setGUID(sFGUID);
            duv2.setActive(bl);
            duv2.asa(string);
            duv2.setPosition(sFVector3);
            duv2.aab(sFVector32);
        } else {
            nhv.aav(4, this.getClass().getName(), "Could not create new object. A variable was null!");
        }
        return duv2;
    }

    private dvx aey(Node node) {
        int n;
        dvx dvx2 = null;
        NodeList nodeList = node.getChildNodes();
        Node node2 = null;
        SFColorRGBA sFColorRGBA = null;
        float f = 0.0f;
        float f2 = 0.0f;
        boolean bl = false;
        SFGUID sFGUID = null;
        float f3 = 0.0f;
        boolean bl2 = false;
        boolean bl3 = false;
        int n2 = 0;
        for (n = 0; n < nodeList.getLength(); ++n) {
            node2 = nodeList.item(n);
            if (node2.getNodeName().equals("LocalID")) {
                sFGUID = this.dlw(lrq.abd(node2));
                continue;
            }
            if (node2.getNodeName().equals("Guid")) {
                sFGUID = this.dlu(lrq.abd(node2));
                continue;
            }
            if (node2.getNodeName().equals("FogColor")) {
                sFColorRGBA = lrq.abl(node2);
                continue;
            }
            if (node2.getNodeName().equals("FogStart")) {
                f = lrq.aba(node2);
                continue;
            }
            if (node2.getNodeName().equals("FogEnd")) {
                f2 = lrq.aba(node2);
                continue;
            }
            if (node2.getNodeName().equals("FogOn")) {
                bl = lrq.abf(node2);
                continue;
            }
            if (node2.getNodeName().equals("Density")) {
                f3 = lrq.aba(node2);
                continue;
            }
            if (node2.getNodeName().equals("RangeBased")) {
                bl2 = lrq.abf(node2);
                continue;
            }
            if (node2.getNodeName().equals("VertexFog")) {
                bl3 = lrq.abf(node2);
                continue;
            }
            if (!node2.getNodeName().equals("FogMethod")) continue;
            n2 = lrq.abd(node2);
        }
        if (sFGUID != null && sFColorRGBA != null) {
            if (!brk.aac(SFEnvironmentObjectTypes.ENVIRONMENT_TYPE_FOG)) {
                dvx2 = new dvx();
                dvx2.setGUID(net.bpfo);
                dvx2.afl(f);
                dvx2.afk(f2);
                dvx2.aae(sFColorRGBA);
                dvx2.atx(bl);
                dvx2.afh(f3);
                dvx2.atv(bl2);
                dvx2.atw(bl3);
                dvx2.cfe(n2);
            } else if (!SFDarkfallConfig.bplk && this.beml != null) {
                n = 1020;
                fls fls2 = (fls)this.beml.aac(1793);
                fls2.bfa(net.bpfo);
                fls2.aal(net.bowh);
                fls2.afl(f);
                fls2.afk(f2);
                fls2.aae(sFColorRGBA);
                fls2.atx(bl);
                fls2.afh(f3);
                fls2.atv(bl2);
                fls2.atw(bl3);
                fls2.cob(n2);
                fls2.coa(n);
                this.beml.aaa(fls2);
            } else {
                nhv.aav(4, this.getClass().getSimpleName(), "parseWorldGlobalLinearFogObjectNode() : IOModuleManager is null!");
            }
        } else {
            nhv.aav(4, this.getClass().getName(), "Could not create new SFFogObject. A variable was null!");
        }
        return dvx2;
    }

    private dvy aez(Node node) {
        dvy dvy2 = null;
        NodeList nodeList = node.getChildNodes();
        Node node2 = null;
        SFGUID sFGUID = null;
        SFVector3 sFVector3 = null;
        SFVector3 sFVector32 = null;
        String string = null;
        int n = 0;
        for (int i = 0; i < nodeList.getLength(); ++i) {
            node2 = nodeList.item(i);
            if (node2.getNodeName().equals("LocalID")) {
                sFGUID = this.dlw(lrq.abd(node2));
                continue;
            }
            if (node2.getNodeName().equals("Guid")) {
                sFGUID = this.dlu(lrq.abd(node2));
                continue;
            }
            if (node2.getNodeName().equals("Position")) {
                sFVector3 = lrq.abh(node2);
                continue;
            }
            if (node2.getNodeName().equals("Rotation")) {
                sFVector32 = lrq.abh(node2);
                sFVector32.modtoPI();
                continue;
            }
            if (node2.getNodeName().equals("DescriptionFilename")) {
                string = lrq.aay(node2);
                continue;
            }
            if (!node2.getNodeName().equals("RenderOrder")) continue;
            n = lrq.abd(node2);
        }
        if (sFGUID != null && sFVector3 != null && sFVector32 != null && string != null) {
            dvy2 = new dvy();
            dvy2.setGUID(sFGUID);
            dvy2.setPosition(sFVector3);
            dvy2.setRotation(sFVector32);
            dvy2.cff(n);
            dvy2.setObjectDescriptionFilename(string);
        } else {
            nhv.aav(4, this.getClass().getName(), "Could not create new SFWorldGlobalRenderObject. A variable was null!");
        }
        return dvy2;
    }

    public dwj afa(Node node) {
        dwj dwj2 = null;
        NodeList nodeList = node.getChildNodes();
        Node node2 = null;
        SFGUID sFGUID = null;
        SFVector3 sFVector3 = null;
        SFVector3 sFVector32 = null;
        SFVector3 sFVector33 = null;
        SFColorRGBA sFColorRGBA = null;
        SFColorRGBA sFColorRGBA2 = null;
        float f = 0.0f;
        float f2 = 0.0f;
        float f3 = 0.0f;
        float f4 = 0.0f;
        float f5 = 0.0f;
        float f6 = 0.0f;
        float f7 = 0.0f;
        boolean bl = false;
        int n = 0;
        boolean bl2 = false;
        int n2 = 0;
        float f8 = 0.0f;
        float f9 = 0.0f;
        boolean bl3 = false;
        String string = null;
        for (int i = 0; i < nodeList.getLength(); ++i) {
            node2 = nodeList.item(i);
            if (node2.getNodeName().equals("LocalID")) {
                sFGUID = this.dlw(lrq.abd(node2));
                continue;
            }
            if (node2.getNodeName().equals("Guid")) {
                sFGUID = this.dlu(lrq.abd(node2));
                continue;
            }
            if (node2.getNodeName().equals("Gravity")) {
                sFVector32 = lrq.abh(node2);
                continue;
            }
            if (node2.getNodeName().equals("Position")) {
                sFVector3 = lrq.abh(node2);
                continue;
            }
            if (node2.getNodeName().equals("StartVelocity")) {
                sFVector33 = lrq.abh(node2);
                continue;
            }
            if (node2.getNodeName().equals("EmitColor")) {
                sFColorRGBA = lrq.abl(node2);
                continue;
            }
            if (node2.getNodeName().equals("FadeColor")) {
                sFColorRGBA2 = lrq.abl(node2);
                continue;
            }
            if (node2.getNodeName().equals("PointSize")) {
                f = lrq.aba(node2);
                continue;
            }
            if (node2.getNodeName().equals("MaxSize")) {
                f2 = lrq.aba(node2);
                continue;
            }
            if (node2.getNodeName().equals("MinSize")) {
                f3 = lrq.aba(node2);
                continue;
            }
            if (node2.getNodeName().equals("ScaleA")) {
                f4 = lrq.aba(node2);
                continue;
            }
            if (node2.getNodeName().equals("ScaleB")) {
                f5 = lrq.aba(node2);
                continue;
            }
            if (node2.getNodeName().equals("ScaleC")) {
                f6 = lrq.aba(node2);
                continue;
            }
            if (node2.getNodeName().equals("FadeTime")) {
                f7 = lrq.aba(node2);
                continue;
            }
            if (node2.getNodeName().equals("ConstantSize")) {
                bl = lrq.abf(node2);
                continue;
            }
            if (node2.getNodeName().equals("NumberOfEmittingParticles")) {
                n = lrq.abd(node2);
                continue;
            }
            if (node2.getNodeName().equals("MaxNumverOfParticlesInAction")) {
                n2 = lrq.abd(node2);
                continue;
            }
            if (node2.getNodeName().equals("TextureName")) {
                string = lrq.aay(node2);
                continue;
            }
            if (node2.getNodeName().equals("AlphaBlendOnly")) {
                bl3 = lrq.abf(node2);
                continue;
            }
            if (node2.getNodeName().equals("AngleStart1")) {
                f8 = lrq.aba(node2);
                continue;
            }
            if (!node2.getNodeName().equals("AngleStart2")) continue;
            f9 = lrq.aba(node2);
        }
        if (sFGUID != null && sFVector32 != null && sFColorRGBA != null && sFColorRGBA2 != null) {
            dwj2 = new dwj();
            dwj2.setGUID(sFGUID);
            dwj2.setPosition(sFVector3);
            dwj2.agn(sFVector32);
            dwj2.ago(sFVector33);
            dwj2.aay(sFColorRGBA);
            dwj2.aaz(sFColorRGBA2);
            dwj2.aqa(f);
            dwj2.aqb(f2);
            dwj2.aqc(f3);
            dwj2.aqd(f4);
            dwj2.aqe(f5);
            dwj2.aqf(f6);
            dwj2.apn(f7);
            dwj2.setConstantSize(bl);
            dwj2.cfi(n);
            dwj2.cfj(n2);
            dwj2.setTextureName(string);
            dwj2.auc(bl3);
            dwj2.aqg(f8);
            dwj2.aqh(f9);
        } else {
            nhv.aav(4, this.getClass().getName(), "Could not create new SFWorldParticleSystemObject. A variable was null!");
        }
        return dwj2;
    }

    public dwk afb(Node node) {
        dwk dwk2 = null;
        NodeList nodeList = node.getChildNodes();
        Node node2 = null;
        SFGUID sFGUID = null;
        String string = null;
        SFVector3 sFVector3 = null;
        SFVector3 sFVector32 = null;
        SFColorRGBA sFColorRGBA = null;
        SFColorRGBA sFColorRGBA2 = null;
        float f = 0.0f;
        float f2 = 0.0f;
        float f3 = 0.0f;
        float f4 = 0.0f;
        float f5 = 0.0f;
        float f6 = 0.0f;
        float f7 = 0.0f;
        float f8 = 0.0f;
        float f9 = 0.0f;
        float f10 = 0.0f;
        float f11 = 0.0f;
        float f12 = 0.0f;
        float f13 = 0.0f;
        float f14 = 0.0f;
        float f15 = 0.0f;
        float f16 = 0.0f;
        float f17 = 0.0f;
        float f18 = 0.0f;
        float f19 = 0.0f;
        float f20 = 0.0f;
        float f21 = 0.0f;
        float f22 = 0.0f;
        int n = 0;
        for (int i = 0; i < nodeList.getLength(); ++i) {
            node2 = nodeList.item(i);
            if (node2.getNodeName().equals("LocalID")) {
                sFGUID = this.dlw(lrq.abd(node2));
                continue;
            }
            if (node2.getNodeName().equals("Guid")) {
                sFGUID = this.dlu(lrq.abd(node2));
                continue;
            }
            if (node2.getNodeName().equals("TextureName")) {
                string = lrq.aay(node2);
                continue;
            }
            if (node2.getNodeName().equals("Position")) {
                sFVector3 = lrq.abh(node2);
                continue;
            }
            if (node2.getNodeName().equals("LifeTime")) {
                f = lrq.aba(node2);
                continue;
            }
            if (node2.getNodeName().equals("LaunchSpeed")) {
                f2 = lrq.aba(node2);
                continue;
            }
            if (node2.getNodeName().equals("LaunchAcceleration")) {
                f3 = lrq.aba(node2);
                continue;
            }
            if (node2.getNodeName().equals("StartScale")) {
                f4 = lrq.aba(node2);
                continue;
            }
            if (node2.getNodeName().equals("EndScale")) {
                f5 = lrq.aba(node2);
                continue;
            }
            if (node2.getNodeName().equals("StartRotation")) {
                f6 = lrq.aba(node2);
                continue;
            }
            if (node2.getNodeName().equals("EndRotation")) {
                f7 = lrq.aba(node2);
                continue;
            }
            if (node2.getNodeName().equals("WindHeading")) {
                f8 = lrq.aba(node2);
                continue;
            }
            if (node2.getNodeName().equals("WindPitch")) {
                f9 = lrq.aba(node2);
                continue;
            }
            if (node2.getNodeName().equals("WindScale")) {
                f10 = lrq.aba(node2);
                continue;
            }
            if (node2.getNodeName().equals("WindStartEffect")) {
                f11 = lrq.aba(node2);
                continue;
            }
            if (node2.getNodeName().equals("WindEndEffect")) {
                f12 = lrq.aba(node2);
                continue;
            }
            if (node2.getNodeName().equals("GravityHeading")) {
                f13 = lrq.aba(node2);
                continue;
            }
            if (node2.getNodeName().equals("GravityPitch")) {
                f14 = lrq.aba(node2);
                continue;
            }
            if (node2.getNodeName().equals("GravityScale")) {
                f15 = lrq.aba(node2);
                continue;
            }
            if (node2.getNodeName().equals("GravityAcceleration")) {
                f16 = lrq.aba(node2);
                continue;
            }
            if (node2.getNodeName().equals("MagnetHeading")) {
                f17 = lrq.aba(node2);
                continue;
            }
            if (node2.getNodeName().equals("MagnetPitch")) {
                f18 = lrq.aba(node2);
                continue;
            }
            if (node2.getNodeName().equals("MagnetDistance")) {
                f19 = lrq.aba(node2);
                continue;
            }
            if (node2.getNodeName().equals("MagnetStrength")) {
                f20 = lrq.aba(node2);
                continue;
            }
            if (node2.getNodeName().equals("MagnetStartEffect")) {
                f21 = lrq.aba(node2);
                continue;
            }
            if (node2.getNodeName().equals("MagnetEndEffect")) {
                f22 = lrq.aba(node2);
                continue;
            }
            if (node2.getNodeName().equals("StartColor")) {
                sFColorRGBA = lrq.abl(node2);
                continue;
            }
            if (node2.getNodeName().equals("EndColor")) {
                sFColorRGBA2 = lrq.abl(node2);
                continue;
            }
            if (node2.getNodeName().equals("Origin")) {
                sFVector32 = lrq.abh(node2);
                continue;
            }
            if (!node2.getNodeName().equals("NumberOfParticles")) continue;
            n = lrq.abd(node2);
        }
        if (sFGUID != null && sFColorRGBA != null && sFColorRGBA2 != null && sFVector32 != null && string != null) {
            dwk2 = new dwk();
            dwk2.setGUID(sFGUID);
            dwk2.setPosition(sFVector3);
            dwk2.setTextureName(string);
            dwk2.setPosition(sFVector3);
            dwk2.setEndColor(sFColorRGBA2);
            dwk2.aqo(f7);
            dwk2.aqm(f5);
            dwk2.aqx(f16);
            dwk2.aqu(f13);
            dwk2.aqv(f14);
            dwk2.aqw(f15);
            dwk2.aqk(f3);
            dwk2.aqj(f2);
            dwk2.aqi(f);
            dwk2.ara(f19);
            dwk2.ard(f22);
            dwk2.aqy(f17);
            dwk2.aqz(f18);
            dwk2.arc(f21);
            dwk2.arb(f20);
            dwk2.setNumParticles(n);
            dwk2.afs(sFVector32);
            dwk2.setPosition(sFVector3);
            dwk2.setStartColor(sFColorRGBA);
            dwk2.aqn(f6);
            dwk2.aql(f4);
            dwk2.setTextureName(string);
            dwk2.aqt(f12);
            dwk2.aqp(f8);
            dwk2.aqq(f9);
            dwk2.aqr(f10);
            dwk2.aqs(f11);
        } else {
            nhv.aav(4, this.getClass().getName(), "Could not create new SFWorldTri1ParticleSystemObject. A variable was null!");
            nhv.aav(0, ".", "Guid=" + String.valueOf(sFGUID) + ",StartColor=" + String.valueOf(sFColorRGBA) + ",EndColor=" + String.valueOf(sFColorRGBA2) + "Origin=" + String.valueOf(sFVector32) + ", Texturename=" + string);
        }
        return dwk2;
    }

    private dpv afc(Node node) {
        NodeList nodeList = node.getChildNodes();
        Node node2 = null;
        dpv dpv2 = new dpv();
        SFVector3 sFVector3 = null;
        SFVector3 sFVector32 = null;
        float f = -1.0f;
        float f2 = -1.0f;
        float f3 = 0.0f;
        int n = 0;
        int n2 = 0;
        SFGUID sFGUID = null;
        boolean bl = false;
        for (int i = 0; i < nodeList.getLength(); ++i) {
            node2 = nodeList.item(i);
            if (node2.getNodeName().equals("LocalID")) {
                sFGUID = this.dlw(lrq.abd(node2));
                continue;
            }
            if (node2.getNodeName().equals("Guid")) {
                sFGUID = this.dlu(lrq.abd(node2));
                continue;
            }
            if (node2.getNodeName().equals("Position")) {
                sFVector3 = lrq.abh(node2);
                continue;
            }
            if (node2.getNodeName().equals("Rotation")) {
                sFVector32 = lrq.abh(node2);
                sFVector32.modtoPI();
                continue;
            }
            if (node2.getNodeName().equals("NearPlane")) {
                f = lrq.aba(node2);
                continue;
            }
            if (node2.getNodeName().equals("FarPlane")) {
                f2 = lrq.aba(node2);
                continue;
            }
            if (node2.getNodeName().equals("FieldOfView")) {
                f3 = lrq.aba(node2);
                continue;
            }
            if (node2.getNodeName().equals("ViewPortWidth")) {
                n = lrq.abd(node2);
                continue;
            }
            if (node2.getNodeName().equals("ViewPortHeight")) {
                n2 = lrq.abd(node2);
                continue;
            }
            if (!node2.getNodeName().equals("Active")) continue;
            bl = lrq.abf(node2);
        }
        if (n2 != 0 && n != 0 && f3 != 0.0f && f != -1.0f && f2 != -1.0f && sFVector3 != null && sFVector32 != null) {
            dpv2.setGUID(sFGUID);
            dpv2.setPosition(sFVector3);
            dpv2.aab(sFVector32);
            dpv2.aod(f);
            dpv2.aoe(f2);
            dpv2.aof(f3);
            dpv2.ccr(n);
            dpv2.ccs(n2);
            dpv2.setActive(bl);
        } else {
            nhv.aav(5, this.getClass().getName(), "#ERROR# Document values were not valid or parsed correctly!");
        }
        return dpv2;
    }

    private cgg afd(Node node) {
        cgg cgg2 = null;
        NodeList nodeList = node.getChildNodes();
        Node node2 = null;
        String string = null;
        SFGUID sFGUID = null;
        for (int i = 0; i < nodeList.getLength(); ++i) {
            node2 = nodeList.item(i);
            if (node2.getNodeName().equals("LocalID")) {
                sFGUID = this.dlw(lrq.abd(node2));
                continue;
            }
            if (node2.getNodeName().equals("Guid")) {
                sFGUID = this.dlu(lrq.abd(node2));
                continue;
            }
            if (!node2.getNodeName().equals("DescriptionFilename")) continue;
            string = lrq.aay(node2);
        }
        if (sFGUID != null && string != null) {
            cgg2 = this.bibg.bid(string);
            if (cgg2 != null) {
                cgg2.setGUID(sFGUID);
            }
        } else {
            nhv.aav(4, this.getClass().getName(), "Could not create new SFLogicObject. A variable was null!");
            nhv.aav(4, this.getClass().getName(), "Guid:" + String.valueOf(sFGUID) + ", DescFilename:" + string);
        }
        return cgg2;
    }

    private SFPhysicalObject afe(Node node) {
        SFPhysicalObject sFPhysicalObject = null;
        NodeList nodeList = node.getChildNodes();
        Node node2 = null;
        String string = null;
        SFGUID sFGUID = null;
        for (int i = 0; i < nodeList.getLength(); ++i) {
            node2 = nodeList.item(i);
            if (node2.getNodeName().equals("LocalID")) {
                sFGUID = this.dlw(lrq.abd(node2));
                continue;
            }
            if (node2.getNodeName().equals("Guid")) {
                sFGUID = this.dlu(lrq.abd(node2));
                continue;
            }
            if (!node2.getNodeName().equals("DescriptionFilename")) continue;
            string = lrq.aay(node2);
        }
        if (sFGUID != null && string != null) {
            sFPhysicalObject = new SFPhysicalObject(true);
            sFPhysicalObject.setGUID(sFGUID);
        } else {
            nhv.aav(4, this.getClass().getName(), "Could not create new SFPhysicalObject. A variable was null!");
        }
        return sFPhysicalObject;
    }

    private SFPhysicalObject aff(Node node) {
        SFPhysicalObject sFPhysicalObject;
        int n = lrq.abd(lrq.aaa("Guid", node));
        if (n <= 0) {
            nhv.aav(4, "SFObjectNodeParser", "parseResourceNode() ObjectGUID is invalid. Unable to create new SFResource!");
            return null;
        }
        SFGUID sFGUID = this.dlu(n);
        Node node2 = lrq.aad("SFResourceName", node);
        int n2 = lxn.aix(node2);
        if (n2 <= 0) {
            throw new aci("Node 'SFResourceName' has invalid value for resource with GUID=" + String.valueOf(sFGUID));
        }
        boolean bl = false;
        node2 = lrq.aaa("SFCreateWorldObject", node);
        if (node2 != null) {
            bl = lrq.abf(node2);
        }
        if ((sFPhysicalObject = this.aav(n2, sFGUID.getOSGUID(), sFGUID)) == null) {
            nhv.aav(5, "SFObjectNodeParser", "parseResourceNode() Resource '" + SFGamelogicInfo.sby().dww(n2) + "' could not be created.");
            return null;
        }
        try {
            Object object;
            node2 = lrq.aaa("SFExtraAbility", node);
            if (node2 != null) {
                object = this.ewf.igs().aah(node2, true);
                sFPhysicalObject.aab((azr)object);
            }
            if (bl) {
                if (sFPhysicalObject.gvw() == null) {
                    nhv.aav(5, "SFObjectNodeParser", "parseResourceNode() MeshObjectInfo is null for resource '" + sFPhysicalObject.gwa() + "'");
                    return null;
                }
                if (sFPhysicalObject.gdz() == null) {
                    object = this.aay(sFPhysicalObject);
                    if (object == null) {
                        nhv.aav(5, "SFObjectNodeParser", "parseResourceNode() Could not create meshobject for resource.");
                        return null;
                    }
                    sFPhysicalObject.aae((cjc)object);
                }
                if ((object = lrq.abh(node2 = lrq.aad("Position", node))) == null) {
                    throw new aci("Parsing of node 'Position' failed.");
                }
                node2 = lrq.aaa("Rotation", node);
                SFVector3 sFVector3 = lrq.abh(node2);
                if (sFVector3 == null) {
                    // empty if block
                }
                sFPhysicalObject.gvw().setPosition((SFVector3)object);
                if (sFVector3 != null) {
                    sFPhysicalObject.gvw().setRotation(new nir((SFVector3)object));
                }
                sFPhysicalObject.gvw().setPosition((SFVector3)object);
                if (sFPhysicalObject.gdz() != null) {
                    sFPhysicalObject.gdz().ado((SFVector3)object);
                    if (sFVector3 != null) {
                        sFPhysicalObject.gdz().aag(new nir((SFVector3)object));
                    }
                }
                return sFPhysicalObject;
            }
        }
        catch (acf acf2) {
            throw new acf("Parsing of resource '" + sFPhysicalObject.gwa() + "' failed.", acf2);
        }
        return sFPhysicalObject;
    }

    public SFPhysicalObject aav(int n, SFGUID sFGUID, SFGUID sFGUID2) {
        String string = SFGamelogicInfo.sby().dww(n);
        SFPhysicalObject sFPhysicalObject = this.ewf.aas(n, true);
        if (sFPhysicalObject == null) {
            nhv.aav(5, "SFObjectNodeParser", "createResource() Resource '" + string + "' could not be created.");
            return null;
        }
        this.ewf.aaa(sFPhysicalObject, sFGUID, sFGUID2);
        return sFPhysicalObject;
    }

    private cjc aay(SFPhysicalObject sFPhysicalObject) {
        if (sFPhysicalObject == null) {
            nhv.aav(5, "SFObjectNodeParser", "createResourceMeshObject() Resource is null.");
            return null;
        }
        if (sFPhysicalObject.gvw() == null) {
            nhv.aav(5, "SFObjectNodeParser", "createResourceMeshObject() Resource '" + sFPhysicalObject.gwa() + "' has no meshobjectinfo.");
            return null;
        }
        SFMeshObjectConstants$MeshTypes sFMeshObjectConstants$MeshTypes = sFPhysicalObject.gvw().gat();
        cjc cjc2 = null;
        if (SFMeshObjectConstants.aaa(sFMeshObjectConstants$MeshTypes)) {
            cjc2 = this.vji.aad(sFPhysicalObject.gvw().getFileName(), sFMeshObjectConstants$MeshTypes);
        } else {
            cjc2 = cjx.aad(sFMeshObjectConstants$MeshTypes);
            cjc2.amr(sFPhysicalObject.gvw().getFileName());
        }
        if (SFDarkfallConfig.bpli) {
            // empty if block
        }
        return cjc2;
    }

    private dyr afg(Node node) {
        dyr dyr2 = null;
        NodeList nodeList = node.getChildNodes();
        Node node2 = null;
        SFGUID sFGUID = null;
        int n = 0;
        int n2 = 0;
        int n3 = 0;
        for (int i = 0; i < nodeList.getLength(); ++i) {
            node2 = nodeList.item(i);
            if (node2.getNodeName().equals("LocalID")) {
                sFGUID = this.dlw(lrq.abd(node2));
                continue;
            }
            if (node2.getNodeName().equals("Guid")) {
                sFGUID = this.dlu(lrq.abd(node2));
                continue;
            }
            if (node2.getNodeName().equals("SFRelationType")) {
                n = lrq.abd(node2);
                continue;
            }
            if (node2.getNodeName().equals("SFRelationStartPoint")) {
                n2 = lrq.abd(node2);
                continue;
            }
            if (!node2.getNodeName().equals("SFRelationEndPoint")) continue;
            n3 = lrq.abd(node2);
        }
        if (sFGUID != null && n2 != 0 && n3 != 0 && n != 0) {
            dyr2 = new dyr(this.dlw(n2), this.dlw(n3), n);
            dyr2.setGUID(sFGUID);
        } else {
            nhv.aav(4, this.getClass().getName(), "Could not create new SFRelationBase. A variable was null!");
        }
        return dyr2;
    }

    private bpu afh(Node node) {
        bpu bpu2 = null;
        NodeList nodeList = node.getChildNodes();
        Node node2 = null;
        String string = null;
        SFGUID sFGUID = null;
        SFVector3 sFVector3 = null;
        SFVector3 sFVector32 = null;
        float f = 1.0f;
        ngl ngl2 = null;
        float f2 = 0.0f;
        boolean bl = false;
        for (int i = 0; i < nodeList.getLength(); ++i) {
            node2 = nodeList.item(i);
            if (node2.getNodeName().equals("LocalID")) {
                sFGUID = this.dlw(lrq.abd(node2));
                continue;
            }
            if (node2.getNodeName().equals("Guid")) {
                sFGUID = this.dlu(lrq.abd(node2));
                continue;
            }
            if (node2.getNodeName().equals("Position")) {
                sFVector3 = lrq.abh(node2);
                continue;
            }
            if (node2.getNodeName().equals("Rotation")) {
                sFVector32 = lrq.abh(node2);
                sFVector32.modtoPI();
                continue;
            }
            if (node2.getNodeName().equals("Scale")) {
                f = lrq.aba(node2);
                continue;
            }
            if (node2.getNodeName().equals("DescriptionFilename")) {
                string = lrq.aay(node2);
                continue;
            }
            if (node2.getNodeName().equals("CellSize")) {
                f2 = lrq.aba(node2);
                continue;
            }
            if (node2.getNodeName().equals("GridDimension")) {
                ngl2 = lrq.abi(node2);
                continue;
            }
            if (!node2.getNodeName().equals("ShowGridLines")) continue;
            bl = lrq.abf(node2);
        }
        if (sFGUID != null && sFVector3 != null && sFVector32 != null) {
            bpu2 = new bpu();
            bpu2.setGUID(sFGUID);
            bpu2.setPosition(sFVector3);
            bpu2.aab(sFVector32);
            bpu2.setScale(f);
            bpu2.setObjectDescriptionFilename(string);
            bpu2.ajc(bl);
            bpu2.aga(f2);
            bpu2.aac(ngl2);
        } else {
            nhv.aav(4, this.getClass().getName(), "Could not create new SFObjectCollectionDesc. A variable was null!");
            nhv.aav(0, this.getClass().getName(), "GUID[" + String.valueOf(sFGUID) + "], Pos[" + String.valueOf(sFVector3) + "], Rot[" + String.valueOf(sFVector32) + "]");
        }
        return bpu2;
    }

    private dza afi(Node node) {
        return null;
    }

    private cgf afj(Node node) {
        String string = lrq.aay(lrq.aaa("DescriptionFilename", node));
        if (string == null) {
            return null;
        }
        SFGUID sFGUID = this.dlu(lrq.abd(lrq.aaa("Guid", node)));
        if (SFDarkfallConfig.sah()) {
            sFGUID = new SFGUID(7000, sFGUID.getObjectSpaceGUID(), sFGUID.getObjectGUID());
        }
        return luz.aah(string, sFGUID);
    }

    private cgf afk(Node node) {
        if (SFDarkfallConfig.bpli) {
            dwv dwv2 = null;
            NodeList nodeList = node.getChildNodes();
            Node node2 = null;
            SFGUID sFGUID = null;
            SFVector3 sFVector3 = null;
            String string = null;
            for (int i = 0; i < nodeList.getLength(); ++i) {
                node2 = nodeList.item(i);
                if (node2.getNodeName().equals("LocalID")) {
                    sFGUID = this.dlw(lrq.abd(node2));
                    continue;
                }
                if (node2.getNodeName().equals("Guid")) {
                    sFGUID = this.dlu(lrq.abd(node2));
                    if (!SFDarkfallConfig.sah()) continue;
                    sFGUID = net.acu(sFGUID, 7000);
                    continue;
                }
                if (node2.getNodeName().equals("Position")) {
                    sFVector3 = lrq.abh(node2);
                    continue;
                }
                if (!node2.getNodeName().equals("DescriptionFilename")) continue;
                string = lrq.aay(node2);
            }
            if (sFGUID != null && sFVector3 != null && string != null) {
                dwv2 = new dwv();
                dwv2.setGUID(sFGUID);
                dwv2.setPosition(sFVector3);
                dwv2.setRotation(new nir());
                dwv2.asp(string);
                SFAISpawnpoint sFAISpawnpoint = new luy().bis(string);
                if (sFAISpawnpoint != null) {
                    dwv2.arg(sFAISpawnpoint.dij());
                }
            }
            return dwv2;
        }
        SFAISpawnpoint sFAISpawnpoint = null;
        String string = lrq.aay(lrq.aaa("DescriptionFilename", node));
        if (string != null && (sFAISpawnpoint = new luy().bis(string)) != null) {
            SFGUID sFGUID = this.dlu(lrq.abd(lrq.aaa("Guid", node)));
            if (SFDarkfallConfig.sah()) {
                sFGUID = new SFGUID(7000, sFGUID.getObjectSpaceGUID(), sFGUID.getObjectGUID());
            }
            sFAISpawnpoint.setGUID(sFGUID);
            sFAISpawnpoint.acf(lrq.abh(lrq.aaa("Position", node)));
        }
        return sFAISpawnpoint;
    }

    private dwq afl(Node node) {
        dwq dwq2 = null;
        NodeList nodeList = node.getChildNodes();
        Node node2 = null;
        SFGUID sFGUID = null;
        SFVector3 sFVector3 = null;
        float f = 100.0f;
        String string = null;
        for (int i = 0; i < nodeList.getLength(); ++i) {
            node2 = nodeList.item(i);
            if (node2.getNodeName().equals("LocalID")) {
                sFGUID = this.dlw(lrq.abd(node2));
                continue;
            }
            if (node2.getNodeName().equals("Guid")) {
                sFGUID = this.dlu(lrq.abd(node2));
                continue;
            }
            if (node2.getNodeName().equals("Position")) {
                sFVector3 = lrq.abh(node2);
                continue;
            }
            if (node2.getNodeName().equals("SFRadius")) {
                f = lrq.aba(node2);
                continue;
            }
            if (!node2.getNodeName().equals("Name")) continue;
            string = lrq.aay(node2);
        }
        if (sFGUID != null && sFVector3 != null && string != null) {
            nhv.aav(0, this.getClass().getSimpleName(), "parseNpcCityRepresentationNode() : making Npc City");
            dwq2 = new dwq();
            dwq2.setGUID(sFGUID);
            dwq2.setPosition(sFVector3);
            dwq2.aev(string);
            dwq2.abo(f);
        } else {
            nhv.aav(5, this.getClass().getSimpleName(), "parseNpcCityRepresentationNode() : Error parsing Npc City");
        }
        return dwq2;
    }

    private dwl afm(Node node) {
        dwl dwl2 = null;
        NodeList nodeList = node.getChildNodes();
        Node node2 = null;
        SFGUID sFGUID = null;
        SFVector3 sFVector3 = null;
        SFVector3 sFVector32 = null;
        String string = null;
        String string2 = null;
        for (int i = 0; i < nodeList.getLength(); ++i) {
            node2 = nodeList.item(i);
            if (node2.getNodeName().equals("LocalID")) {
                sFGUID = this.dlw(lrq.abd(node2));
                continue;
            }
            if (node2.getNodeName().equals("Guid")) {
                sFGUID = this.dlu(lrq.abd(node2));
                continue;
            }
            if (node2.getNodeName().equals("Position")) {
                sFVector3 = lrq.abh(node2);
                continue;
            }
            if (node2.getNodeName().equals("Rotation")) {
                sFVector32 = lrq.abh(node2);
                continue;
            }
            if (node2.getNodeName().equals("DescriptionFilename")) {
                string = lrq.aay(node2);
                continue;
            }
            if (!node2.getNodeName().equals("SFName")) continue;
            string2 = lrq.aay(node2);
        }
        if (sFGUID != null && sFVector3 != null && string != null && string2 != null) {
            dwl2 = new dwl();
            dwl2.setGUID(sFGUID);
            dwl2.setPosition(sFVector3);
            dwl2.setRotation(new nir(sFVector32));
            dwl2.setObjectDescriptionFilename(string);
            dwl2.setBindstoneName(string2);
        } else {
            nhv.aav(5, this.getClass().getSimpleName(), "parseBindstoneRepresentationNode() : Error parsing BINDSTONE");
        }
        return dwl2;
    }

    private duw afn(Node node) {
        dwn dwn2 = null;
        NodeList nodeList = node.getChildNodes();
        Node node2 = null;
        SFGUID sFGUID = null;
        SFVector3 sFVector3 = null;
        SFVector3 sFVector32 = null;
        String string = null;
        for (int i = 0; i < nodeList.getLength(); ++i) {
            node2 = nodeList.item(i);
            if (node2.getNodeName().equals("LocalID")) {
                sFGUID = this.dlw(lrq.abd(node2));
                continue;
            }
            if (node2.getNodeName().equals("Guid")) {
                sFGUID = this.dlu(lrq.abd(node2));
                continue;
            }
            if (node2.getNodeName().equals("Position")) {
                sFVector3 = lrq.abh(node2);
                continue;
            }
            if (node2.getNodeName().equals("Rotation")) {
                sFVector32 = lrq.abh(node2);
                continue;
            }
            if (!node2.getNodeName().equals("DescriptionFilename")) continue;
            string = lrq.aay(node2);
        }
        if (sFGUID != null && sFVector3 != null && string != null) {
            dwn2 = new dwn();
            dwn2.setGUID(sFGUID);
            dwn2.setPosition(sFVector3);
            dwn2.setRotation(new nir(sFVector32));
            dwn2.setObjectDescriptionFilename(string);
        } else {
            nhv.aav(5, this.getClass().getSimpleName(), "parseGuardTowerRepresentationNode() : Error parsing GuardTower");
        }
        return dwn2;
    }

    private duw afo(Node node) {
        dwp dwp2 = null;
        NodeList nodeList = node.getChildNodes();
        Node node2 = null;
        SFGUID sFGUID = null;
        SFVector3 sFVector3 = null;
        SFVector3 sFVector32 = null;
        String string = null;
        for (int i = 0; i < nodeList.getLength(); ++i) {
            node2 = nodeList.item(i);
            if (node2.getNodeName().equals("LocalID")) {
                sFGUID = this.dlw(lrq.abd(node2));
                continue;
            }
            if (node2.getNodeName().equals("Guid")) {
                sFGUID = this.dlu(lrq.abd(node2));
                continue;
            }
            if (node2.getNodeName().equals("Position")) {
                sFVector3 = lrq.abh(node2);
                continue;
            }
            if (node2.getNodeName().equals("Rotation")) {
                sFVector32 = lrq.abh(node2);
                continue;
            }
            if (!node2.getNodeName().equals("DescriptionFilename")) continue;
            string = lrq.aay(node2);
        }
        if (sFGUID != null && sFVector3 != null && string != null) {
            dwp2 = new dwp();
            dwp2.setGUID(sFGUID);
            ((duw)dwp2).setPosition(sFVector3);
            dwp2.setRotation(new nir(sFVector32));
            dwp2.setObjectDescriptionFilename(string);
        } else {
            nhv.aav(5, this.getClass().getSimpleName(), "parseGuardTowerRepresentationNode() : Error parsing GuardTower");
        }
        return dwp2;
    }

    private duw afp(Node node) {
        Object object;
        dwr dwr2 = null;
        NodeList nodeList = node.getChildNodes();
        SFGUID sFGUID = null;
        SFVector3 sFVector3 = null;
        SFVector3 sFVector32 = null;
        String string = null;
        String string2 = null;
        boolean bl = false;
        String string3 = null;
        ArrayList arrayList = ner.rzj();
        for (int i = 0; i < nodeList.getLength(); ++i) {
            Node node2 = nodeList.item(i);
            if (node2.getNodeName().equals("LocalID")) {
                sFGUID = this.dlw(lrq.abd(node2));
                continue;
            }
            if (node2.getNodeName().equals("Guid")) {
                sFGUID = this.dlu(lrq.abd(node2));
                continue;
            }
            if (node2.getNodeName().equals("Position")) {
                sFVector3 = lrq.abh(node2);
                continue;
            }
            if (node2.getNodeName().equals("Rotation")) {
                sFVector32 = lrq.abh(node2);
                continue;
            }
            if (node2.getNodeName().equals("DescriptionFilename")) {
                string = lrq.aay(node2);
                continue;
            }
            if (node2.getNodeName().equals("DisplayName")) {
                string2 = lrq.aay(node2);
                continue;
            }
            if (node2.getNodeName().equals("KeyResource")) {
                string3 = lrq.aay(node2);
                continue;
            }
            if (node2.getNodeName().equals("NeedsKey")) {
                bl = lrq.abf(node2);
                continue;
            }
            if (!node2.getNodeName().equals("Targets")) continue;
            Object object2 = node2.getChildNodes();
            object = null;
            for (int j = 0; j < object2.getLength(); ++j) {
                object = object2.item(j);
                if (!object.getNodeName().equals("Target")) continue;
                arrayList.add(lrq.abh((Node)object));
            }
        }
        if (sFGUID != null && sFVector3 != null && string != null && string2 != null) {
            dwr2 = new dwr();
            dwr2.setGUID(sFGUID);
            dwr2.setPosition(sFVector3);
            dwr2.setRotation(new nir(sFVector32));
            dwr2.setObjectDescriptionFilename(string);
            dwr2.setDisplayName(string2);
            dwr2.aph(bl);
            dwr2.asj(string3);
            ArrayList arrayList2 = ner.rzj();
            for (Object object2 : arrayList) {
                object = new dwz();
                ((dwz)object).bec(sFGUID);
                ((dwz)object).setPosition((SFVector3)object2);
                ((dwz)object).setRotation(new nir());
                ((SFObject)object).setObjectDescriptionFilename("gizmos\\gizmo_spawnpoint_01.xml");
                arrayList2.add(object);
            }
            dwr2.add(arrayList2);
        } else {
            nhv.aav(5, this.getClass().getSimpleName(), "parsePortalRepresentationNode() : Error parsing GuardTower");
        }
        return dwr2;
    }

    private SFAISpawnpoint afq(Node node) {
        SFAISpawnpoint sFAISpawnpoint = null;
        String string = lrq.aay(lrq.aaa("DescriptionFilename", node));
        if (string != null) {
            sFAISpawnpoint = new luy().bis(string);
        }
        return sFAISpawnpoint;
    }

    private dwt afr(Node node) {
        NodeList nodeList = node.getChildNodes();
        dwt dwt2 = new dwt();
        for (int i = 0; i < nodeList.getLength(); ++i) {
            Node node2 = nodeList.item(i);
            if (node2.getNodeName().equals("LocalID")) {
                dwt2.setGUID(this.dlw(lrq.abd(node2)));
                continue;
            }
            if (node2.getNodeName().equals("Guid")) {
                dwt2.setGUID(this.dlu(lrq.abd(node2)));
                continue;
            }
            if (node2.getNodeName().equals("SFRoadControlPointList")) {
                NodeList nodeList2 = node2.getChildNodes();
                for (int j = 0; j < nodeList2.getLength(); ++j) {
                    Node node3 = nodeList2.item(j);
                    if (node3.getNodeName() != "SFRoadControlPointPos") continue;
                    SFVector3 sFVector3 = lrq.abh(node3);
                    dwt2.jza().add(sFVector3);
                }
                continue;
            }
            if (node2.getNodeName().equals("SFRoadName")) {
                dwt2.aso(lrq.aay(node2));
                continue;
            }
            if (node2.getNodeName().equals("SFRoadTexture")) {
                dwt2.ask(lrq.aay(node2));
                continue;
            }
            if (node2.getNodeName().equals("SFRoadSideTexture")) {
                dwt2.asl(lrq.aay(node2));
                continue;
            }
            if (node2.getNodeName().equals("SFRoadStartTexture")) {
                dwt2.asm(lrq.aay(node2));
                continue;
            }
            if (node2.getNodeName().equals("SFRoadEndTexture")) {
                dwt2.asn(lrq.aay(node2));
                continue;
            }
            if (node2.getNodeName().equals("SFRoadStartWidth")) {
                dwt2.are(lrq.aba(node2));
                continue;
            }
            if (node2.getNodeName().equals("SFRoadEndWidth")) {
                dwt2.arf(lrq.aba(node2));
                continue;
            }
            if (node2.getNodeName().equals("SFRoadCreateSides")) {
                dwt2.aug(lrq.abf(node2));
                continue;
            }
            if (node2.getNodeName().equals("SFRoadCreateStart")) {
                dwt2.aue(lrq.abf(node2));
                continue;
            }
            if (!node2.getNodeName().equals("SFRoadCreateEnd")) continue;
            dwt2.auf(lrq.abf(node2));
        }
        return dwt2;
    }

    private rsb anc(Node node) {
        Object object;
        NodeList nodeList = node.getChildNodes();
        SFGUID sFGUID = null;
        Object object2 = null;
        for (int i = 0; i < nodeList.getLength(); ++i) {
            object = nodeList.item(i);
            if (object.getNodeName().equals("LocalID")) {
                sFGUID = this.dlw(lrq.abd((Node)object));
                continue;
            }
            if (object.getNodeName().equals("Guid")) {
                sFGUID = this.dlu(lrq.abd((Node)object));
                continue;
            }
            if (!object.getNodeName().equals("TriggerVolume")) continue;
            object2 = object;
        }
        if (sFGUID == null || object2 == null) {
            nhv.aav(5, this.getClass().getName(), "parseTriggerVolumeRepresentationObject() : error parsing trigger volume representation object");
            return null;
        }
        SFTriggerVolumeDefinition sFTriggerVolumeDefinition = rrx.ana(object2);
        if (sFTriggerVolumeDefinition == null) {
            nhv.aav(5, this.getClass().getName(), "parseTriggerVolumeRepresentationObject() : could not parse the volume element");
            return null;
        }
        object = new rsb();
        ((rsb)object).aaf(sFTriggerVolumeDefinition);
        ((SFObject)object).setGUID(sFGUID);
        ((rsb)object).setPosition(sFTriggerVolumeDefinition.Position);
        return object;
    }

    private dwu afs(Node node) {
        Object object;
        NodeList nodeList = node.getChildNodes();
        SFGUID sFGUID = null;
        Object object2 = null;
        for (int i = 0; i < nodeList.getLength(); ++i) {
            object = nodeList.item(i);
            if (object.getNodeName().equals("LocalID")) {
                sFGUID = this.dlw(lrq.abd((Node)object));
                continue;
            }
            if (object.getNodeName().equals("Guid")) {
                sFGUID = this.dlu(lrq.abd((Node)object));
                continue;
            }
            if (!object.getNodeName().equals("SFLevelObjectSoundEmitter")) continue;
            object2 = object;
        }
        if (sFGUID == null || object2 == null) {
            nhv.aav(5, this.getClass().getName(), "parseSoundEmitterRepresentationObject() : error parsing sound emitter representation object");
            return null;
        }
        dwu dwu2 = new dwu();
        object = dwu2.jzf();
        ((cfy)object).aaj((Node)object2);
        dwu2.setGUID(sFGUID);
        dwu2.setPosition(((cfy)object).getPosition());
        dwu2.setRotation(((cfy)object).fuq());
        return dwu2;
    }

    private dwo aft(Node node) {
        NodeList nodeList = node.getChildNodes();
        SFGUID sFGUID = null;
        SFGlobalEvent sFGlobalEvent = null;
        String string = "";
        boolean bl = true;
        for (int i = 0; i < nodeList.getLength(); ++i) {
            Node node2 = nodeList.item(i);
            if (node2.getNodeName().equals("LocalID")) {
                sFGUID = this.dlw(lrq.abd(node2));
                continue;
            }
            if (node2.getNodeName().equals("Guid")) {
                sFGUID = this.dlu(lrq.abd(node2));
                continue;
            }
            if (node2.getNodeName().equals("Overide")) {
                bl = lrq.abf(node2);
                continue;
            }
            if (node2.getNodeName().equals("SFGlobalEventTemplate")) {
                string = lrq.aay(node2);
                continue;
            }
            if (!node2.getNodeName().equals("SFGlobalEventXStream")) continue;
            String string2 = node2.getTextContent();
            XStream xStream = bsq.ajk(false);
            sFGlobalEvent = (SFGlobalEvent)xStream.fromXML(string2);
        }
        if (sFGUID != null && sFGlobalEvent != null) {
            dwo dwo2 = new dwo(sFGlobalEvent);
            dwo2.setGUID(sFGUID);
            dwo2.setPosition(sFGlobalEvent.getPosition());
            dwo2.ash(string);
            dwo2.aud(bl);
            return dwo2;
        }
        nhv.aav(5, this.getClass().getName(), "parseGlobalEventRepresentationObject() : Failed to parse global event representation object");
        return null;
    }

    private dvo afu(Node node) {
        dvo dvo2 = null;
        NodeList nodeList = node.getChildNodes();
        Node node2 = null;
        SFGUID sFGUID = null;
        float f = 0.0f;
        float f2 = 0.0f;
        SFColorRGBA sFColorRGBA = null;
        SFColorRGBA sFColorRGBA2 = null;
        for (int i = 0; i < nodeList.getLength(); ++i) {
            node2 = nodeList.item(i);
            if (node2.getNodeName().equals("LocalID")) {
                sFGUID = this.dlw(lrq.abd(node2));
                continue;
            }
            if (node2.getNodeName().equals("Guid")) {
                sFGUID = this.dlu(lrq.abd(node2));
                continue;
            }
            if (node2.getNodeName().equals("CloudColor")) {
                sFColorRGBA = lrq.abl(node2);
                continue;
            }
            if (node2.getNodeName().equals("CloudCover")) {
                f = lrq.aba(node2);
                continue;
            }
            if (node2.getNodeName().equals("CloudThickness")) {
                f2 = lrq.aba(node2);
                continue;
            }
            if (!node2.getNodeName().equals("AtmosphericLight")) continue;
            sFColorRGBA2 = lrq.abl(node2);
        }
        sFGUID = net.bpfn;
        if (sFGUID != null && sFColorRGBA != null && sFColorRGBA2 != null) {
            if (!brk.aac(SFEnvironmentObjectTypes.ENVIRONMENT_TYPE_ATMOSPHERE)) {
                dvo2 = new dvo();
                dvo2.setGUID(sFGUID);
                dvo2.aaf(sFColorRGBA);
                dvo2.afj(f);
                dvo2.afi(f2);
                dvo2.aam(sFColorRGBA2);
            } else if (!SFDarkfallConfig.bplk && this.beml != null) {
                flh flh2 = (flh)this.beml.aac(1795);
                flh2.bfa(sFGUID);
                flh2.aal(net.bowh);
                int n = 60;
                flh2.aaf(sFColorRGBA);
                flh2.afj(f);
                flh2.afi(f2);
                flh2.aam(sFColorRGBA2);
                flh2.cnu(n);
                this.beml.aaa(flh2);
            }
        } else {
            nhv.aav(4, this.getClass().getName(), "Could not create new SFWorldEnvironmentGlobalAtmosphereObject. A variable was null!");
        }
        return dvo2;
    }

    private dvp afv(Node node) {
        dvp dvp2 = null;
        NodeList nodeList = node.getChildNodes();
        Node node2 = null;
        SFGUID sFGUID = null;
        SFVector3 sFVector3 = null;
        SFVector3 sFVector32 = null;
        float f = 0.0f;
        String[] stringArray = null;
        for (int i = 0; i < nodeList.getLength(); ++i) {
            node2 = nodeList.item(i);
            if (node2.getNodeName().equals("LocalID")) {
                sFGUID = this.dlw(lrq.abd(node2));
                continue;
            }
            if (node2.getNodeName().equals("Guid")) {
                sFGUID = this.dlu(lrq.abd(node2));
                continue;
            }
            if (node2.getNodeName().equals("HemisphereTranslation")) {
                sFVector3 = lrq.abh(node2);
                continue;
            }
            if (node2.getNodeName().equals("HemisphereRotation")) {
                sFVector32 = lrq.abh(node2);
                continue;
            }
            if (node2.getNodeName().equals("HemisphereScale")) {
                f = lrq.aba(node2);
                continue;
            }
            if (!node2.getNodeName().equals("HemisphereTextureList")) continue;
            List list = lrq.aac("HemisphereTexture", node2);
            stringArray = new String[list.size()];
            int n = list.size();
            for (int j = 0; j < n; ++j) {
                stringArray[j] = lrq.aay((Node)list.get(j));
            }
        }
        sFGUID = net.bpfm;
        if (sFGUID != null && sFVector3 != null && sFVector32 != null && stringArray != null) {
            if (!brk.aac(SFEnvironmentObjectTypes.ENVIRONMENT_TYPE_HEMISPHERE)) {
                dvp2 = new dvp();
                dvp2.setGUID(sFGUID);
                dvp2.setRotation(sFVector32);
                dvp2.aas(sFVector3);
                dvp2.setScale(f);
                dvp2.aat(stringArray);
            } else if (!SFDarkfallConfig.bplk && this.beml != null) {
                flj flj2 = (flj)this.beml.aac(1796);
                flj2.bfa(sFGUID);
                flj2.aal(net.bowh);
                int n = 28;
                flj2.cnv(n);
                flj2.setRotation(sFVector32);
                flj2.aas(sFVector3);
                flj2.setScale(f);
                flj2.aat(stringArray);
            }
        } else {
            nhv.aav(4, this.getClass().getName(), "Could not create new SFWorldEnvironmentGlobalHemisphereObject. A variable was null!");
        }
        return dvp2;
    }

    private dvs afw(Node node) {
        dvs dvs2 = null;
        NodeList nodeList = node.getChildNodes();
        Node node2 = null;
        SFGUID sFGUID = null;
        float f = 0.0f;
        float f2 = 0.0f;
        float f3 = 0.0f;
        float f4 = 0.0f;
        SFVector3 sFVector3 = null;
        for (int i = 0; i < nodeList.getLength(); ++i) {
            node2 = nodeList.item(i);
            if (node2.getNodeName().equals("LocalID")) {
                sFGUID = this.dlw(lrq.abd(node2));
                continue;
            }
            if (node2.getNodeName().equals("Guid")) {
                sFGUID = this.dlu(lrq.abd(node2));
                continue;
            }
            if (node2.getNodeName().equals("WindDirection")) {
                sFVector3 = lrq.abh(node2);
                continue;
            }
            if (node2.getNodeName().equals("WindTurbidity")) {
                f = lrq.aba(node2);
                continue;
            }
            if (node2.getNodeName().equals("WindStrength")) {
                f2 = lrq.aba(node2);
                continue;
            }
            if (node2.getNodeName().equals("WindGustSpeed")) {
                f3 = lrq.aba(node2);
                continue;
            }
            if (!node2.getNodeName().equals("WindSpeed")) continue;
            f4 = lrq.aba(node2);
        }
        sFGUID = net.bpfl;
        if (sFGUID != null && sFVector3 != null) {
            if (!brk.aac(SFEnvironmentObjectTypes.ENVIRONMENT_TYPE_WIND)) {
                dvs2 = new dvs();
                dvs2.setGUID(sFGUID);
                dvs2.apu(f3);
                dvs2.setSpeed(f4);
                dvs2.anp(f2);
                dvs2.apt(f);
                dvs2.agl(sFVector3);
            } else if (!SFDarkfallConfig.bplk && this.beml != null) {
                flm flm2 = (flm)this.beml.aac(1798);
                flm2.bfa(sFGUID);
                flm2.aal(net.bowh);
                int n = 62;
                flm2.apu(f3);
                flm2.setSpeed(f4);
                flm2.anp(f2);
                flm2.apt(f);
                flm2.agl(sFVector3);
                flm2.cnx(n);
                this.beml.aaa(flm2);
            }
        } else {
            nhv.aav(4, this.getClass().getName(), "Could not create new SFWorldEnvironmentGlobalWindObject. A variable was null!");
        }
        return dvs2;
    }

    private dvq afx(Node node) {
        dvq dvq2 = null;
        NodeList nodeList = node.getChildNodes();
        Node node2 = null;
        String string = null;
        SFGUID sFGUID = null;
        float f = 0.0f;
        float f2 = 0.0f;
        boolean bl = false;
        boolean bl2 = false;
        SFVector3 sFVector3 = null;
        SFVector3 sFVector32 = null;
        SFVector3 sFVector33 = null;
        SFVector3 sFVector34 = null;
        SFColorRGBA sFColorRGBA = null;
        SFVector3 sFVector35 = null;
        SFVector3 sFVector36 = null;
        for (int i = 0; i < nodeList.getLength(); ++i) {
            node2 = nodeList.item(i);
            if (node2.getNodeName().equals("LocalID")) {
                sFGUID = this.dlw(lrq.abd(node2));
                continue;
            }
            if (node2.getNodeName().equals("Guid")) {
                sFGUID = this.dlu(lrq.abd(node2));
                continue;
            }
            if (node2.getNodeName().equals("Active")) {
                bl = lrq.abf(node2);
                continue;
            }
            if (node2.getNodeName().equals("Visible")) {
                bl2 = lrq.abf(node2);
                continue;
            }
            if (node2.getNodeName().equals("Distance")) {
                sFVector3 = lrq.abh(node2);
                continue;
            }
            if (node2.getNodeName().equals("XMLFilename")) {
                string = lrq.aay(node2);
                continue;
            }
            if (node2.getNodeName().equals("Rotation")) {
                sFVector32 = lrq.abh(node2);
                continue;
            }
            if (node2.getNodeName().equals("LocalRotation")) {
                sFVector33 = lrq.abh(node2);
                continue;
            }
            if (node2.getNodeName().equals("SelfLightingDirection")) {
                sFVector34 = lrq.abh(node2);
                continue;
            }
            if (node2.getNodeName().equals("LogicalDistance")) {
                f = lrq.aba(node2);
                continue;
            }
            if (node2.getNodeName().equals("Intensity")) {
                f2 = lrq.aba(node2);
                continue;
            }
            if (node2.getNodeName().equals("LightColor")) {
                sFColorRGBA = lrq.abl(node2);
                continue;
            }
            if (node2.getNodeName().equals("PlanetRotationRadiansPerSecond")) {
                sFVector35 = lrq.abh(node2);
                continue;
            }
            if (!node2.getNodeName().equals("PlanetLocalRotationRadiansPerSecond")) continue;
            sFVector36 = lrq.abh(node2);
        }
        SFEnvironmentObjectTypes sFEnvironmentObjectTypes = null;
        assert (string != null);
        if ((string = string.toLowerCase()).contains("sun.xml")) {
            sFEnvironmentObjectTypes = SFEnvironmentObjectTypes.ENVIRONMENT_TYPE_SUN;
            sFGUID = net.bpfh;
        } else if (string.contains("blue_moon.xml")) {
            sFEnvironmentObjectTypes = SFEnvironmentObjectTypes.ENVIRONMENT_TYPE_MOON_BLUE;
            sFGUID = net.bpfi;
        } else if (string.contains("red_moon.xml")) {
            sFEnvironmentObjectTypes = SFEnvironmentObjectTypes.ENVIRONMENT_TYPE_MOON_RED;
            sFGUID = net.bpfj;
        } else if (string.contains("ghost_moon.xml")) {
            sFEnvironmentObjectTypes = SFEnvironmentObjectTypes.ENVIRONMENT_TYPE_MOON_GHOST;
            sFGUID = net.bpfk;
        } else assert (false);
        if (sFGUID != null && sFVector3 != null && sFVector32 != null && sFVector33 != null && sFVector34 != null) {
            if (this.bibk || !brk.aac(sFEnvironmentObjectTypes)) {
                dvq2 = new dvq(sFEnvironmentObjectTypes);
                dvq2.setGUID(sFGUID);
                dvq2.setObjectDescriptionFilename(string);
                dvq2.setXMLName(string);
                dvq2.apq(f2);
                dvq2.aao(sFColorRGBA);
                dvq2.agh(sFVector3);
                dvq2.agj(sFVector33);
                dvq2.app(f);
                dvq2.agi(sFVector32);
                dvq2.agk(sFVector34);
                dvq2.setVisible(bl2);
                dvq2.atq(bl);
                if (sFVector35 != null) {
                    dvq2.agg(sFVector35);
                }
                if (sFVector36 != null) {
                    dvq2.agf(sFVector36);
                }
            } else if (!SFDarkfallConfig.bplk && this.beml != null) {
                flk flk2 = (flk)this.beml.aac(1797);
                flk2.bfa(sFGUID);
                flk2.aal(net.bowh);
                int n = 0;
                n = 2044;
                if (sFVector35 != null) {
                    flk2.agg(sFVector35);
                    n |= 0x800;
                }
                if (sFVector36 != null) {
                    flk2.agf(sFVector36);
                    n |= 0x1000;
                }
                flk2.apq(f2);
                flk2.aao(sFColorRGBA);
                flk2.agh(sFVector3);
                flk2.agj(sFVector33);
                flk2.app(f);
                flk2.agi(sFVector32);
                flk2.agk(sFVector34);
                flk2.setVisible(bl2);
                flk2.setActive(bl);
                flk2.cnw(n);
                this.beml.aaa(flk2);
            }
        } else {
            nhv.aav(4, this.getClass().getName(), "Could not create new SFWorldEnvironmentGlobalPlanetObject. A variable was null!");
        }
        return dvq2;
    }

    private ccb afy(Node node) {
        Object object;
        ccb ccb2 = null;
        NodeList nodeList = node.getChildNodes();
        Node node2 = null;
        SFGUID sFGUID = null;
        SFVector3 sFVector3 = null;
        nir nir2 = null;
        String string = null;
        for (int i = 0; i < nodeList.getLength(); ++i) {
            node2 = nodeList.item(i);
            if (node2.getNodeName().equals("LocalID")) {
                sFGUID = this.dlw(lrq.abd(node2));
                continue;
            }
            if (node2.getNodeName().equals("Guid")) {
                sFGUID = this.dlu(lrq.abd(node2));
                continue;
            }
            if (node2.getNodeName().equals("Position")) {
                sFVector3 = lrq.abh(node2);
                continue;
            }
            if (node2.getNodeName().equals("Rotation")) {
                object = lrq.abh(node2);
                nir2 = new nir((SFVector3)object);
                continue;
            }
            if (!node2.getNodeName().equals("DescriptionFilename")) continue;
            string = lrq.aay(node2);
        }
        if (sFGUID != null && sFVector3 != null && nir2 != null && string != null) {
            lug lug2 = new lug(this.pdx);
            ccb2 = lug2.bic(string);
            if (ccb2 == null) {
                object = "InteractionParser returned Null Interaction!";
                nhv.aav(5, this.getClass().getName(), "parseInteractionTemplateReferenceNode() : " + (String)object);
                return null;
            }
            ccb2.setObjectDescriptionFilename(string);
            ccb2.alg(string);
            ccb2.adg(sFVector3);
            ccb2.aae(nir2);
            ccb2.setGUID(sFGUID);
            return ccb2;
        }
        nhv.aav(4, "SFObjectNodeParser", "parseInteractionNode() Could not create new SFInteractionManagerServer. Neither LocalID or Guid was set.");
        return null;
    }

    private ccb afz(Node node) {
        return this.aac(node, false);
    }

    public ccb aac(Node node, boolean bl) {
        ccb ccb2 = null;
        NodeList nodeList = node.getChildNodes();
        Node node2 = null;
        SFGUID sFGUID = null;
        SFVector3 sFVector3 = null;
        nir nir2 = null;
        int n = 0;
        float f = 0.2f;
        float f2 = 2.0f;
        ArrayList arrayList = ner.rzj();
        ArrayList arrayList2 = ner.rzj();
        ArrayList arrayList3 = ner.rzj();
        String string = null;
        String string2 = null;
        String string3 = null;
        int n2 = nodeList.getLength();
        for (int i = 0; i < n2; ++i) {
            Iterator iterator;
            Object object;
            node2 = nodeList.item(i);
            if (node2.getNodeName().equals("LocalID")) {
                sFGUID = this.dlw(lrq.abd(node2));
                continue;
            }
            if (node2.getNodeName().equals("Guid")) {
                sFGUID = this.dlu(lrq.abd(node2));
                continue;
            }
            if (node2.getNodeName().equals("Position")) {
                sFVector3 = lrq.abh(node2);
                continue;
            }
            if (node2.getNodeName().equals("Rotation")) {
                nir2 = lrq.abp(node2);
                if (nir2 != null) continue;
                object = lrq.abh(node2);
                nir2 = new nir((SFVector3)object);
                continue;
            }
            if (node2.getNodeName().equals("InteractionType")) {
                n = lrq.abd(node2);
                continue;
            }
            if (node2.getNodeName().equals("InteractionName")) {
                string2 = lrq.aay(node2);
                continue;
            }
            if (node2.getNodeName().equals("NPCTypeName")) {
                string3 = lrq.aay(node2);
                continue;
            }
            if (node2.getNodeName().equals("InteractionResourceFile")) {
                string = lrq.aay(node2);
                continue;
            }
            if (node2.getNodeName().equals("InteractionBuySellInventoryList")) {
                object = lrq.aac("InteractionBuySellInventoryFile", node2);
                iterator = object.iterator();
                while (iterator.hasNext()) {
                    arrayList.add(lrq.aay((Node)iterator.next()));
                }
                continue;
            }
            if (node2.getNodeName().equals("TrainingList")) {
                object = lrq.aac("TrainingItem", node2);
                for (int j = 0; j < object.size(); ++j) {
                    if (!((Node)object.get(j)).getNodeName().equals("TrainingItem")) continue;
                    String string4 = lrq.aay((Node)object.get(j));
                    arrayList3.add(string4);
                }
                continue;
            }
            if (node2.getNodeName().equals("InteractionQuestList")) {
                object = lrq.aac("InteractionQuestFile", node2);
                iterator = object.iterator();
                while (iterator.hasNext()) {
                    arrayList2.add(lrq.aay((Node)iterator.next()));
                }
                continue;
            }
            if (node2.getNodeName().equals("InteractionBuyAdjustValue")) {
                f = lrq.aba(node2);
                continue;
            }
            if (!node2.getNodeName().equals("InteractionSellAdjustValue")) continue;
            f2 = lrq.aba(node2);
        }
        if (bl || sFGUID != null && sFVector3 != null && nir2 != null && string3 != null) {
            ccb2 = new ccb();
            ccb2.azn(n);
            ccb2.alg(string2);
            ccb2.alq(string2);
            ccb2.adg(sFVector3);
            ccb2.aam(arrayList.toArray(new String[arrayList.size()]));
            ccb2.aan(arrayList2.toArray(new String[arrayList2.size()]));
            ccb2.aal(arrayList3.toArray(new String[arrayList3.size()]));
            ccb2.aae(nir2);
            ccb2.alo(string);
            ccb2.agz(f);
            ccb2.aha(f2);
            ccb2.setGUID(sFGUID);
            ccb2.anf(SFInventoryConstants.alu(string3));
            return ccb2;
        }
        nhv.aav(4, "SFObjectNodeParser", "parseInteractionNode() Could not create new SFInteractionManagerServer. Neither LocalID or Guid was set.");
        return null;
    }

    public dwe aga(Node node) {
        dwe dwe2 = null;
        NodeList nodeList = node.getChildNodes();
        Node node2 = null;
        float f = 0.0f;
        SFColorRGBA sFColorRGBA = null;
        SFColorRGBA sFColorRGBA2 = null;
        SFColorRGBA sFColorRGBA3 = null;
        SFColorRGBA sFColorRGBA4 = null;
        SFColorRGBA sFColorRGBA5 = null;
        SFGUID sFGUID = null;
        for (int i = 0; i < nodeList.getLength(); ++i) {
            node2 = nodeList.item(i);
            if (node2.getNodeName().equals("LocalID")) {
                sFGUID = this.dlw(lrq.abd(node2));
                continue;
            }
            if (node2.getNodeName().equals("Guid")) {
                sFGUID = this.dlu(lrq.abd(node2));
                continue;
            }
            if (node2.getNodeName().equals("LerpFrequency")) {
                f = lrq.aba(node2);
                continue;
            }
            if (node2.getNodeName().equals("Color0")) {
                sFColorRGBA = lrq.abl(node2);
                continue;
            }
            if (node2.getNodeName().equals("Color1")) {
                sFColorRGBA2 = lrq.abl(node2);
                continue;
            }
            if (node2.getNodeName().equals("Color2")) {
                sFColorRGBA3 = lrq.abl(node2);
                continue;
            }
            if (node2.getNodeName().equals("LerpColorStart")) {
                sFColorRGBA4 = lrq.abl(node2);
                continue;
            }
            if (!node2.getNodeName().equals("LerpColorEnd")) continue;
            sFColorRGBA5 = lrq.abl(node2);
        }
        if (sFGUID != null && sFColorRGBA != null && sFColorRGBA2 != null && sFColorRGBA3 != null && sFColorRGBA4 != null && sFColorRGBA5 != null) {
            if (!brk.aac(SFEnvironmentObjectTypes.ENVIRONMENT_TYPE_LIGHT_MANAGER)) {
                dwe2 = new dwe();
                dwe2.setGUID(sFGUID);
                dwe2.aap(sFColorRGBA);
                dwe2.aaq(sFColorRGBA2);
                dwe2.aar(sFColorRGBA3);
                dwe2.aat(sFColorRGBA5);
                dwe2.aas(sFColorRGBA4);
                dwe2.setLerpFrequency(f);
            }
        } else {
            nhv.aav(4, this.getClass().getName(), "Could not create new parseLightManagerSetupObjectNode. A variable was null!");
        }
        return dwe2;
    }

    private dwh agb(Node node) {
        dwh dwh2 = null;
        NodeList nodeList = node.getChildNodes();
        Node node2 = null;
        SFVector3 sFVector3 = null;
        boolean bl = false;
        SFColorRGBA sFColorRGBA = null;
        float f = 0.0f;
        float f2 = 0.0f;
        String string = null;
        boolean bl2 = false;
        int n = 0;
        float f3 = 0.0f;
        SFGUID sFGUID = null;
        for (int i = 0; i < nodeList.getLength(); ++i) {
            node2 = nodeList.item(i);
            if (node2.getNodeName().equals("LocalID")) {
                sFGUID = this.dlw(lrq.abd(node2));
                continue;
            }
            if (node2.getNodeName().equals("Guid")) {
                sFGUID = this.dlu(lrq.abd(node2));
                continue;
            }
            if (node2.getNodeName().equals("InnerRadius")) {
                f = lrq.aba(node2);
                continue;
            }
            if (node2.getNodeName().equals("InnerIntensity")) {
                f2 = lrq.aba(node2);
                continue;
            }
            if (node2.getNodeName().equals("OuterRadius")) {
                f3 = lrq.aba(node2);
                continue;
            }
            if (node2.getNodeName().equals("InnerColor")) {
                sFColorRGBA = lrq.abl(node2);
                continue;
            }
            if (node2.getNodeName().equals("OuterOn")) {
                bl2 = lrq.abf(node2);
                continue;
            }
            if (node2.getNodeName().equals("InnerOn")) {
                bl = lrq.abf(node2);
                continue;
            }
            if (node2.getNodeName().equals("OuterColorNumber")) {
                n = lrq.abd(node2);
                continue;
            }
            if (node2.getNodeName().equals("InnerTexture")) {
                string = lrq.aay(node2);
                continue;
            }
            if (!node2.getNodeName().equals("Position")) continue;
            sFVector3 = lrq.abh(node2);
        }
        if (sFGUID != null && sFVector3 != null) {
            dwh2 = new dwh();
            dwh2.setGUID(sFGUID);
            nhv.aav(0, "spenefett.io.xml.objectdescparser.SFObjectNodeParser", "parseSphericalLightObjectNode() : Making New Object");
            dwh2.setInnerColor(sFColorRGBA);
            dwh2.setInnerIntensity(f2);
            dwh2.setInnerOn(bl);
            dwh2.setInnerRadius(f);
            dwh2.ase(string);
            dwh2.setOuterColorNumber(n);
            dwh2.setOuterOn(bl2);
            dwh2.setOuterRadius(f3);
            dwh2.setPosition(sFVector3);
        } else {
            nhv.aav(4, this.getClass().getName(), "Could not create new SFSphericalLightObject. A variable was null!");
        }
        return dwh2;
    }

    private dww agc(Node node) {
        int n;
        dww dww2 = null;
        NodeList nodeList = node.getChildNodes();
        Node node2 = null;
        String string = null;
        SFVector3 sFVector3 = null;
        SFVector3 sFVector32 = null;
        SFGUID sFGUID = null;
        for (n = 0; n < nodeList.getLength(); ++n) {
            node2 = nodeList.item(n);
            if (node2.getNodeName().equals("LocalID")) {
                sFGUID = this.dlw(lrq.abd(node2));
                continue;
            }
            if (node2.getNodeName().equals("Guid")) {
                sFGUID = this.dlu(lrq.abd(node2));
                continue;
            }
            if (node2.getNodeName().equals("SourcePosition")) {
                sFVector3 = lrq.abh(node2);
                continue;
            }
            if (node2.getNodeName().equals("TargetPosition")) {
                sFVector32 = lrq.abh(node2);
                continue;
            }
            if (!node2.getNodeName().equals("Name")) continue;
            string = lrq.aay(node2);
        }
        n = SFSpecialEffectConstants.ago(string);
        if (n <= 0) {
            nhv.aav(5, "SFObjectNodeParser", "parseSpecialEffectObjectNode() EffectName='" + string + "' is invalid for starterobject " + String.valueOf(sFGUID));
            return null;
        }
        if (sFVector3 == null && sFVector32 == null || sFGUID == null) {
            nhv.aav(5, this.getClass().getName(), "parseSpecialEffectObjectNode() : Source or Target position must defined!");
            return null;
        }
        dww2 = new dww();
        dww2.setPosition(sFVector32);
        dww2.agq(sFVector3);
        dww2.setGUID(sFGUID);
        dww2.cfo(n);
        return dww2;
    }

    private SFObject agd(Node node) {
        SFEnvironment sFEnvironment = new SFEnvironment();
        NodeList nodeList = node.getChildNodes();
        Node node2 = null;
        SFGUID sFGUID = null;
        for (int i = 0; i < nodeList.getLength(); ++i) {
            node2 = nodeList.item(i);
            if (node2.getNodeName().equals("LocalID")) {
                sFGUID = this.dlw(lrq.abd(node2));
                continue;
            }
            if (!node2.getNodeName().equals("Guid")) continue;
            sFGUID = this.dlu(lrq.abd(node2));
        }
        assert (sFGUID != null);
        sFEnvironment.setGUID(sFGUID);
        return sFEnvironment;
    }

    private dwy age(Node node) {
        dwy dwy2 = null;
        NodeList nodeList = node.getChildNodes();
        Node node2 = null;
        SFGUID sFGUID = null;
        String string = null;
        for (int i = 0; i < nodeList.getLength(); ++i) {
            node2 = nodeList.item(i);
            if (node2.getNodeName().equals("LocalID")) {
                sFGUID = this.dlw(lrq.abd(node2));
                continue;
            }
            if (node2.getNodeName().equals("Guid")) {
                sFGUID = this.dlu(lrq.abd(node2));
                continue;
            }
            if (!node2.getNodeName().equals("DescriptionFilename")) continue;
            string = lrq.aay(node2);
        }
        if (sFGUID != null && string != null) {
            dwy2 = new dwy();
            dwy2.setGUID(sFGUID);
            dwy2.asq(string);
            String string2 = "xml/" + string;
            dwm dwm2 = this.bibh.bij(string2);
            if (dwm2.aaam == null) {
                return null;
            }
            dwy2.aaa(dwm2);
        } else {
            nhv.aav(4, this.getClass().getName(), "Could not create new SFWorldEnvironmentGlobalWindObject. A variable was null!");
        }
        return dwy2;
    }

    private SFSphereShapeRepresentationObject agf(Node node) {
        SFSphereShapeRepresentationObject sFSphereShapeRepresentationObject = null;
        NodeList nodeList = node.getChildNodes();
        Node node2 = null;
        SFGUID sFGUID = null;
        SFVector3 sFVector3 = null;
        float f = 0.0f;
        for (int i = 0; i < nodeList.getLength(); ++i) {
            node2 = nodeList.item(i);
            if (node2.getNodeName().equals("LocalID")) {
                sFGUID = this.dlw(lrq.abd(node2));
                continue;
            }
            if (node2.getNodeName().equals("Guid")) {
                sFGUID = this.dlu(lrq.abd(node2));
                continue;
            }
            if (node2.getNodeName().equals("Position")) {
                sFVector3 = lrq.abh(node2);
                continue;
            }
            if (!node2.getNodeName().equals("SFRadius")) continue;
            f = lrq.aba(node2);
        }
        if (sFGUID != null && sFVector3 != null && f != 0.0f) {
            sFSphereShapeRepresentationObject = new SFSphereShapeRepresentationObject();
            sFSphereShapeRepresentationObject.setGUID(sFGUID);
            sFSphereShapeRepresentationObject.setPosition(sFVector3);
            sFSphereShapeRepresentationObject.setRotation(new nir());
            sFSphereShapeRepresentationObject.setRadius(f);
        } else {
            nhv.aav(4, this.getClass().getName(), "Could not create new SFSphereShapeRepresentationObject. A variable was null!");
        }
        return sFSphereShapeRepresentationObject;
    }

    public void aaa(SFIOManager sFIOManager) {
        this.beml = sFIOManager;
    }

    public boolean qpb() {
        return this.bibk;
    }

    public void bjd(boolean bl) {
        this.bibk = bl;
    }
}

