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
import spenefett.gamelogic.framework.object.environment.SFEnvironmentObjectTypes;
import spenefett.gamelogic.framework.object.event.SFGlobalEvent;
import spenefett.gamelogic.framework.object.meshobject.SFMeshObjectConstants$MeshTypes;
import spenefett.gamelogic.framework.object.meshobject.client.SFAnimatedMeshObjectClient$RandomAnimationTypes;
import spenefett.io.SFIOManager;
import spenefett.util.SFColor;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public class hjh {
    private static final boolean bX = false;
    private SFGUID cKV = null;
    private final dwg imc = new dwg();
    private final rq bbq = new rq();
    private hdl hqc = null;
    private avq eBu = null;
    private final fro fVR;
    private final fro fuJ;
    private SFIOManager JM = null;
    private boolean imd;

    public hjh(SFGUID sFGUID) {
        this.cKV = sFGUID;
        this.fVR = lp.hR().i(this.cKV.getNodeID(), this.cKV.getObjectSpaceGUID());
        this.fuJ = lp.hR().aO(0);
    }

    public void a(hdl hdl2) {
        this.hqc = hdl2;
    }

    private SFGUID zp(int n2) {
        return this.fuJ.ul(n2);
    }

    private SFGUID ul(int n2) {
        return this.fVR.ul(n2);
    }

    public kof cg(Node node) {
        Node node2 = node;
        if (node2.getNodeName().equals("SFWorldMeshObject")) {
            return this.ch(node);
        }
        if (node2.getNodeName().equals("SFWorldModuleObject")) {
            return this.cj(node);
        }
        if (node2.getNodeName().equals("SFWorldAnimatedMeshObject")) {
            return this.ci(node);
        }
        if (node2.getNodeName().equals("SFPhysicalObject")) {
            return this.cu(node);
        }
        if (node2.getNodeName().equals("SFDirectionalLight")) {
            return this.cl(node);
        }
        if (node2.getNodeName().equals("SFPointLight")) {
            return this.ck(node);
        }
        if (node2.getNodeName().equals("SFSpotLight")) {
            return this.cm(node);
        }
        if (node2.getNodeName().equals("SFSphericalLight")) {
            return this.cP(node);
        }
        if (node2.getNodeName().equals("SFAudio")) {
            return this.cn(node);
        }
        if (node2.getNodeName().equals("SFWorldParticleSystemObject")) {
            return this.cq(node);
        }
        if (node2.getNodeName().equals("SFWorldModuleObject")) {
            return this.cj(node);
        }
        if (node2.getNodeName().equals("SFResource")) {
            try {
                return this.cv(node);
            }
            catch (iyg iyg2) {
                dkh.log("SFObjectNodeParser", iyg2);
                return null;
            }
        }
        if (node2.getNodeName().equals("SFAIMonster")) {
            assert (false) : "Not supported!";
        } else {
            if (node2.getNodeName().equals("SFPlanet")) {
                return this.cL(node);
            }
            if (node2.getNodeName().equals("SFAtmosphere")) {
                return this.cI(node);
            }
            if (node2.getNodeName().equals("SFHemisphere")) {
                return this.cJ(node);
            }
            if (node2.getNodeName().equals("SFWind")) {
                return this.cK(node);
            }
            if (node2.getNodeName().equals("SFLightManagerSetup")) {
                return this.cO(node);
            }
            if (node2.getNodeName().equals("SFLogicObject")) {
                return this.ct(node);
            }
            if (node2.getNodeName().equals("SFWorldAnimatedMeshObject")) {
                return this.ci(node);
            }
            if (node2.getNodeName().equals("SFRelation")) {
                return this.cw(node);
            }
            if (node2.getNodeName().equals("SFCamera")) {
                return this.cs(node);
            }
            if (node2.getNodeName().equals("SFSpecialEffect")) {
                return this.cQ(node);
            }
            if (node2.getNodeName().equals("SFSpawnPoint")) {
                return this.cE(node);
            }
            if (node2.getNodeName().equals("SFWorldGlobalLinearFogObject")) {
                return this.co(node);
            }
            if (node2.getNodeName().equals("SFWorldParticleSystemObject")) {
                return this.cq(node);
            }
            if (node2.getNodeName().equals("SFWorldTri1ParticleSystemObject")) {
                return this.cr(node);
            }
            if (node2.getNodeName().equals("SFInteraction")) {
                return this.cN(node);
            }
            if (node2.getNodeName().equals("SFEnvironment")) {
                return this.cR(node);
            }
            if (node2.getNodeName().equals("SFObjectModuleCollectionDescription") || node2.getNodeName().equals("SFObjectCollectionDescription")) {
                return this.cx(node);
            }
            if (node2.getNodeName().equals("SFBindstone")) {
                return this.cB(node);
            }
            if (node2.getNodeName().equals("SFGuardTower")) {
                return this.cC(node);
            }
            if (node2.getNodeName().equals("SFPortal")) {
                return this.cD(node);
            }
            if (node2.getNodeName().equals("SFRoad")) {
                return this.cF(node);
            }
            if (node2.getNodeName().equals("SFObjectCollection")) {
                return this.cx(node);
            }
            if (node2.getNodeName().equals("SpawnPointTemplateReference")) {
                return this.cA(node);
            }
            if (node2.getNodeName().equals("SFInteractionTemplateReferance")) {
                return this.cM(node);
            }
            if (node2.getNodeName().equals("SFElevator")) {
                return this.cS(node);
            }
            if (node2.getNodeName().equals("SphereShape")) {
                return this.cT(node);
            }
            if (node2.getNodeName().equals("SpawnTileTemplateReference")) {
                return this.cz(node);
            }
            if (node2.getNodeName().equals("SFGlobalEventRep")) {
                return this.cH(node);
            }
            if (node2.getNodeName().equals("SFRoad")) {
                return this.cF(node);
            }
            if (node2.getNodeName().equals("SFSoundEmitterRep")) {
                return this.cG(node);
            }
        }
        return null;
    }

    public izh ch(Node node) {
        int n2;
        izh izh2 = null;
        NodeList nodeList = node.getChildNodes();
        Node node2 = null;
        SFGUID sFGUID = null;
        SFVector3 sFVector3 = null;
        SFVector3 sFVector32 = null;
        String string = null;
        float f2 = 1.0f;
        boolean bl2 = false;
        boolean bl3 = true;
        jqc jqc2 = null;
        int n3 = 0;
        String string2 = null;
        for (n2 = 0; n2 < nodeList.getLength(); ++n2) {
            node2 = nodeList.item(n2);
            if (node2.getNodeName().equals("LocalID")) {
                sFGUID = this.zp(jqv.dO(node2));
                continue;
            }
            if (node2.getNodeName().equals("Guid")) {
                sFGUID = this.ul(jqv.dO(node2));
                continue;
            }
            if (node2.getNodeName().equals("Position")) {
                sFVector3 = jqv.dS(node2);
                continue;
            }
            if (node2.getNodeName().equals("Rotation")) {
                sFVector32 = jqv.dS(node2);
                continue;
            }
            if (node2.getNodeName().equals("DescriptionFilename")) {
                string = jqv.dJ(node2);
                continue;
            }
            if (node2.getNodeName().equals("Scale")) {
                f2 = jqv.dL(node2);
                continue;
            }
            if (node2.getNodeName().equals("ShadowShader")) {
                bl2 = jqv.dQ(node2);
                continue;
            }
            if (node2.getNodeName().equals("ShaderList")) {
                jqc2 = this.cy(node2);
                continue;
            }
            if (node2.getNodeName().equals("Visible")) {
                bl3 = jqv.dQ(node2);
                continue;
            }
            if (node2.getNodeName().equals("ResourceType")) {
                n3 = jqv.dO(node2);
                continue;
            }
            if (!node2.getNodeName().equals("GLResourceType")) continue;
            string2 = jqv.dJ(node2);
        }
        if (sFGUID != null && sFVector3 != null && sFVector32 != null && string != null) {
            String string3;
            bfy bfy2;
            if (!sFVector3.isWithinBounds()) {
                // empty if block
            }
            izh2 = new izh();
            izh2.setGUID(sFGUID);
            izh2.setPosition(sFVector3);
            izh2.x(sFVector32);
            string = kqo.qM(string);
            izh2.setScale(f2);
            izh2.mA(bl2);
            izh2.a(jqc2);
            izh2.setObjectDescriptionFilename(string);
            izh2.setVisible(bl3);
            if (n3 != 0) {
                izh2.setObjectType(n3);
            }
            if (string2 != null) {
                n2 = hsj.bvJ().getType(string2);
                izh2.S(n2);
            }
            if ((bfy2 = this.bbq.aO(string3 = "xml/" + string)) != null) {
                izh2.mJ(true);
                izh2.a(bfy2);
            }
            if (string != null) {
                izh2.oS(this.bbq.aM(string3));
            } else {
                dkh.c(4, "spenefett.io.xml.objectdescparser.SFObjectNodeParser", "parseWorldMeshObjectNode() : No Description filename!");
            }
        } else {
            dkh.c(4, this.getClass().getName(), "Could not create new SFWorldMeshObject. A variable was null!");
            dkh.print("Pos=" + sFVector3 + ", Rot=" + sFVector32 + ", DescFilename=" + string);
        }
        return izh2;
    }

    private kof ci(Node node) {
        if (this.eBu == null) {
            this.eBu = hip.bqE() || hip.bqz() ? new avq(false) : new avq(true);
        }
        fr fr2 = null;
        NodeList nodeList = node.getChildNodes();
        Node node2 = null;
        SFGUID sFGUID = null;
        SFVector3 sFVector3 = null;
        SFVector3 sFVector32 = null;
        String string = null;
        for (int i2 = 0; i2 < nodeList.getLength(); ++i2) {
            node2 = nodeList.item(i2);
            if (node2.getNodeName().equals("LocalID")) {
                sFGUID = this.zp(jqv.dO(node2));
                continue;
            }
            if (node2.getNodeName().equals("Guid")) {
                sFGUID = this.ul(jqv.dO(node2));
                continue;
            }
            if (node2.getNodeName().equals("Position")) {
                sFVector3 = jqv.dS(node2);
                continue;
            }
            if (node2.getNodeName().equals("Rotation")) {
                sFVector32 = jqv.dS(node2);
                sFVector32.modtoPI();
                continue;
            }
            if (!node2.getNodeName().equals("DescriptionFilename")) continue;
            string = jqv.dJ(node2);
        }
        if (sFGUID != null && sFVector3 != null && sFVector32 != null && string != null) {
            if (hip.bqA()) {
                kth kth2 = new kth();
                String string2 = string;
                String[] stringArray = new String[]{"horse.xml", "garmin.xml", "death_pig.xml"};
                List<String> list = Arrays.asList(stringArray);
                if (string2.endsWith("_rider.xml")) {
                    string2 = kqo.qR(string);
                    string2 = string2.substring(0, string2.lastIndexOf("_rider")) + ".xml";
                    kth2.a(SFAnimatedMeshObjectClient$RandomAnimationTypes.RANDOM_RIDER);
                } else if (string2.endsWith("_dead.xml")) {
                    string2 = kqo.qR(string);
                    string2 = string2.substring(0, string2.lastIndexOf("_dead")) + ".xml";
                    kth2.a(SFAnimatedMeshObjectClient$RandomAnimationTypes.RANDOM_DEATH);
                } else if (list.contains(string2)) {
                    kth2.a(SFAnimatedMeshObjectClient$RandomAnimationTypes.RANDOM_MOUNT);
                }
                int n2 = lft.rz(string2);
                if (n2 > 0) {
                    kth2.setGUID(sFGUID);
                    kth2.setPosition(sFVector3);
                    kth2.x(sFVector32);
                    kth2.S(n2);
                    kth2.bh(lye.crZ());
                    kth2.bi(lye.csa());
                    return kth2;
                }
                kth2.setGUID(sFGUID);
                kth2.setPosition(sFVector3);
                kth2.x(sFVector32);
                kth2.S(n2);
                kth2.oR(string);
                return kth2;
            }
            fr2 = this.eBu.a(string, SFMeshObjectConstants$MeshTypes.GENERIC_ANIMATED_MESH);
            fr2.setGUID(sFGUID);
            fr2.setPosition(sFVector3);
            fr2.x(sFVector32);
        } else {
            dkh.c(4, this.getClass().getName(), "Could not create new SFWorldMeshObject. A variable was null!");
        }
        return fr2;
    }

    private hxq cj(Node node) {
        hxq hxq2 = null;
        NodeList nodeList = node.getChildNodes();
        Node node2 = null;
        SFGUID sFGUID = null;
        n n2 = null;
        kof kof2 = null;
        for (int i2 = 0; i2 < nodeList.getLength(); ++i2) {
            node2 = nodeList.item(i2);
            if (node2.getNodeName().equals("LocalID")) {
                sFGUID = this.zp(jqv.dO(node2));
                continue;
            }
            if (node2.getNodeName().equals("Guid")) {
                sFGUID = this.ul(jqv.dO(node2));
                continue;
            }
            if (node2.getNodeName().equals("CellPosition")) {
                n2 = jqv.dT(node2);
                continue;
            }
            if (kof2 != null) continue;
            kof2 = this.cg(node2);
        }
        if (kof2 != null && kof2.getGUID() != null && n2 != null) {
            hxq2 = new hxq();
            hxq2.setGUID(kof2.getGUID());
            hxq2.z(kof2);
            hxq2.setObjectDescriptionFilename(kof2.getObjectDescriptionFilename());
            hxq2.l(n2);
        } else {
            dkh.c(4, this.getClass().getName(), "Could not create new SFWorldModuleWrapperObject. A variable was null!");
            dkh.print("WrappedObject:" + kof2);
        }
        return hxq2;
    }

    private afc ck(Node node) {
        afc afc2 = null;
        NodeList nodeList = node.getChildNodes();
        Node node2 = null;
        SFVector3 sFVector3 = null;
        SFColor sFColor = null;
        SFColor sFColor2 = null;
        SFColor sFColor3 = null;
        SFVector3 sFVector32 = null;
        float f2 = 0.0f;
        float f3 = 0.0f;
        SFGUID sFGUID = null;
        for (int i2 = 0; i2 < nodeList.getLength(); ++i2) {
            node2 = nodeList.item(i2);
            if (node2.getNodeName().equals("LocalID")) {
                sFGUID = this.zp(jqv.dO(node2));
                continue;
            }
            if (node2.getNodeName().equals("Guid")) {
                sFGUID = this.ul(jqv.dO(node2));
                continue;
            }
            if (node2.getNodeName().equals("Position")) {
                sFVector3 = jqv.dS(node2);
                continue;
            }
            if (node2.getNodeName().equals("Ambient")) {
                sFColor = jqv.dV(node2);
                continue;
            }
            if (node2.getNodeName().equals("Diffuse")) {
                sFColor2 = jqv.dV(node2);
                continue;
            }
            if (node2.getNodeName().equals("Specular")) {
                sFColor3 = jqv.dV(node2);
                continue;
            }
            if (node2.getNodeName().equals("Attenuation")) {
                sFVector32 = jqv.dS(node2);
                continue;
            }
            if (node2.getNodeName().equals("Falloff")) {
                f2 = jqv.dL(node2);
                continue;
            }
            if (!node2.getNodeName().equals("Range")) continue;
            f3 = jqv.dL(node2);
        }
        if (sFGUID != null && sFVector3 != null && sFColor != null && sFColor2 != null && sFColor3 != null && sFVector32 != null) {
            afc2 = new afc();
            afc2.setGUID(sFGUID);
            afc2.setPosition(sFVector3);
            afc2.a(sFColor);
            afc2.b(sFColor2);
            afc2.c(sFColor3);
            afc2.w(sFVector32);
            afc2.aP(f2);
            afc2.setRange(f3);
            afc2.setOn(true);
        } else {
            dkh.c(0, this.getClass().getName(), "Atten: " + sFVector32 + ", Pos: " + sFVector3);
            dkh.c(5, this.getClass().getName(), "Could not create new PointLight object. A variable was null!");
        }
        return afc2;
    }

    private brk cl(Node node) {
        brk brk2 = null;
        NodeList nodeList = node.getChildNodes();
        Node node2 = null;
        SFGUID sFGUID = null;
        SFVector3 sFVector3 = null;
        SFColor sFColor = null;
        SFColor sFColor2 = null;
        SFColor sFColor3 = null;
        for (int i2 = 0; i2 < nodeList.getLength(); ++i2) {
            node2 = nodeList.item(i2);
            if (node2.getNodeName().equals("LocalID")) {
                sFGUID = this.zp(jqv.dO(node2));
                continue;
            }
            if (node2.getNodeName().equals("Guid")) {
                sFGUID = this.ul(jqv.dO(node2));
                continue;
            }
            if (node2.getNodeName().equals("Direction")) {
                sFVector3 = jqv.dS(node2);
                continue;
            }
            if (node2.getNodeName().equals("Ambient")) {
                sFColor = jqv.dV(node2);
                continue;
            }
            if (node2.getNodeName().equals("Diffuse")) {
                sFColor2 = jqv.dV(node2);
                continue;
            }
            if (!node2.getNodeName().equals("Specular")) continue;
            sFColor3 = jqv.dV(node2);
        }
        if (sFGUID != null && sFVector3 != null && sFColor != null && sFColor2 != null && sFColor3 != null) {
            brk2 = new brk();
            brk2.setGUID(sFGUID);
            brk2.Y(sFVector3);
            brk2.a(sFColor);
            brk2.b(sFColor2);
            brk2.c(sFColor3);
            brk2.setOn(true);
        } else {
            dkh.c(4, this.getClass().getName(), "Could not create new DirectionalLight object. A variable was null!");
        }
        return brk2;
    }

    private hyj cm(Node node) {
        hyj hyj2 = null;
        dkh.c(4, this.getClass().getName(), "getSpotLightData *NOT IMPLEMENTED*!");
        return hyj2;
    }

    private ljp cn(Node node) {
        ljp ljp2 = null;
        NodeList nodeList = node.getChildNodes();
        Node node2 = null;
        SFGUID sFGUID = null;
        SFVector3 sFVector3 = null;
        SFVector3 sFVector32 = null;
        String string = null;
        boolean bl2 = false;
        for (int i2 = 0; i2 < nodeList.getLength(); ++i2) {
            node2 = nodeList.item(i2);
            if (node2.getNodeName().equals("LocalID")) {
                sFGUID = this.zp(jqv.dO(node2));
                continue;
            }
            if (node2.getNodeName().equals("Guid")) {
                sFGUID = this.ul(jqv.dO(node2));
                continue;
            }
            if (node2.getNodeName().equals("Position")) {
                sFVector3 = jqv.dS(node2);
                continue;
            }
            if (node2.getNodeName().equals("Rotation")) {
                sFVector32 = jqv.dS(node2);
                sFVector32.modtoPI();
                continue;
            }
            if (node2.getNodeName().equals("DescriptionFilename")) {
                string = jqv.dJ(node2);
                continue;
            }
            if (!node2.getNodeName().equals("Active")) continue;
            bl2 = jqv.dQ(node2);
        }
        if (sFGUID != null && sFVector3 != null && sFVector32 != null && string != null) {
            ljp2 = new ljp();
            ljp2.setGUID(sFGUID);
            ljp2.setActive(bl2);
            ljp2.ce(string);
            ljp2.setPosition(sFVector3);
            ljp2.x(sFVector32);
        } else {
            dkh.c(4, this.getClass().getName(), "Could not create new object. A variable was null!");
        }
        return ljp2;
    }

    private izm co(Node node) {
        int n2;
        izm izm2 = null;
        NodeList nodeList = node.getChildNodes();
        Node node2 = null;
        SFColorRGBA sFColorRGBA = null;
        float f2 = 0.0f;
        float f3 = 0.0f;
        boolean bl2 = false;
        SFGUID sFGUID = null;
        float f4 = 0.0f;
        boolean bl3 = false;
        boolean bl4 = false;
        int n3 = 0;
        for (n2 = 0; n2 < nodeList.getLength(); ++n2) {
            node2 = nodeList.item(n2);
            if (node2.getNodeName().equals("LocalID")) {
                sFGUID = this.zp(jqv.dO(node2));
                continue;
            }
            if (node2.getNodeName().equals("Guid")) {
                sFGUID = this.ul(jqv.dO(node2));
                continue;
            }
            if (node2.getNodeName().equals("FogColor")) {
                sFColorRGBA = jqv.dW(node2);
                continue;
            }
            if (node2.getNodeName().equals("FogStart")) {
                f2 = jqv.dL(node2);
                continue;
            }
            if (node2.getNodeName().equals("FogEnd")) {
                f3 = jqv.dL(node2);
                continue;
            }
            if (node2.getNodeName().equals("FogOn")) {
                bl2 = jqv.dQ(node2);
                continue;
            }
            if (node2.getNodeName().equals("Density")) {
                f4 = jqv.dL(node2);
                continue;
            }
            if (node2.getNodeName().equals("RangeBased")) {
                bl3 = jqv.dQ(node2);
                continue;
            }
            if (node2.getNodeName().equals("VertexFog")) {
                bl4 = jqv.dQ(node2);
                continue;
            }
            if (!node2.getNodeName().equals("FogMethod")) continue;
            n3 = jqv.dO(node2);
        }
        if (sFGUID != null && sFColorRGBA != null) {
            if (!ejd.b(SFEnvironmentObjectTypes.ENVIRONMENT_TYPE_FOG)) {
                izm2 = new izm();
                izm2.setGUID(bvd.cYT);
                izm2.bu(f2);
                izm2.bv(f3);
                izm2.t(sFColorRGBA);
                izm2.bq(bl2);
                izm2.dp(f4);
                izm2.dR(bl3);
                izm2.dS(bl4);
                izm2.lI(n3);
            } else if (!hip.ier && this.JM != null) {
                n2 = 1020;
                gce gce2 = (gce)this.JM.g(1793);
                gce2.hD(bvd.cYT);
                gce2.l(bvd.cUQ);
                gce2.bu(f2);
                gce2.bv(f3);
                gce2.t(sFColorRGBA);
                gce2.bq(bl2);
                gce2.dp(f4);
                gce2.dR(bl3);
                gce2.dS(bl4);
                gce2.ke(n3);
                gce2.kd(n2);
                this.JM.a(gce2);
            } else {
                dkh.c(4, this.getClass().getSimpleName(), "parseWorldGlobalLinearFogObjectNode() : IOModuleManager is null!");
            }
        } else {
            dkh.c(4, this.getClass().getName(), "Could not create new SFFogObject. A variable was null!");
        }
        return izm2;
    }

    private gsb cp(Node node) {
        gsb gsb2 = null;
        NodeList nodeList = node.getChildNodes();
        Node node2 = null;
        SFGUID sFGUID = null;
        SFVector3 sFVector3 = null;
        SFVector3 sFVector32 = null;
        String string = null;
        int n2 = 0;
        for (int i2 = 0; i2 < nodeList.getLength(); ++i2) {
            node2 = nodeList.item(i2);
            if (node2.getNodeName().equals("LocalID")) {
                sFGUID = this.zp(jqv.dO(node2));
                continue;
            }
            if (node2.getNodeName().equals("Guid")) {
                sFGUID = this.ul(jqv.dO(node2));
                continue;
            }
            if (node2.getNodeName().equals("Position")) {
                sFVector3 = jqv.dS(node2);
                continue;
            }
            if (node2.getNodeName().equals("Rotation")) {
                sFVector32 = jqv.dS(node2);
                sFVector32.modtoPI();
                continue;
            }
            if (node2.getNodeName().equals("DescriptionFilename")) {
                string = jqv.dJ(node2);
                continue;
            }
            if (!node2.getNodeName().equals("RenderOrder")) continue;
            n2 = jqv.dO(node2);
        }
        if (sFGUID != null && sFVector3 != null && sFVector32 != null && string != null) {
            gsb2 = new gsb();
            gsb2.setGUID(sFGUID);
            gsb2.setPosition(sFVector3);
            gsb2.setRotation(sFVector32);
            gsb2.jZ(n2);
            gsb2.setObjectDescriptionFilename(string);
        } else {
            dkh.c(4, this.getClass().getName(), "Could not create new SFWorldGlobalRenderObject. A variable was null!");
        }
        return gsb2;
    }

    public bjs cq(Node node) {
        bjs bjs2 = null;
        NodeList nodeList = node.getChildNodes();
        Node node2 = null;
        SFGUID sFGUID = null;
        SFVector3 sFVector3 = null;
        SFVector3 sFVector32 = null;
        SFVector3 sFVector33 = null;
        SFColorRGBA sFColorRGBA = null;
        SFColorRGBA sFColorRGBA2 = null;
        float f2 = 0.0f;
        float f3 = 0.0f;
        float f4 = 0.0f;
        float f5 = 0.0f;
        float f6 = 0.0f;
        float f7 = 0.0f;
        float f8 = 0.0f;
        boolean bl2 = false;
        int n2 = 0;
        boolean bl3 = false;
        int n3 = 0;
        float f9 = 0.0f;
        float f10 = 0.0f;
        boolean bl4 = false;
        String string = null;
        for (int i2 = 0; i2 < nodeList.getLength(); ++i2) {
            node2 = nodeList.item(i2);
            if (node2.getNodeName().equals("LocalID")) {
                sFGUID = this.zp(jqv.dO(node2));
                continue;
            }
            if (node2.getNodeName().equals("Guid")) {
                sFGUID = this.ul(jqv.dO(node2));
                continue;
            }
            if (node2.getNodeName().equals("Gravity")) {
                sFVector32 = jqv.dS(node2);
                continue;
            }
            if (node2.getNodeName().equals("Position")) {
                sFVector3 = jqv.dS(node2);
                continue;
            }
            if (node2.getNodeName().equals("StartVelocity")) {
                sFVector33 = jqv.dS(node2);
                continue;
            }
            if (node2.getNodeName().equals("EmitColor")) {
                sFColorRGBA = jqv.dW(node2);
                continue;
            }
            if (node2.getNodeName().equals("FadeColor")) {
                sFColorRGBA2 = jqv.dW(node2);
                continue;
            }
            if (node2.getNodeName().equals("PointSize")) {
                f2 = jqv.dL(node2);
                continue;
            }
            if (node2.getNodeName().equals("MaxSize")) {
                f3 = jqv.dL(node2);
                continue;
            }
            if (node2.getNodeName().equals("MinSize")) {
                f4 = jqv.dL(node2);
                continue;
            }
            if (node2.getNodeName().equals("ScaleA")) {
                f5 = jqv.dL(node2);
                continue;
            }
            if (node2.getNodeName().equals("ScaleB")) {
                f6 = jqv.dL(node2);
                continue;
            }
            if (node2.getNodeName().equals("ScaleC")) {
                f7 = jqv.dL(node2);
                continue;
            }
            if (node2.getNodeName().equals("FadeTime")) {
                f8 = jqv.dL(node2);
                continue;
            }
            if (node2.getNodeName().equals("ConstantSize")) {
                bl2 = jqv.dQ(node2);
                continue;
            }
            if (node2.getNodeName().equals("NumberOfEmittingParticles")) {
                n2 = jqv.dO(node2);
                continue;
            }
            if (node2.getNodeName().equals("MaxNumverOfParticlesInAction")) {
                n3 = jqv.dO(node2);
                continue;
            }
            if (node2.getNodeName().equals("TextureName")) {
                string = jqv.dJ(node2);
                continue;
            }
            if (node2.getNodeName().equals("AlphaBlendOnly")) {
                bl4 = jqv.dQ(node2);
                continue;
            }
            if (node2.getNodeName().equals("AngleStart1")) {
                f9 = jqv.dL(node2);
                continue;
            }
            if (!node2.getNodeName().equals("AngleStart2")) continue;
            f10 = jqv.dL(node2);
        }
        if (sFGUID != null && sFVector32 != null && sFColorRGBA != null && sFColorRGBA2 != null) {
            bjs2 = new bjs();
            bjs2.setGUID(sFGUID);
            bjs2.setPosition(sFVector3);
            bjs2.U(sFVector32);
            bjs2.V(sFVector33);
            bjs2.q(sFColorRGBA);
            bjs2.r(sFColorRGBA2);
            bjs2.cB(f2);
            bjs2.cC(f3);
            bjs2.cD(f4);
            bjs2.cE(f5);
            bjs2.cF(f6);
            bjs2.cG(f7);
            bjs2.aS(f8);
            bjs2.setConstantSize(bl2);
            bjs2.ib(n2);
            bjs2.ic(n3);
            bjs2.setTextureName(string);
            bjs2.cS(bl4);
            bjs2.cH(f9);
            bjs2.cI(f10);
        } else {
            dkh.c(4, this.getClass().getName(), "Could not create new SFWorldParticleSystemObject. A variable was null!");
        }
        return bjs2;
    }

    public arf cr(Node node) {
        arf arf2 = null;
        NodeList nodeList = node.getChildNodes();
        Node node2 = null;
        SFGUID sFGUID = null;
        String string = null;
        SFVector3 sFVector3 = null;
        SFVector3 sFVector32 = null;
        SFColorRGBA sFColorRGBA = null;
        SFColorRGBA sFColorRGBA2 = null;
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
        float f23 = 0.0f;
        int n2 = 0;
        for (int i2 = 0; i2 < nodeList.getLength(); ++i2) {
            node2 = nodeList.item(i2);
            if (node2.getNodeName().equals("LocalID")) {
                sFGUID = this.zp(jqv.dO(node2));
                continue;
            }
            if (node2.getNodeName().equals("Guid")) {
                sFGUID = this.ul(jqv.dO(node2));
                continue;
            }
            if (node2.getNodeName().equals("TextureName")) {
                string = jqv.dJ(node2);
                continue;
            }
            if (node2.getNodeName().equals("Position")) {
                sFVector3 = jqv.dS(node2);
                continue;
            }
            if (node2.getNodeName().equals("LifeTime")) {
                f2 = jqv.dL(node2);
                continue;
            }
            if (node2.getNodeName().equals("LaunchSpeed")) {
                f3 = jqv.dL(node2);
                continue;
            }
            if (node2.getNodeName().equals("LaunchAcceleration")) {
                f4 = jqv.dL(node2);
                continue;
            }
            if (node2.getNodeName().equals("StartScale")) {
                f5 = jqv.dL(node2);
                continue;
            }
            if (node2.getNodeName().equals("EndScale")) {
                f6 = jqv.dL(node2);
                continue;
            }
            if (node2.getNodeName().equals("StartRotation")) {
                f7 = jqv.dL(node2);
                continue;
            }
            if (node2.getNodeName().equals("EndRotation")) {
                f8 = jqv.dL(node2);
                continue;
            }
            if (node2.getNodeName().equals("WindHeading")) {
                f9 = jqv.dL(node2);
                continue;
            }
            if (node2.getNodeName().equals("WindPitch")) {
                f10 = jqv.dL(node2);
                continue;
            }
            if (node2.getNodeName().equals("WindScale")) {
                f11 = jqv.dL(node2);
                continue;
            }
            if (node2.getNodeName().equals("WindStartEffect")) {
                f12 = jqv.dL(node2);
                continue;
            }
            if (node2.getNodeName().equals("WindEndEffect")) {
                f13 = jqv.dL(node2);
                continue;
            }
            if (node2.getNodeName().equals("GravityHeading")) {
                f14 = jqv.dL(node2);
                continue;
            }
            if (node2.getNodeName().equals("GravityPitch")) {
                f15 = jqv.dL(node2);
                continue;
            }
            if (node2.getNodeName().equals("GravityScale")) {
                f16 = jqv.dL(node2);
                continue;
            }
            if (node2.getNodeName().equals("GravityAcceleration")) {
                f17 = jqv.dL(node2);
                continue;
            }
            if (node2.getNodeName().equals("MagnetHeading")) {
                f18 = jqv.dL(node2);
                continue;
            }
            if (node2.getNodeName().equals("MagnetPitch")) {
                f19 = jqv.dL(node2);
                continue;
            }
            if (node2.getNodeName().equals("MagnetDistance")) {
                f20 = jqv.dL(node2);
                continue;
            }
            if (node2.getNodeName().equals("MagnetStrength")) {
                f21 = jqv.dL(node2);
                continue;
            }
            if (node2.getNodeName().equals("MagnetStartEffect")) {
                f22 = jqv.dL(node2);
                continue;
            }
            if (node2.getNodeName().equals("MagnetEndEffect")) {
                f23 = jqv.dL(node2);
                continue;
            }
            if (node2.getNodeName().equals("StartColor")) {
                sFColorRGBA = jqv.dW(node2);
                continue;
            }
            if (node2.getNodeName().equals("EndColor")) {
                sFColorRGBA2 = jqv.dW(node2);
                continue;
            }
            if (node2.getNodeName().equals("Origin")) {
                sFVector32 = jqv.dS(node2);
                continue;
            }
            if (!node2.getNodeName().equals("NumberOfParticles")) continue;
            n2 = jqv.dO(node2);
        }
        if (sFGUID != null && sFColorRGBA != null && sFColorRGBA2 != null && sFVector32 != null && string != null) {
            arf2 = new arf();
            arf2.setGUID(sFGUID);
            arf2.setPosition(sFVector3);
            arf2.setTextureName(string);
            arf2.setPosition(sFVector3);
            arf2.setEndColor(sFColorRGBA2);
            arf2.T(f8);
            arf2.R(f6);
            arf2.ac(f17);
            arf2.Z(f14);
            arf2.aa(f15);
            arf2.ab(f16);
            arf2.P(f4);
            arf2.O(f3);
            arf2.N(f2);
            arf2.af(f20);
            arf2.ai(f23);
            arf2.ad(f18);
            arf2.ae(f19);
            arf2.ah(f22);
            arf2.ag(f21);
            arf2.setNumParticles(n2);
            arf2.r(sFVector32);
            arf2.setPosition(sFVector3);
            arf2.setStartColor(sFColorRGBA);
            arf2.S(f7);
            arf2.Q(f5);
            arf2.setTextureName(string);
            arf2.Y(f13);
            arf2.U(f9);
            arf2.V(f10);
            arf2.W(f11);
            arf2.X(f12);
        } else {
            dkh.c(4, this.getClass().getName(), "Could not create new SFWorldTri1ParticleSystemObject. A variable was null!");
            dkh.c(0, ".", "Guid=" + sFGUID + ",StartColor=" + sFColorRGBA + ",EndColor=" + sFColorRGBA2 + "Origin=" + sFVector32 + ", Texturename=" + string);
        }
        return arf2;
    }

    private gqz cs(Node node) {
        NodeList nodeList = node.getChildNodes();
        Node node2 = null;
        gqz gqz2 = new gqz();
        SFVector3 sFVector3 = null;
        SFVector3 sFVector32 = null;
        float f2 = -1.0f;
        float f3 = -1.0f;
        float f4 = 0.0f;
        int n2 = 0;
        int n3 = 0;
        SFGUID sFGUID = null;
        boolean bl2 = false;
        for (int i2 = 0; i2 < nodeList.getLength(); ++i2) {
            node2 = nodeList.item(i2);
            if (node2.getNodeName().equals("LocalID")) {
                sFGUID = this.zp(jqv.dO(node2));
                continue;
            }
            if (node2.getNodeName().equals("Guid")) {
                sFGUID = this.ul(jqv.dO(node2));
                continue;
            }
            if (node2.getNodeName().equals("Position")) {
                sFVector3 = jqv.dS(node2);
                continue;
            }
            if (node2.getNodeName().equals("Rotation")) {
                sFVector32 = jqv.dS(node2);
                sFVector32.modtoPI();
                continue;
            }
            if (node2.getNodeName().equals("NearPlane")) {
                f2 = jqv.dL(node2);
                continue;
            }
            if (node2.getNodeName().equals("FarPlane")) {
                f3 = jqv.dL(node2);
                continue;
            }
            if (node2.getNodeName().equals("FieldOfView")) {
                f4 = jqv.dL(node2);
                continue;
            }
            if (node2.getNodeName().equals("ViewPortWidth")) {
                n2 = jqv.dO(node2);
                continue;
            }
            if (node2.getNodeName().equals("ViewPortHeight")) {
                n3 = jqv.dO(node2);
                continue;
            }
            if (!node2.getNodeName().equals("Active")) continue;
            bl2 = jqv.dQ(node2);
        }
        if (n3 != 0 && n2 != 0 && f4 != 0.0f && f2 != -1.0f && f3 != -1.0f && sFVector3 != null && sFVector32 != null) {
            gqz2.setGUID(sFGUID);
            gqz2.setPosition(sFVector3);
            gqz2.x(sFVector32);
            gqz2.cr(f2);
            gqz2.cs(f3);
            gqz2.ct(f4);
            gqz2.hY(n2);
            gqz2.hZ(n3);
            gqz2.setActive(bl2);
        } else {
            dkh.c(5, this.getClass().getName(), "#ERROR# Document values were not valid or parsed correctly!");
        }
        return gqz2;
    }

    private frs ct(Node node) {
        frs frs2 = null;
        NodeList nodeList = node.getChildNodes();
        Node node2 = null;
        String string = null;
        SFGUID sFGUID = null;
        for (int i2 = 0; i2 < nodeList.getLength(); ++i2) {
            node2 = nodeList.item(i2);
            if (node2.getNodeName().equals("LocalID")) {
                sFGUID = this.zp(jqv.dO(node2));
                continue;
            }
            if (node2.getNodeName().equals("Guid")) {
                sFGUID = this.ul(jqv.dO(node2));
                continue;
            }
            if (!node2.getNodeName().equals("DescriptionFilename")) continue;
            string = jqv.dJ(node2);
        }
        if (sFGUID != null && string != null) {
            frs2 = this.imc.hA(string);
            if (frs2 != null) {
                frs2.setGUID(sFGUID);
            }
        } else {
            dkh.c(4, this.getClass().getName(), "Could not create new SFLogicObject. A variable was null!");
            dkh.c(4, this.getClass().getName(), "Guid:" + sFGUID + ", DescFilename:" + string);
        }
        return frs2;
    }

    private gcu cu(Node node) {
        gcu gcu2 = null;
        NodeList nodeList = node.getChildNodes();
        Node node2 = null;
        String string = null;
        SFGUID sFGUID = null;
        for (int i2 = 0; i2 < nodeList.getLength(); ++i2) {
            node2 = nodeList.item(i2);
            if (node2.getNodeName().equals("LocalID")) {
                sFGUID = this.zp(jqv.dO(node2));
                continue;
            }
            if (node2.getNodeName().equals("Guid")) {
                sFGUID = this.ul(jqv.dO(node2));
                continue;
            }
            if (!node2.getNodeName().equals("DescriptionFilename")) continue;
            string = jqv.dJ(node2);
        }
        if (sFGUID != null && string != null) {
            gcu2 = new gcu(true);
            gcu2.setGUID(sFGUID);
        } else {
            dkh.c(4, this.getClass().getName(), "Could not create new SFPhysicalObject. A variable was null!");
        }
        return gcu2;
    }

    private gcu cv(Node node) {
        gcu gcu2;
        int n2 = jqv.dO(jqv.f("Guid", node));
        if (n2 <= 0) {
            dkh.c(4, "SFObjectNodeParser", "parseResourceNode() ObjectGUID is invalid. Unable to create new SFResource!");
            return null;
        }
        SFGUID sFGUID = this.ul(n2);
        Node node2 = jqv.i("SFResourceName", node);
        int n3 = keo.es(node2);
        if (n3 <= 0) {
            throw new fwd("Node 'SFResourceName' has invalid value for resource with GUID=" + sFGUID);
        }
        boolean bl2 = false;
        node2 = jqv.f("SFCreateWorldObject", node);
        if (node2 != null) {
            bl2 = jqv.dQ(node2);
        }
        if ((gcu2 = this.k(n3, sFGUID.getOSGUID(), sFGUID)) == null) {
            dkh.c(5, "SFObjectNodeParser", "parseResourceNode() Resource '" + hsj.bvJ().getName(n3) + "' could not be created.");
            return null;
        }
        try {
            Object object;
            node2 = jqv.f("SFExtraAbility", node);
            if (node2 != null) {
                object = this.hqc.boU().f(node2, true);
                gcu2.b((ilc)object);
            }
            if (bl2) {
                if (gcu2.baX() == null) {
                    dkh.c(5, "SFObjectNodeParser", "parseResourceNode() MeshObjectInfo is null for resource '" + gcu2.getResourceName() + "'");
                    return null;
                }
                if (gcu2.bu() == null) {
                    object = this.o(gcu2);
                    if (object == null) {
                        dkh.c(5, "SFObjectNodeParser", "parseResourceNode() Could not create meshobject for resource.");
                        return null;
                    }
                    gcu2.b((bdf)object);
                }
                if ((object = jqv.dS(node2 = jqv.i("Position", node))) == null) {
                    throw new fwd("Parsing of node 'Position' failed.");
                }
                node2 = jqv.f("Rotation", node);
                SFVector3 sFVector3 = jqv.dS(node2);
                if (sFVector3 == null) {
                    // empty if block
                }
                gcu2.baX().setPosition((SFVector3)object);
                if (sFVector3 != null) {
                    gcu2.baX().setRotation(new jei((SFVector3)object));
                }
                gcu2.baX().setPosition((SFVector3)object);
                if (gcu2.bu() != null) {
                    gcu2.bu().setPosition((SFVector3)object);
                    if (sFVector3 != null) {
                        gcu2.bu().setRotation(new jei((SFVector3)object));
                    }
                }
                return gcu2;
            }
        }
        catch (iyg iyg2) {
            throw new iyg("Parsing of resource '" + gcu2.getResourceName() + "' failed.", iyg2);
        }
        return gcu2;
    }

    public gcu k(int n2, SFGUID sFGUID, SFGUID sFGUID2) {
        String string = hsj.bvJ().getName(n2);
        gcu gcu2 = this.hqc.E(n2, true);
        if (gcu2 == null) {
            dkh.c(5, "SFObjectNodeParser", "createResource() Resource '" + string + "' could not be created.");
            return null;
        }
        this.hqc.a(gcu2, sFGUID, sFGUID2);
        return gcu2;
    }

    private bdf o(gcu gcu2) {
        if (gcu2 == null) {
            dkh.c(5, "SFObjectNodeParser", "createResourceMeshObject() Resource is null.");
            return null;
        }
        if (gcu2.baX() == null) {
            dkh.c(5, "SFObjectNodeParser", "createResourceMeshObject() Resource '" + gcu2.getResourceName() + "' has no meshobjectinfo.");
            return null;
        }
        SFMeshObjectConstants$MeshTypes sFMeshObjectConstants$MeshTypes = gcu2.baX().Jq();
        bdf bdf2 = null;
        if (gxq.b(sFMeshObjectConstants$MeshTypes)) {
            bdf2 = this.eBu.a(gcu2.baX().getFileName(), sFMeshObjectConstants$MeshTypes);
        } else {
            bdf2 = jqf.a(sFMeshObjectConstants$MeshTypes);
            bdf2.setFileName(gcu2.baX().getFileName());
        }
        if (hip.iep) {
            // empty if block
        }
        return bdf2;
    }

    private abg cw(Node node) {
        abg abg2 = null;
        NodeList nodeList = node.getChildNodes();
        Node node2 = null;
        SFGUID sFGUID = null;
        int n2 = 0;
        int n3 = 0;
        int n4 = 0;
        for (int i2 = 0; i2 < nodeList.getLength(); ++i2) {
            node2 = nodeList.item(i2);
            if (node2.getNodeName().equals("LocalID")) {
                sFGUID = this.zp(jqv.dO(node2));
                continue;
            }
            if (node2.getNodeName().equals("Guid")) {
                sFGUID = this.ul(jqv.dO(node2));
                continue;
            }
            if (node2.getNodeName().equals("SFRelationType")) {
                n2 = jqv.dO(node2);
                continue;
            }
            if (node2.getNodeName().equals("SFRelationStartPoint")) {
                n3 = jqv.dO(node2);
                continue;
            }
            if (!node2.getNodeName().equals("SFRelationEndPoint")) continue;
            n4 = jqv.dO(node2);
        }
        if (sFGUID != null && n3 != 0 && n4 != 0 && n2 != 0) {
            abg2 = new abg(this.zp(n3), this.zp(n4), n2);
            abg2.setGUID(sFGUID);
        } else {
            dkh.c(4, this.getClass().getName(), "Could not create new SFRelationBase. A variable was null!");
        }
        return abg2;
    }

    private ffz cx(Node node) {
        ffz ffz2 = null;
        NodeList nodeList = node.getChildNodes();
        Node node2 = null;
        String string = null;
        SFGUID sFGUID = null;
        SFVector3 sFVector3 = null;
        SFVector3 sFVector32 = null;
        float f2 = 1.0f;
        n n2 = null;
        float f3 = 0.0f;
        boolean bl2 = false;
        for (int i2 = 0; i2 < nodeList.getLength(); ++i2) {
            node2 = nodeList.item(i2);
            if (node2.getNodeName().equals("LocalID")) {
                sFGUID = this.zp(jqv.dO(node2));
                continue;
            }
            if (node2.getNodeName().equals("Guid")) {
                sFGUID = this.ul(jqv.dO(node2));
                continue;
            }
            if (node2.getNodeName().equals("Position")) {
                sFVector3 = jqv.dS(node2);
                continue;
            }
            if (node2.getNodeName().equals("Rotation")) {
                sFVector32 = jqv.dS(node2);
                sFVector32.modtoPI();
                continue;
            }
            if (node2.getNodeName().equals("Scale")) {
                f2 = jqv.dL(node2);
                continue;
            }
            if (node2.getNodeName().equals("DescriptionFilename")) {
                string = jqv.dJ(node2);
                continue;
            }
            if (node2.getNodeName().equals("CellSize")) {
                f3 = jqv.dL(node2);
                continue;
            }
            if (node2.getNodeName().equals("GridDimension")) {
                n2 = jqv.dT(node2);
                continue;
            }
            if (!node2.getNodeName().equals("ShowGridLines")) continue;
            bl2 = jqv.dQ(node2);
        }
        if (sFGUID != null && sFVector3 != null && sFVector32 != null) {
            ffz2 = new ffz();
            ffz2.setGUID(sFGUID);
            ffz2.setPosition(sFVector3);
            ffz2.x(sFVector32);
            ffz2.setScale(f2);
            ffz2.setObjectDescriptionFilename(string);
            ffz2.setShowGrid(bl2);
            ffz2.gf(f3);
            ffz2.d(n2);
        } else {
            dkh.c(4, this.getClass().getName(), "Could not create new SFObjectCollectionDesc. A variable was null!");
            dkh.c(0, this.getClass().getName(), "GUID[" + sFGUID + "], Pos[" + sFVector3 + "], Rot[" + sFVector32 + "]");
        }
        return ffz2;
    }

    private jqc cy(Node node) {
        return null;
    }

    private esw cz(Node node) {
        String string = jqv.dJ(jqv.f("DescriptionFilename", node));
        if (string == null) {
            return null;
        }
        SFGUID sFGUID = this.ul(jqv.dO(jqv.f("Guid", node)));
        if (hip.bqA()) {
            sFGUID = new SFGUID(7000, sFGUID.getObjectSpaceGUID(), sFGUID.getObjectGUID());
        }
        return gub.d(string, sFGUID);
    }

    private esw cA(Node node) {
        if (hip.iep) {
            cwp cwp2 = null;
            NodeList nodeList = node.getChildNodes();
            Node node2 = null;
            SFGUID sFGUID = null;
            SFVector3 sFVector3 = null;
            String string = null;
            for (int i2 = 0; i2 < nodeList.getLength(); ++i2) {
                node2 = nodeList.item(i2);
                if (node2.getNodeName().equals("LocalID")) {
                    sFGUID = this.zp(jqv.dO(node2));
                    continue;
                }
                if (node2.getNodeName().equals("Guid")) {
                    sFGUID = this.ul(jqv.dO(node2));
                    if (!hip.bqA()) continue;
                    sFGUID = bvd.i(sFGUID, 7000);
                    continue;
                }
                if (node2.getNodeName().equals("Position")) {
                    sFVector3 = jqv.dS(node2);
                    continue;
                }
                if (!node2.getNodeName().equals("DescriptionFilename")) continue;
                string = jqv.dJ(node2);
            }
            if (sFGUID != null && sFVector3 != null && string != null) {
                cwp2 = new cwp();
                cwp2.setGUID(sFGUID);
                cwp2.setPosition(sFVector3);
                cwp2.setRotation(new jei());
                cwp2.gf(string);
                eal eal2 = new auy().cN(string);
                if (eal2 != null) {
                    cwp2.en(eal2.getRadius());
                }
            }
            return cwp2;
        }
        eal eal3 = null;
        String string = jqv.dJ(jqv.f("DescriptionFilename", node));
        if (string != null && (eal3 = new auy().cN(string)) != null) {
            SFGUID sFGUID = this.ul(jqv.dO(jqv.f("Guid", node)));
            if (hip.bqA()) {
                sFGUID = new SFGUID(7000, sFGUID.getObjectSpaceGUID(), sFGUID.getObjectGUID());
            }
            eal3.setGUID(sFGUID);
            eal3.setPosition(jqv.dS(jqv.f("Position", node)));
        }
        return eal3;
    }

    private dcy cB(Node node) {
        dcy dcy2 = null;
        NodeList nodeList = node.getChildNodes();
        Node node2 = null;
        SFGUID sFGUID = null;
        SFVector3 sFVector3 = null;
        SFVector3 sFVector32 = null;
        String string = null;
        String string2 = null;
        for (int i2 = 0; i2 < nodeList.getLength(); ++i2) {
            node2 = nodeList.item(i2);
            if (node2.getNodeName().equals("LocalID")) {
                sFGUID = this.zp(jqv.dO(node2));
                continue;
            }
            if (node2.getNodeName().equals("Guid")) {
                sFGUID = this.ul(jqv.dO(node2));
                continue;
            }
            if (node2.getNodeName().equals("Position")) {
                sFVector3 = jqv.dS(node2);
                continue;
            }
            if (node2.getNodeName().equals("Rotation")) {
                sFVector32 = jqv.dS(node2);
                continue;
            }
            if (node2.getNodeName().equals("DescriptionFilename")) {
                string = jqv.dJ(node2);
                continue;
            }
            if (!node2.getNodeName().equals("SFName")) continue;
            string2 = jqv.dJ(node2);
        }
        if (sFGUID != null && sFVector3 != null && string != null && string2 != null) {
            dcy2 = new dcy();
            dcy2.setGUID(sFGUID);
            dcy2.setPosition(sFVector3);
            dcy2.setRotation(new jei(sFVector32));
            dcy2.setObjectDescriptionFilename(string);
            dcy2.setBindstoneName(string2);
        } else {
            dkh.c(5, this.getClass().getSimpleName(), "parseBindstoneRepresentationNode() : Error parsing BINDSTONE");
        }
        return dcy2;
    }

    private izh cC(Node node) {
        foe foe2 = null;
        NodeList nodeList = node.getChildNodes();
        Node node2 = null;
        SFGUID sFGUID = null;
        SFVector3 sFVector3 = null;
        SFVector3 sFVector32 = null;
        String string = null;
        for (int i2 = 0; i2 < nodeList.getLength(); ++i2) {
            node2 = nodeList.item(i2);
            if (node2.getNodeName().equals("LocalID")) {
                sFGUID = this.zp(jqv.dO(node2));
                continue;
            }
            if (node2.getNodeName().equals("Guid")) {
                sFGUID = this.ul(jqv.dO(node2));
                continue;
            }
            if (node2.getNodeName().equals("Position")) {
                sFVector3 = jqv.dS(node2);
                continue;
            }
            if (node2.getNodeName().equals("Rotation")) {
                sFVector32 = jqv.dS(node2);
                continue;
            }
            if (!node2.getNodeName().equals("DescriptionFilename")) continue;
            string = jqv.dJ(node2);
        }
        if (sFGUID != null && sFVector3 != null && string != null) {
            foe2 = new foe();
            foe2.setGUID(sFGUID);
            ((izh)foe2).setPosition(sFVector3);
            foe2.setRotation(new jei(sFVector32));
            foe2.setObjectDescriptionFilename(string);
        } else {
            dkh.c(5, this.getClass().getSimpleName(), "parseGuardTowerRepresentationNode() : Error parsing GuardTower");
        }
        return foe2;
    }

    private izh cD(Node node) {
        Object object;
        gjn gjn2 = null;
        NodeList nodeList = node.getChildNodes();
        SFGUID sFGUID = null;
        SFVector3 sFVector3 = null;
        SFVector3 sFVector32 = null;
        String string = null;
        String string2 = null;
        boolean bl2 = false;
        String string3 = null;
        ArrayList arrayList = kvs.cgy();
        for (int i2 = 0; i2 < nodeList.getLength(); ++i2) {
            Node node2 = nodeList.item(i2);
            if (node2.getNodeName().equals("LocalID")) {
                sFGUID = this.zp(jqv.dO(node2));
                continue;
            }
            if (node2.getNodeName().equals("Guid")) {
                sFGUID = this.ul(jqv.dO(node2));
                continue;
            }
            if (node2.getNodeName().equals("Position")) {
                sFVector3 = jqv.dS(node2);
                continue;
            }
            if (node2.getNodeName().equals("Rotation")) {
                sFVector32 = jqv.dS(node2);
                continue;
            }
            if (node2.getNodeName().equals("DescriptionFilename")) {
                string = jqv.dJ(node2);
                continue;
            }
            if (node2.getNodeName().equals("DisplayName")) {
                string2 = jqv.dJ(node2);
                continue;
            }
            if (node2.getNodeName().equals("KeyResource")) {
                string3 = jqv.dJ(node2);
                continue;
            }
            if (node2.getNodeName().equals("NeedsKey")) {
                bl2 = jqv.dQ(node2);
                continue;
            }
            if (!node2.getNodeName().equals("Targets")) continue;
            Object object2 = node2.getChildNodes();
            object = null;
            for (int i3 = 0; i3 < object2.getLength(); ++i3) {
                object = object2.item(i3);
                if (!object.getNodeName().equals("Target")) continue;
                arrayList.add(jqv.dS((Node)object));
            }
        }
        if (sFGUID != null && sFVector3 != null && string != null && string2 != null) {
            gjn2 = new gjn();
            gjn2.setGUID(sFGUID);
            gjn2.setPosition(sFVector3);
            gjn2.setRotation(new jei(sFVector32));
            gjn2.setObjectDescriptionFilename(string);
            gjn2.setDisplayName(string2);
            gjn2.fz(bl2);
            gjn2.kA(string3);
            ArrayList arrayList2 = kvs.cgy();
            for (Object object2 : arrayList) {
                object = new dzc();
                ((dzc)object).fK(sFGUID);
                ((dzc)object).setPosition((SFVector3)object2);
                ((dzc)object).setRotation(new jei());
                ((kof)object).setObjectDescriptionFilename("gizmos\\gizmo_spawnpoint_01.xml");
                arrayList2.add(object);
            }
            gjn2.aG(arrayList2);
        } else {
            dkh.c(5, this.getClass().getSimpleName(), "parsePortalRepresentationNode() : Error parsing GuardTower");
        }
        return gjn2;
    }

    private eal cE(Node node) {
        eal eal2 = null;
        String string = jqv.dJ(jqv.f("DescriptionFilename", node));
        if (string != null) {
            eal2 = new auy().cN(string);
        }
        return eal2;
    }

    private kzr cF(Node node) {
        NodeList nodeList = node.getChildNodes();
        kzr kzr2 = new kzr();
        for (int i2 = 0; i2 < nodeList.getLength(); ++i2) {
            Node node2 = nodeList.item(i2);
            if (node2.getNodeName().equals("LocalID")) {
                kzr2.setGUID(this.zp(jqv.dO(node2)));
                continue;
            }
            if (node2.getNodeName().equals("Guid")) {
                kzr2.setGUID(this.ul(jqv.dO(node2)));
                continue;
            }
            if (node2.getNodeName().equals("SFRoadControlPointList")) {
                NodeList nodeList2 = node2.getChildNodes();
                for (int i3 = 0; i3 < nodeList2.getLength(); ++i3) {
                    Node node3 = nodeList2.item(i3);
                    if (node3.getNodeName() != "SFRoadControlPointPos") continue;
                    SFVector3 sFVector3 = jqv.dS(node3);
                    kzr2.cje().add(sFVector3);
                }
                continue;
            }
            if (node2.getNodeName().equals("SFRoadName")) {
                kzr2.rj(jqv.dJ(node2));
                continue;
            }
            if (node2.getNodeName().equals("SFRoadTexture")) {
                kzr2.rf(jqv.dJ(node2));
                continue;
            }
            if (node2.getNodeName().equals("SFRoadSideTexture")) {
                kzr2.rg(jqv.dJ(node2));
                continue;
            }
            if (node2.getNodeName().equals("SFRoadStartTexture")) {
                kzr2.rh(jqv.dJ(node2));
                continue;
            }
            if (node2.getNodeName().equals("SFRoadEndTexture")) {
                kzr2.ri(jqv.dJ(node2));
                continue;
            }
            if (node2.getNodeName().equals("SFRoadStartWidth")) {
                kzr2.jN(jqv.dL(node2));
                continue;
            }
            if (node2.getNodeName().equals("SFRoadEndWidth")) {
                kzr2.jO(jqv.dL(node2));
                continue;
            }
            if (node2.getNodeName().equals("SFRoadCreateSides")) {
                kzr2.ou(jqv.dQ(node2));
                continue;
            }
            if (node2.getNodeName().equals("SFRoadCreateStart")) {
                kzr2.os(jqv.dQ(node2));
                continue;
            }
            if (!node2.getNodeName().equals("SFRoadCreateEnd")) continue;
            kzr2.ot(jqv.dQ(node2));
        }
        return kzr2;
    }

    private ibx cG(Node node) {
        Object object;
        NodeList nodeList = node.getChildNodes();
        SFGUID sFGUID = null;
        Object object2 = null;
        for (int i2 = 0; i2 < nodeList.getLength(); ++i2) {
            object = nodeList.item(i2);
            if (object.getNodeName().equals("LocalID")) {
                sFGUID = this.zp(jqv.dO((Node)object));
                continue;
            }
            if (object.getNodeName().equals("Guid")) {
                sFGUID = this.ul(jqv.dO((Node)object));
                continue;
            }
            if (!object.getNodeName().equals("SFLevelObjectSoundEmitter")) continue;
            object2 = object;
        }
        if (sFGUID == null || object2 == null) {
            dkh.c(5, this.getClass().getName(), "parseSoundEmitterRepresentationObject() : error parsing sound emitter representation object");
            return null;
        }
        ibx ibx2 = new ibx();
        object = ibx2.bAV();
        ((bia)object).E((Node)object2);
        ibx2.setGUID(sFGUID);
        ibx2.setPosition(((bia)object).getPosition());
        ibx2.setRotation(((bia)object).MX());
        return ibx2;
    }

    private jta cH(Node node) {
        NodeList nodeList = node.getChildNodes();
        SFGUID sFGUID = null;
        SFGlobalEvent sFGlobalEvent = null;
        String string = "";
        boolean bl2 = true;
        for (int i2 = 0; i2 < nodeList.getLength(); ++i2) {
            Node node2 = nodeList.item(i2);
            if (node2.getNodeName().equals("LocalID")) {
                sFGUID = this.zp(jqv.dO(node2));
                continue;
            }
            if (node2.getNodeName().equals("Guid")) {
                sFGUID = this.ul(jqv.dO(node2));
                continue;
            }
            if (node2.getNodeName().equals("Overide")) {
                bl2 = jqv.dQ(node2);
                continue;
            }
            if (node2.getNodeName().equals("SFGlobalEventTemplate")) {
                string = jqv.dJ(node2);
                continue;
            }
            if (!node2.getNodeName().equals("SFGlobalEventXStream")) continue;
            String string2 = node2.getTextContent();
            XStream xStream = itf.ms(false);
            sFGlobalEvent = (SFGlobalEvent)xStream.fromXML(string2);
        }
        if (sFGUID != null && sFGlobalEvent != null) {
            jta jta2 = new jta(sFGlobalEvent);
            jta2.setGUID(sFGUID);
            jta2.setPosition(sFGlobalEvent.getPosition());
            jta2.pP(string);
            jta2.nm(bl2);
            return jta2;
        }
        dkh.c(5, this.getClass().getName(), "parseGlobalEventRepresentationObject() : Failed to parse global event representation object");
        return null;
    }

    private kbh cI(Node node) {
        kbh kbh2 = null;
        NodeList nodeList = node.getChildNodes();
        Node node2 = null;
        SFGUID sFGUID = null;
        float f2 = 0.0f;
        float f3 = 0.0f;
        SFColorRGBA sFColorRGBA = null;
        SFColorRGBA sFColorRGBA2 = null;
        for (int i2 = 0; i2 < nodeList.getLength(); ++i2) {
            node2 = nodeList.item(i2);
            if (node2.getNodeName().equals("LocalID")) {
                sFGUID = this.zp(jqv.dO(node2));
                continue;
            }
            if (node2.getNodeName().equals("Guid")) {
                sFGUID = this.ul(jqv.dO(node2));
                continue;
            }
            if (node2.getNodeName().equals("CloudColor")) {
                sFColorRGBA = jqv.dW(node2);
                continue;
            }
            if (node2.getNodeName().equals("CloudCover")) {
                f2 = jqv.dL(node2);
                continue;
            }
            if (node2.getNodeName().equals("CloudThickness")) {
                f3 = jqv.dL(node2);
                continue;
            }
            if (!node2.getNodeName().equals("AtmosphericLight")) continue;
            sFColorRGBA2 = jqv.dW(node2);
        }
        sFGUID = bvd.cYS;
        if (sFGUID != null && sFColorRGBA != null && sFColorRGBA2 != null) {
            if (!ejd.b(SFEnvironmentObjectTypes.ENVIRONMENT_TYPE_ATMOSPHERE)) {
                kbh2 = new kbh();
                kbh2.setGUID(sFGUID);
                kbh2.f(sFColorRGBA);
                kbh2.bx(f2);
                kbh2.by(f3);
                kbh2.E(sFColorRGBA2);
            } else if (!hip.ier && this.JM != null) {
                cqk cqk2 = (cqk)this.JM.g(1795);
                cqk2.hD(sFGUID);
                cqk2.l(bvd.cUQ);
                int n2 = 60;
                cqk2.f(sFColorRGBA);
                cqk2.bx(f2);
                cqk2.by(f3);
                cqk2.E(sFColorRGBA2);
                cqk2.mf(n2);
                this.JM.a(cqk2);
            }
        } else {
            dkh.c(4, this.getClass().getName(), "Could not create new SFWorldEnvironmentGlobalAtmosphereObject. A variable was null!");
        }
        return kbh2;
    }

    private drw cJ(Node node) {
        drw drw2 = null;
        NodeList nodeList = node.getChildNodes();
        Node node2 = null;
        SFGUID sFGUID = null;
        SFVector3 sFVector3 = null;
        SFVector3 sFVector32 = null;
        float f2 = 0.0f;
        String[] stringArray = null;
        for (int i2 = 0; i2 < nodeList.getLength(); ++i2) {
            node2 = nodeList.item(i2);
            if (node2.getNodeName().equals("LocalID")) {
                sFGUID = this.zp(jqv.dO(node2));
                continue;
            }
            if (node2.getNodeName().equals("Guid")) {
                sFGUID = this.ul(jqv.dO(node2));
                continue;
            }
            if (node2.getNodeName().equals("HemisphereTranslation")) {
                sFVector3 = jqv.dS(node2);
                continue;
            }
            if (node2.getNodeName().equals("HemisphereRotation")) {
                sFVector32 = jqv.dS(node2);
                continue;
            }
            if (node2.getNodeName().equals("HemisphereScale")) {
                f2 = jqv.dL(node2);
                continue;
            }
            if (!node2.getNodeName().equals("HemisphereTextureList")) continue;
            List list = jqv.h("HemisphereTexture", node2);
            stringArray = new String[list.size()];
            int n2 = list.size();
            for (int i3 = 0; i3 < n2; ++i3) {
                stringArray[i3] = jqv.dJ((Node)list.get(i3));
            }
        }
        sFGUID = bvd.cYR;
        if (sFGUID != null && sFVector3 != null && sFVector32 != null && stringArray != null) {
            if (!ejd.b(SFEnvironmentObjectTypes.ENVIRONMENT_TYPE_HEMISPHERE)) {
                drw2 = new drw();
                drw2.setGUID(sFGUID);
                drw2.setRotation(sFVector32);
                drw2.s(sFVector3);
                drw2.setScale(f2);
                drw2.c(stringArray);
            } else if (!hip.ier && this.JM != null) {
                ear ear2 = (ear)this.JM.g(1796);
                ear2.hD(sFGUID);
                ear2.l(bvd.cUQ);
                int n3 = 28;
                ear2.pN(n3);
                ear2.setRotation(sFVector32);
                ear2.s(sFVector3);
                ear2.setScale(f2);
                ear2.c(stringArray);
            }
        } else {
            dkh.c(4, this.getClass().getName(), "Could not create new SFWorldEnvironmentGlobalHemisphereObject. A variable was null!");
        }
        return drw2;
    }

    private dpe cK(Node node) {
        dpe dpe2 = null;
        NodeList nodeList = node.getChildNodes();
        Node node2 = null;
        SFGUID sFGUID = null;
        float f2 = 0.0f;
        float f3 = 0.0f;
        float f4 = 0.0f;
        float f5 = 0.0f;
        SFVector3 sFVector3 = null;
        for (int i2 = 0; i2 < nodeList.getLength(); ++i2) {
            node2 = nodeList.item(i2);
            if (node2.getNodeName().equals("LocalID")) {
                sFGUID = this.zp(jqv.dO(node2));
                continue;
            }
            if (node2.getNodeName().equals("Guid")) {
                sFGUID = this.ul(jqv.dO(node2));
                continue;
            }
            if (node2.getNodeName().equals("WindDirection")) {
                sFVector3 = jqv.dS(node2);
                continue;
            }
            if (node2.getNodeName().equals("WindTurbidity")) {
                f2 = jqv.dL(node2);
                continue;
            }
            if (node2.getNodeName().equals("WindStrength")) {
                f3 = jqv.dL(node2);
                continue;
            }
            if (node2.getNodeName().equals("WindGustSpeed")) {
                f4 = jqv.dL(node2);
                continue;
            }
            if (!node2.getNodeName().equals("WindSpeed")) continue;
            f5 = jqv.dL(node2);
        }
        sFGUID = bvd.cYQ;
        if (sFGUID != null && sFVector3 != null) {
            if (!ejd.b(SFEnvironmentObjectTypes.ENVIRONMENT_TYPE_WIND)) {
                dpe2 = new dpe();
                dpe2.setGUID(sFGUID);
                dpe2.eZ(f4);
                dpe2.setSpeed(f5);
                dpe2.an(f3);
                dpe2.eY(f2);
                dpe2.Y(sFVector3);
            } else if (!hip.ier && this.JM != null) {
                hqp hqp2 = (hqp)this.JM.g(1798);
                hqp2.hD(sFGUID);
                hqp2.l(bvd.cUQ);
                int n2 = 62;
                hqp2.eZ(f4);
                hqp2.setSpeed(f5);
                hqp2.an(f3);
                hqp2.eY(f2);
                hqp2.Y(sFVector3);
                hqp2.oQ(n2);
                this.JM.a(hqp2);
            }
        } else {
            dkh.c(4, this.getClass().getName(), "Could not create new SFWorldEnvironmentGlobalWindObject. A variable was null!");
        }
        return dpe2;
    }

    private gbc cL(Node node) {
        gbc gbc2 = null;
        NodeList nodeList = node.getChildNodes();
        Node node2 = null;
        String string = null;
        SFGUID sFGUID = null;
        float f2 = 0.0f;
        float f3 = 0.0f;
        boolean bl2 = false;
        boolean bl3 = false;
        SFVector3 sFVector3 = null;
        SFVector3 sFVector32 = null;
        SFVector3 sFVector33 = null;
        SFVector3 sFVector34 = null;
        SFColorRGBA sFColorRGBA = null;
        SFVector3 sFVector35 = null;
        SFVector3 sFVector36 = null;
        for (int i2 = 0; i2 < nodeList.getLength(); ++i2) {
            node2 = nodeList.item(i2);
            if (node2.getNodeName().equals("LocalID")) {
                sFGUID = this.zp(jqv.dO(node2));
                continue;
            }
            if (node2.getNodeName().equals("Guid")) {
                sFGUID = this.ul(jqv.dO(node2));
                continue;
            }
            if (node2.getNodeName().equals("Active")) {
                bl2 = jqv.dQ(node2);
                continue;
            }
            if (node2.getNodeName().equals("Visible")) {
                bl3 = jqv.dQ(node2);
                continue;
            }
            if (node2.getNodeName().equals("Distance")) {
                sFVector3 = jqv.dS(node2);
                continue;
            }
            if (node2.getNodeName().equals("XMLFilename")) {
                string = jqv.dJ(node2);
                continue;
            }
            if (node2.getNodeName().equals("Rotation")) {
                sFVector32 = jqv.dS(node2);
                continue;
            }
            if (node2.getNodeName().equals("LocalRotation")) {
                sFVector33 = jqv.dS(node2);
                continue;
            }
            if (node2.getNodeName().equals("SelfLightingDirection")) {
                sFVector34 = jqv.dS(node2);
                continue;
            }
            if (node2.getNodeName().equals("LogicalDistance")) {
                f2 = jqv.dL(node2);
                continue;
            }
            if (node2.getNodeName().equals("Intensity")) {
                f3 = jqv.dL(node2);
                continue;
            }
            if (node2.getNodeName().equals("LightColor")) {
                sFColorRGBA = jqv.dW(node2);
                continue;
            }
            if (node2.getNodeName().equals("PlanetRotationRadiansPerSecond")) {
                sFVector35 = jqv.dS(node2);
                continue;
            }
            if (!node2.getNodeName().equals("PlanetLocalRotationRadiansPerSecond")) continue;
            sFVector36 = jqv.dS(node2);
        }
        SFEnvironmentObjectTypes sFEnvironmentObjectTypes = null;
        assert (string != null);
        if ((string = string.toLowerCase()).contains("sun.xml")) {
            sFEnvironmentObjectTypes = SFEnvironmentObjectTypes.ENVIRONMENT_TYPE_SUN;
            sFGUID = bvd.cYM;
        } else if (string.contains("blue_moon.xml")) {
            sFEnvironmentObjectTypes = SFEnvironmentObjectTypes.ENVIRONMENT_TYPE_MOON_BLUE;
            sFGUID = bvd.cYN;
        } else if (string.contains("red_moon.xml")) {
            sFEnvironmentObjectTypes = SFEnvironmentObjectTypes.ENVIRONMENT_TYPE_MOON_RED;
            sFGUID = bvd.cYO;
        } else if (string.contains("ghost_moon.xml")) {
            sFEnvironmentObjectTypes = SFEnvironmentObjectTypes.ENVIRONMENT_TYPE_MOON_GHOST;
            sFGUID = bvd.cYP;
        } else assert (false);
        if (sFGUID != null && sFVector3 != null && sFVector32 != null && sFVector33 != null && sFVector34 != null) {
            if (this.imd || !ejd.b(sFEnvironmentObjectTypes)) {
                gbc2 = new gbc(sFEnvironmentObjectTypes);
                gbc2.setGUID(sFGUID);
                gbc2.setObjectDescriptionFilename(string);
                gbc2.setXMLName(string);
                gbc2.bA(f3);
                gbc2.g(sFColorRGBA);
                gbc2.F(sFVector3);
                gbc2.H(sFVector33);
                gbc2.bz(f2);
                gbc2.G(sFVector32);
                gbc2.I(sFVector34);
                gbc2.setVisible(bl3);
                gbc2.jY(bl2);
                if (sFVector35 != null) {
                    gbc2.J(sFVector35);
                }
                if (sFVector36 != null) {
                    gbc2.K(sFVector36);
                }
            } else if (!hip.ier && this.JM != null) {
                ara ara2 = (ara)this.JM.g(1797);
                ara2.hD(sFGUID);
                ara2.l(bvd.cUQ);
                int n2 = 0;
                n2 = 2044;
                if (sFVector35 != null) {
                    ara2.J(sFVector35);
                    n2 |= 0x800;
                }
                if (sFVector36 != null) {
                    ara2.K(sFVector36);
                    n2 |= 0x1000;
                }
                ara2.bA(f3);
                ara2.g(sFColorRGBA);
                ara2.F(sFVector3);
                ara2.H(sFVector33);
                ara2.bz(f2);
                ara2.G(sFVector32);
                ara2.I(sFVector34);
                ara2.setVisible(bl3);
                ara2.setActive(bl2);
                ara2.eW(n2);
                this.JM.a(ara2);
            }
        } else {
            dkh.c(4, this.getClass().getName(), "Could not create new SFWorldEnvironmentGlobalPlanetObject. A variable was null!");
        }
        return gbc2;
    }

    private inn cM(Node node) {
        Object object;
        inn inn2 = null;
        NodeList nodeList = node.getChildNodes();
        Node node2 = null;
        SFGUID sFGUID = null;
        SFVector3 sFVector3 = null;
        jei jei2 = null;
        String string = null;
        for (int i2 = 0; i2 < nodeList.getLength(); ++i2) {
            node2 = nodeList.item(i2);
            if (node2.getNodeName().equals("LocalID")) {
                sFGUID = this.zp(jqv.dO(node2));
                continue;
            }
            if (node2.getNodeName().equals("Guid")) {
                sFGUID = this.ul(jqv.dO(node2));
                continue;
            }
            if (node2.getNodeName().equals("Position")) {
                sFVector3 = jqv.dS(node2);
                continue;
            }
            if (node2.getNodeName().equals("Rotation")) {
                object = jqv.dS(node2);
                jei2 = new jei((SFVector3)object);
                continue;
            }
            if (!node2.getNodeName().equals("DescriptionFilename")) continue;
            string = jqv.dJ(node2);
        }
        if (sFGUID != null && sFVector3 != null && jei2 != null && string != null) {
            fcf fcf2 = new fcf(this.cKV);
            inn2 = fcf2.iM(string);
            if (inn2 == null) {
                object = "InteractionParser returned Null Interaction!";
                dkh.c(5, this.getClass().getName(), "parseInteractionTemplateReferenceNode() : " + (String)object);
                return null;
            }
            inn2.setObjectDescriptionFilename(string);
            inn2.fM(string);
            inn2.ct(sFVector3);
            inn2.N(jei2);
            inn2.setGUID(sFGUID);
            return inn2;
        }
        dkh.c(4, "SFObjectNodeParser", "parseInteractionNode() Could not create new SFInteractionManagerServer. Neither LocalID or Guid was set.");
        return null;
    }

    private inn cN(Node node) {
        return this.d(node, false);
    }

    public inn d(Node node, boolean bl2) {
        inn inn2 = null;
        NodeList nodeList = node.getChildNodes();
        Node node2 = null;
        SFGUID sFGUID = null;
        SFVector3 sFVector3 = null;
        jei jei2 = null;
        int n2 = 0;
        float f2 = 0.1f;
        float f3 = 2.0f;
        ArrayList arrayList = kvs.cgy();
        ArrayList arrayList2 = kvs.cgy();
        ArrayList arrayList3 = kvs.cgy();
        String string = null;
        String string2 = null;
        String string3 = null;
        int n3 = nodeList.getLength();
        for (int i2 = 0; i2 < n3; ++i2) {
            Iterator iterator;
            Object object;
            node2 = nodeList.item(i2);
            if (node2.getNodeName().equals("LocalID")) {
                sFGUID = this.zp(jqv.dO(node2));
                continue;
            }
            if (node2.getNodeName().equals("Guid")) {
                sFGUID = this.ul(jqv.dO(node2));
                continue;
            }
            if (node2.getNodeName().equals("Position")) {
                sFVector3 = jqv.dS(node2);
                continue;
            }
            if (node2.getNodeName().equals("Rotation")) {
                jei2 = jqv.ea(node2);
                if (jei2 != null) continue;
                object = jqv.dS(node2);
                jei2 = new jei((SFVector3)object);
                continue;
            }
            if (node2.getNodeName().equals("InteractionType")) {
                n2 = jqv.dO(node2);
                continue;
            }
            if (node2.getNodeName().equals("InteractionName")) {
                string2 = jqv.dJ(node2);
                continue;
            }
            if (node2.getNodeName().equals("NPCTypeName")) {
                string3 = jqv.dJ(node2);
                continue;
            }
            if (node2.getNodeName().equals("InteractionResourceFile")) {
                string = jqv.dJ(node2);
                continue;
            }
            if (node2.getNodeName().equals("InteractionBuySellInventoryList")) {
                object = jqv.h("InteractionBuySellInventoryFile", node2);
                iterator = object.iterator();
                while (iterator.hasNext()) {
                    arrayList.add(jqv.dJ((Node)iterator.next()));
                }
                continue;
            }
            if (node2.getNodeName().equals("TrainingList")) {
                object = jqv.h("TrainingItem", node2);
                for (int i3 = 0; i3 < object.size(); ++i3) {
                    if (!((Node)object.get(i3)).getNodeName().equals("TrainingItem")) continue;
                    String string4 = jqv.dJ((Node)object.get(i3));
                    arrayList3.add(string4);
                }
                continue;
            }
            if (node2.getNodeName().equals("InteractionQuestList")) {
                object = jqv.h("InteractionQuestFile", node2);
                iterator = object.iterator();
                while (iterator.hasNext()) {
                    arrayList2.add(jqv.dJ((Node)iterator.next()));
                }
                continue;
            }
            if (node2.getNodeName().equals("InteractionBuyAdjustValue")) {
                f2 = jqv.dL(node2);
                continue;
            }
            if (!node2.getNodeName().equals("InteractionSellAdjustValue")) continue;
            f3 = jqv.dL(node2);
        }
        if (bl2 || sFGUID != null && sFVector3 != null && jei2 != null && string3 != null) {
            inn2 = new inn();
            inn2.qA(n2);
            inn2.fM(string2);
            inn2.nm(string2);
            inn2.ct(sFVector3);
            inn2.w(arrayList.toArray(new String[arrayList.size()]));
            inn2.x(arrayList2.toArray(new String[arrayList2.size()]));
            inn2.v(arrayList3.toArray(new String[arrayList3.size()]));
            inn2.N(jei2);
            inn2.oa(string);
            inn2.fE(f2);
            inn2.jy(f3);
            inn2.setGUID(sFGUID);
            inn2.tY(gsr.kN(string3));
            return inn2;
        }
        dkh.c(4, "SFObjectNodeParser", "parseInteractionNode() Could not create new SFInteractionManagerServer. Neither LocalID or Guid was set.");
        return null;
    }

    public esk cO(Node node) {
        esk esk2 = null;
        NodeList nodeList = node.getChildNodes();
        Node node2 = null;
        float f2 = 0.0f;
        SFColorRGBA sFColorRGBA = null;
        SFColorRGBA sFColorRGBA2 = null;
        SFColorRGBA sFColorRGBA3 = null;
        SFColorRGBA sFColorRGBA4 = null;
        SFColorRGBA sFColorRGBA5 = null;
        SFGUID sFGUID = null;
        for (int i2 = 0; i2 < nodeList.getLength(); ++i2) {
            node2 = nodeList.item(i2);
            if (node2.getNodeName().equals("LocalID")) {
                sFGUID = this.zp(jqv.dO(node2));
                continue;
            }
            if (node2.getNodeName().equals("Guid")) {
                sFGUID = this.ul(jqv.dO(node2));
                continue;
            }
            if (node2.getNodeName().equals("LerpFrequency")) {
                f2 = jqv.dL(node2);
                continue;
            }
            if (node2.getNodeName().equals("Color0")) {
                sFColorRGBA = jqv.dW(node2);
                continue;
            }
            if (node2.getNodeName().equals("Color1")) {
                sFColorRGBA2 = jqv.dW(node2);
                continue;
            }
            if (node2.getNodeName().equals("Color2")) {
                sFColorRGBA3 = jqv.dW(node2);
                continue;
            }
            if (node2.getNodeName().equals("LerpColorStart")) {
                sFColorRGBA4 = jqv.dW(node2);
                continue;
            }
            if (!node2.getNodeName().equals("LerpColorEnd")) continue;
            sFColorRGBA5 = jqv.dW(node2);
        }
        if (sFGUID != null && sFColorRGBA != null && sFColorRGBA2 != null && sFColorRGBA3 != null && sFColorRGBA4 != null && sFColorRGBA5 != null) {
            if (!ejd.b(SFEnvironmentObjectTypes.ENVIRONMENT_TYPE_LIGHT_MANAGER)) {
                esk2 = new esk();
                esk2.setGUID(sFGUID);
                esk2.v(sFColorRGBA);
                esk2.w(sFColorRGBA2);
                esk2.x(sFColorRGBA3);
                esk2.z(sFColorRGBA5);
                esk2.y(sFColorRGBA4);
                esk2.setLerpFrequency(f2);
            }
        } else {
            dkh.c(4, this.getClass().getName(), "Could not create new parseLightManagerSetupObjectNode. A variable was null!");
        }
        return esk2;
    }

    private lyr cP(Node node) {
        lyr lyr2 = null;
        NodeList nodeList = node.getChildNodes();
        Node node2 = null;
        SFVector3 sFVector3 = null;
        boolean bl2 = false;
        SFColorRGBA sFColorRGBA = null;
        float f2 = 0.0f;
        float f3 = 0.0f;
        String string = null;
        boolean bl3 = false;
        int n2 = 0;
        float f4 = 0.0f;
        SFGUID sFGUID = null;
        for (int i2 = 0; i2 < nodeList.getLength(); ++i2) {
            node2 = nodeList.item(i2);
            if (node2.getNodeName().equals("LocalID")) {
                sFGUID = this.zp(jqv.dO(node2));
                continue;
            }
            if (node2.getNodeName().equals("Guid")) {
                sFGUID = this.ul(jqv.dO(node2));
                continue;
            }
            if (node2.getNodeName().equals("InnerRadius")) {
                f2 = jqv.dL(node2);
                continue;
            }
            if (node2.getNodeName().equals("InnerIntensity")) {
                f3 = jqv.dL(node2);
                continue;
            }
            if (node2.getNodeName().equals("OuterRadius")) {
                f4 = jqv.dL(node2);
                continue;
            }
            if (node2.getNodeName().equals("InnerColor")) {
                sFColorRGBA = jqv.dW(node2);
                continue;
            }
            if (node2.getNodeName().equals("OuterOn")) {
                bl3 = jqv.dQ(node2);
                continue;
            }
            if (node2.getNodeName().equals("InnerOn")) {
                bl2 = jqv.dQ(node2);
                continue;
            }
            if (node2.getNodeName().equals("OuterColorNumber")) {
                n2 = jqv.dO(node2);
                continue;
            }
            if (node2.getNodeName().equals("InnerTexture")) {
                string = jqv.dJ(node2);
                continue;
            }
            if (!node2.getNodeName().equals("Position")) continue;
            sFVector3 = jqv.dS(node2);
        }
        if (sFGUID != null && sFVector3 != null) {
            lyr2 = new lyr();
            lyr2.setGUID(sFGUID);
            dkh.c(0, "spenefett.io.xml.objectdescparser.SFObjectNodeParser", "parseSphericalLightObjectNode() : Making New Object");
            lyr2.setInnerColor(sFColorRGBA);
            lyr2.setInnerIntensity(f3);
            lyr2.setInnerOn(bl2);
            lyr2.setInnerRadius(f2);
            lyr2.sn(string);
            lyr2.setOuterColorNumber(n2);
            lyr2.setOuterOn(bl3);
            lyr2.setOuterRadius(f4);
            lyr2.setPosition(sFVector3);
        } else {
            dkh.c(4, this.getClass().getName(), "Could not create new SFSphericalLightObject. A variable was null!");
        }
        return lyr2;
    }

    private fy cQ(Node node) {
        int n2;
        fy fy2 = null;
        NodeList nodeList = node.getChildNodes();
        Node node2 = null;
        String string = null;
        SFVector3 sFVector3 = null;
        SFVector3 sFVector32 = null;
        SFGUID sFGUID = null;
        for (n2 = 0; n2 < nodeList.getLength(); ++n2) {
            node2 = nodeList.item(n2);
            if (node2.getNodeName().equals("LocalID")) {
                sFGUID = this.zp(jqv.dO(node2));
                continue;
            }
            if (node2.getNodeName().equals("Guid")) {
                sFGUID = this.ul(jqv.dO(node2));
                continue;
            }
            if (node2.getNodeName().equals("SourcePosition")) {
                sFVector3 = jqv.dS(node2);
                continue;
            }
            if (node2.getNodeName().equals("TargetPosition")) {
                sFVector32 = jqv.dS(node2);
                continue;
            }
            if (!node2.getNodeName().equals("Name")) continue;
            string = jqv.dJ(node2);
        }
        n2 = lut.Q(string);
        if (n2 <= 0) {
            dkh.c(5, "SFObjectNodeParser", "parseSpecialEffectObjectNode() EffectName='" + string + "' is invalid for starterobject " + sFGUID);
            return null;
        }
        if (sFVector3 == null && sFVector32 == null || sFGUID == null) {
            dkh.c(5, this.getClass().getName(), "parseSpecialEffectObjectNode() : Source or Target position must defined!");
            return null;
        }
        fy2 = new fy();
        fy2.setPosition(sFVector32);
        fy2.setSourcePosition(sFVector3);
        fy2.setGUID(sFGUID);
        fy2.ab(n2);
        return fy2;
    }

    private kof cR(Node node) {
        fvx fvx2 = new fvx();
        NodeList nodeList = node.getChildNodes();
        Node node2 = null;
        SFGUID sFGUID = null;
        for (int i2 = 0; i2 < nodeList.getLength(); ++i2) {
            node2 = nodeList.item(i2);
            if (node2.getNodeName().equals("LocalID")) {
                sFGUID = this.zp(jqv.dO(node2));
                continue;
            }
            if (!node2.getNodeName().equals("Guid")) continue;
            sFGUID = this.ul(jqv.dO(node2));
        }
        assert (sFGUID != null);
        fvx2.setGUID(sFGUID);
        return fvx2;
    }

    private dwv cS(Node node) {
        dwv dwv2 = null;
        NodeList nodeList = node.getChildNodes();
        Node node2 = null;
        SFGUID sFGUID = null;
        String string = null;
        for (int i2 = 0; i2 < nodeList.getLength(); ++i2) {
            node2 = nodeList.item(i2);
            if (node2.getNodeName().equals("LocalID")) {
                sFGUID = this.zp(jqv.dO(node2));
                continue;
            }
            if (node2.getNodeName().equals("Guid")) {
                sFGUID = this.ul(jqv.dO(node2));
                continue;
            }
            if (!node2.getNodeName().equals("DescriptionFilename")) continue;
            string = jqv.dJ(node2);
        }
        if (sFGUID != null && string != null) {
            dwv2 = new dwv();
            dwv2.setGUID(sFGUID);
            dwv2.hE(string);
            String string2 = "xml/" + string;
            hfg hfg2 = this.bbq.aP(string2);
            if (hfg2.eIC == null) {
                return null;
            }
            dwv2.a(hfg2);
        } else {
            dkh.c(4, this.getClass().getName(), "Could not create new SFWorldEnvironmentGlobalWindObject. A variable was null!");
        }
        return dwv2;
    }

    private jrm cT(Node node) {
        jrm jrm2 = null;
        NodeList nodeList = node.getChildNodes();
        Node node2 = null;
        SFGUID sFGUID = null;
        SFVector3 sFVector3 = null;
        float f2 = 0.0f;
        for (int i2 = 0; i2 < nodeList.getLength(); ++i2) {
            node2 = nodeList.item(i2);
            if (node2.getNodeName().equals("LocalID")) {
                sFGUID = this.zp(jqv.dO(node2));
                continue;
            }
            if (node2.getNodeName().equals("Guid")) {
                sFGUID = this.ul(jqv.dO(node2));
                continue;
            }
            if (node2.getNodeName().equals("Position")) {
                sFVector3 = jqv.dS(node2);
                continue;
            }
            if (!node2.getNodeName().equals("SFRadius")) continue;
            f2 = jqv.dL(node2);
        }
        if (sFGUID != null && sFVector3 != null && f2 != 0.0f) {
            jrm2 = new jrm();
            jrm2.setGUID(sFGUID);
            jrm2.setPosition(sFVector3);
            jrm2.setRotation(new jei());
            jrm2.setRadius(f2);
        } else {
            dkh.c(4, this.getClass().getName(), "Could not create new SFSphereShapeRepresentationObject. A variable was null!");
        }
        return jrm2;
    }

    public void a(SFIOManager sFIOManager) {
        this.JM = sFIOManager;
    }

    public boolean bqY() {
        return this.imd;
    }

    public void li(boolean bl2) {
        this.imd = bl2;
    }
}

