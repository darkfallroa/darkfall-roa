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

public class SFSpecialEffectMeshExplode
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
    private kli EffectRelation = null;

    SFSpecialEffectMeshExplode() {
        this.EffectClassType = 52;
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
        SFSpecialEffectMeshExplode sFSpecialEffectMeshExplode = (SFSpecialEffectMeshExplode)sFSpecialEffect;
        sFSpecialEffectMeshExplode.MeshXML = this.MeshXML;
        sFSpecialEffectMeshExplode.MeshStartColor = this.MeshStartColor;
        sFSpecialEffectMeshExplode.MeshEndColor = this.MeshEndColor;
        sFSpecialEffectMeshExplode.MeshStartScale = this.MeshStartScale;
        sFSpecialEffectMeshExplode.MeshEndScale = this.MeshEndScale;
        sFSpecialEffectMeshExplode.NonLinearScale = this.NonLinearScale;
        sFSpecialEffectMeshExplode.NonLinearColorFade = this.NonLinearColorFade;
        sFSpecialEffectMeshExplode.MeshStartRotation = this.MeshStartRotation;
        sFSpecialEffectMeshExplode.MeshEndRotation = this.MeshEndRotation;
        sFSpecialEffectMeshExplode.NonLinearRotation = this.NonLinearRotation;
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
    }

    protected void createMesh() {
        this.MeshAtom = (SFSpecialEffectMeshAtom)AtomFactory.createSpecialEffectAtom(11);
        this.MeshAtom.setGUID(this.getMainAtomGuid());
        this.MeshAtom.setActive(true);
        this.MeshAtom.setDefaultValues();
        this.MeshAtom.setMeshXML(this.MeshXML);
        this.MeshAtom.setPosition(this.getTargetPosition());
        this.MeshAtom.setRotation(new jei(this.MeshStartRotation));
        this.MeshAtom.setDiffuseColor(this.MeshStartColor);
        if (this.MeshStartScale != 1.0f) {
            this.MeshAtom.setScale(this.MeshStartScale);
        }
        this.MessageDelegator.a(this.MeshAtom);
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
        double d2 = this.MessageDelegator.yx().TotalTime - this.StartTime.TotalTime;
        float f2 = (float)(d2 / this.getDuration());
        if (this.NonLinearColorFade) {
            f2 *= f2;
        }
        f2 = izc.r(f2, 0.0f, 1.0f);
        SFColorRGBA sFColorRGBA = SFColorRGBA.newLerp(this.MeshStartColor, this.MeshEndColor, f2);
        this.MeshAtom.setDiffuseColor(sFColorRGBA);
    }

    private void checkMeshScale() {
        if (this.hasInfiniteDuration()) {
            return;
        }
        if (this.MeshStartScale == this.MeshEndScale) {
            return;
        }
        double d2 = this.MessageDelegator.yx().TotalTime - this.StartTime.TotalTime;
        float f2 = (float)(d2 / this.getDuration());
        if (this.NonLinearScale) {
            f2 *= f2;
        }
        if (f2 > 1.0f) {
            f2 = 1.0f;
        }
        float f3 = this.MeshStartScale * (1.0f - f2) + this.MeshEndScale * f2;
        this.MeshAtom.setScale(f3);
    }

    private void checkMeshRotation() {
        if (this.hasInfiniteDuration()) {
            return;
        }
        if (this.MeshStartRotation.equals(this.MeshEndRotation)) {
            return;
        }
        double d2 = this.MessageDelegator.yx().TotalTime - this.StartTime.TotalTime;
        float f2 = (float)(d2 / this.getDuration());
        if (this.NonLinearRotation) {
            f2 *= f2;
        }
        if (f2 > 1.0f) {
            f2 = 1.0f;
        }
        SFVector3 sFVector3 = SFVector3.lerp(this.MeshStartRotation, this.MeshEndRotation, f2);
        if (this.EffectRelation == null) {
            this.MeshAtom.setRotation(new jei(sFVector3));
        } else {
            this.EffectRelation.setDeltaRot(new jei(sFVector3));
        }
    }

    public SFColorRGBA getMeshEndColor() {
        return this.MeshEndColor;
    }

    public void setMeshEndColor(SFColorRGBA sFColorRGBA) {
        this.MeshEndColor = sFColorRGBA;
    }

    public SFVector3 getMeshEndRotation() {
        return this.MeshEndRotation;
    }

    public void setMeshEndRotation(SFVector3 sFVector3) {
        this.MeshEndRotation = sFVector3;
    }

    public float getMeshEndScale() {
        return this.MeshEndScale;
    }

    public void setMeshEndScale(float f2) {
        this.MeshEndScale = f2;
    }

    public SFColorRGBA getMeshStartColor() {
        return this.MeshStartColor;
    }

    public void setMeshStartColor(SFColorRGBA sFColorRGBA) {
        this.MeshStartColor = sFColorRGBA;
    }

    public SFVector3 getMeshStartRotation() {
        return this.MeshStartRotation;
    }

    public void setMeshStartRotation(SFVector3 sFVector3) {
        this.MeshStartRotation = sFVector3;
    }

    public float getMeshStartScale() {
        return this.MeshStartScale;
    }

    public void setMeshStartScale(float f2) {
        this.MeshStartScale = f2;
    }

    public String getMeshXML() {
        return this.MeshXML;
    }

    public void setMeshXML(String string) {
        this.MeshXML = string;
    }

    public boolean isNonLinearColorFade() {
        return this.NonLinearColorFade;
    }

    public void setNonLinearColorFade(boolean bl2) {
        this.NonLinearColorFade = bl2;
    }

    public boolean isNonLinearRotation() {
        return this.NonLinearRotation;
    }

    public void setNonLinearRotation(boolean bl2) {
        this.NonLinearRotation = bl2;
    }

    public boolean isNonLinearScale() {
        return this.NonLinearScale;
    }

    public void setNonLinearScale(boolean bl2) {
        this.NonLinearScale = bl2;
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

