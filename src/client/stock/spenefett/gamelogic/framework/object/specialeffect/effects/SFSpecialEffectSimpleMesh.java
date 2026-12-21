// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.specialeffect.effects;

import spenefett.gamelogic.framework.object.specialeffect.atoms.SFSpecialEffectAtom;
import spenefett.gamelogic.framework.object.specialeffect.atoms.SFSpecialEffectMeshAtom;
import spenefett.gamelogic.framework.object.specialeffect.effects.SFSpecialEffect;
import spenefett.util.SFColorRGBA;

public class SFSpecialEffectSimpleMesh
extends SFSpecialEffect {
    private SFSpecialEffectMeshAtom MeshAtom = null;
    private String MeshXML = null;
    private float FadeOutTimePercent = 0.8f;
    private SFColorRGBA MeshStartColor = null;
    private SFColorRGBA MeshEndColor = null;
    private float MeshStartScale = 1.0f;
    private float MeshEndScale = 1.0f;
    private boolean NonLinearScale = true;
    dpp EffectRelation = null;

    SFSpecialEffectSimpleMesh() {
        this.EffectClassType = 48;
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
        SFSpecialEffectSimpleMesh sFSpecialEffectSimpleMesh = (SFSpecialEffectSimpleMesh)sFSpecialEffect;
        sFSpecialEffectSimpleMesh.MeshXML = this.MeshXML;
        sFSpecialEffectSimpleMesh.MeshStartColor = this.MeshStartColor;
        sFSpecialEffectSimpleMesh.MeshEndColor = this.MeshEndColor;
        sFSpecialEffectSimpleMesh.FadeOutTimePercent = this.FadeOutTimePercent;
        sFSpecialEffectSimpleMesh.MeshStartScale = this.MeshStartScale;
        sFSpecialEffectSimpleMesh.MeshEndScale = this.MeshEndScale;
        sFSpecialEffectSimpleMesh.NonLinearScale = this.NonLinearScale;
    }

    @Override
    public void setDefaultValues() {
        super.setDefaultValues();
        this.MeshXML = "";
        this.MeshStartColor = SFColorRGBA.BRIGHT_WHITE;
        this.MeshEndColor = SFColorRGBA.BRIGHT_WHITE;
        this.MeshStartScale = 1.0f;
        this.MeshEndScale = 1.0f;
        this.FadeOutTimePercent = 0.8f;
        this.NonLinearScale = true;
    }

    protected void createMesh() {
        this.MeshAtom = (SFSpecialEffectMeshAtom)AtomFactory.createSpecialEffectAtom(11);
        this.MeshAtom.setGUID(this.getMainAtomGuid());
        this.MeshAtom.setActive(true);
        this.MeshAtom.setDefaultValues();
        this.MeshAtom.setMeshXML(this.MeshXML);
        this.MeshAtom.setPosition(this.getTargetPosition());
        this.MeshAtom.setRotation(new nir());
        this.MeshAtom.setDiffuseColor(this.MeshStartColor);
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
        if ((double)this.FadeOutTimePercent < 1.0) {
            double d = this.MessageDelegator.fcs().TotalTime - this.StartTime.TotalTime;
            float f = (float)(d / this.getDuration());
            if (f < this.FadeOutTimePercent) {
                return;
            }
            float f2 = (f - this.FadeOutTimePercent) / (1.0f - this.FadeOutTimePercent);
            f2 = nhd.aax(f2, 0.0f, 1.0f);
            SFColorRGBA sFColorRGBA = SFColorRGBA.newLerp(this.MeshStartColor, this.MeshEndColor, f2);
            this.MeshAtom.setDiffuseColor(sFColorRGBA);
        }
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
            f *= f * f;
        }
        float f2 = this.MeshStartScale + (this.MeshEndScale - this.MeshStartScale) * f;
        this.MeshAtom.setScale(f2);
    }

    public float getFadeOutTimePercent() {
        return this.FadeOutTimePercent;
    }

    public void setFadeOutTimePercent(float f) {
        this.FadeOutTimePercent = f;
    }

    public SFColorRGBA getMeshEndColor() {
        return this.MeshEndColor;
    }

    public void setMeshEndColor(SFColorRGBA sFColorRGBA) {
        this.MeshEndColor = sFColorRGBA;
    }

    public SFColorRGBA getMeshStartColor() {
        return this.MeshStartColor;
    }

    public void setMeshStartColor(SFColorRGBA sFColorRGBA) {
        this.MeshStartColor = sFColorRGBA;
    }

    public String getMeshXML() {
        return this.MeshXML;
    }

    public void setMeshXML(String string) {
        this.MeshXML = string;
    }

    public float getMeshEndScale() {
        return this.MeshEndScale;
    }

    public void setMeshEndScale(float f) {
        this.MeshEndScale = f;
    }

    public float getMeshStartScale() {
        return this.MeshStartScale;
    }

    public void setMeshStartScale(float f) {
        this.MeshStartScale = f;
    }

    public boolean isNonLinearScale() {
        return this.NonLinearScale;
    }

    public void setNonLinearScale(boolean bl) {
        this.NonLinearScale = bl;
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

