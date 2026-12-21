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
import spenefett.gamelogic.framework.object.event.SFGlobalEvent;
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public class krm
extends cuj {
    private final String kII = ".*g[0-9]{3}.xml$";

    private SFGUID bk(SFGUID sFGUID) {
        return lp.hR().aO(sFGUID.getObjectSpaceGUID()).DT();
    }

    public Element a(Document document, kof kof2, boolean bl2) {
        int n2 = kof2.getObjectType();
        switch (n2) {
            case 10: {
                return this.a(document, (brk)kof2, bl2);
            }
            case 5: {
                return this.a(document, (izh)kof2, bl2);
            }
            case 13: {
                return this.a(document, (igg)kof2, bl2);
            }
            case 3: {
                return this.a(document, (gqz)kof2, bl2);
            }
            case 8: {
                return this.a(document, (afc)kof2, bl2);
            }
            case 33: {
                return this.a(document, (izm)kof2, bl2);
            }
            case 9: {
                return this.a(document, (hyj)kof2, bl2);
            }
            case 37: {
                return this.a(document, (abg)kof2, bl2);
            }
            case 28: {
                return this.a(document, (esw)kof2, bl2);
            }
            case 35: {
                return this.a(document, (gsb)kof2, bl2);
            }
            case 36: {
                return this.a(document, (bjs)kof2, bl2);
            }
            case 47: {
                return this.a(document, (arf)kof2, bl2);
            }
            case 29: 
            case 38: {
                return this.a(document, (gqn)kof2, bl2);
            }
            case 50: {
                return this.a(document, (kbh)kof2, bl2);
            }
            case 51: {
                return this.a(document, (drw)kof2, bl2);
            }
            case 58: {
                return this.a(document, (gbc)kof2, bl2);
            }
            case 59: {
                return this.a(document, (dpe)kof2, bl2);
            }
            case 46: {
                return this.a(document, (fy)kof2, bl2);
            }
            case 106: {
                return this.a(document, (jrm)kof2, bl2);
            }
            case 144: {
                return this.a(document, (ibx)kof2, bl2);
            }
        }
        dkh.c(4, this.getClass().getName(), "Unknown Object Type [" + n2 + "]. With old GUID [" + kof2.getGUID() + "] Not saving!");
        return null;
    }

    public Element a(Document document, izh izh2, boolean bl2) {
        Object object;
        Element element = null;
        Element element2 = null;
        element = document.createElement("SFWorldMeshObject");
        if (bl2) {
            element2 = this.a(document, izh2.getGUID(), "LocalID");
            element.appendChild(element2);
        } else {
            element2 = this.a(document, izh2.getGUID());
            element.appendChild(element2);
        }
        if (izh2.br() != 5) {
            element2 = this.c(document, izh2.getObjectType(), "ResourceType");
            element.appendChild(element2);
        }
        if (izh2.br() != 0) {
            object = hsj.bvJ().getName(izh2.br());
            element2 = this.a(document, (String)object, "GLResourceType");
            element.appendChild(element2);
        }
        element2 = this.a(document, izh2.isVisible(), "Visible");
        element.appendChild(element2);
        element2 = this.a(document, izh2.getPosition(), "Position");
        element.appendChild(element2);
        object = izh2.uX();
        ((SFVector3)object).modtoPI();
        element2 = this.a(document, (SFVector3)object, "Rotation");
        element.appendChild(element2);
        element2 = this.a(document, izh2.getScale(), "Scale");
        element.appendChild(element2);
        element2 = this.a(document, izh2.getObjectDescriptionFilename(), "DescriptionFilename");
        element.appendChild(element2);
        element2 = this.a(document, izh2.bLV(), "ShadowShader");
        element.appendChild(element2);
        jqc jqc2 = izh2.bLU();
        if (jqc2 != null) {
            element2 = this.a(document, jqc2, bl2);
            element.appendChild(element2);
        }
        return element;
    }

    public Element a(Document document, igg igg2, boolean bl2) {
        Element element = null;
        Element element2 = null;
        element = document.createElement("SFWorldAnimatedMeshObject");
        if (bl2) {
            element2 = this.a(document, igg2.getGUID(), "LocalID");
            element.appendChild(element2);
        } else {
            element2 = this.a(document, igg2.getGUID());
            element.appendChild(element2);
        }
        element2 = this.a(document, igg2.getPosition(), "Position");
        element.appendChild(element2);
        SFVector3 sFVector3 = igg2.getRotation().bPb();
        sFVector3.modtoPI();
        element2 = this.a(document, sFVector3, "Rotation");
        element.appendChild(element2);
        element2 = this.a(document, igg2.dX(), "DescriptionFilename");
        element.appendChild(element2);
        return element;
    }

    public Element a(Document document, gqz gqz2, boolean bl2) {
        Element element = null;
        Element element2 = null;
        element = document.createElement("SFCamera");
        if (bl2) {
            element2 = this.a(document, gqz2.getGUID(), "LocalID");
            element.appendChild(element2);
        } else {
            element2 = this.a(document, gqz2.getGUID());
            element.appendChild(element2);
        }
        element2 = this.a(document, gqz2.getPosition(), "Position");
        element.appendChild(element2);
        SFVector3 sFVector3 = gqz2.uX();
        sFVector3.modtoPI();
        element2 = this.a(document, new SFVector3(0.0f, 0.0f, 0.0f), "Rotation");
        element.appendChild(element2);
        element2 = this.a(document, gqz2.On(), "NearPlane");
        element.appendChild(element2);
        element2 = this.a(document, gqz2.Oo(), "FarPlane");
        element.appendChild(element2);
        element2 = this.a(document, gqz2.Or(), "FieldOfView");
        element.appendChild(element2);
        element2 = this.c(document, gqz2.Op(), "ViewPortWidth");
        element.appendChild(element2);
        element2 = this.c(document, gqz2.Oq(), "ViewPortHeight");
        element.appendChild(element2);
        element2 = this.a(document, gqz2.isActive(), "Active");
        element.appendChild(element2);
        return element;
    }

    public Element a(Document document, brk brk2, boolean bl2) {
        Element element = null;
        Element element2 = null;
        element = document.createElement("SFDirectionalLight");
        if (bl2) {
            element2 = this.a(document, brk2.getGUID(), "LocalID");
            element.appendChild(element2);
        } else {
            element2 = this.a(document, brk2.getGUID());
            element.appendChild(element2);
        }
        element2 = this.a(document, brk2.am(), "Direction");
        element.appendChild(element2);
        element2 = this.a(document, brk2.nS(), "Ambient");
        element.appendChild(element2);
        element2 = this.a(document, brk2.nO(), "Diffuse");
        element.appendChild(element2);
        element2 = this.a(document, brk2.nP(), "Specular");
        element.appendChild(element2);
        return element;
    }

    public Element a(Document document, afc afc2, boolean bl2) {
        Element element = null;
        Element element2 = null;
        element = document.createElement("SFPointLight");
        if (bl2) {
            element2 = this.a(document, afc2.getGUID(), "LocalID");
            element.appendChild(element2);
        } else {
            element2 = this.a(document, afc2.getGUID());
            element.appendChild(element2);
        }
        element2 = this.a(document, afc2.getPosition(), "Position");
        element.appendChild(element2);
        element2 = this.a(document, afc2.nS(), "Ambient");
        element.appendChild(element2);
        element2 = this.a(document, afc2.nO(), "Diffuse");
        element.appendChild(element2);
        element2 = this.a(document, afc2.nP(), "Specular");
        element.appendChild(element2);
        element2 = this.a(document, afc2.uV(), "Attenuation");
        element.appendChild(element2);
        element2 = this.a(document, afc2.uW(), "Falloff");
        element.appendChild(element2);
        element2 = this.a(document, afc2.getRange(), "Range");
        element.appendChild(element2);
        return element;
    }

    public Element a(Document document, hyj hyj2, boolean bl2) {
        Element element = null;
        Element element2 = null;
        element = document.createElement("SFSpotLight");
        if (bl2) {
            element2 = this.a(document, hyj2.getGUID(), "LocalID");
            element.appendChild(element2);
        } else {
            element2 = this.a(document, hyj2.getGUID());
            element.appendChild(element2);
        }
        element2 = this.a(document, hyj2.getPosition(), "Position");
        element.appendChild(element2);
        element2 = this.a(document, hyj2.nS(), "Ambient");
        element.appendChild(element2);
        element2 = this.a(document, hyj2.nO(), "Diffuse");
        element.appendChild(element2);
        element2 = this.a(document, hyj2.nP(), "Specular");
        element.appendChild(element2);
        element2 = this.a(document, hyj2.uV(), "Attenuation");
        element.appendChild(element2);
        element2 = this.a(document, hyj2.uW(), "Falloff");
        element.appendChild(element2);
        element2 = this.a(document, hyj2.getRange(), "Range");
        element.appendChild(element2);
        element2 = this.a(document, hyj2.am(), "Direction");
        element.appendChild(element2);
        element2 = this.a(document, hyj2.amq(), "Umbra");
        element.appendChild(element2);
        element2 = this.a(document, hyj2.amr(), "Penumbra");
        element.appendChild(element2);
        return element;
    }

    public Element a(Document document, guv guv2, boolean bl2) {
        Element element = null;
        Element element2 = null;
        element = document.createElement("SFObjectSpace");
        element2 = this.a(document, guv2.getObjectDescriptionFilename(), "DescriptionFilename");
        element.appendChild(element2);
        return element;
    }

    public Element a(Document document, izm izm2, boolean bl2) {
        Element element = null;
        Element element2 = null;
        element = document.createElement("SFWorldGlobalLinearFogObject");
        if (bl2) {
            element2 = this.a(document, izm2.getGUID(), "LocalID");
            element.appendChild(element2);
        } else {
            element2 = this.a(document, izm2.getGUID());
            element.appendChild(element2);
        }
        element2 = this.a(document, izm2.YM(), "FogColor");
        element.appendChild(element2);
        element2 = this.a(document, izm2.YH(), "Density");
        element.appendChild(element2);
        element2 = this.a(document, izm2.Bg(), "FogStart");
        element.appendChild(element2);
        element2 = this.a(document, izm2.Bh(), "FogEnd");
        element.appendChild(element2);
        element2 = this.a(document, izm2.YI(), "RangeBased");
        element.appendChild(element2);
        element2 = this.a(document, izm2.YJ(), "VertexFog");
        element.appendChild(element2);
        element2 = this.a(document, izm2.Bi(), "FogOn");
        element.appendChild(element2);
        element2 = this.c(document, izm2.ahf(), "FogMethod");
        element.appendChild(element2);
        return element;
    }

    public Element a(Document document, gsb gsb2, boolean bl2) {
        Element element = null;
        Element element2 = null;
        element = document.createElement("SFWorldGlobalRenderObject");
        if (bl2) {
            element2 = this.a(document, gsb2.getGUID(), "LocalID");
            element.appendChild(element2);
        } else {
            element2 = this.a(document, gsb2.getGUID());
            element.appendChild(element2);
        }
        element2 = this.a(document, gsb2.getPosition(), "Position");
        element.appendChild(element2);
        element2 = this.a(document, gsb2.getRotation(), "Rotation");
        element.appendChild(element2);
        element2 = this.c(document, gsb2.Yv(), "RenderOrder");
        element.appendChild(element2);
        element2 = this.a(document, gsb2.getObjectDescriptionFilename(), "DescriptionFilename");
        element.appendChild(element2);
        return element;
    }

    public Element a(Document document, abg abg2, boolean bl2) {
        dkh.c(0, this.getClass().getName(), "Saving Relation :" + abg2);
        Element element = null;
        Element element2 = null;
        element = document.createElement("SFRelation");
        if (bl2) {
            element2 = this.a(document, abg2.getGUID(), "LocalID");
            element.appendChild(element2);
        } else {
            element2 = this.a(document, abg2.getGUID());
            element.appendChild(element2);
        }
        element2 = this.a(document, abg2.rG(), "SFRelationStartPoint");
        element.appendChild(element2);
        element2 = this.a(document, abg2.rH(), "SFRelationEndPoint");
        element.appendChild(element2);
        element2 = this.c(document, abg2.getRelationType(), "SFRelationType");
        element.appendChild(element2);
        return element;
    }

    public Element a(Document document, esw esw2, boolean bl2) {
        Element element = null;
        if (!esw2.getObjectDescriptionFilename().equals("n/a") && !esw2.getObjectDescriptionFilename().equals("")) {
            dkh.c(0, this.getClass().getName(), "Saving LogicObject :" + esw2);
            Element element2 = null;
            element = document.createElement("SFLogicObject");
            if (bl2) {
                element2 = this.a(document, esw2.getGUID(), "LocalID");
                element.appendChild(element2);
            } else {
                element2 = this.a(document, esw2.getGUID());
                element.appendChild(element2);
            }
            element2 = this.a(document, esw2.getObjectDescriptionFilename(), "DescriptionFilename");
            element.appendChild(element2);
        }
        return element;
    }

    public Element a(Document document, bjs bjs2, boolean bl2) {
        Element element = null;
        Element element2 = null;
        element = document.createElement("SFWorldParticleSystemObject");
        if (bl2) {
            element2 = this.a(document, bjs2.getGUID(), "LocalID");
            element.appendChild(element2);
        } else {
            element2 = this.a(document, bjs2.getGUID());
            element.appendChild(element2);
        }
        element2 = this.a(document, bjs2.getPosition(), "Position");
        element.appendChild(element2);
        element2 = this.a(document, bjs2.Oz(), "Gravity");
        element.appendChild(element2);
        element2 = this.a(document, bjs2.OA(), "StartVelocity");
        element.appendChild(element2);
        element2 = this.a(document, bjs2.OB(), "EmitColor");
        element.appendChild(element2);
        element2 = this.a(document, bjs2.OC(), "FadeColor");
        element.appendChild(element2);
        element2 = this.a(document, bjs2.OD(), "PointSize");
        element.appendChild(element2);
        element2 = this.a(document, bjs2.OE(), "MaxSize");
        element.appendChild(element2);
        element2 = this.a(document, bjs2.OF(), "MinSize");
        element.appendChild(element2);
        element2 = this.a(document, bjs2.OG(), "ScaleA");
        element.appendChild(element2);
        element2 = this.a(document, bjs2.OH(), "ScaleB");
        element.appendChild(element2);
        element2 = this.a(document, bjs2.OI(), "ScaleC");
        element.appendChild(element2);
        element2 = this.a(document, bjs2.OJ(), "FadeTime");
        element.appendChild(element2);
        element2 = this.a(document, bjs2.isConstantSize(), "ConstantSize");
        element.appendChild(element2);
        element2 = this.c(document, bjs2.OK(), "NumberOfEmittingParticles");
        element.appendChild(element2);
        element2 = this.c(document, bjs2.OL(), "MaxNumverOfParticlesInAction");
        element.appendChild(element2);
        element2 = this.a(document, bjs2.getTextureName(), "TextureName");
        element.appendChild(element2);
        element2 = this.a(document, bjs2.OM(), "AlphaBlendOnly");
        element.appendChild(element2);
        element2 = this.a(document, bjs2.ON(), "AngleStart1");
        element.appendChild(element2);
        element2 = this.a(document, bjs2.OO(), "AngleStart2");
        element.appendChild(element2);
        return element;
    }

    public Element a(Document document, arf arf2, boolean bl2) {
        Element element = null;
        Element element2 = null;
        element = document.createElement("SFWorldTri1ParticleSystemObject");
        if (bl2) {
            element2 = this.a(document, arf2.getGUID(), "LocalID");
            element.appendChild(element2);
        } else {
            element2 = this.a(document, arf2.getGUID());
            element.appendChild(element2);
        }
        element2 = this.a(document, arf2.getPosition(), "Position");
        element.appendChild(element2);
        element2 = this.a(document, arf2.getTextureName(), "TextureName");
        element.appendChild(element2);
        element2 = this.a(document, arf2.kc(), "LifeTime");
        element.appendChild(element2);
        element2 = this.a(document, arf2.kd(), "LaunchSpeed");
        element.appendChild(element2);
        element2 = this.a(document, arf2.ke(), "LaunchAcceleration");
        element.appendChild(element2);
        element2 = this.a(document, arf2.kf(), "StartScale");
        element.appendChild(element2);
        element2 = this.a(document, arf2.kg(), "EndScale");
        element.appendChild(element2);
        element2 = this.a(document, arf2.kh(), "StartRotation");
        element.appendChild(element2);
        element2 = this.a(document, arf2.ki(), "EndRotation");
        element.appendChild(element2);
        element2 = this.a(document, arf2.kj(), "WindHeading");
        element.appendChild(element2);
        element2 = this.a(document, arf2.kk(), "WindPitch");
        element.appendChild(element2);
        element2 = this.a(document, arf2.kl(), "WindScale");
        element.appendChild(element2);
        element2 = this.a(document, arf2.km(), "WindStartEffect");
        element.appendChild(element2);
        element2 = this.a(document, arf2.kn(), "WindEndEffect");
        element.appendChild(element2);
        element2 = this.a(document, arf2.ko(), "GravityHeading");
        element.appendChild(element2);
        element2 = this.a(document, arf2.kp(), "GravityPitch");
        element.appendChild(element2);
        element2 = this.a(document, arf2.kq(), "GravityScale");
        element.appendChild(element2);
        element2 = this.a(document, arf2.kr(), "GravityAcceleration");
        element.appendChild(element2);
        element2 = this.a(document, arf2.ks(), "MagnetHeading");
        element.appendChild(element2);
        element2 = this.a(document, arf2.kt(), "MagnetPitch");
        element.appendChild(element2);
        element2 = this.a(document, arf2.ku(), "MagnetDistance");
        element.appendChild(element2);
        element2 = this.a(document, arf2.kv(), "MagnetStrength");
        element.appendChild(element2);
        element2 = this.a(document, arf2.kw(), "MagnetStartEffect");
        element.appendChild(element2);
        element2 = this.a(document, arf2.kx(), "MagnetEndEffect");
        element.appendChild(element2);
        element2 = this.a(document, arf2.getStartColor(), "StartColor");
        element.appendChild(element2);
        element2 = this.a(document, arf2.getEndColor(), "EndColor");
        element.appendChild(element2);
        element2 = this.c(document, arf2.getNumParticles(), "NumberOfParticles");
        element.appendChild(element2);
        element2 = this.a(document, arf2.kA(), "Origin");
        element.appendChild(element2);
        return element;
    }

    public Element a(Document document, jqc jqc2, boolean bl2) {
        dkh.c(0, this.getClass().getName(), "Creationg SFShaderList Node :" + jqc2);
        Element element = null;
        Element element2 = null;
        Element element3 = null;
        element = document.createElement("ShaderList");
        bqx[] bqxArray = jqc2.bTw();
        bqx bqx2 = null;
        for (int i2 = 0; i2 < bqxArray.length; ++i2) {
            bqx2 = bqxArray[i2];
            element3 = document.createElement("Shader");
            element.appendChild(element3);
            element2 = this.a(document, bqx2.kG(), "ShaderName");
            element3.appendChild(element2);
            element2 = this.c(document, bqx2.wc(), "ShaderSubsetNumber");
            element3.appendChild(element2);
        }
        return element;
    }

    public Element a(Document document, gqn gqn2, boolean bl2) {
        dkh.c(0, this.getClass().getName(), "Creating SFObjectCollectionTempate Node :" + gqn2);
        Element element = null;
        Element element2 = null;
        element = document.createElement("SFObjectCollection");
        if (bl2) {
            element2 = this.a(document, gqn2.getGUID(), "LocalID");
            element.appendChild(element2);
        } else {
            element2 = this.a(document, gqn2.getGUID());
            element.appendChild(element2);
        }
        element2 = this.a(document, gqn2.getPosition(), "Position");
        element.appendChild(element2);
        SFVector3 sFVector3 = gqn2.uX();
        sFVector3.modtoPI();
        element2 = this.a(document, gqn2.uX(), "Rotation");
        element.appendChild(element2);
        element2 = this.a(document, gqn2.getScale(), "Scale");
        element.appendChild(element2);
        element2 = this.a(document, gqn2.big(), "DescriptionFilename");
        element.appendChild(element2);
        return element;
    }

    public Element a(Document document, hnl hnl2, boolean bl2) {
        dkh.c(0, this.getClass().getName(), "Creating SFInteractionTemplateReferance Node :" + hnl2);
        Element element = null;
        Element element2 = null;
        element = document.createElement("SFInteractionTemplateReferance");
        if (bl2) {
            element2 = this.a(document, hnl2.getGUID(), "LocalID");
            element.appendChild(element2);
        } else {
            element2 = this.a(document, hnl2.getGUID());
            element.appendChild(element2);
        }
        element2 = this.a(document, hnl2.getPosition(), "Position");
        element.appendChild(element2);
        SFVector3 sFVector3 = hnl2.getRotation().bPb();
        sFVector3.modtoPI();
        element2 = this.a(document, hnl2.getRotation().bPb(), "Rotation");
        element.appendChild(element2);
        element2 = this.a(document, hnl2.btD(), "DescriptionFilename");
        element.appendChild(element2);
        return element;
    }

    public Element a(Document document, jxm jxm2, boolean bl2) {
        Object object;
        dkh.c(0, this.getClass().getName(), "Creating SFObjectModuleCollection Node :" + jxm2);
        Element element = null;
        Element element2 = null;
        fny fny2 = jxm2.bVH();
        Map map2 = jxm2.bii();
        element = document.createElement("SFObjectModuleCollectionDescription");
        element2 = this.c(document, jxm2.bif(), "SFObjectCollectionType");
        element.appendChild(element2);
        if (!bl2) {
            element2 = this.a(document, jxm2.getGUID(), "Guid");
            element.appendChild(element2);
            element2 = this.a(document, jxm2.getPosition(), "Position");
            element.appendChild(element2);
            object = jxm2.uX();
            ((SFVector3)object).modtoPI();
            element2 = this.a(document, jxm2.uX(), "Rotation");
            element.appendChild(element2);
        }
        element2 = this.a(document, jxm2.aCK(), "GridDimension");
        element.appendChild(element2);
        element2 = this.a(document, jxm2.aOG(), "CellSize");
        element.appendChild(element2);
        object = document.createElement("CellList");
        element.appendChild((Node)object);
        Iterator iterator = map2.values().iterator();
        n n2 = null;
        Element element3 = null;
        dkh.c(0, this.getClass().getName(), "NrOfObjects in Module:" + map2.size());
        while (iterator.hasNext()) {
            Object v2 = iterator.next();
            if (v2 instanceof kof) {
                element3 = document.createElement("SFWorldModuleObject");
                object.appendChild(element3);
                n2 = fny2.he(((kof)v2).getGUID());
                if (n2 == null) {
                    dkh.c(5, "spenefett.io.xml.objectdescwriter.SFXMLObjectNodeFactory", "createObjectModuleCollectionNode() : CellPosition is null for object " + ((kof)v2).getGUID() + " in Collection " + jxm2.getGUID() + ", DescFilename [" + jxm2.big() + "]");
                    continue;
                }
                element3.appendChild(this.a(document, n2, "CellPosition"));
                element2 = this.a(document, (kof)v2, bl2);
                if (element2 != null) {
                    element3.appendChild(element2);
                    continue;
                }
                dkh.c(5, this.getClass().getName(), "Element is null!");
                continue;
            }
            dkh.c(5, this.getClass().getName(), "Not SFObject. ObjectType is:" + v2.getClass().getName());
        }
        return element;
    }

    public Element b(Document document, gqn gqn2, boolean bl2) {
        Object object;
        dkh.c(0, this.getClass().getName(), "----------Creating SFObjectCollection Node :" + gqn2);
        Element element = null;
        Element element2 = null;
        Map map2 = gqn2.bii();
        element = document.createElement("SFObjectCollectionDescription");
        element2 = this.c(document, gqn2.bif(), "SFObjectCollectionType");
        element.appendChild(element2);
        if (!bl2) {
            element2 = this.a(document, gqn2.getGUID(), "Guid");
            element.appendChild(element2);
            element2 = this.a(document, gqn2.getPosition(), "Position");
            element.appendChild(element2);
            object = gqn2.uX();
            ((SFVector3)object).modtoPI();
            element2 = this.a(document, gqn2.uX(), "Rotation");
            element.appendChild(element2);
        }
        object = map2.values().iterator();
        bnz bnz2 = null;
        SFVector3 sFVector3 = null;
        while (object.hasNext()) {
            Object v2 = object.next();
            if (v2 instanceof kof) {
                if (v2 instanceof bnz) {
                    bnz2 = (bnz)v2;
                    sFVector3 = bnz2.getPosition();
                    sFVector3.subtract(gqn2.getPosition());
                    bnz2.setPosition(sFVector3);
                }
                if ((element2 = this.a(document, (kof)v2, bl2)) != null) {
                    element.appendChild(element2);
                    continue;
                }
                dkh.c(5, this.getClass().getName(), "Element is null!");
                continue;
            }
            dkh.c(5, this.getClass().getName(), "Not SFObject. ObjectType is:" + v2.getClass().getName());
        }
        return element;
    }

    public Element a(Document document, cwp cwp2, boolean bl2) {
        Element element = null;
        Element element2 = null;
        element = document.createElement("SpawnPointTemplateReference");
        if (bl2) {
            element2 = this.a(document, cwp2.getGUID(), "LocalID");
            element.appendChild(element2);
        } else {
            element2 = this.a(document, cwp2.getGUID());
            element.appendChild(element2);
        }
        element2 = this.a(document, cwp2.akY(), "DescriptionFilename");
        element.appendChild(element2);
        element2 = this.a(document, cwp2.getPosition(), "Position");
        element.appendChild(element2);
        return element;
    }

    public Element a(Document document, jrm jrm2, boolean bl2) {
        dkh.c(0, this.getClass().getName(), "Creating SFSpawnPointTempateReference Node :" + jrm2);
        Element element = null;
        Element element2 = null;
        element = document.createElement("SphereShape");
        if (bl2) {
            element2 = this.a(document, jrm2.getGUID(), "LocalID");
            element.appendChild(element2);
        } else {
            element2 = this.a(document, jrm2.getGUID());
            element.appendChild(element2);
        }
        element2 = this.a(document, jrm2.getRadius(), "SFRadius");
        element.appendChild(element2);
        element2 = this.a(document, jrm2.getPosition(), "Position");
        element.appendChild(element2);
        return element;
    }

    public Element a(Document document, dpe dpe2, boolean bl2) {
        dkh.c(0, this.getClass().getName(), "Creating SFWorldEnvironmentGlobalWindObject Node :" + dpe2);
        Element element = null;
        Element element2 = null;
        element = document.createElement("SFWind");
        if (bl2) {
            element2 = this.a(document, dpe2.getGUID(), "LocalID");
            element.appendChild(element2);
        } else {
            element2 = this.a(document, dpe2.getGUID());
            element.appendChild(element2);
        }
        element2 = this.a(document, dpe2.am(), "WindDirection");
        element.appendChild(element2);
        element2 = this.a(document, dpe2.ase(), "WindGustSpeed");
        element.appendChild(element2);
        element2 = this.a(document, dpe2.getSpeed(), "WindSpeed");
        element.appendChild(element2);
        element2 = this.a(document, dpe2.oL(), "WindStrength");
        element.appendChild(element2);
        element2 = this.a(document, dpe2.asd(), "WindTurbidity");
        element.appendChild(element2);
        return element;
    }

    public Element a(Document document, kbh kbh2, boolean bl2) {
        dkh.c(0, this.getClass().getName(), "Creating SFWorldEnvironmentGlobalAtmosphereObject Node :" + kbh2);
        Element element = null;
        Element element2 = null;
        element = document.createElement("SFAtmosphere");
        if (bl2) {
            element2 = this.a(document, kbh2.getGUID(), "LocalID");
            element.appendChild(element2);
        } else {
            element2 = this.a(document, kbh2.getGUID());
            element.appendChild(element2);
        }
        element2 = this.a(document, kbh2.Bl(), "CloudColor");
        element.appendChild(element2);
        element2 = this.a(document, kbh2.Bj(), "CloudCover");
        element.appendChild(element2);
        element2 = this.a(document, kbh2.Bk(), "CloudThickness");
        element.appendChild(element2);
        element2 = this.a(document, kbh2.aiO(), "AtmosphericLight");
        element.appendChild(element2);
        return element;
    }

    public Element a(Document document, drw drw2, boolean bl2) {
        dkh.c(0, this.getClass().getName(), "Creating SFWorldEnvironmentGlobalHemisphereObject Node :" + drw2);
        Element element = null;
        Element element2 = null;
        Element element3 = null;
        element = document.createElement("SFHemisphere");
        if (bl2) {
            element2 = this.a(document, drw2.getGUID(), "LocalID");
            element.appendChild(element2);
        } else {
            element2 = this.a(document, drw2.getGUID());
            element.appendChild(element2);
        }
        element2 = this.a(document, drw2.kD(), "HemisphereTranslation");
        element.appendChild(element2);
        element2 = this.a(document, drw2.getRotation(), "HemisphereRotation");
        element.appendChild(element2);
        element2 = this.a(document, drw2.getScale(), "HemisphereScale");
        element.appendChild(element2);
        String[] stringArray = drw2.kE();
        if (stringArray != null && stringArray.length != 0) {
            element2 = document.createElement("HemisphereTextureList");
            for (int i2 = 0; i2 < stringArray.length; ++i2) {
                if (stringArray[i2] == null) continue;
                element3 = this.a(document, stringArray[i2], "HemisphereTexture");
                element2.appendChild(element3);
            }
            element.appendChild(element2);
        }
        return element;
    }

    public Element a(Document document, gbc gbc2, boolean bl2) {
        dkh.c(0, this.getClass().getName(), "Creating SFWorldEnvironmentGlobalPlanetObject Node :" + gbc2);
        Element element = null;
        Element element2 = null;
        element = document.createElement("SFPlanet");
        if (bl2) {
            element2 = this.a(document, gbc2.getGUID(), "LocalID");
            element.appendChild(element2);
        } else {
            element2 = this.a(document, gbc2.getGUID());
            element.appendChild(element2);
        }
        element2 = this.a(document, gbc2.Ca(), "LightColor");
        element.appendChild(element2);
        element2 = this.a(document, gbc2.BZ(), "LogicalDistance");
        element.appendChild(element2);
        element2 = this.a(document, gbc2.Cb(), "Intensity");
        element.appendChild(element2);
        element2 = this.a(document, gbc2.BV(), "Distance");
        element.appendChild(element2);
        element2 = this.a(document, gbc2.BW(), "Rotation");
        element.appendChild(element2);
        element2 = this.a(document, gbc2.BX(), "LocalRotation");
        element.appendChild(element2);
        element2 = this.a(document, gbc2.isVisible(), "Visible");
        element.appendChild(element2);
        element2 = this.a(document, gbc2.baq(), "Active");
        element.appendChild(element2);
        element2 = this.a(document, gbc2.BY(), "SelfLightingDirection");
        element.appendChild(element2);
        element2 = this.a(document, gbc2.getXMLName(), "XMLFilename");
        element.appendChild(element2);
        element2 = this.a(document, gbc2.Cd(), "PlanetLocalRotationRadiansPerSecond");
        element.appendChild(element2);
        element2 = this.a(document, gbc2.Cc(), "PlanetRotationRadiansPerSecond");
        element.appendChild(element2);
        return element;
    }

    public Element a(Document document, ijv ijv2, boolean bl2) {
        dkh.c(0, this.getClass().getName(), "Creating SFAnimationTransitionSet Node :" + ijv2);
        Element element = null;
        Element element2 = null;
        Element element3 = null;
        Object var7_7 = null;
        element = document.createElement("SFAnimationTransitionSet");
        element2 = this.a(document, ijv2.getName(), "Name");
        element.appendChild(element2);
        element2 = document.createElement("TransitionList");
        element.appendChild(element2);
        List list = ijv2.bFA();
        for (int i2 = 0; i2 < list.size(); ++i2) {
            element3 = this.a(document, (hsb)list.get(i2));
            element2.appendChild(element3);
        }
        return element;
    }

    private Element a(Document document, hsb hsb2) {
        Element element = null;
        Element element2 = null;
        element = document.createElement("Transition");
        element2 = this.c(document, hsb2.bux(), "TransitionFromSetID");
        element.appendChild(element2);
        element2 = this.c(document, hsb2.buy(), "TransitionToSetID");
        element.appendChild(element2);
        element2 = this.a(document, hsb2.getName(), "TransitionName");
        element.appendChild(element2);
        element2 = this.a(document, hsb2.buz(), "TransitionUseAsReverse");
        element.appendChild(element2);
        element2 = this.b(document, hsb2);
        element.appendChild(element2);
        return element;
    }

    private Element b(Document document, hsb hsb2) {
        Element element = null;
        Element element2 = null;
        element = document.createElement("TransitionData");
        element2 = this.c(document, hsb2.axv(), "TransitionType");
        element.appendChild(element2);
        element2 = this.a(document, hsb2.axy(), "AnimationStartPoint");
        element.appendChild(element2);
        element2 = this.a(document, hsb2.axx(), "TransitionDelayTime");
        element.appendChild(element2);
        element2 = this.a(document, hsb2.axw(), "TransitionDuration");
        element.appendChild(element2);
        element2 = this.a(document, hsb2.axA(), "TransitionUsePositionMultiplier");
        element.appendChild(element2);
        element2 = this.a(document, hsb2.axz(), "TransitionUseSpeedMultiplier");
        element.appendChild(element2);
        element2 = this.a(document, hsb2.axC(), "TransitionPositionMultiplier");
        element.appendChild(element2);
        element2 = this.a(document, hsb2.axB(), "TransitionSpeedMultiplier");
        element.appendChild(element2);
        return element;
    }

    public Element a(Document document, esk esk2, boolean bl2) {
        Element element = null;
        Element element2 = null;
        element = document.createElement("SFLightManagerSetup");
        if (bl2) {
            element2 = this.a(document, esk2.getGUID(), "LocalID");
            element.appendChild(element2);
        } else {
            element2 = this.a(document, esk2.getGUID());
            element.appendChild(element2);
        }
        element2 = this.a(document, esk2.ady(), "Color0");
        element.appendChild(element2);
        element2 = this.a(document, esk2.adz(), "Color1");
        element.appendChild(element2);
        element2 = this.a(document, esk2.adA(), "Color2");
        element.appendChild(element2);
        element2 = this.a(document, esk2.adB(), "LerpColorStart");
        element.appendChild(element2);
        element2 = this.a(document, esk2.adC(), "LerpColorEnd");
        element.appendChild(element2);
        element2 = this.a(document, esk2.getLerpFrequency(), "LerpFrequency");
        element.appendChild(element2);
        return element;
    }

    public Element a(Document document, lyr lyr2, boolean bl2) {
        Element element = null;
        Element element2 = null;
        element = document.createElement("SFSphericalLight");
        if (bl2) {
            element2 = this.a(document, lyr2.getGUID(), "LocalID");
            element.appendChild(element2);
        } else {
            element2 = this.a(document, lyr2.getGUID());
            element.appendChild(element2);
        }
        element2 = this.a(document, lyr2.getPosition(), "Position");
        element.appendChild(element2);
        element2 = this.a(document, lyr2.isInnerOn(), "InnerOn");
        element.appendChild(element2);
        element2 = this.a(document, lyr2.isOuterOn(), "OuterOn");
        element.appendChild(element2);
        element2 = this.a(document, lyr2.csf(), "InnerTexture");
        element.appendChild(element2);
        element2 = this.a(document, lyr2.getInnerColor(), "InnerColor");
        element.appendChild(element2);
        element2 = this.a(document, lyr2.getInnerRadius(), "InnerRadius");
        element.appendChild(element2);
        element2 = this.a(document, lyr2.getInnerIntensity(), "InnerIntensity");
        element.appendChild(element2);
        element2 = this.a(document, lyr2.getOuterRadius(), "OuterRadius");
        element.appendChild(element2);
        element2 = this.c(document, lyr2.getOuterColorNumber(), "OuterColorNumber");
        element.appendChild(element2);
        return element;
    }

    public Element a(Document document, fy fy2, boolean bl2) {
        Element element = null;
        Element element2 = null;
        element = document.createElement("SFSpecialEffect");
        if (bl2) {
            element2 = this.a(document, fy2.getGUID(), "LocalID");
            element.appendChild(element2);
        } else {
            element2 = this.a(document, fy2.getGUID());
            element.appendChild(element2);
        }
        element2 = this.a(document, lut.N(fy2.es()), "Name");
        element.appendChild(element2);
        if (fy2.getSourcePosition() != null) {
            element2 = this.a(document, fy2.getSourcePosition(), "SourcePosition");
            element.appendChild(element2);
        }
        if (fy2.getPosition() != null) {
            element2 = this.a(document, fy2.getPosition(), "TargetPosition");
            element.appendChild(element2);
        }
        return element;
    }

    public Element a(Document document, dwv dwv2, String string, boolean bl2) {
        Object object;
        dkh.c(0, this.getClass().getName(), "Creating SFWorldElevatorObject Node :" + dwv2);
        rq rq2 = new rq();
        String string2 = hip.igT + "xml/";
        jtz jtz2 = new jtz(string2 + dwv2.awW());
        String string3 = kqo.qR(jtz2.getName());
        string = kqo.qR(string);
        String string4 = jtz2.getParent();
        DecimalFormat decimalFormat = new DecimalFormat("###");
        decimalFormat.setMinimumIntegerDigits(3);
        jtz jtz3 = null;
        if (!Pattern.matches(".*g[0-9]{3}.xml$", jtz2.getName())) {
            if (!jtz2.bUC().getName().equalsIgnoreCase("built_data") && !(jtz3 = new jtz(string4 = string4 + "/" + "built_data")).exists()) {
                jtz3.mkdir();
            }
            for (int i2 = 0; i2 < 250; ++i2) {
                object = "_" + string + "_g" + decimalFormat.format(i2 + 1);
                jtz3 = new jtz(string4 + "/" + string3 + (String)object + ".xml");
                if (jtz3.exists()) continue;
                string4 = string4.substring(string2.length());
                dwv2.hE(string4 + "/" + string3 + (String)object + ".xml");
                break;
            }
        } else {
            dkh.c(0, this.getClass().getSimpleName(), "createSFWorldElevatorNode() : Filename [" + jtz2.getName() + "] is already a fixed elevator. Overwriting!");
            jtz3 = jtz2;
        }
        if (jtz3 == null) {
            dkh.c(0, this.getClass().getSimpleName(), "createSFWorldElevatorNode() : Elevator file is null. Not writing!");
            return null;
        }
        rq2.a(jtz2, jtz3, dwv2.awS());
        jtz jtz4 = new jtz(hip.igT + "xml-files/object/elevator/" + jtz3.getName());
        rq2.a(jtz2, jtz4, dwv2.awS());
        object = null;
        Element element = null;
        object = document.createElement("SFElevator");
        if (bl2) {
            element = this.a(document, dwv2.getGUID(), "LocalID");
            object.appendChild(element);
            assert (false);
        } else {
            element = this.a(document, dwv2.getGUID());
            object.appendChild(element);
        }
        element = this.a(document, dwv2.awW(), "DescriptionFilename");
        object.appendChild(element);
        return object;
    }

    public Element a(Document document, dcy dcy2, boolean bl2) {
        Element element = null;
        Element element2 = null;
        assert (dcy2.getPosition() != null);
        assert (dcy2.getRotation() != null);
        assert (dcy2.getObjectDescriptionFilename() != null);
        assert (dcy2.getBindstoneName() != null);
        element = document.createElement("SFBindstone");
        if (bl2) {
            element2 = this.a(document, dcy2.getGUID(), "LocalID");
            element.appendChild(element2);
        } else {
            element2 = this.a(document, dcy2.getGUID());
            element.appendChild(element2);
        }
        element2 = this.a(document, dcy2.getObjectDescriptionFilename(), "DescriptionFilename");
        element.appendChild(element2);
        element2 = this.a(document, dcy2.getBindstoneName(), "SFName");
        element.appendChild(element2);
        element2 = this.a(document, dcy2.getPosition(), "Position");
        element.appendChild(element2);
        element2 = this.a(document, dcy2.getRotation().bPb(), "Rotation");
        element.appendChild(element2);
        return element;
    }

    public Element a(Document document, foe foe2, boolean bl2) {
        Element element = null;
        Element element2 = null;
        assert (foe2.getPosition() != null);
        assert (foe2.getRotation() != null);
        assert (foe2.getObjectDescriptionFilename() != null);
        element = document.createElement("SFGuardTower");
        if (bl2) {
            element2 = this.a(document, foe2.getGUID(), "LocalID");
            element.appendChild(element2);
        } else {
            element2 = this.a(document, foe2.getGUID());
            element.appendChild(element2);
        }
        element2 = this.a(document, foe2.getObjectDescriptionFilename(), "DescriptionFilename");
        element.appendChild(element2);
        element2 = this.a(document, foe2.getPosition(), "Position");
        element.appendChild(element2);
        element2 = this.a(document, foe2.getRotation().bPb(), "Rotation");
        element.appendChild(element2);
        return element;
    }

    public Element a(Document document, gjn gjn2, boolean bl2) {
        Element element = null;
        Element element2 = null;
        assert (gjn2.getPosition() != null);
        assert (gjn2.getRotation() != null);
        assert (gjn2.getObjectDescriptionFilename() != null);
        element = document.createElement("SFPortal");
        if (bl2) {
            element2 = this.a(document, gjn2.getGUID(), "LocalID");
            element.appendChild(element2);
        } else {
            element2 = this.a(document, gjn2.getGUID());
            element.appendChild(element2);
        }
        element2 = this.a(document, gjn2.getObjectDescriptionFilename(), "DescriptionFilename");
        element.appendChild(element2);
        element2 = this.a(document, gjn2.getPosition(), "Position");
        element.appendChild(element2);
        element2 = this.a(document, gjn2.getRotation().bPb(), "Rotation");
        element.appendChild(element2);
        element2 = this.a(document, gjn2.getDisplayName(), "DisplayName");
        element.appendChild(element2);
        element2 = this.a(document, gjn2.beU(), "KeyResource");
        element.appendChild(element2);
        element2 = this.a(document, gjn2.asO(), "NeedsKey");
        element.appendChild(element2);
        element2 = document.createElement("Targets");
        element.appendChild(element2);
        List list = gjn2.beT();
        for (dzc dzc2 : list) {
            SFVector3 sFVector3 = dzc2.getPosition();
            Element element3 = this.a(document, sFVector3, "Target");
            element2.appendChild(element3);
        }
        return element;
    }

    public Element a(Document document, lhm lhm2, boolean bl2) {
        Element element = null;
        Element element2 = null;
        element = document.createElement("SpawnTileTemplateReference");
        if (bl2) {
            element2 = this.a(document, lhm2.getGUID(), "LocalID");
            element.appendChild(element2);
        } else {
            element2 = this.a(document, lhm2.getGUID());
            element.appendChild(element2);
        }
        element2 = this.a(document, lhm2.getObjectDescriptionFilename(), "DescriptionFilename");
        element.appendChild(element2);
        return element;
    }

    public Element a(Document document, kzr kzr2, boolean bl2) {
        Element element = null;
        element = document.createElement("SFRoad");
        if (bl2) {
            element.appendChild(this.a(document, kzr2.getGUID(), "LocalID"));
        } else {
            element.appendChild(this.a(document, kzr2.getGUID()));
        }
        Element element2 = document.createElement("SFRoadControlPointList");
        for (int i2 = 0; i2 < kzr2.cjg().size(); ++i2) {
            element2.appendChild(this.a(document, ((fir)kzr2.cjg().get(i2)).getPosition(), "SFRoadControlPointPos"));
        }
        element.appendChild(element2);
        element.appendChild(this.a(document, kzr2.cjc(), "SFRoadName"));
        element.appendChild(this.a(document, kzr2.ciT(), "SFRoadTexture"));
        element.appendChild(this.a(document, kzr2.ciU(), "SFRoadSideTexture"));
        element.appendChild(this.a(document, kzr2.ciV(), "SFRoadStartTexture"));
        element.appendChild(this.a(document, kzr2.ciW(), "SFRoadEndTexture"));
        element.appendChild(this.a(document, kzr2.ciX(), "SFRoadStartWidth"));
        element.appendChild(this.a(document, kzr2.ciY(), "SFRoadEndWidth"));
        element.appendChild(this.a(document, kzr2.cjb(), "SFRoadCreateSides"));
        element.appendChild(this.a(document, kzr2.ciZ(), "SFRoadCreateStart"));
        element.appendChild(this.a(document, kzr2.cja(), "SFRoadCreateEnd"));
        return element;
    }

    public Element a(Document document, ibx ibx2, boolean bl2) {
        Element element = document.createElement("SFSoundEmitterRep");
        if (bl2) {
            element.appendChild(this.a(document, ibx2.getGUID(), "LocalID"));
        } else {
            element.appendChild(this.a(document, ibx2.getGUID()));
        }
        bia bia2 = ibx2.bAV();
        bia2.setPosition(ibx2.getPosition());
        element.appendChild(bia2.a(document, this));
        return element;
    }

    public Element a(Document document, jta jta2, boolean bl2) {
        Element element = null;
        element = document.createElement("SFGlobalEventRep");
        Element element2 = null;
        element2 = bl2 ? this.a(document, jta2.getGUID(), "LocalID") : this.a(document, jta2.getGUID());
        element.appendChild(element2);
        Element element3 = document.createElement("SFGlobalEventTemplate");
        element3.appendChild(this.j(document, jta2.bUm()));
        element.appendChild(element3);
        Element element4 = document.createElement("Overide");
        element4.appendChild(this.a(document, jta2.bUn()));
        element.appendChild(element4);
        SFGlobalEvent sFGlobalEvent = jta2.bUo();
        sFGlobalEvent.setPosition(jta2.getPosition());
        XStream xStream = itf.ms(true);
        String string = xStream.toXML(sFGlobalEvent);
        Element element5 = document.createElement("SFGlobalEventXStream");
        element5.setTextContent(string);
        element.appendChild(element5);
        return element;
    }
}

