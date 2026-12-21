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

public class SFSpecialEffectMeshOrient
extends SFSpecialEffect {
    private SFSpecialEffectMeshAtom MeshAtom = null;
    private SFVector3 Rotation = null;
    private String MeshXML = null;
    private SFColorRGBA MeshColor = SFColorRGBA.BRIGHT_WHITE;
    private SFColorRGBA MeshAmbient = SFColorRGBA.BRIGHT_WHITE;
    private String TextureName = null;
    private String GlobalShader = null;

    public SFSpecialEffectMeshOrient() {
        this.EffectClassType = 43;
    }

    @Override
    protected void doTickSpecialEffect() {
        super.doTickSpecialEffect();
    }

    private void checkMeshRotation() {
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
    }

    protected void createMesh() {
        this.MeshAtom = (SFSpecialEffectMeshAtom)AtomFactory.createSpecialEffectAtom(11);
        this.MeshAtom.setGUID(this.getMainAtomGuid());
        this.MeshAtom.setActive(true);
        this.MeshAtom.setDefaultValues();
        this.MeshAtom.setMeshXML(this.MeshXML);
        this.MeshAtom.setPosition(this.getTargetPosition());
        if (this.getSourceRotation() != null) {
            this.MeshAtom.setRotation(this.getSourceRotation());
        } else {
            this.MeshAtom.setRotation(new nir());
        }
        this.MeshAtom.setDiffuseColor(this.MeshColor);
        this.MeshAtom.setAmbientColor(this.MeshAmbient);
        this.MessageDelegator.aaa(this.MeshAtom);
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
        SFSpecialEffectMeshOrient sFSpecialEffectMeshOrient = (SFSpecialEffectMeshOrient)sFSpecialEffect;
        sFSpecialEffectMeshOrient.MeshXML = this.MeshXML;
        sFSpecialEffectMeshOrient.Rotation = this.Rotation;
        sFSpecialEffectMeshOrient.MeshColor = this.MeshColor;
        sFSpecialEffectMeshOrient.MeshAmbient = this.MeshAmbient;
        sFSpecialEffectMeshOrient.TextureName = this.TextureName;
        sFSpecialEffectMeshOrient.GlobalShader = this.GlobalShader;
    }

    @Override
    public void setDefaultValues() {
        this.Rotation = new SFVector3();
        this.MeshXML = "DUMMY";
        this.MeshColor = SFColorRGBA.BRIGHT_WHITE;
        this.MeshAmbient = SFColorRGBA.BRIGHT_WHITE;
        this.TextureName = "";
        this.GlobalShader = "";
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

    @Override
    public SFSpecialEffectAtom getAtom(int n) {
        return this.MeshAtom;
    }

    @Override
    public int getAtomCount() {
        return 1;
    }
}

