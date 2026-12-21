// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.specialeffect.atoms;

import java.util.Map;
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
    int ilU = 0;
    private boolean ColliderSend = false;
    private static final int ModifyAmbientColor = 1;
    private static final int ModifyDiffuseColor = 2;
    private SFColorRGBA AmbientColor = SFColorRGBA.BRIGHT_WHITE;
    private SFColorRGBA DiffuseColor = SFColorRGBA.BRIGHT_WHITE;
    private int ChangeFlags = 0;
    private int MaterialChanges = 0;
    private int ShaderTextureChanges = 0;
    private int ScaleChanges = 0;
    private Map MaterialIDTextureMap = kvs.cgz();
    private String GlobalShader = null;
    private int GlobalShaderChanges = 0;
    private boolean AssembleIntoRepository = false;
    private bog ObjectMovementRequest = null;
    private li ShaderMaterialRequest = null;
    private kwa ObjectPropertyRequest = null;

    SFSpecialEffectMeshAtom() {
        this.AtomClassType = 11;
        this.ObjectType = lft.lcz;
        this.ObjectMovementRequest = (bog)SpecialEffectMessageDelegator.ef(1025);
        this.ObjectMovementRequest.ey(false);
        this.ObjectMovementRequest.mP(false);
        this.ObjectMovementRequest.cIB = 8;
        this.ShaderMaterialRequest = (li)SpecialEffectMessageDelegator.ef(3589);
        this.ShaderMaterialRequest.ey(false);
        this.ShaderMaterialRequest.mP(false);
        this.ShaderMaterialRequest.aK(5);
        this.ObjectPropertyRequest = (kwa)SpecialEffectMessageDelegator.ef(1028);
        this.ObjectPropertyRequest.ey(false);
        this.ObjectPropertyRequest.mP(false);
        this.ObjectPropertyRequest.Fs(1);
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
        this.ShaderMaterialRequest.b(this.DiffuseColor.getVector4());
        this.ShaderMaterialRequest.a(this.AmbientColor.getVector4());
        this.MessageDelegator.a(this.ShaderMaterialRequest);
        this.MaterialChanges = 0;
    }

    private void updateScaling() {
        if (this.ScaleChanges == 0) {
            return;
        }
        this.MessageDelegator.a(this.ObjectPropertyRequest);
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
            inq inq2 = (inq)this.MessageDelegator.ef(3588);
            inq2.Dp(2);
            inq2.Dq((Integer)entry.getKey());
            inq2.nS((String)entry.getValue());
            inq2.ey(false);
            inq2.mP(false);
            inq2.c(this.getGUID());
            inq2.i(this.getGUID());
            this.MessageDelegator.a(inq2);
        }
        this.ShaderTextureChanges = 0;
        this.MaterialIDTextureMap.clear();
    }

    private void updateGlobalShader() {
        if (this.GlobalShaderChanges == 0) {
            return;
        }
        iqj iqj2 = (iqj)this.MessageDelegator.ef(3585);
        iqj2.dJ(1);
        iqj2.setShaderName(this.GlobalShader);
        iqj2.ey(false);
        iqj2.mP(false);
        iqj2.c(this.getGUID());
        iqj2.i(this.getGUID());
        this.MessageDelegator.a(iqj2);
        this.GlobalShaderChanges = 0;
    }

    private void updateObject() {
        if (this.ChangeFlags == 0 || !this.ResourceAssembledOK) {
            return;
        }
        if ((this.ChangeFlags & 1) > 0 || (this.ChangeFlags & 2) > 0) {
            this.MessageDelegator.a(this.ObjectMovementRequest);
        }
        if ((this.ChangeFlags & 4) > 0) {
            bft bft2 = (bft)this.MessageDelegator.ef(1035);
            bft2.ey(false);
            bft2.mP(false);
            bft2.c(this.getGUID());
            bft2.i(this.getGUID());
            bft2.setObjectType(this.getObjectType());
            bft2.hu(1);
            this.MessageDelegator.a(bft2);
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
        if (sFResourceResponseBase.aFn() == 1) {
            exm exm2 = (exm)sFResourceResponseBase;
            this.ResourceResponseRecieved = true;
            if (exm2.getResult() == 0) {
                this.ResourceAssembledOK = true;
                if (!this.AssembleIntoRepository) {
                    kwa kwa2 = (kwa)SpecialEffectMessageDelegator.ef(1028);
                    kwa2.i(this.getGUID());
                    kwa2.c(this.getGUID());
                    kwa2.ey(false);
                    kwa2.mP(false);
                    kwa2.Fs(2);
                    kwa2.setVisible(true);
                    this.MessageDelegator.a(kwa2);
                }
            }
        }
    }

    private void sendColliderReq() {
        igp igp2 = (igp)this.MessageDelegator.ef(3329);
        igp2.ey(false);
        igp2.setCollider(false);
        igp2.mP(false);
        igp2.c(this.GUID);
        igp2.i(this.GUID);
        igp2.Cn(1);
        this.MessageDelegator.a(igp2);
        this.ColliderSend = true;
    }

    private void sendResourceAssembleRequest() {
        assert (this.MeshXML != null);
        adf adf2 = (adf)this.MessageDelegator.eh(1);
        adf2.bD("Normal");
        adf2.setObjectType(this.ObjectType);
        adf2.c(this.GUID);
        adf2.setPosition(new SFVector3(this.ObjectMovementRequest.cIC, this.ObjectMovementRequest.cID, this.ObjectMovementRequest.cIE));
        adf2.aH(true);
        jei jei2 = new jei(this.ObjectMovementRequest.cym, this.ObjectMovementRequest.cyn, this.ObjectMovementRequest.cyo, this.ObjectMovementRequest.cIF);
        assert (jei2.bOY());
        adf2.setRotation(jei2);
        adf2.i(this.GUID);
        adf2.bC("");
        adf2.bt(this.MeshXML);
        adf2.dh(1);
        if (this.AssembleIntoRepository) {
            adf2.setVisible(true);
            adf2.di(64);
        } else {
            adf2.di(2);
            adf2.setVisible(false);
        }
        this.MessageDelegator.a(adf2);
        this.ObjectMovementRequest.i(this.getGUID());
        this.ObjectMovementRequest.c(this.getGUID());
        this.ShaderMaterialRequest.i(this.getGUID());
        this.ShaderMaterialRequest.c(this.getGUID());
        this.ObjectPropertyRequest.i(this.getGUID());
        this.ObjectPropertyRequest.c(this.getGUID());
        this.ChangeFlags = 0;
    }

    private void removeResource() {
        if (!this.ResourceAssembledOK) {
            return;
        }
        dyu dyu2 = (dyu)this.MessageDelegator.ef(1026);
        dyu2.mP(false);
        dyu2.ey(false);
        dyu2.i(this.getGUID());
        dyu2.c(this.getGUID());
        dyu2.eE(dyu.aMk);
        this.MessageDelegator.a(dyu2);
        this.ChangeFlags = 0;
    }

    public String getMeshXML() {
        return this.MeshXML;
    }

    public void setMeshXML(String string) {
        this.MeshXML = string;
    }

    public SFVector3 getPosition() {
        return new SFVector3(this.ObjectMovementRequest.cIC, this.ObjectMovementRequest.cID, this.ObjectMovementRequest.cIE);
    }

    public void setPosition(SFVector3 sFVector3) {
        this.ObjectMovementRequest.cIC = sFVector3.x;
        this.ObjectMovementRequest.cID = sFVector3.y;
        this.ObjectMovementRequest.cIE = sFVector3.z;
        this.ChangeFlags |= 1;
    }

    public jei getRotation() {
        return new jei(this.ObjectMovementRequest.cym, this.ObjectMovementRequest.cyn, this.ObjectMovementRequest.cyo, this.ObjectMovementRequest.cIF);
    }

    public void setRotation(jei jei2) {
        assert (jei2.bOY());
        this.ObjectMovementRequest.cym = jei2.x;
        this.ObjectMovementRequest.cyn = jei2.y;
        this.ObjectMovementRequest.cyo = jei2.z;
        this.ObjectMovementRequest.cIF = jei2.jxk;
        this.ChangeFlags |= 2;
    }

    public SFColorRGBA getDiffuseColor() {
        return this.DiffuseColor;
    }

    public void setDiffuseColor(SFColorRGBA sFColorRGBA) {
        this.DiffuseColor = sFColorRGBA;
        this.MaterialChanges |= 2;
    }

    public void setTexture(int n2, String string) {
        this.MaterialIDTextureMap.put(new Integer(n2), string);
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

    public void setAssembleIntoRepository(boolean bl2) {
        this.AssembleIntoRepository = bl2;
    }

    public void setScale(float f2) {
        this.ObjectPropertyRequest.setScale(f2);
        this.ScaleChanges = 1;
    }

    public float getScale() {
        return this.ObjectPropertyRequest.getScale();
    }

    public final boolean isCollider() {
        return this.IsCollider;
    }

    public final void setCollider(boolean bl2) {
        this.IsCollider = bl2;
    }
}

