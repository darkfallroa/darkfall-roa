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

public class SFSpecialEffectTimedMeshExplosion
extends SFSpecialEffect {
    private SFSpecialEffectMeshAtom MeshAtom = null;
    private String MeshXML = null;
    private SFColorRGBA MeshStartColor = null;
    private SFColorRGBA MeshEndColor = null;
    private boolean NonLinearColorFade = false;
    private float MeshStartScale = 1.0f;
    private float MeshEndScale = 1.0f;
    private boolean NonLinearScale = false;
    private SFVector3 MeshStartRotation = null;
    private SFVector3 MeshEndRotation = null;
    private boolean NonLinearRotation = false;
    private float MeshExplosionTime = 1.0f;
    private float TextureSCrollMultiplier_X = 1.0f;
    private float TextureSCrollMultiplier_Y = 1.0f;
    private dpp EffectRelation = null;

    SFSpecialEffectTimedMeshExplosion() {
        this.EffectClassType = 66;
    }

    @Override
    protected void cleanUpSpecialEffect() {
        super.cleanUpSpecialEffect();
        this.removeMesh();
    }

    @Override
    protected void doTickSpecialEffect() {
        super.doTickSpecialEffect();
        this.checkMeshColor();
        this.checkMeshScale();
        this.checkMeshRotation();
        if (this.isRelationEffect() && this.EffectRelation == null && this.MeshAtom != null && this.MeshAtom.isResourceAssembledOK()) {
            this.EffectRelation = this.setupPositionalRelation(this.getTargetObjectGUID(), this.MeshAtom.getGUID(), this.getMainEffectObjectType());
        }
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
        SFSpecialEffectTimedMeshExplosion sFSpecialEffectTimedMeshExplosion = (SFSpecialEffectTimedMeshExplosion)sFSpecialEffect;
        sFSpecialEffectTimedMeshExplosion.MeshXML = this.MeshXML;
        sFSpecialEffectTimedMeshExplosion.MeshStartColor = this.MeshStartColor;
        sFSpecialEffectTimedMeshExplosion.MeshEndColor = this.MeshEndColor;
        sFSpecialEffectTimedMeshExplosion.MeshStartScale = this.MeshStartScale;
        sFSpecialEffectTimedMeshExplosion.MeshEndScale = this.MeshEndScale;
        sFSpecialEffectTimedMeshExplosion.NonLinearScale = this.NonLinearScale;
        sFSpecialEffectTimedMeshExplosion.NonLinearColorFade = this.NonLinearColorFade;
        sFSpecialEffectTimedMeshExplosion.MeshStartRotation = this.MeshStartRotation;
        sFSpecialEffectTimedMeshExplosion.MeshEndRotation = this.MeshEndRotation;
        sFSpecialEffectTimedMeshExplosion.NonLinearRotation = this.NonLinearRotation;
        sFSpecialEffectTimedMeshExplosion.MeshExplosionTime = this.MeshExplosionTime;
        sFSpecialEffectTimedMeshExplosion.TextureSCrollMultiplier_X = this.TextureSCrollMultiplier_X;
        sFSpecialEffectTimedMeshExplosion.TextureSCrollMultiplier_Y = this.TextureSCrollMultiplier_Y;
    }

    @Override
    public void setDefaultValues() {
        super.setDefaultValues();
        this.MeshXML = "";
        this.MeshStartColor = SFColorRGBA.BRIGHT_WHITE;
        this.MeshEndColor = SFColorRGBA.BRIGHT_WHITE;
        this.MeshStartScale = 1.0f;
        this.MeshEndScale = 1.0f;
        this.NonLinearScale = true;
        this.NonLinearColorFade = false;
        this.MeshStartRotation = new SFVector3();
        this.MeshEndRotation = new SFVector3();
        this.NonLinearRotation = false;
        this.MeshExplosionTime = 1.0f;
        this.TextureSCrollMultiplier_X = 1.0f;
        this.TextureSCrollMultiplier_Y = 1.0f;
    }

    protected void createMesh() {
        this.MeshAtom = (SFSpecialEffectMeshAtom)AtomFactory.createSpecialEffectAtom(11);
        this.MeshAtom.setGUID(this.getMainAtomGuid());
        this.MeshAtom.setActive(true);
        this.MeshAtom.setDefaultValues();
        this.MeshAtom.setMeshXML(this.MeshXML);
        this.MeshAtom.setPosition(this.getTargetPosition());
        if (this.getSourceRotation() == null) {
            this.MeshAtom.setRotation(new nir(this.MeshStartRotation));
        } else {
            this.MeshAtom.setRotation(this.getSourceRotation());
        }
        this.MeshAtom.setDiffuseColor(this.MeshStartColor);
        this.MeshAtom.setAmbientColor(new SFColorRGBA(this.MeshExplosionTime, this.TextureSCrollMultiplier_X, this.TextureSCrollMultiplier_Y, 1.0f, true));
        if (this.MeshStartScale != 1.0f) {
            this.MeshAtom.setScale(this.MeshStartScale);
        }
        this.MessageDelegator.aaa(this.MeshAtom);
    }

    protected void removeMesh() {
        if (this.MeshAtom != null) {
            SFSpecialEffectAtom.getSpecialEffectAtomGarbageCollector().setAtomScheduledForRemoval(this.MeshAtom);
            this.MeshAtom = null;
        }
    }

    private void checkMeshColor() {
        if (this.hasInfiniteDuration()) {
            return;
        }
        double d = this.MessageDelegator.fcs().TotalTime - this.StartTime.TotalTime;
        float f = (float)(d / this.getDuration());
        if (this.NonLinearColorFade) {
            f *= f;
        }
        f = nhd.aax(f, 0.0f, 1.0f);
        SFColorRGBA sFColorRGBA = SFColorRGBA.newLerp(this.MeshStartColor, this.MeshEndColor, f);
        this.MeshAtom.setDiffuseColor(sFColorRGBA);
    }

    private void checkMeshScale() {
        if (this.hasInfiniteDuration()) {
            return;
        }
        if (this.MeshStartScale == this.MeshEndScale) {
            return;
        }
        double d = this.MessageDelegator.fcs().TotalTime - this.StartTime.TotalTime;
        float f = (float)(d / this.getDuration());
        if (this.NonLinearScale) {
            f *= f;
        }
        if (f > 1.0f) {
            f = 1.0f;
        }
        float f2 = this.MeshStartScale * (1.0f - f) + this.MeshEndScale * f;
        this.MeshAtom.setScale(f2);
    }

    private void checkMeshRotation() {
        if (this.hasInfiniteDuration()) {
            return;
        }
        if (this.MeshStartRotation.equals(this.MeshEndRotation)) {
            return;
        }
        double d = this.MessageDelegator.fcs().TotalTime - this.StartTime.TotalTime;
        float f = (float)(d / this.getDuration());
        if (this.NonLinearRotation) {
            f *= f;
        }
        if (f > 1.0f) {
            f = 1.0f;
        }
        SFVector3 sFVector3 = SFVector3.lerp(this.MeshStartRotation, this.MeshEndRotation, f);
        if (this.EffectRelation == null) {
            this.MeshAtom.setRotation(new nir(sFVector3));
        } else {
            this.EffectRelation.aac(new nir(sFVector3));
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

    public boolean isNonLinearColorFade() {
        return this.NonLinearColorFade;
    }

    public void setNonLinearColorFade(boolean bl) {
        this.NonLinearColorFade = bl;
    }

    public float getMeshStartScale() {
        return this.MeshStartScale;
    }

    public void setMeshStartScale(float f) {
        this.MeshStartScale = f;
    }

    public float getMeshEndScale() {
        return this.MeshEndScale;
    }

    public void setMeshEndScale(float f) {
        this.MeshEndScale = f;
    }

    public boolean isNonLinearScale() {
        return this.NonLinearScale;
    }

    public void setNonLinearScale(boolean bl) {
        this.NonLinearScale = bl;
    }

    public SFVector3 getMeshStartRotation() {
        return this.MeshStartRotation;
    }

    public void setMeshStartRotation(SFVector3 sFVector3) {
        this.MeshStartRotation = sFVector3;
    }

    public SFVector3 getMeshEndRotation() {
        return this.MeshEndRotation;
    }

    public void setMeshEndRotation(SFVector3 sFVector3) {
        this.MeshEndRotation = sFVector3;
    }

    public boolean isNonLinearRotation() {
        return this.NonLinearRotation;
    }

    public void setNonLinearRotation(boolean bl) {
        this.NonLinearRotation = bl;
    }

    public float getTextureSCrollMultiplier_X() {
        return this.TextureSCrollMultiplier_X;
    }

    public void setTextureSCrollMultiplier_X(float f) {
        this.TextureSCrollMultiplier_X = f;
    }

    public float getTextureSCrollMultiplier_Y() {
        return this.TextureSCrollMultiplier_Y;
    }

    public void setTextureSCrollMultiplier_Y(float f) {
        this.TextureSCrollMultiplier_Y = f;
    }

    public float getMeshExplosionTime() {
        return this.MeshExplosionTime;
    }

    public void setMeshExplosionTime(float f) {
        this.MeshExplosionTime = f;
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

