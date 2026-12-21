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

public class SFSpecialEffectMeshGrower
extends SFSpecialEffect {
    private SFSpecialEffectMeshAtom MeshAtom = null;
    private String MeshXML = null;
    private float FadeOutTimePercent = 0.8f;
    private float MeshStartScale = 1.0f;
    private float MeshEndScale = 1.0f;
    private boolean NonLinearScale = true;
    private float XGrowStart = 1.0f;
    private float XGrowEnd = 1.0f;
    private float YGrowStart = 0.0f;
    private float YGrowEnd = 1.0f;
    private float ZGrowStart = 1.0f;
    private float ZGrowEnd = 1.0f;
    private float GrowthDoneTimePercent = 1.0f;
    private boolean NonLinearGrowth = false;
    private float StartTransparancy = 1.0f;
    private float EndTransparancy = 1.0f;
    private boolean NonLinearTransparancy = false;
    private SFVector3 TargetOffset = null;
    private kli EffectRelation = null;
    private float CurrentX = 1.0f;
    private float CurrentY = 1.0f;
    private float CurrentZ = 1.0f;

    SFSpecialEffectMeshGrower() {
        this.EffectClassType = 72;
    }

    @Override
    protected void cleanUpSpecialEffect() {
        super.cleanUpSpecialEffect();
        this.removeMesh();
    }

    @Override
    protected void doTickSpecialEffect() {
        super.doTickSpecialEffect();
        this.checkMeshGrowth();
        this.checkMeshColor();
        this.checkMeshScale();
        if (this.isRelationEffect() && this.EffectRelation == null && this.MeshAtom != null && this.MeshAtom.isResourceAssembledOK()) {
            this.EffectRelation = this.setupPositionalRelation(this.getTargetObjectGUID(), this.MeshAtom.getGUID(), this.getMainEffectObjectType());
        }
    }

    @Override
    protected void initializeSpecialEffect() {
        super.initializeSpecialEffect();
        this.XGrowStart = 1.0f - this.XGrowStart;
        this.XGrowEnd = 1.0f - this.XGrowEnd;
        this.YGrowStart = 1.0f - this.YGrowStart;
        this.YGrowEnd = 1.0f - this.YGrowEnd;
        this.ZGrowStart = 1.0f - this.ZGrowStart;
        this.ZGrowEnd = 1.0f - this.ZGrowEnd;
        this.StartTransparancy = 1.0f - this.StartTransparancy;
        this.EndTransparancy = 1.0f - this.EndTransparancy;
        this.createMesh();
    }

    @Override
    protected int getMainEffectObjectType() {
        return 1;
    }

    @Override
    protected void copyValues(SFSpecialEffect sFSpecialEffect) {
        super.copyValues(sFSpecialEffect);
        SFSpecialEffectMeshGrower sFSpecialEffectMeshGrower = (SFSpecialEffectMeshGrower)sFSpecialEffect;
        sFSpecialEffectMeshGrower.MeshXML = this.MeshXML;
        sFSpecialEffectMeshGrower.FadeOutTimePercent = this.FadeOutTimePercent;
        sFSpecialEffectMeshGrower.MeshStartScale = this.MeshStartScale;
        sFSpecialEffectMeshGrower.MeshEndScale = this.MeshEndScale;
        sFSpecialEffectMeshGrower.NonLinearScale = this.NonLinearScale;
        sFSpecialEffectMeshGrower.XGrowStart = this.XGrowStart;
        sFSpecialEffectMeshGrower.XGrowEnd = this.XGrowEnd;
        sFSpecialEffectMeshGrower.YGrowStart = this.YGrowStart;
        sFSpecialEffectMeshGrower.YGrowEnd = this.YGrowEnd;
        sFSpecialEffectMeshGrower.ZGrowStart = this.ZGrowStart;
        sFSpecialEffectMeshGrower.ZGrowEnd = this.ZGrowEnd;
        sFSpecialEffectMeshGrower.GrowthDoneTimePercent = this.GrowthDoneTimePercent;
        sFSpecialEffectMeshGrower.NonLinearGrowth = this.NonLinearGrowth;
        sFSpecialEffectMeshGrower.StartTransparancy = this.StartTransparancy;
        sFSpecialEffectMeshGrower.EndTransparancy = this.EndTransparancy;
        sFSpecialEffectMeshGrower.NonLinearTransparancy = this.NonLinearTransparancy;
        sFSpecialEffectMeshGrower.TargetOffset = this.TargetOffset;
    }

    @Override
    public void setDefaultValues() {
        super.setDefaultValues();
        this.MeshXML = "";
        this.MeshStartScale = 1.0f;
        this.MeshEndScale = 1.0f;
        this.FadeOutTimePercent = 0.8f;
        this.NonLinearScale = true;
        this.XGrowStart = 1.0f;
        this.XGrowEnd = 1.0f;
        this.YGrowStart = 0.0f;
        this.YGrowEnd = 1.0f;
        this.ZGrowStart = 1.0f;
        this.ZGrowEnd = 1.0f;
        this.GrowthDoneTimePercent = 1.0f;
        this.NonLinearGrowth = false;
        this.StartTransparancy = 1.0f;
        this.EndTransparancy = 0.0f;
        this.NonLinearTransparancy = false;
        this.TargetOffset = new SFVector3();
    }

    protected void createMesh() {
        this.MeshAtom = (SFSpecialEffectMeshAtom)AtomFactory.createSpecialEffectAtom(11);
        this.MeshAtom.setGUID(this.getMainAtomGuid());
        this.MeshAtom.setActive(true);
        this.MeshAtom.setDefaultValues();
        this.MeshAtom.setMeshXML(this.MeshXML);
        SFVector3 sFVector3 = new SFVector3(this.getTargetPosition());
        sFVector3.add(this.TargetOffset);
        this.setDeltaPos(this.TargetOffset);
        this.MeshAtom.setPosition(sFVector3);
        this.MeshAtom.setRotation(new jei());
        this.MeshAtom.setDiffuseColor(new SFColorRGBA(this.XGrowStart, this.YGrowStart, this.ZGrowStart, this.StartTransparancy));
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
        if ((double)this.FadeOutTimePercent < 1.0) {
            double d2 = this.MessageDelegator.yx().TotalTime - this.StartTime.TotalTime;
            float f2 = (float)(d2 / this.getDuration());
            if (f2 < this.FadeOutTimePercent) {
                return;
            }
            float f3 = (f2 - this.FadeOutTimePercent) / (1.0f - this.FadeOutTimePercent);
            if (this.NonLinearTransparancy) {
                f3 *= f3 * f3;
            }
            if (f3 > 1.0f) {
                f3 = 1.0f;
            } else if (f3 < 0.0f) {
                f3 = 0.0f;
            }
            float f4 = koz.lerp(this.StartTransparancy, this.EndTransparancy, f3);
            SFColorRGBA sFColorRGBA = new SFColorRGBA(this.CurrentX, this.CurrentY, this.CurrentZ, f4);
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
        double d2 = this.MessageDelegator.yx().TotalTime - this.StartTime.TotalTime;
        float f2 = (float)(d2 / this.getDuration());
        if (this.NonLinearScale) {
            f2 *= f2 * f2;
        }
        float f3 = this.MeshStartScale + (this.MeshEndScale - this.MeshStartScale) * f2;
        this.MeshAtom.setScale(f3);
    }

    private void checkMeshGrowth() {
        if (this.hasInfiniteDuration()) {
            return;
        }
        double d2 = this.MessageDelegator.yx().TotalTime - this.StartTime.TotalTime;
        float f2 = (float)(d2 / (this.getDuration() * (double)this.GrowthDoneTimePercent));
        if (this.NonLinearGrowth) {
            f2 *= f2 * f2;
        }
        if (f2 > 1.0f) {
            f2 = 1.0f;
        } else if (f2 < 0.0f) {
            f2 = 0.0f;
        }
        this.CurrentX = koz.lerp(this.XGrowStart, this.XGrowEnd, f2);
        this.CurrentY = koz.lerp(this.YGrowStart, this.YGrowEnd, f2);
        this.CurrentZ = koz.lerp(this.ZGrowStart, this.ZGrowEnd, f2);
        SFColorRGBA sFColorRGBA = new SFColorRGBA(this.CurrentX, this.CurrentY, this.CurrentZ, this.StartTransparancy);
        this.MeshAtom.setDiffuseColor(sFColorRGBA);
    }

    public String getMeshXML() {
        return this.MeshXML;
    }

    public void setMeshXML(String string) {
        this.MeshXML = string;
    }

    public float getFadeOutTimePercent() {
        return this.FadeOutTimePercent;
    }

    public void setFadeOutTimePercent(float f2) {
        this.FadeOutTimePercent = f2;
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

    public boolean isNonLinearScale() {
        return this.NonLinearScale;
    }

    public void setNonLinearScale(boolean bl2) {
        this.NonLinearScale = bl2;
    }

    public float getXGrowStart() {
        return this.XGrowStart;
    }

    public void setXGrowStart(float f2) {
        this.XGrowStart = f2;
    }

    public float getXGrowEnd() {
        return this.XGrowEnd;
    }

    public void setXGrowEnd(float f2) {
        this.XGrowEnd = f2;
    }

    public float getYGrowStart() {
        return this.YGrowStart;
    }

    public void setYGrowStart(float f2) {
        this.YGrowStart = f2;
    }

    public float getYGrowEnd() {
        return this.YGrowEnd;
    }

    public void setYGrowEnd(float f2) {
        this.YGrowEnd = f2;
    }

    public float getZGrowStart() {
        return this.ZGrowStart;
    }

    public void setZGrowStart(float f2) {
        this.ZGrowStart = f2;
    }

    public float getZGrowEnd() {
        return this.ZGrowEnd;
    }

    public void setZGrowEnd(float f2) {
        this.ZGrowEnd = f2;
    }

    public float getGrowthDoneTimePercent() {
        return this.GrowthDoneTimePercent;
    }

    public void setGrowthDoneTimePercent(float f2) {
        this.GrowthDoneTimePercent = f2;
    }

    public boolean isNonLinearGrowth() {
        return this.NonLinearGrowth;
    }

    public void setNonLinearGrowth(boolean bl2) {
        this.NonLinearGrowth = bl2;
    }

    public float getStartTransparancy() {
        return this.StartTransparancy;
    }

    public void setStartTransparancy(float f2) {
        this.StartTransparancy = f2;
    }

    public float getEndTransparancy() {
        return this.EndTransparancy;
    }

    public void setEndTransparancy(float f2) {
        this.EndTransparancy = f2;
    }

    public boolean isNonLinearTransparancy() {
        return this.NonLinearTransparancy;
    }

    public void setNonLinearTransparancy(boolean bl2) {
        this.NonLinearTransparancy = bl2;
    }

    public SFVector3 getTargetOffset() {
        return this.TargetOffset;
    }

    public void setTargetOffset(SFVector3 sFVector3) {
        this.TargetOffset = sFVector3;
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

