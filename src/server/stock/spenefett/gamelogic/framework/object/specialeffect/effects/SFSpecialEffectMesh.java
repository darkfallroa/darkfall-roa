// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.specialeffect.effects;

import spenefett.gamelogic.framework.object.specialeffect.atoms.SFSpecialEffectAtom;
import spenefett.gamelogic.framework.object.specialeffect.atoms.SFSpecialEffectMeshAtom;
import spenefett.gamelogic.framework.object.specialeffect.effects.SFSpecialEffect;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFVector3;

public class SFSpecialEffectMesh
extends SFSpecialEffect {
    private SFSpecialEffectMeshAtom MeshAtom = null;
    private SFVector3 Rotation = null;
    private String MeshXML = null;
    private SFColorRGBA MeshColor = SFColorRGBA.BRIGHT_WHITE;
    private SFColorRGBA MeshAmbient = SFColorRGBA.BRIGHT_WHITE;
    private String TextureName = null;
    private String GlobalShader = null;
    private boolean RotateMesh = false;
    private boolean UseRandomRotationAxis = false;
    private SFVector3 RotationAxis = new SFVector3();
    private float RotationSpeedPrSec = 0.3f;
    private float CurrentRotAngle = 0.0f;

    SFSpecialEffectMesh() {
        this.EffectClassType = 30;
    }

    @Override
    protected void doTickSpecialEffect() {
        super.doTickSpecialEffect();
        this.checkMeshRotation();
    }

    private void checkMeshRotation() {
        if (!this.RotateMesh) {
            return;
        }
        jei jei2 = new jei(this.Rotation);
        this.CurrentRotAngle = (float)((double)this.CurrentRotAngle + this.CurrentTime.FrameTime * (double)this.RotationSpeedPrSec);
        jei jei3 = new jei(this.RotationAxis, this.CurrentRotAngle);
        jei2.P(jei3);
        this.MeshAtom.setRotation(jei2);
    }

    @Override
    protected void cleanUpSpecialEffect() {
        super.cleanUpSpecialEffect();
        this.removeMesh();
    }

    @Override
    protected int getMainEffectObjectType() {
        return 1;
    }

    @Override
    protected void initializeSpecialEffect() {
        assert (!this.isRelationEffect()) : "A MeshEffect MUST not be relationeffect";
        super.initializeSpecialEffect();
        this.createMesh();
        if (this.UseRandomRotationAxis) {
            this.RotationAxis = new SFVector3((float)Math.random(), (float)Math.random(), (float)Math.random());
            this.RotationAxis.normalize();
        }
    }

    protected void createMesh() {
        this.MeshAtom = (SFSpecialEffectMeshAtom)AtomFactory.createSpecialEffectAtom(11);
        this.MeshAtom.setGUID(this.getMainAtomGuid());
        this.MeshAtom.setActive(true);
        this.MeshAtom.setDefaultValues();
        this.MeshAtom.setMeshXML(this.MeshXML);
        this.MeshAtom.setPosition(this.getTargetPosition());
        this.MeshAtom.setRotation(new jei(this.Rotation));
        this.MeshAtom.setDiffuseColor(this.MeshColor);
        this.MeshAtom.setAmbientColor(this.MeshAmbient);
        if (this.GlobalShader != null && !this.GlobalShader.equals("")) {
            this.MeshAtom.setGlobalShader(this.GlobalShader);
        }
        if (this.TextureName != null && !this.TextureName.equals("")) {
            this.MeshAtom.setTexture(0, this.TextureName);
        }
        this.MessageDelegator.a(this.MeshAtom);
    }

    protected void removeMesh() {
        if (this.MeshAtom != null) {
            SFSpecialEffectAtom.getSpecialEffectAtomGarbageCollector().setAtomScheduledForRemoval(this.MeshAtom);
            this.MeshAtom = null;
        }
    }

    @Override
    protected void copyValues(SFSpecialEffect sFSpecialEffect) {
        super.copyValues(sFSpecialEffect);
        SFSpecialEffectMesh sFSpecialEffectMesh = (SFSpecialEffectMesh)sFSpecialEffect;
        sFSpecialEffectMesh.MeshXML = this.MeshXML;
        sFSpecialEffectMesh.Rotation = this.Rotation;
        sFSpecialEffectMesh.MeshColor = this.MeshColor;
        sFSpecialEffectMesh.MeshAmbient = this.MeshAmbient;
        sFSpecialEffectMesh.TextureName = this.TextureName;
        sFSpecialEffectMesh.GlobalShader = this.GlobalShader;
        sFSpecialEffectMesh.RotateMesh = this.RotateMesh;
        sFSpecialEffectMesh.UseRandomRotationAxis = this.UseRandomRotationAxis;
        sFSpecialEffectMesh.RotationAxis = this.RotationAxis;
        sFSpecialEffectMesh.RotationSpeedPrSec = this.RotationSpeedPrSec;
    }

    @Override
    public void setDefaultValues() {
        this.Rotation = new SFVector3();
        this.MeshXML = "DUMMY";
        this.MeshColor = SFColorRGBA.BRIGHT_WHITE;
        this.MeshAmbient = SFColorRGBA.BRIGHT_WHITE;
        this.TextureName = "";
        this.GlobalShader = "";
        this.RotateMesh = false;
        this.UseRandomRotationAxis = false;
        this.RotationAxis = new SFVector3(0.0f, 1.0f, 0.0f);
        this.RotationSpeedPrSec = 0.3f;
    }

    public String getMeshXML() {
        return this.MeshXML;
    }

    public void setMeshXML(String string) {
        this.MeshXML = string;
    }

    public SFVector3 getRotation() {
        return this.Rotation;
    }

    public void setRotation(SFVector3 sFVector3) {
        this.Rotation = sFVector3;
    }

    public SFColorRGBA getMeshColor() {
        return this.MeshColor;
    }

    public void setMeshColor(SFColorRGBA sFColorRGBA) {
        this.MeshColor = sFColorRGBA;
    }

    public String getGlobalShader() {
        return this.GlobalShader;
    }

    public void setGlobalShader(String string) {
        this.GlobalShader = string;
    }

    public SFColorRGBA getMeshAmbient() {
        return this.MeshAmbient;
    }

    public void setMeshAmbient(SFColorRGBA sFColorRGBA) {
        this.MeshAmbient = sFColorRGBA;
    }

    public String getTextureName() {
        return this.TextureName;
    }

    public void setTextureName(String string) {
        this.TextureName = string;
    }

    public boolean isRotateMesh() {
        return this.RotateMesh;
    }

    public void setRotateMesh(boolean bl2) {
        this.RotateMesh = bl2;
    }

    public SFVector3 getRotationAxis() {
        return this.RotationAxis;
    }

    public void setRotationAxis(SFVector3 sFVector3) {
        this.RotationAxis = sFVector3;
    }

    public float getRotationSpeedPrSec() {
        return this.RotationSpeedPrSec;
    }

    public void setRotationSpeedPrSec(float f2) {
        this.RotationSpeedPrSec = f2;
    }

    public boolean isUseRandomRotationAxis() {
        return this.UseRandomRotationAxis;
    }

    public void setUseRandomRotationAxis(boolean bl2) {
        this.UseRandomRotationAxis = bl2;
    }

    @Override
    public SFSpecialEffectAtom getAtom(int n2) {
        return this.MeshAtom;
    }

    @Override
    public int getAtomCount() {
        return 1;
    }
}

