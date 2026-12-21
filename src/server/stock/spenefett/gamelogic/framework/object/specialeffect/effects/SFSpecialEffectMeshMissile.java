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

public class SFSpecialEffectMeshMissile
extends SFSpecialEffect {
    private SFSpecialEffectMeshAtom MeshAtom = null;
    private String MeshXML = null;
    private SFColorRGBA MeshStartColor = null;
    private SFColorRGBA MeshEndColor = null;
    private float MeshStartScale = 1.0f;
    private float MeshEndScale = 1.0f;
    private boolean UseSourceRotationIfAvailable = true;
    private SFVector3 StartRotation = null;
    private SFVector3 EndRotation = null;
    private boolean LerpRotation = false;
    private SFVector3 StartOffset = null;
    private SFVector3 EndOffset = null;
    private boolean LerpOffset = false;
    private float LerpFrequency = 1.0f;
    private float LerpSeed = 0.0f;
    private int LerpType = 0;
    private kli EffectRelation = null;
    private jei QStartRotation = null;
    private jei QEndRotation = null;

    SFSpecialEffectMeshMissile() {
        this.EffectClassType = 76;
    }

    @Override
    protected void cleanUpSpecialEffect() {
        super.cleanUpSpecialEffect();
        this.removeMesh();
    }

    @Override
    protected void doTickSpecialEffect() {
        super.doTickSpecialEffect();
        if (this.isRelationEffect() && this.EffectRelation == null && this.MeshAtom != null && this.MeshAtom.isResourceAssembledOK()) {
            this.setDeltaPos(new SFVector3(this.StartOffset));
            if (this.UseSourceRotationIfAvailable && this.getSourceRotation() != null) {
                jei jei2 = new jei(this.StartRotation);
                jei2.P(this.getSourceRotation());
                this.setDeltaRot(jei2);
            } else {
                this.setDeltaRot(new jei(this.StartRotation));
            }
            this.EffectRelation = this.setupPositionalRelation(this.getTargetObjectGUID(), this.MeshAtom.getGUID(), this.getMainEffectObjectType());
        }
        this.updateMesh();
    }

    @Override
    protected void initializeSpecialEffect() {
        super.initializeSpecialEffect();
        this.createMesh();
    }

    @Override
    protected int getMainEffectObjectType() {
        return 1;
    }

    @Override
    protected void copyValues(SFSpecialEffect sFSpecialEffect) {
        super.copyValues(sFSpecialEffect);
        SFSpecialEffectMeshMissile sFSpecialEffectMeshMissile = (SFSpecialEffectMeshMissile)sFSpecialEffect;
        sFSpecialEffectMeshMissile.MeshXML = this.MeshXML;
        sFSpecialEffectMeshMissile.MeshStartColor = this.MeshStartColor;
        sFSpecialEffectMeshMissile.MeshEndColor = this.MeshEndColor;
        sFSpecialEffectMeshMissile.MeshStartScale = this.MeshStartScale;
        sFSpecialEffectMeshMissile.MeshEndScale = this.MeshEndScale;
        sFSpecialEffectMeshMissile.UseSourceRotationIfAvailable = this.UseSourceRotationIfAvailable;
        sFSpecialEffectMeshMissile.StartRotation = this.StartRotation;
        sFSpecialEffectMeshMissile.EndRotation = this.EndRotation;
        sFSpecialEffectMeshMissile.LerpRotation = this.LerpRotation;
        sFSpecialEffectMeshMissile.StartOffset = this.StartOffset;
        sFSpecialEffectMeshMissile.EndOffset = this.EndOffset;
        sFSpecialEffectMeshMissile.LerpOffset = this.LerpOffset;
        sFSpecialEffectMeshMissile.LerpFrequency = this.LerpFrequency;
        sFSpecialEffectMeshMissile.LerpSeed = this.LerpSeed;
        sFSpecialEffectMeshMissile.LerpType = this.LerpType;
    }

    @Override
    public void setDefaultValues() {
        super.setDefaultValues();
        this.MeshXML = "";
        this.MeshStartColor = SFColorRGBA.BRIGHT_WHITE;
        this.MeshEndColor = SFColorRGBA.BRIGHT_WHITE;
        this.MeshStartScale = 1.0f;
        this.MeshEndScale = 1.0f;
        this.UseSourceRotationIfAvailable = true;
        this.StartRotation = new SFVector3();
        this.EndRotation = new SFVector3();
        this.LerpRotation = false;
        this.StartOffset = new SFVector3();
        this.EndOffset = new SFVector3();
        this.LerpOffset = false;
        this.LerpFrequency = 1.0f;
        this.LerpSeed = 0.0f;
        this.LerpType = 0;
    }

    protected void createMesh() {
        this.MeshAtom = (SFSpecialEffectMeshAtom)AtomFactory.createSpecialEffectAtom(11);
        this.MeshAtom.setGUID(this.getMainAtomGuid());
        this.MeshAtom.setActive(true);
        this.MeshAtom.setDefaultValues();
        this.MeshAtom.setMeshXML(this.MeshXML);
        this.MeshAtom.setPosition(this.getTargetPosition());
        if (this.UseSourceRotationIfAvailable && this.getSourceRotation() != null) {
            jei jei2 = new jei(this.StartRotation);
            jei2.P(this.getSourceRotation());
            this.MeshAtom.setRotation(this.getSourceRotation());
        } else {
            this.MeshAtom.setRotation(new jei(this.StartRotation));
        }
        this.MeshAtom.setDiffuseColor(this.MeshStartColor);
        if (this.MeshStartScale != 1.0f) {
            this.MeshAtom.setScale(this.MeshStartScale);
        }
        this.MessageDelegator.a(this.MeshAtom);
        this.QStartRotation = new jei(this.StartRotation);
        this.QEndRotation = new jei(this.EndRotation);
    }

    protected void removeMesh() {
        if (this.MeshAtom != null) {
            SFSpecialEffectAtom.getSpecialEffectAtomGarbageCollector().setAtomScheduledForRemoval(this.MeshAtom);
            this.MeshAtom = null;
        }
    }

    private void updateMesh() {
        Object object;
        if (this.MeshAtom == null) {
            return;
        }
        if (this.isRelationEffect() && this.EffectRelation == null) {
            return;
        }
        float f2 = ((float)(this.MessageDelegator.yx().TotalTime - this.StartTime.TotalTime) + this.LerpSeed) * this.LerpFrequency;
        float f3 = gas.q(this.LerpType, f2);
        f3 = izc.r(f3, 0.0f, 1.0f);
        if (!this.MeshStartColor.equals(this.MeshEndColor)) {
            object = SFColorRGBA.newLerp(this.MeshStartColor, this.MeshEndColor, f3);
            this.MeshAtom.setDiffuseColor((SFColorRGBA)object);
        }
        if (this.MeshStartScale != this.MeshEndScale) {
            float f4 = koz.lerp(this.MeshStartScale, this.MeshEndScale, f3);
            this.MeshAtom.setScale(f4);
        }
        if (this.LerpRotation) {
            object = jei.b(this.QStartRotation, this.QEndRotation, f3);
            if (this.isRelationEffect()) {
                this.EffectRelation.setDeltaRot((jei)object);
            } else {
                this.MeshAtom.setRotation((jei)object);
            }
        }
        if (this.LerpOffset) {
            object = SFVector3.lerp(this.StartOffset, this.EndOffset, f3);
            if (this.isRelationEffect()) {
                this.EffectRelation.setDeltaPos((SFVector3)object);
            } else {
                this.MeshAtom.setPosition((SFVector3)object);
            }
        }
    }

    public String getMeshXML() {
        return this.MeshXML;
    }

    public void setMeshXML(String string) {
        this.MeshXML = string;
    }

    public SFColorRGBA getMeshStartColor() {
        return this.MeshStartColor;
    }

    public void setMeshStartColor(SFColorRGBA sFColorRGBA) {
        this.MeshStartColor = sFColorRGBA;
    }

    public SFColorRGBA getMeshEndColor() {
        return this.MeshEndColor;
    }

    public void setMeshEndColor(SFColorRGBA sFColorRGBA) {
        this.MeshEndColor = sFColorRGBA;
    }

    public float getMeshStartScale() {
        return this.MeshStartScale;
    }

    public void setMeshStartScale(float f2) {
        this.MeshStartScale = f2;
    }

    public float getMeshEndScale() {
        return this.MeshEndScale;
    }

    public void setMeshEndScale(float f2) {
        this.MeshEndScale = f2;
    }

    public boolean isUseSourceRotationIfAvailable() {
        return this.UseSourceRotationIfAvailable;
    }

    public void setUseSourceRotationIfAvailable(boolean bl2) {
        this.UseSourceRotationIfAvailable = bl2;
    }

    public SFVector3 getStartRotation() {
        return this.StartRotation;
    }

    public void setStartRotation(SFVector3 sFVector3) {
        this.StartRotation = sFVector3;
    }

    public SFVector3 getEndRotation() {
        return this.EndRotation;
    }

    public void setEndRotation(SFVector3 sFVector3) {
        this.EndRotation = sFVector3;
    }

    public boolean isLerpRotation() {
        return this.LerpRotation;
    }

    public void setLerpRotation(boolean bl2) {
        this.LerpRotation = bl2;
    }

    public SFVector3 getStartOffset() {
        return this.StartOffset;
    }

    public void setStartOffset(SFVector3 sFVector3) {
        this.StartOffset = sFVector3;
    }

    public SFVector3 getEndOffset() {
        return this.EndOffset;
    }

    public void setEndOffset(SFVector3 sFVector3) {
        this.EndOffset = sFVector3;
    }

    public boolean isLerpOffset() {
        return this.LerpOffset;
    }

    public void setLerpOffset(boolean bl2) {
        this.LerpOffset = bl2;
    }

    public float getLerpFrequency() {
        return this.LerpFrequency;
    }

    public void setLerpFrequency(float f2) {
        this.LerpFrequency = f2;
    }

    public float getLerpSeed() {
        return this.LerpSeed;
    }

    public void setLerpSeed(float f2) {
        this.LerpSeed = f2;
    }

    public int getLerpType() {
        return this.LerpType;
    }

    public void setLerpType(int n2) {
        this.LerpType = n2;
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

