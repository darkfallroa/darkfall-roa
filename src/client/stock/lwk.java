// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import com.thoughtworks.xstream.XStream;
import java.text.DecimalFormat;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.regex.Pattern;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import spenefett.gamelogic.framework.object.SFObject;
import spenefett.gamelogic.framework.object.ai.spawnpoint.SFAISpawntile;
import spenefett.gamelogic.framework.object.event.SFGlobalEvent;
import spenefett.gamelogic.framework.object.meshobject.client.SFAnimatedMeshObjectClient;
import spenefett.gamelogic.framework.object.specialeffect.SFSpecialEffectConstants;
import spenefett.gamelogic.framework.object.trigger.SFTriggerVolumeDefinition;
import spenefett.gamelogic.framework.object.worldobject.representation.SFSphereShapeRepresentationObject;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFGUID;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFVector3;

public class lwk
extends lrs {
    private final String biil = ".*g[0-9]{3}.xml$";

    private SFGUID azx(SFGUID sFGUID) {
        return ngb.sbn().dwy(sFGUID.getObjectSpaceGUID()).kbu();
    }

    public Element aaa(Document document, SFObject sFObject, boolean bl) {
        int n = sFObject.getObjectType();
        switch (n) {
            case 10: {
                return this.aaa(document, (dwd)sFObject, bl);
            }
            case 5: {
                return this.aaa(document, (duw)sFObject, bl);
            }
            case 13: {
                return this.aaa(document, (SFAnimatedMeshObjectClient)sFObject, bl);
            }
            case 3: {
                return this.aaa(document, (dpv)sFObject, bl);
            }
            case 8: {
                return this.aaa(document, (dwg)sFObject, bl);
            }
            case 33: {
                return this.aaa(document, (dvx)sFObject, bl);
            }
            case 9: {
                return this.aaa(document, (dwi)sFObject, bl);
            }
            case 37: {
                return this.aaa(document, (dyr)sFObject, bl);
            }
            case 28: {
                return this.aaa(document, (cgf)sFObject, bl);
            }
            case 35: {
                return this.aaa(document, (dvy)sFObject, bl);
            }
            case 36: {
                return this.aaa(document, (dwj)sFObject, bl);
            }
            case 47: {
                return this.aaa(document, (dwk)sFObject, bl);
            }
            case 29: 
            case 38: {
                return this.aaa(document, (bps)sFObject, bl);
            }
            case 50: {
                return this.aaa(document, (dvo)sFObject, bl);
            }
            case 51: {
                return this.aaa(document, (dvp)sFObject, bl);
            }
            case 58: {
                return this.aaa(document, (dvq)sFObject, bl);
            }
            case 59: {
                return this.aaa(document, (dvs)sFObject, bl);
            }
            case 46: {
                return this.aaa(document, (dww)sFObject, bl);
            }
            case 106: {
                return this.aaa(document, (SFSphereShapeRepresentationObject)sFObject, bl);
            }
            case 144: {
                return this.aaa(document, (dwu)sFObject, bl);
            }
            case 168: {
                return this.aaa(document, (rsb)sFObject, bl);
            }
        }
        nhv.aav(4, this.getClass().getName(), "Unknown Object Type [" + n + "]. With old GUID [" + String.valueOf(sFObject.getGUID()) + "] Not saving!");
        return null;
    }

    public Element aaa(Document document, duw duw2, boolean bl) {
        Object object;
        Element element = null;
        Element element2 = null;
        element = document.createElement("SFWorldMeshObject");
        if (bl) {
            element2 = this.aaa(document, duw2.getGUID(), "LocalID");
            element.appendChild(element2);
        } else {
            element2 = this.aaa(document, duw2.getGUID());
            element.appendChild(element2);
        }
        if (duw2.getResourceType() != 5) {
            element2 = this.aaa(document, duw2.getObjectType(), "ResourceType");
            element.appendChild(element2);
        }
        if (duw2.getResourceType() != 0) {
            object = SFGamelogicInfo.sby().dww(duw2.getResourceType());
            element2 = this.aaa(document, (String)object, "GLResourceType");
            element.appendChild(element2);
        }
        element2 = this.aaa(document, duw2.isVisible(), "Visible");
        element.appendChild(element2);
        element2 = this.aaa(document, duw2.getPosition(), "Position");
        element.appendChild(element2);
        object = duw2.cob();
        ((SFVector3)object).modtoPI();
        element2 = this.aaa(document, (SFVector3)object, "Rotation");
        element.appendChild(element2);
        element2 = this.aaa(document, duw2.getScale(), "Scale");
        element.appendChild(element2);
        element2 = this.aaa(document, duw2.getObjectDescriptionFilename(), "DescriptionFilename");
        element.appendChild(element2);
        element2 = this.aaa(document, duw2.jre(), "ShadowShader");
        element.appendChild(element2);
        dza dza2 = duw2.jrd();
        if (dza2 != null) {
            element2 = this.aaa(document, dza2, bl);
            element.appendChild(element2);
        }
        return element;
    }

    public Element aaa(Document document, SFAnimatedMeshObjectClient sFAnimatedMeshObjectClient, boolean bl) {
        Element element = null;
        Element element2 = null;
        element = document.createElement("SFWorldAnimatedMeshObject");
        if (bl) {
            element2 = this.aaa(document, sFAnimatedMeshObjectClient.getGUID(), "LocalID");
            element.appendChild(element2);
        } else {
            element2 = this.aaa(document, sFAnimatedMeshObjectClient.getGUID());
            element.appendChild(element2);
        }
        element2 = this.aaa(document, sFAnimatedMeshObjectClient.gav(), "Position");
        element.appendChild(element2);
        SFVector3 sFVector3 = sFAnimatedMeshObjectClient.gax().shq();
        sFVector3.modtoPI();
        element2 = this.aaa(document, sFVector3, "Rotation");
        element.appendChild(element2);
        element2 = this.aaa(document, sFAnimatedMeshObjectClient.gar(), "DescriptionFilename");
        element.appendChild(element2);
        return element;
    }

    public Element aaa(Document document, dpv dpv2, boolean bl) {
        Element element = null;
        Element element2 = null;
        element = document.createElement("SFCamera");
        if (bl) {
            element2 = this.aaa(document, dpv2.getGUID(), "LocalID");
            element.appendChild(element2);
        } else {
            element2 = this.aaa(document, dpv2.getGUID());
            element.appendChild(element2);
        }
        element2 = this.aaa(document, dpv2.getPosition(), "Position");
        element.appendChild(element2);
        SFVector3 sFVector3 = dpv2.cob();
        sFVector3.modtoPI();
        element2 = this.aaa(document, new SFVector3(0.0f, 0.0f, 0.0f), "Rotation");
        element.appendChild(element2);
        element2 = this.aaa(document, dpv2.jhf(), "NearPlane");
        element.appendChild(element2);
        element2 = this.aaa(document, dpv2.jhg(), "FarPlane");
        element.appendChild(element2);
        element2 = this.aaa(document, dpv2.jhj(), "FieldOfView");
        element.appendChild(element2);
        element2 = this.aaa(document, dpv2.jhh(), "ViewPortWidth");
        element.appendChild(element2);
        element2 = this.aaa(document, dpv2.jhi(), "ViewPortHeight");
        element.appendChild(element2);
        element2 = this.aaa(document, dpv2.isActive(), "Active");
        element.appendChild(element2);
        return element;
    }

    public Element aaa(Document document, dwd dwd2, boolean bl) {
        Element element = null;
        Element element2 = null;
        element = document.createElement("SFDirectionalLight");
        if (bl) {
            element2 = this.aaa(document, dwd2.getGUID(), "LocalID");
            element.appendChild(element2);
        } else {
            element2 = this.aaa(document, dwd2.getGUID());
            element.appendChild(element2);
        }
        element2 = this.aaa(document, dwd2.jho(), "Direction");
        element.appendChild(element2);
        element2 = this.aaa(document, dwd2.jwn(), "Ambient");
        element.appendChild(element2);
        element2 = this.aaa(document, dwd2.jwj(), "Diffuse");
        element.appendChild(element2);
        element2 = this.aaa(document, dwd2.jwk(), "Specular");
        element.appendChild(element2);
        return element;
    }

    public Element aaa(Document document, dwg dwg2, boolean bl) {
        Element element = null;
        Element element2 = null;
        element = document.createElement("SFPointLight");
        if (bl) {
            element2 = this.aaa(document, dwg2.getGUID(), "LocalID");
            element.appendChild(element2);
        } else {
            element2 = this.aaa(document, dwg2.getGUID());
            element.appendChild(element2);
        }
        element2 = this.aaa(document, dwg2.getPosition(), "Position");
        element.appendChild(element2);
        element2 = this.aaa(document, dwg2.jwn(), "Ambient");
        element.appendChild(element2);
        element2 = this.aaa(document, dwg2.jwj(), "Diffuse");
        element.appendChild(element2);
        element2 = this.aaa(document, dwg2.jwk(), "Specular");
        element.appendChild(element2);
        element2 = this.aaa(document, dwg2.jwo(), "Attenuation");
        element.appendChild(element2);
        element2 = this.aaa(document, dwg2.jwp(), "Falloff");
        element.appendChild(element2);
        element2 = this.aaa(document, dwg2.getRange(), "Range");
        element.appendChild(element2);
        return element;
    }

    public Element aaa(Document document, dwi dwi2, boolean bl) {
        Element element = null;
        Element element2 = null;
        element = document.createElement("SFSpotLight");
        if (bl) {
            element2 = this.aaa(document, dwi2.getGUID(), "LocalID");
            element.appendChild(element2);
        } else {
            element2 = this.aaa(document, dwi2.getGUID());
            element.appendChild(element2);
        }
        element2 = this.aaa(document, dwi2.getPosition(), "Position");
        element.appendChild(element2);
        element2 = this.aaa(document, dwi2.jwn(), "Ambient");
        element.appendChild(element2);
        element2 = this.aaa(document, dwi2.jwj(), "Diffuse");
        element.appendChild(element2);
        element2 = this.aaa(document, dwi2.jwk(), "Specular");
        element.appendChild(element2);
        element2 = this.aaa(document, dwi2.jwo(), "Attenuation");
        element.appendChild(element2);
        element2 = this.aaa(document, dwi2.jwp(), "Falloff");
        element.appendChild(element2);
        element2 = this.aaa(document, dwi2.getRange(), "Range");
        element.appendChild(element2);
        element2 = this.aaa(document, dwi2.jho(), "Direction");
        element.appendChild(element2);
        element2 = this.aaa(document, dwi2.jwr(), "Umbra");
        element.appendChild(element2);
        element2 = this.aaa(document, dwi2.jws(), "Penumbra");
        element.appendChild(element2);
        return element;
    }

    public Element aaa(Document document, dxg dxg2, boolean bl) {
        Element element = null;
        Element element2 = null;
        element = document.createElement("SFObjectSpace");
        element2 = this.aaa(document, dxg2.getObjectDescriptionFilename(), "DescriptionFilename");
        element.appendChild(element2);
        return element;
    }

    public Element aaa(Document document, dvx dvx2, boolean bl) {
        Element element = null;
        Element element2 = null;
        element = document.createElement("SFWorldGlobalLinearFogObject");
        if (bl) {
            element2 = this.aaa(document, dvx2.getGUID(), "LocalID");
            element.appendChild(element2);
        } else {
            element2 = this.aaa(document, dvx2.getGUID());
            element.appendChild(element2);
        }
        element2 = this.aaa(document, dvx2.jvi(), "FogColor");
        element.appendChild(element2);
        element2 = this.aaa(document, dvx2.jvl(), "Density");
        element.appendChild(element2);
        element2 = this.aaa(document, dvx2.jvj(), "FogStart");
        element.appendChild(element2);
        element2 = this.aaa(document, dvx2.jvk(), "FogEnd");
        element.appendChild(element2);
        element2 = this.aaa(document, dvx2.jvm(), "RangeBased");
        element.appendChild(element2);
        element2 = this.aaa(document, dvx2.jvn(), "VertexFog");
        element.appendChild(element2);
        element2 = this.aaa(document, dvx2.jvp(), "FogOn");
        element.appendChild(element2);
        element2 = this.aaa(document, dvx2.jvo(), "FogMethod");
        element.appendChild(element2);
        return element;
    }

    public Element aaa(Document document, dvy dvy2, boolean bl) {
        Element element = null;
        Element element2 = null;
        element = document.createElement("SFWorldGlobalRenderObject");
        if (bl) {
            element2 = this.aaa(document, dvy2.getGUID(), "LocalID");
            element.appendChild(element2);
        } else {
            element2 = this.aaa(document, dvy2.getGUID());
            element.appendChild(element2);
        }
        element2 = this.aaa(document, dvy2.getPosition(), "Position");
        element.appendChild(element2);
        element2 = this.aaa(document, dvy2.getRotation(), "Rotation");
        element.appendChild(element2);
        element2 = this.aaa(document, dvy2.jvr(), "RenderOrder");
        element.appendChild(element2);
        element2 = this.aaa(document, dvy2.getObjectDescriptionFilename(), "DescriptionFilename");
        element.appendChild(element2);
        return element;
    }

    public Element aaa(Document document, dyr dyr2, boolean bl) {
        nhv.aav(0, this.getClass().getName(), "Saving Relation :" + String.valueOf(dyr2));
        Element element = null;
        Element element2 = null;
        element = document.createElement("SFRelation");
        if (bl) {
            element2 = this.aaa(document, dyr2.getGUID(), "LocalID");
            element.appendChild(element2);
        } else {
            element2 = this.aaa(document, dyr2.getGUID());
            element.appendChild(element2);
        }
        element2 = this.aaa(document, dyr2.ccb(), "SFRelationStartPoint");
        element.appendChild(element2);
        element2 = this.aaa(document, dyr2.ccc(), "SFRelationEndPoint");
        element.appendChild(element2);
        element2 = this.aaa(document, dyr2.getRelationType(), "SFRelationType");
        element.appendChild(element2);
        return element;
    }

    public Element aaa(Document document, cgf cgf2, boolean bl) {
        Element element = null;
        if (!cgf2.getObjectDescriptionFilename().equals("n/a") && !cgf2.getObjectDescriptionFilename().equals("")) {
            nhv.aav(0, this.getClass().getName(), "Saving LogicObject :" + String.valueOf(cgf2));
            Element element2 = null;
            element = document.createElement("SFLogicObject");
            if (bl) {
                element2 = this.aaa(document, cgf2.getGUID(), "LocalID");
                element.appendChild(element2);
            } else {
                element2 = this.aaa(document, cgf2.getGUID());
                element.appendChild(element2);
            }
            element2 = this.aaa(document, cgf2.getObjectDescriptionFilename(), "DescriptionFilename");
            element.appendChild(element2);
        }
        return element;
    }

    public Element aaa(Document document, dwj dwj2, boolean bl) {
        Element element = null;
        Element element2 = null;
        element = document.createElement("SFWorldParticleSystemObject");
        if (bl) {
            element2 = this.aaa(document, dwj2.getGUID(), "LocalID");
            element.appendChild(element2);
        } else {
            element2 = this.aaa(document, dwj2.getGUID());
            element.appendChild(element2);
        }
        element2 = this.aaa(document, dwj2.getPosition(), "Position");
        element.appendChild(element2);
        element2 = this.aaa(document, dwj2.jwt(), "Gravity");
        element.appendChild(element2);
        element2 = this.aaa(document, dwj2.jwu(), "StartVelocity");
        element.appendChild(element2);
        element2 = this.aaa(document, dwj2.jwv(), "EmitColor");
        element.appendChild(element2);
        element2 = this.aaa(document, dwj2.jww(), "FadeColor");
        element.appendChild(element2);
        element2 = this.aaa(document, dwj2.jwx(), "PointSize");
        element.appendChild(element2);
        element2 = this.aaa(document, dwj2.jwy(), "MaxSize");
        element.appendChild(element2);
        element2 = this.aaa(document, dwj2.jwz(), "MinSize");
        element.appendChild(element2);
        element2 = this.aaa(document, dwj2.jxa(), "ScaleA");
        element.appendChild(element2);
        element2 = this.aaa(document, dwj2.jxb(), "ScaleB");
        element.appendChild(element2);
        element2 = this.aaa(document, dwj2.jxc(), "ScaleC");
        element.appendChild(element2);
        element2 = this.aaa(document, dwj2.jxd(), "FadeTime");
        element.appendChild(element2);
        element2 = this.aaa(document, dwj2.isConstantSize(), "ConstantSize");
        element.appendChild(element2);
        element2 = this.aaa(document, dwj2.jxe(), "NumberOfEmittingParticles");
        element.appendChild(element2);
        element2 = this.aaa(document, dwj2.jxf(), "MaxNumverOfParticlesInAction");
        element.appendChild(element2);
        element2 = this.aaa(document, dwj2.getTextureName(), "TextureName");
        element.appendChild(element2);
        element2 = this.aaa(document, dwj2.jxg(), "AlphaBlendOnly");
        element.appendChild(element2);
        element2 = this.aaa(document, dwj2.jxh(), "AngleStart1");
        element.appendChild(element2);
        element2 = this.aaa(document, dwj2.jxi(), "AngleStart2");
        element.appendChild(element2);
        return element;
    }

    public Element aaa(Document document, dwk dwk2, boolean bl) {
        Element element = null;
        Element element2 = null;
        element = document.createElement("SFWorldTri1ParticleSystemObject");
        if (bl) {
            element2 = this.aaa(document, dwk2.getGUID(), "LocalID");
            element.appendChild(element2);
        } else {
            element2 = this.aaa(document, dwk2.getGUID());
            element.appendChild(element2);
        }
        element2 = this.aaa(document, dwk2.getPosition(), "Position");
        element.appendChild(element2);
        element2 = this.aaa(document, dwk2.getTextureName(), "TextureName");
        element.appendChild(element2);
        element2 = this.aaa(document, dwk2.jxj(), "LifeTime");
        element.appendChild(element2);
        element2 = this.aaa(document, dwk2.jxk(), "LaunchSpeed");
        element.appendChild(element2);
        element2 = this.aaa(document, dwk2.jxl(), "LaunchAcceleration");
        element.appendChild(element2);
        element2 = this.aaa(document, dwk2.jxm(), "StartScale");
        element.appendChild(element2);
        element2 = this.aaa(document, dwk2.jxn(), "EndScale");
        element.appendChild(element2);
        element2 = this.aaa(document, dwk2.jxo(), "StartRotation");
        element.appendChild(element2);
        element2 = this.aaa(document, dwk2.jxp(), "EndRotation");
        element.appendChild(element2);
        element2 = this.aaa(document, dwk2.jxq(), "WindHeading");
        element.appendChild(element2);
        element2 = this.aaa(document, dwk2.jxr(), "WindPitch");
        element.appendChild(element2);
        element2 = this.aaa(document, dwk2.jxs(), "WindScale");
        element.appendChild(element2);
        element2 = this.aaa(document, dwk2.jxt(), "WindStartEffect");
        element.appendChild(element2);
        element2 = this.aaa(document, dwk2.jxu(), "WindEndEffect");
        element.appendChild(element2);
        element2 = this.aaa(document, dwk2.jxv(), "GravityHeading");
        element.appendChild(element2);
        element2 = this.aaa(document, dwk2.jxw(), "GravityPitch");
        element.appendChild(element2);
        element2 = this.aaa(document, dwk2.jxx(), "GravityScale");
        element.appendChild(element2);
        element2 = this.aaa(document, dwk2.jxy(), "GravityAcceleration");
        element.appendChild(element2);
        element2 = this.aaa(document, dwk2.jxz(), "MagnetHeading");
        element.appendChild(element2);
        element2 = this.aaa(document, dwk2.jya(), "MagnetPitch");
        element.appendChild(element2);
        element2 = this.aaa(document, dwk2.jyb(), "MagnetDistance");
        element.appendChild(element2);
        element2 = this.aaa(document, dwk2.jyc(), "MagnetStrength");
        element.appendChild(element2);
        element2 = this.aaa(document, dwk2.jyd(), "MagnetStartEffect");
        element.appendChild(element2);
        element2 = this.aaa(document, dwk2.jye(), "MagnetEndEffect");
        element.appendChild(element2);
        element2 = this.aaa(document, dwk2.getStartColor(), "StartColor");
        element.appendChild(element2);
        element2 = this.aaa(document, dwk2.getEndColor(), "EndColor");
        element.appendChild(element2);
        element2 = this.aaa(document, dwk2.getNumParticles(), "NumberOfParticles");
        element.appendChild(element2);
        element2 = this.aaa(document, dwk2.jhn(), "Origin");
        element.appendChild(element2);
        return element;
    }

    public Element aaa(Document document, dza dza2, boolean bl) {
        nhv.aav(0, this.getClass().getName(), "Creationg SFShaderList Node :" + String.valueOf(dza2));
        Element element = null;
        Element element2 = null;
        Element element3 = null;
        element = document.createElement("ShaderList");
        dyz[] dyzArray = dza2.kfd();
        dyz dyz2 = null;
        for (int i = 0; i < dyzArray.length; ++i) {
            dyz2 = dyzArray[i];
            element3 = document.createElement("Shader");
            element.appendChild(element3);
            element2 = this.aaa(document, dyz2.gtz(), "ShaderName");
            element3.appendChild(element2);
            element2 = this.aaa(document, dyz2.grl(), "ShaderSubsetNumber");
            element3.appendChild(element2);
        }
        return element;
    }

    public Element aaa(Document document, bps bps2, boolean bl) {
        nhv.aav(0, this.getClass().getName(), "Creating SFObjectCollectionTempate Node :" + String.valueOf(bps2));
        Element element = null;
        Element element2 = null;
        element = document.createElement("SFObjectCollection");
        if (bl) {
            element2 = this.aaa(document, bps2.getGUID(), "LocalID");
            element.appendChild(element2);
        } else {
            element2 = this.aaa(document, bps2.getGUID());
            element.appendChild(element2);
        }
        element2 = this.aaa(document, bps2.getPosition(), "Position");
        element.appendChild(element2);
        SFVector3 sFVector3 = bps2.cob();
        sFVector3.modtoPI();
        element2 = this.aaa(document, bps2.cob(), "Rotation");
        element.appendChild(element2);
        element2 = this.aaa(document, bps2.getScale(), "Scale");
        element.appendChild(element2);
        element2 = this.aaa(document, bps2.esl(), "DescriptionFilename");
        element.appendChild(element2);
        return element;
    }

    public Element aaa(Document document, dwx dwx2, boolean bl) {
        nhv.aav(0, this.getClass().getName(), "Creating SFInteractionTemplateReferance Node :" + String.valueOf(dwx2));
        Element element = null;
        Element element2 = null;
        element = document.createElement("SFInteractionTemplateReferance");
        if (bl) {
            element2 = this.aaa(document, dwx2.getGUID(), "LocalID");
            element.appendChild(element2);
        } else {
            element2 = this.aaa(document, dwx2.getGUID());
            element.appendChild(element2);
        }
        element2 = this.aaa(document, dwx2.gav(), "Position");
        element.appendChild(element2);
        SFVector3 sFVector3 = dwx2.gax().shq();
        sFVector3.modtoPI();
        element2 = this.aaa(document, dwx2.gax().shq(), "Rotation");
        element.appendChild(element2);
        element2 = this.aaa(document, dwx2.fjx(), "DescriptionFilename");
        element.appendChild(element2);
        return element;
    }

    public Element aaa(Document document, bpv bpv2, boolean bl) {
        Object object;
        nhv.aav(0, this.getClass().getName(), "Creating SFObjectModuleCollection Node :" + String.valueOf(bpv2));
        Element element = null;
        Element element2 = null;
        ngd ngd2 = bpv2.eta();
        Map map2 = bpv2.esn();
        element = document.createElement("SFObjectModuleCollectionDescription");
        element2 = this.aaa(document, bpv2.esk(), "SFObjectCollectionType");
        element.appendChild(element2);
        if (!bl) {
            element2 = this.aaa(document, bpv2.getGUID(), "Guid");
            element.appendChild(element2);
            element2 = this.aaa(document, bpv2.getPosition(), "Position");
            element.appendChild(element2);
            object = bpv2.cob();
            ((SFVector3)object).modtoPI();
            element2 = this.aaa(document, bpv2.cob(), "Rotation");
            element.appendChild(element2);
        }
        element2 = this.aaa(document, bpv2.esx(), "GridDimension");
        element.appendChild(element2);
        element2 = this.aaa(document, bpv2.esz(), "CellSize");
        element.appendChild(element2);
        object = document.createElement("CellList");
        element.appendChild((Node)object);
        Iterator iterator = map2.values().iterator();
        ngl ngl2 = null;
        Element element3 = null;
        nhv.aav(0, this.getClass().getName(), "NrOfObjects in Module:" + map2.size());
        while (iterator.hasNext()) {
            Object v = iterator.next();
            if (v instanceof SFObject) {
                element3 = document.createElement("SFWorldModuleObject");
                object.appendChild(element3);
                ngl2 = ngd2.bne(((SFObject)v).getGUID());
                if (ngl2 == null) {
                    nhv.aav(5, "spenefett.io.xml.objectdescwriter.SFXMLObjectNodeFactory", "createObjectModuleCollectionNode() : CellPosition is null for object " + String.valueOf(((SFObject)v).getGUID()) + " in Collection " + String.valueOf(bpv2.getGUID()) + ", DescFilename [" + bpv2.esl() + "]");
                    continue;
                }
                element3.appendChild(this.aaa(document, ngl2, "CellPosition"));
                element2 = this.aaa(document, (SFObject)v, bl);
                if (element2 != null) {
                    element3.appendChild(element2);
                    continue;
                }
                nhv.aav(5, this.getClass().getName(), "Element is null!");
                continue;
            }
            nhv.aav(5, this.getClass().getName(), "Not SFObject. ObjectType is:" + v.getClass().getName());
        }
        return element;
    }

    public Element aab(Document document, bps bps2, boolean bl) {
        Object object;
        nhv.aav(0, this.getClass().getName(), "----------Creating SFObjectCollection Node :" + String.valueOf(bps2));
        Element element = null;
        Element element2 = null;
        Map map2 = bps2.esn();
        element = document.createElement("SFObjectCollectionDescription");
        element2 = this.aaa(document, bps2.esk(), "SFObjectCollectionType");
        element.appendChild(element2);
        if (!bl) {
            element2 = this.aaa(document, bps2.getGUID(), "Guid");
            element.appendChild(element2);
            element2 = this.aaa(document, bps2.getPosition(), "Position");
            element.appendChild(element2);
            object = bps2.cob();
            ((SFVector3)object).modtoPI();
            element2 = this.aaa(document, bps2.cob(), "Rotation");
            element.appendChild(element2);
        }
        object = map2.values().iterator();
        bbj bbj2 = null;
        SFVector3 sFVector3 = null;
        while (object.hasNext()) {
            Object v = object.next();
            if (v instanceof SFObject) {
                if (v instanceof bbj) {
                    bbj2 = (bbj)v;
                    sFVector3 = bbj2.getPosition();
                    sFVector3.subtract(bps2.getPosition());
                    bbj2.setPosition(sFVector3);
                }
                if ((element2 = this.aaa(document, (SFObject)v, bl)) != null) {
                    element.appendChild(element2);
                    continue;
                }
                nhv.aav(5, this.getClass().getName(), "Element is null!");
                continue;
            }
            nhv.aav(5, this.getClass().getName(), "Not SFObject. ObjectType is:" + v.getClass().getName());
        }
        return element;
    }

    public Element aaa(Document document, dwv dwv2, boolean bl) {
        Element element = null;
        Element element2 = null;
        element = document.createElement("SpawnPointTemplateReference");
        if (bl) {
            element2 = this.aaa(document, dwv2.getGUID(), "LocalID");
            element.appendChild(element2);
        } else {
            element2 = this.aaa(document, dwv2.getGUID());
            element.appendChild(element2);
        }
        element2 = this.aaa(document, dwv2.jzk(), "DescriptionFilename");
        element.appendChild(element2);
        element2 = this.aaa(document, dwv2.getPosition(), "Position");
        element.appendChild(element2);
        return element;
    }

    public Element aaa(Document document, SFSphereShapeRepresentationObject sFSphereShapeRepresentationObject, boolean bl) {
        nhv.aav(0, this.getClass().getName(), "Creating SFSpawnPointTempateReference Node :" + String.valueOf(sFSphereShapeRepresentationObject));
        Element element = null;
        Element element2 = null;
        element = document.createElement("SphereShape");
        if (bl) {
            element2 = this.aaa(document, sFSphereShapeRepresentationObject.getGUID(), "LocalID");
            element.appendChild(element2);
        } else {
            element2 = this.aaa(document, sFSphereShapeRepresentationObject.getGUID());
            element.appendChild(element2);
        }
        element2 = this.aaa(document, sFSphereShapeRepresentationObject.getRadius(), "SFRadius");
        element.appendChild(element2);
        element2 = this.aaa(document, sFSphereShapeRepresentationObject.getPosition(), "Position");
        element.appendChild(element2);
        return element;
    }

    public Element aaa(Document document, dvs dvs2, boolean bl) {
        nhv.aav(0, this.getClass().getName(), "Creating SFWorldEnvironmentGlobalWindObject Node :" + String.valueOf(dvs2));
        Element element = null;
        Element element2 = null;
        element = document.createElement("SFWind");
        if (bl) {
            element2 = this.aaa(document, dvs2.getGUID(), "LocalID");
            element.appendChild(element2);
        } else {
            element2 = this.aaa(document, dvs2.getGUID());
            element.appendChild(element2);
        }
        element2 = this.aaa(document, dvs2.jho(), "WindDirection");
        element.appendChild(element2);
        element2 = this.aaa(document, dvs2.juu(), "WindGustSpeed");
        element.appendChild(element2);
        element2 = this.aaa(document, dvs2.getSpeed(), "WindSpeed");
        element.appendChild(element2);
        element2 = this.aaa(document, dvs2.jff(), "WindStrength");
        element.appendChild(element2);
        element2 = this.aaa(document, dvs2.jut(), "WindTurbidity");
        element.appendChild(element2);
        return element;
    }

    public Element aaa(Document document, dvo dvo2, boolean bl) {
        nhv.aav(0, this.getClass().getName(), "Creating SFWorldEnvironmentGlobalAtmosphereObject Node :" + String.valueOf(dvo2));
        Element element = null;
        Element element2 = null;
        element = document.createElement("SFAtmosphere");
        if (bl) {
            element2 = this.aaa(document, dvo2.getGUID(), "LocalID");
            element.appendChild(element2);
        } else {
            element2 = this.aaa(document, dvo2.getGUID());
            element.appendChild(element2);
        }
        element2 = this.aaa(document, dvo2.jtx(), "CloudColor");
        element.appendChild(element2);
        element2 = this.aaa(document, dvo2.jtv(), "CloudCover");
        element.appendChild(element2);
        element2 = this.aaa(document, dvo2.jtw(), "CloudThickness");
        element.appendChild(element2);
        element2 = this.aaa(document, dvo2.jty(), "AtmosphericLight");
        element.appendChild(element2);
        return element;
    }

    public Element aaa(Document document, dvp dvp2, boolean bl) {
        nhv.aav(0, this.getClass().getName(), "Creating SFWorldEnvironmentGlobalHemisphereObject Node :" + String.valueOf(dvp2));
        Element element = null;
        Element element2 = null;
        Element element3 = null;
        element = document.createElement("SFHemisphere");
        if (bl) {
            element2 = this.aaa(document, dvp2.getGUID(), "LocalID");
            element.appendChild(element2);
        } else {
            element2 = this.aaa(document, dvp2.getGUID());
            element.appendChild(element2);
        }
        element2 = this.aaa(document, dvp2.amy(), "HemisphereTranslation");
        element.appendChild(element2);
        element2 = this.aaa(document, dvp2.getRotation(), "HemisphereRotation");
        element.appendChild(element2);
        element2 = this.aaa(document, dvp2.getScale(), "HemisphereScale");
        element.appendChild(element2);
        String[] stringArray = dvp2.jua();
        if (stringArray != null && stringArray.length != 0) {
            element2 = document.createElement("HemisphereTextureList");
            for (int i = 0; i < stringArray.length; ++i) {
                if (stringArray[i] == null) continue;
                element3 = this.aaa(document, stringArray[i], "HemisphereTexture");
                element2.appendChild(element3);
            }
            element.appendChild(element2);
        }
        return element;
    }

    public Element aaa(Document document, dvq dvq2, boolean bl) {
        nhv.aav(0, this.getClass().getName(), "Creating SFWorldEnvironmentGlobalPlanetObject Node :" + String.valueOf(dvq2));
        Element element = null;
        Element element2 = null;
        element = document.createElement("SFPlanet");
        if (bl) {
            element2 = this.aaa(document, dvq2.getGUID(), "LocalID");
            element.appendChild(element2);
        } else {
            element2 = this.aaa(document, dvq2.getGUID());
            element.appendChild(element2);
        }
        element2 = this.aaa(document, dvq2.jul(), "LightColor");
        element.appendChild(element2);
        element2 = this.aaa(document, dvq2.juk(), "LogicalDistance");
        element.appendChild(element2);
        element2 = this.aaa(document, dvq2.jum(), "Intensity");
        element.appendChild(element2);
        element2 = this.aaa(document, dvq2.jub(), "Distance");
        element.appendChild(element2);
        element2 = this.aaa(document, dvq2.juh(), "Rotation");
        element.appendChild(element2);
        element2 = this.aaa(document, dvq2.jui(), "LocalRotation");
        element.appendChild(element2);
        element2 = this.aaa(document, dvq2.isVisible(), "Visible");
        element.appendChild(element2);
        element2 = this.aaa(document, dvq2.jun(), "Active");
        element.appendChild(element2);
        element2 = this.aaa(document, dvq2.juj(), "SelfLightingDirection");
        element.appendChild(element2);
        element2 = this.aaa(document, dvq2.getXMLName(), "XMLFilename");
        element.appendChild(element2);
        element2 = this.aaa(document, dvq2.juo(), "PlanetLocalRotationRadiansPerSecond");
        element.appendChild(element2);
        element2 = this.aaa(document, dvq2.jug(), "PlanetRotationRadiansPerSecond");
        element.appendChild(element2);
        return element;
    }

    public Element aaa(Document document, nno nno2, boolean bl) {
        nhv.aav(0, this.getClass().getName(), "Creating SFAnimationTransitionSet Node :" + String.valueOf(nno2));
        Element element = null;
        Element element2 = null;
        Element element3 = null;
        Object var7_7 = null;
        element = document.createElement("SFAnimationTransitionSet");
        element2 = this.aaa(document, nno2.getName(), "Name");
        element.appendChild(element2);
        element2 = document.createElement("TransitionList");
        element.appendChild(element2);
        List list = nno2.spy();
        for (int i = 0; i < list.size(); ++i) {
            element3 = this.aaa(document, (nnn)list.get(i));
            element2.appendChild(element3);
        }
        return element;
    }

    private Element aaa(Document document, nnn nnn2) {
        Element element = null;
        Element element2 = null;
        element = document.createElement("Transition");
        element2 = this.aaa(document, nnn2.spm(), "TransitionFromSetID");
        element.appendChild(element2);
        element2 = this.aaa(document, nnn2.spn(), "TransitionToSetID");
        element.appendChild(element2);
        element2 = this.aaa(document, nnn2.getName(), "TransitionName");
        element.appendChild(element2);
        element2 = this.aaa(document, nnn2.spo(), "TransitionUseAsReverse");
        element.appendChild(element2);
        element2 = this.aab(document, nnn2);
        element.appendChild(element2);
        return element;
    }

    private Element aab(Document document, nnn nnn2) {
        Element element = null;
        Element element2 = null;
        element = document.createElement("TransitionData");
        element2 = this.aaa(document, nnn2.spu(), "TransitionType");
        element.appendChild(element2);
        element2 = this.aaa(document, nnn2.spp(), "AnimationStartPoint");
        element.appendChild(element2);
        element2 = this.aaa(document, nnn2.sps(), "TransitionDelayTime");
        element.appendChild(element2);
        element2 = this.aaa(document, nnn2.spt(), "TransitionDuration");
        element.appendChild(element2);
        element2 = this.aaa(document, nnn2.spv(), "TransitionUsePositionMultiplier");
        element.appendChild(element2);
        element2 = this.aaa(document, nnn2.spw(), "TransitionUseSpeedMultiplier");
        element.appendChild(element2);
        element2 = this.aaa(document, nnn2.spq(), "TransitionPositionMultiplier");
        element.appendChild(element2);
        element2 = this.aaa(document, nnn2.spr(), "TransitionSpeedMultiplier");
        element.appendChild(element2);
        return element;
    }

    public Element aaa(Document document, dwe dwe2, boolean bl) {
        Element element = null;
        Element element2 = null;
        element = document.createElement("SFLightManagerSetup");
        if (bl) {
            element2 = this.aaa(document, dwe2.getGUID(), "LocalID");
            element.appendChild(element2);
        } else {
            element2 = this.aaa(document, dwe2.getGUID());
            element.appendChild(element2);
        }
        element2 = this.aaa(document, dwe2.jvz(), "Color0");
        element.appendChild(element2);
        element2 = this.aaa(document, dwe2.jwa(), "Color1");
        element.appendChild(element2);
        element2 = this.aaa(document, dwe2.jwb(), "Color2");
        element.appendChild(element2);
        element2 = this.aaa(document, dwe2.jwc(), "LerpColorStart");
        element.appendChild(element2);
        element2 = this.aaa(document, dwe2.jwd(), "LerpColorEnd");
        element.appendChild(element2);
        element2 = this.aaa(document, dwe2.getLerpFrequency(), "LerpFrequency");
        element.appendChild(element2);
        return element;
    }

    public Element aaa(Document document, dwh dwh2, boolean bl) {
        Element element = null;
        Element element2 = null;
        element = document.createElement("SFSphericalLight");
        if (bl) {
            element2 = this.aaa(document, dwh2.getGUID(), "LocalID");
            element.appendChild(element2);
        } else {
            element2 = this.aaa(document, dwh2.getGUID());
            element.appendChild(element2);
        }
        element2 = this.aaa(document, dwh2.getPosition(), "Position");
        element.appendChild(element2);
        element2 = this.aaa(document, dwh2.isInnerOn(), "InnerOn");
        element.appendChild(element2);
        element2 = this.aaa(document, dwh2.isOuterOn(), "OuterOn");
        element.appendChild(element2);
        element2 = this.aaa(document, dwh2.jwq(), "InnerTexture");
        element.appendChild(element2);
        element2 = this.aaa(document, dwh2.getInnerColor(), "InnerColor");
        element.appendChild(element2);
        element2 = this.aaa(document, dwh2.getInnerRadius(), "InnerRadius");
        element.appendChild(element2);
        element2 = this.aaa(document, dwh2.getInnerIntensity(), "InnerIntensity");
        element.appendChild(element2);
        element2 = this.aaa(document, dwh2.getOuterRadius(), "OuterRadius");
        element.appendChild(element2);
        element2 = this.aaa(document, dwh2.getOuterColorNumber(), "OuterColorNumber");
        element.appendChild(element2);
        return element;
    }

    public Element aaa(Document document, dww dww2, boolean bl) {
        Element element = null;
        Element element2 = null;
        element = document.createElement("SFSpecialEffect");
        if (bl) {
            element2 = this.aaa(document, dww2.getGUID(), "LocalID");
            element.appendChild(element2);
        } else {
            element2 = this.aaa(document, dww2.getGUID());
            element.appendChild(element2);
        }
        element2 = this.aaa(document, SFSpecialEffectConstants.cch(dww2.jzp()), "Name");
        element.appendChild(element2);
        if (dww2.jzq() != null) {
            element2 = this.aaa(document, dww2.jzq(), "SourcePosition");
            element.appendChild(element2);
        }
        if (dww2.getPosition() != null) {
            element2 = this.aaa(document, dww2.getPosition(), "TargetPosition");
            element.appendChild(element2);
        }
        return element;
    }

    public Element aaa(Document document, dwy dwy2, String string, boolean bl) {
        Object object;
        nhv.aav(0, this.getClass().getName(), "Creating SFWorldElevatorObject Node :" + String.valueOf(dwy2));
        lul lul2 = new lul();
        String string2 = SFDarkfallConfig.bprh + "xml/";
        lqo lqo2 = new lqo(string2 + dwy2.kaf());
        String string3 = lqq.bfj(lqo2.getName());
        string = lqq.bfj(string);
        Object object2 = lqo2.getParent();
        DecimalFormat decimalFormat = new DecimalFormat("###");
        decimalFormat.setMinimumIntegerDigits(3);
        lqo lqo3 = null;
        if (!Pattern.matches(".*g[0-9]{3}.xml$", lqo2.getName())) {
            if (!lqo2.qlu().getName().equalsIgnoreCase("built_data") && !(lqo3 = new lqo((String)(object2 = (String)object2 + "/built_data"))).exists()) {
                lqo3.mkdir();
            }
            for (int i = 0; i < 250; ++i) {
                object = "_" + string + "_g" + decimalFormat.format(i + 1);
                lqo3 = new lqo((String)object2 + "/" + string3 + (String)object + ".xml");
                if (lqo3.exists()) continue;
                object2 = ((String)object2).substring(string2.length());
                dwy2.asq((String)object2 + "/" + string3 + (String)object + ".xml");
                break;
            }
        } else {
            nhv.aav(0, this.getClass().getSimpleName(), "createSFWorldElevatorNode() : Filename [" + lqo2.getName() + "] is already a fixed elevator. Overwriting!");
            lqo3 = lqo2;
        }
        if (lqo3 == null) {
            nhv.aav(0, this.getClass().getSimpleName(), "createSFWorldElevatorNode() : Elevator file is null. Not writing!");
            return null;
        }
        lul2.aaa(lqo2, lqo3, dwy2.kab());
        lqo lqo4 = new lqo(SFDarkfallConfig.bprh + "xml-files/object/elevator/" + lqo3.getName());
        lul2.aaa(lqo2, lqo4, dwy2.kab());
        object = null;
        Element element = null;
        object = document.createElement("SFElevator");
        if (bl) {
            element = this.aaa(document, dwy2.getGUID(), "LocalID");
            object.appendChild(element);
            assert (false);
        } else {
            element = this.aaa(document, dwy2.getGUID());
            object.appendChild(element);
        }
        element = this.aaa(document, dwy2.kaf(), "DescriptionFilename");
        object.appendChild(element);
        return object;
    }

    public Element aaa(Document document, dwl dwl2, boolean bl) {
        Element element = null;
        Element element2 = null;
        assert (dwl2.getPosition() != null);
        assert (dwl2.getRotation() != null);
        assert (dwl2.getObjectDescriptionFilename() != null);
        assert (dwl2.getBindstoneName() != null);
        element = document.createElement("SFBindstone");
        if (bl) {
            element2 = this.aaa(document, dwl2.getGUID(), "LocalID");
            element.appendChild(element2);
        } else {
            element2 = this.aaa(document, dwl2.getGUID());
            element.appendChild(element2);
        }
        element2 = this.aaa(document, dwl2.getObjectDescriptionFilename(), "DescriptionFilename");
        element.appendChild(element2);
        element2 = this.aaa(document, dwl2.getBindstoneName(), "SFName");
        element.appendChild(element2);
        element2 = this.aaa(document, dwl2.getPosition(), "Position");
        element.appendChild(element2);
        element2 = this.aaa(document, dwl2.getRotation().shq(), "Rotation");
        element.appendChild(element2);
        return element;
    }

    public Element aaa(Document document, dwq dwq2, boolean bl) {
        Element element;
        assert (dwq2.getPosition() != null);
        assert (dwq2.getRotation() != null);
        Element element2 = document.createElement("SFNpcCity");
        if (bl) {
            element = this.aaa(document, dwq2.getGUID(), "LocalID");
            element2.appendChild(element);
        } else {
            element = this.aaa(document, dwq2.getGUID());
            element2.appendChild(element);
        }
        element = this.aaa(document, dwq2.getObjectDescriptionFilename(), "DescriptionFilename");
        element2.appendChild(element);
        element = this.aaa(document, dwq2.getPosition(), "Position");
        element2.appendChild(element);
        element = this.aaa(document, dwq2.getRotation().shq(), "Rotation");
        element2.appendChild(element);
        element = this.aaa(document, dwq2.dxa(), "Name");
        element2.appendChild(element);
        element = this.aaa(document, dwq2.dxb(), "SFRadius");
        element2.appendChild(element);
        return element2;
    }

    public Element aaa(Document document, dwn dwn2, boolean bl) {
        Element element = null;
        Element element2 = null;
        assert (dwn2.getPosition() != null);
        assert (dwn2.getRotation() != null);
        assert (dwn2.getObjectDescriptionFilename() != null);
        element = document.createElement("SFGambling");
        if (bl) {
            element2 = this.aaa(document, dwn2.getGUID(), "LocalID");
            element.appendChild(element2);
        } else {
            element2 = this.aaa(document, dwn2.getGUID());
            element.appendChild(element2);
        }
        element2 = this.aaa(document, dwn2.getObjectDescriptionFilename(), "DescriptionFilename");
        element.appendChild(element2);
        element2 = this.aaa(document, dwn2.getPosition(), "Position");
        element.appendChild(element2);
        element2 = this.aaa(document, dwn2.getRotation().shq(), "Rotation");
        element.appendChild(element2);
        return element;
    }

    public Element aaa(Document document, dwp dwp2, boolean bl) {
        Element element = null;
        Element element2 = null;
        assert (dwp2.getPosition() != null);
        assert (dwp2.getRotation() != null);
        assert (dwp2.getObjectDescriptionFilename() != null);
        element = document.createElement("SFGuardTower");
        if (bl) {
            element2 = this.aaa(document, dwp2.getGUID(), "LocalID");
            element.appendChild(element2);
        } else {
            element2 = this.aaa(document, dwp2.getGUID());
            element.appendChild(element2);
        }
        element2 = this.aaa(document, dwp2.getObjectDescriptionFilename(), "DescriptionFilename");
        element.appendChild(element2);
        element2 = this.aaa(document, dwp2.getPosition(), "Position");
        element.appendChild(element2);
        element2 = this.aaa(document, dwp2.getRotation().shq(), "Rotation");
        element.appendChild(element2);
        return element;
    }

    public Element aaa(Document document, dwr dwr2, boolean bl) {
        Element element = null;
        Element element2 = null;
        assert (dwr2.getPosition() != null);
        assert (dwr2.getRotation() != null);
        assert (dwr2.getObjectDescriptionFilename() != null);
        element = document.createElement("SFPortal");
        if (bl) {
            element2 = this.aaa(document, dwr2.getGUID(), "LocalID");
            element.appendChild(element2);
        } else {
            element2 = this.aaa(document, dwr2.getGUID());
            element.appendChild(element2);
        }
        element2 = this.aaa(document, dwr2.getObjectDescriptionFilename(), "DescriptionFilename");
        element.appendChild(element2);
        element2 = this.aaa(document, dwr2.getPosition(), "Position");
        element.appendChild(element2);
        element2 = this.aaa(document, dwr2.getRotation().shq(), "Rotation");
        element.appendChild(element2);
        element2 = this.aaa(document, dwr2.getDisplayName(), "DisplayName");
        element.appendChild(element2);
        element2 = this.aaa(document, dwr2.jyn(), "KeyResource");
        element.appendChild(element2);
        element2 = this.aaa(document, dwr2.hlp(), "NeedsKey");
        element.appendChild(element2);
        element2 = document.createElement("Targets");
        element.appendChild(element2);
        List list = dwr2.dgj();
        for (dwz dwz2 : list) {
            SFVector3 sFVector3 = dwz2.getPosition();
            Element element3 = this.aaa(document, sFVector3, "Target");
            element2.appendChild(element3);
        }
        return element;
    }

    public Element aaa(Document document, SFAISpawntile sFAISpawntile, boolean bl) {
        Element element = null;
        Element element2 = null;
        element = document.createElement("SpawnTileTemplateReference");
        if (bl) {
            element2 = this.aaa(document, sFAISpawntile.getGUID(), "LocalID");
            element.appendChild(element2);
        } else {
            element2 = this.aaa(document, sFAISpawntile.getGUID());
            element.appendChild(element2);
        }
        element2 = this.aaa(document, sFAISpawntile.getObjectDescriptionFilename(), "DescriptionFilename");
        element.appendChild(element2);
        return element;
    }

    public Element aaa(Document document, dwt dwt2, boolean bl) {
        Element element = null;
        element = document.createElement("SFRoad");
        if (bl) {
            element.appendChild(this.aaa(document, dwt2.getGUID(), "LocalID"));
        } else {
            element.appendChild(this.aaa(document, dwt2.getGUID()));
        }
        Element element2 = document.createElement("SFRoadControlPointList");
        for (int i = 0; i < dwt2.jzc().size(); ++i) {
            element2.appendChild(this.aaa(document, ((dws)dwt2.jzc().get(i)).getPosition(), "SFRoadControlPointPos"));
        }
        element.appendChild(element2);
        element.appendChild(this.aaa(document, dwt2.jyy(), "SFRoadName"));
        element.appendChild(this.aaa(document, dwt2.jyp(), "SFRoadTexture"));
        element.appendChild(this.aaa(document, dwt2.jyq(), "SFRoadSideTexture"));
        element.appendChild(this.aaa(document, dwt2.jyr(), "SFRoadStartTexture"));
        element.appendChild(this.aaa(document, dwt2.jys(), "SFRoadEndTexture"));
        element.appendChild(this.aaa(document, dwt2.jyt(), "SFRoadStartWidth"));
        element.appendChild(this.aaa(document, dwt2.jyu(), "SFRoadEndWidth"));
        element.appendChild(this.aaa(document, dwt2.jyx(), "SFRoadCreateSides"));
        element.appendChild(this.aaa(document, dwt2.jyv(), "SFRoadCreateStart"));
        element.appendChild(this.aaa(document, dwt2.jyw(), "SFRoadCreateEnd"));
        return element;
    }

    public Element aaa(Document document, rsb rsb2, boolean bl) {
        Element element = document.createElement("SFTriggerVolumeRep");
        if (bl) {
            element.appendChild(this.aaa(document, rsb2.getGUID(), "LocalID"));
        } else {
            element.appendChild(this.aaa(document, rsb2.getGUID()));
        }
        SFTriggerVolumeDefinition sFTriggerVolumeDefinition = rsb2.xqj();
        sFTriggerVolumeDefinition.Position = new SFVector3(rsb2.getPosition());
        Element element2 = document.createElement("TriggerVolume");
        rry.aaa(element2, sFTriggerVolumeDefinition);
        element.appendChild(element2);
        return element;
    }

    public Element aaa(Document document, dwu dwu2, boolean bl) {
        Element element = document.createElement("SFSoundEmitterRep");
        if (bl) {
            element.appendChild(this.aaa(document, dwu2.getGUID(), "LocalID"));
        } else {
            element.appendChild(this.aaa(document, dwu2.getGUID()));
        }
        cfy cfy2 = dwu2.jzf();
        cfy2.setPosition(dwu2.getPosition());
        element.appendChild(cfy2.aaa(document, this));
        return element;
    }

    public Element aaa(Document document, dwo dwo2, boolean bl) {
        Element element = null;
        element = document.createElement("SFGlobalEventRep");
        Element element2 = null;
        element2 = bl ? this.aaa(document, dwo2.getGUID(), "LocalID") : this.aaa(document, dwo2.getGUID());
        element.appendChild(element2);
        Element element3 = document.createElement("SFGlobalEventTemplate");
        element3.appendChild(this.aab(document, dwo2.jyh()));
        element.appendChild(element3);
        Element element4 = document.createElement("Overide");
        element4.appendChild(this.aaa(document, dwo2.jyi()));
        element.appendChild(element4);
        SFGlobalEvent sFGlobalEvent = dwo2.jyj();
        sFGlobalEvent.setPosition(dwo2.getPosition());
        XStream xStream = bsq.ajk(true);
        String string = xStream.toXML(sFGlobalEvent);
        Element element5 = document.createElement("SFGlobalEventXStream");
        element5.setTextContent(string);
        element.appendChild(element5);
        return element;
    }
}

