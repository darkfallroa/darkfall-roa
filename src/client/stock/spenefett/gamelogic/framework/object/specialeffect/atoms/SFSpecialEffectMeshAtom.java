// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.specialeffect.atoms;

import java.util.Map;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.gamelogic.framework.object.specialeffect.atoms.SFSpecialEffectAtom;
import spenefett.resource.response.SFResourceResponseBase;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFGameTime;
import spenefett.util.SFVector3;

public class SFSpecialEffectMeshAtom
extends SFSpecialEffectAtom {
    private static final int ModifyPosition = 1;
    private static final int ModifyRotation = 2;
    private static final int ModifyObjectType = 4;
    private String MeshXML = null;
    private boolean IsCollider = false;
    int yju = 0;
    private boolean ColliderSend = false;
    private static final int ModifyAmbientColor = 1;
    private static final int ModifyDiffuseColor = 2;
    private SFColorRGBA AmbientColor = SFColorRGBA.BRIGHT_WHITE;
    private SFColorRGBA DiffuseColor = SFColorRGBA.BRIGHT_WHITE;
    private int ChangeFlags = 0;
    private int MaterialChanges = 0;
    private int ShaderTextureChanges = 0;
    private int ScaleChanges = 0;
    private Map MaterialIDTextureMap = ner.rzk();
    private String GlobalShader = null;
    private int GlobalShaderChanges = 0;
    private boolean AssembleIntoRepository = false;
    private miz ObjectMovementRequest = null;
    private mnj ShaderMaterialRequest = null;
    private mjb ObjectPropertyRequest = null;

    SFSpecialEffectMeshAtom() {
        this.AtomClassType = 11;
        this.ObjectType = SFResourceConstants.urv;
        this.ObjectMovementRequest = (miz)SpecialEffectMessageDelegator.aae(1025);
        this.ObjectMovementRequest.bjk(false);
        this.ObjectMovementRequest.avf(false);
        this.ObjectMovementRequest.blac = 8;
        this.ShaderMaterialRequest = (mnj)SpecialEffectMessageDelegator.aae(3589);
        this.ShaderMaterialRequest.bjk(false);
        this.ShaderMaterialRequest.avf(false);
        this.ShaderMaterialRequest.dtn(5);
        this.ObjectPropertyRequest = (mjb)SpecialEffectMessageDelegator.aae(1028);
        this.ObjectPropertyRequest.bjk(false);
        this.ObjectPropertyRequest.avf(false);
        this.ObjectPropertyRequest.cqm(1);
        this.ObjectPropertyRequest.setScale(1.0f);
        this.ResourceResponseRecieved = false;
        this.ResourceAssembledOK = false;
    }

    @Override
    public void setDefaultValues() {
        super.setDefaultValues();
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        super.doTick(sFGameTime);
        this.updateObject();
        this.updateShaderMaterials();
        this.updateGlobalShader();
        this.updateMaterialTextures();
        this.updateScaling();
        if (this.ColliderSend || this.IsCollider) {
            return;
        }
        this.sendColliderReq();
    }

    private void updateShaderMaterials() {
        if (this.MaterialChanges == 0) {
            return;
        }
        this.ShaderMaterialRequest.aab(this.DiffuseColor.getVector4());
        this.ShaderMaterialRequest.aaa(this.AmbientColor.getVector4());
        this.MessageDelegator.aaa(this.ShaderMaterialRequest);
        this.MaterialChanges = 0;
    }

    private void updateScaling() {
        if (this.ScaleChanges == 0) {
            return;
        }
        this.MessageDelegator.aaa(this.ObjectPropertyRequest);
        this.ScaleChanges = 0;
    }

    private void updateMaterialTextures() {
        if (this.ShaderTextureChanges == 0) {
            return;
        }
        if (this.MaterialIDTextureMap.isEmpty()) {
            return;
        }
        for (Map.Entry entry : this.MaterialIDTextureMap.entrySet()) {
            mnl mnl2 = (mnl)this.MessageDelegator.aae(3588);
            mnl2.ctc(2);
            mnl2.ctd((Integer)entry.getKey());
            mnl2.awb((String)entry.getValue());
            mnl2.bjk(false);
            mnl2.avf(false);
            mnl2.ahm(this.getGUID());
            mnl2.blu(this.getGUID());
            this.MessageDelegator.aaa(mnl2);
        }
        this.ShaderTextureChanges = 0;
        this.MaterialIDTextureMap.clear();
    }

    private void updateGlobalShader() {
        if (this.GlobalShaderChanges == 0) {
            return;
        }
        mnk mnk2 = (mnk)this.MessageDelegator.aae(3585);
        mnk2.ctb(1);
        mnk2.setShaderName(this.GlobalShader);
        mnk2.bjk(false);
        mnk2.avf(false);
        mnk2.ahm(this.getGUID());
        mnk2.blu(this.getGUID());
        this.MessageDelegator.aaa(mnk2);
        this.GlobalShaderChanges = 0;
    }

    private void updateObject() {
        if (this.ChangeFlags == 0 || !this.ResourceAssembledOK) {
            return;
        }
        if ((this.ChangeFlags & 1) > 0 || (this.ChangeFlags & 2) > 0) {
            this.MessageDelegator.aaa(this.ObjectMovementRequest);
        }
        if ((this.ChangeFlags & 4) > 0) {
            mjm mjm2 = (mjm)this.MessageDelegator.aae(1035);
            mjm2.bjk(false);
            mjm2.avf(false);
            mjm2.ahm(this.getGUID());
            mjm2.blu(this.getGUID());
            mjm2.amu(this.getObjectType());
            mjm2.dqt(1);
            this.MessageDelegator.aaa(mjm2);
        }
        this.ChangeFlags = 0;
    }

    @Override
    public void initialize() {
        if (!this.Initialized) {
            this.sendResourceAssembleRequest();
            this.Initialized = true;
        }
    }

    @Override
    public void cleanUp() {
        if (!this.CleanedUp) {
            super.cleanUp();
            if (this.Initialized) {
                this.removeResource();
            }
            this.CleanedUp = true;
        }
    }

    @Override
    public void receiveResourceResponse(SFResourceResponseBase sFResourceResponseBase) {
        if (sFResourceResponseBase.rnu() == 1) {
            mqd mqd2 = (mqd)sFResourceResponseBase;
            this.ResourceResponseRecieved = true;
            if (mqd2.kph() == 0) {
                this.ResourceAssembledOK = true;
                if (!this.AssembleIntoRepository) {
                    mjb mjb2 = (mjb)SpecialEffectMessageDelegator.aae(1028);
                    mjb2.blu(this.getGUID());
                    mjb2.ahm(this.getGUID());
                    mjb2.bjk(false);
                    mjb2.avf(false);
                    mjb2.cqm(2);
                    mjb2.setVisible(true);
                    this.MessageDelegator.aaa(mjb2);
                }
            }
        }
    }

    private void sendColliderReq() {
        mkj mkj2 = (mkj)this.MessageDelegator.aae(3329);
        mkj2.bjk(false);
        mkj2.afd(false);
        mkj2.avf(false);
        mkj2.ahm(this.GUID);
        mkj2.blu(this.GUID);
        mkj2.drg(1);
        this.MessageDelegator.aaa(mkj2);
        this.ColliderSend = true;
    }

    private void sendResourceAssembleRequest() {
        assert (this.MeshXML != null);
        mpd mpd2 = (mpd)this.MessageDelegator.aag(1);
        mpd2.bmm("Normal");
        mpd2.amu(this.ObjectType);
        mpd2.ahm(this.GUID);
        mpd2.setPosition(new SFVector3(this.ObjectMovementRequest.blad, this.ObjectMovementRequest.blae, this.ObjectMovementRequest.blaf));
        mpd2.bnr(true);
        nir nir2 = new nir(this.ObjectMovementRequest.bbm, this.ObjectMovementRequest.bbn, this.ObjectMovementRequest.bbo, this.ObjectMovementRequest.blag);
        assert (nir2.shl());
        mpd2.setRotation(nir2);
        mpd2.blu(this.GUID);
        mpd2.bml("");
        mpd2.bmk(this.MeshXML);
        mpd2.dtz(1);
        if (this.AssembleIntoRepository) {
            mpd2.setVisible(true);
            mpd2.dua(64);
        } else {
            mpd2.dua(2);
            mpd2.setVisible(false);
        }
        this.MessageDelegator.aaa(mpd2);
        this.ObjectMovementRequest.blu(this.getGUID());
        this.ObjectMovementRequest.ahm(this.getGUID());
        this.ShaderMaterialRequest.blu(this.getGUID());
        this.ShaderMaterialRequest.ahm(this.getGUID());
        this.ObjectPropertyRequest.blu(this.getGUID());
        this.ObjectPropertyRequest.ahm(this.getGUID());
        this.ChangeFlags = 0;
    }

    private void removeResource() {
        if (!this.ResourceAssembledOK) {
            return;
        }
        mjc mjc2 = (mjc)this.MessageDelegator.aae(1026);
        mjc2.avf(false);
        mjc2.bjk(false);
        mjc2.blu(this.getGUID());
        mjc2.ahm(this.getGUID());
        mjc2.cqn(mjc.aiuy);
        this.MessageDelegator.aaa(mjc2);
        this.ChangeFlags = 0;
    }

    public String getMeshXML() {
        return this.MeshXML;
    }

    public void setMeshXML(String string) {
        this.MeshXML = string;
    }

    public SFVector3 getPosition() {
        return new SFVector3(this.ObjectMovementRequest.blad, this.ObjectMovementRequest.blae, this.ObjectMovementRequest.blaf);
    }

    public void setPosition(SFVector3 sFVector3) {
        this.ObjectMovementRequest.blad = sFVector3.x;
        this.ObjectMovementRequest.blae = sFVector3.y;
        this.ObjectMovementRequest.blaf = sFVector3.z;
        this.ChangeFlags |= 1;
    }

    public nir getRotation() {
        return new nir(this.ObjectMovementRequest.bbm, this.ObjectMovementRequest.bbn, this.ObjectMovementRequest.bbo, this.ObjectMovementRequest.blag);
    }

    public void setRotation(nir nir2) {
        assert (nir2.shl());
        this.ObjectMovementRequest.bbm = nir2.x;
        this.ObjectMovementRequest.bbn = nir2.y;
        this.ObjectMovementRequest.bbo = nir2.z;
        this.ObjectMovementRequest.blag = nir2.btms;
        this.ChangeFlags |= 2;
    }

    public SFColorRGBA getDiffuseColor() {
        return this.DiffuseColor;
    }

    public void setDiffuseColor(SFColorRGBA sFColorRGBA) {
        this.DiffuseColor = sFColorRGBA;
        this.MaterialChanges |= 2;
    }

    public void setTexture(int n, String string) {
        this.MaterialIDTextureMap.put(new Integer(n), string);
        this.ShaderTextureChanges = 1;
    }

    public void setGlobalShader(String string) {
        this.GlobalShader = string;
        this.GlobalShaderChanges = 1;
    }

    public SFColorRGBA getAmbientColor() {
        return this.AmbientColor;
    }

    public void setAmbientColor(SFColorRGBA sFColorRGBA) {
        this.AmbientColor = sFColorRGBA;
        this.MaterialChanges |= 1;
    }

    public String getGlobalShader() {
        return this.GlobalShader;
    }

    public boolean isAssembleIntoRepository() {
        return this.AssembleIntoRepository;
    }

    public void setAssembleIntoRepository(boolean bl) {
        this.AssembleIntoRepository = bl;
    }

    public void setScale(float f) {
        this.ObjectPropertyRequest.setScale(f);
        this.ScaleChanges = 1;
    }

    public float getScale() {
        return this.ObjectPropertyRequest.getScale();
    }

    public final boolean isCollider() {
        return this.IsCollider;
    }

    public final void setCollider(boolean bl) {
        this.IsCollider = bl;
    }
}

