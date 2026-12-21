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

public class SFSpecialEffectMeshP2P
extends SFSpecialEffect {
    private SFSpecialEffectMeshAtom MeshAtom = null;
    private String MeshXML = null;
    private float FadeOutTimePercent = 0.8f;
    private float ScaleOutTimePercent = 0.8f;
    private SFColorRGBA MeshStartColor = null;
    private SFColorRGBA MeshEndColor = null;
    private boolean NonLinearColorFade = false;
    private float MeshStartScale = 1.0f;
    private float MeshEndScale = 1.0f;
    private boolean NonLinearScale = true;
    private SFVector3 OffsetDirection = null;
    private float StartOffset = 0.0f;
    private float EndOffset = 0.0f;
    private boolean NonLinearMovement = true;
    private float PercentTimeMovement = 0.5f;
    private dpp EffectRelation = null;
    private int TickCreation = 0;
    private SFVector3 StartPosition = null;
    private SFVector3 EndPosition = null;
    private SFVector3 CurrentPosition = null;
    private boolean MeshMoveDone = false;

    SFSpecialEffectMeshP2P() {
        this.EffectClassType = 51;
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
        this.checkMeshPosition();
        if (this.isRelationEffect() && this.EffectRelation == null && this.CurrentTime.TickCount > this.TickCreation + 2) {
            this.EffectRelation = this.setupPositionalRelation(this.getTargetObjectGUID(), this.MeshAtom.getGUID(), this.getMainEffectObjectType());
        }
    }

    @Override
    protected void initializeSpecialEffect() {
        super.initializeSpecialEffect();
        this.createMesh();
        this.TickCreation = this.MessageDelegator.fcs().TickCount;
    }

    @Override
    protected int getMainEffectObjectType() {
        return 1;
    }

    @Override
    protected void copyValues(SFSpecialEffect sFSpecialEffect) {
        super.copyValues(sFSpecialEffect);
        SFSpecialEffectMeshP2P sFSpecialEffectMeshP2P = (SFSpecialEffectMeshP2P)sFSpecialEffect;
        sFSpecialEffectMeshP2P.MeshXML = this.MeshXML;
        sFSpecialEffectMeshP2P.MeshStartColor = this.MeshStartColor;
        sFSpecialEffectMeshP2P.MeshEndColor = this.MeshEndColor;
        sFSpecialEffectMeshP2P.FadeOutTimePercent = this.FadeOutTimePercent;
        sFSpecialEffectMeshP2P.MeshStartScale = this.MeshStartScale;
        sFSpecialEffectMeshP2P.MeshEndScale = this.MeshEndScale;
        sFSpecialEffectMeshP2P.NonLinearScale = this.NonLinearScale;
        sFSpecialEffectMeshP2P.OffsetDirection = this.OffsetDirection;
        sFSpecialEffectMeshP2P.StartOffset = this.StartOffset;
        sFSpecialEffectMeshP2P.EndOffset = this.EndOffset;
        sFSpecialEffectMeshP2P.NonLinearMovement = this.NonLinearMovement;
        sFSpecialEffectMeshP2P.PercentTimeMovement = this.PercentTimeMovement;
        sFSpecialEffectMeshP2P.ScaleOutTimePercent = this.ScaleOutTimePercent;
        sFSpecialEffectMeshP2P.NonLinearColorFade = this.NonLinearColorFade;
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
        this.OffsetDirection = new SFVector3(0.0f, 1.0f, 0.0f);
        this.StartOffset = 1.0f;
        this.EndOffset = -1.0f;
        this.NonLinearMovement = true;
        this.PercentTimeMovement = 0.5f;
        this.ScaleOutTimePercent = 1.0f;
        this.NonLinearColorFade = false;
    }

    protected void createMesh() {
        this.MeshAtom = (SFSpecialEffectMeshAtom)AtomFactory.createSpecialEffectAtom(11);
        this.MeshAtom.setGUID(this.getMainAtomGuid());
        this.MeshAtom.setActive(true);
        this.MeshAtom.setDefaultValues();
        this.MeshAtom.setMeshXML(this.MeshXML);
        this.StartPosition = new SFVector3(this.getTargetPosition());
        this.EndPosition = new SFVector3(this.getTargetPosition());
        this.CurrentPosition = new SFVector3(this.StartPosition);
        this.StartPosition.add(SFVector3.multiply(this.OffsetDirection, this.StartOffset));
        this.EndPosition.add(SFVector3.multiply(this.OffsetDirection, this.EndOffset));
        this.MeshAtom.setPosition(this.StartPosition);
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
        if (this.FadeOutTimePercent >= 1.0f) {
            return;
        }
        double d = this.MessageDelegator.fcs().TotalTime - this.StartTime.TotalTime;
        float f = (float)(d / this.getDuration());
        if (f < this.FadeOutTimePercent) {
            return;
        }
        float f2 = (f - this.FadeOutTimePercent) / (1.0f - this.FadeOutTimePercent);
        if (this.NonLinearColorFade) {
            f2 *= f2;
        }
        f2 = nhd.aax(f2, 0.0f, 1.0f);
        SFColorRGBA sFColorRGBA = SFColorRGBA.newLerp(this.MeshStartColor, this.MeshEndColor, f2);
        this.MeshAtom.setDiffuseColor(sFColorRGBA);
    }

    private void checkMeshScale() {
        if (this.hasInfiniteDuration()) {
            return;
        }
        if (this.ScaleOutTimePercent >= 1.0f) {
            return;
        }
        if (this.MeshStartScale == this.MeshEndScale) {
            return;
        }
        double d = this.MessageDelegator.fcs().TotalTime - this.StartTime.TotalTime;
        float f = (float)(d / this.getDuration());
        if (f < this.ScaleOutTimePercent) {
            return;
        }
        float f2 = (f - this.ScaleOutTimePercent) / (1.0f - this.ScaleOutTimePercent);
        if (this.NonLinearScale) {
            f2 *= f2;
        }
        if (f2 > 1.0f) {
            f2 = 1.0f;
        }
        float f3 = this.MeshStartScale * (1.0f - f2) + this.MeshEndScale * f2;
        this.MeshAtom.setScale(f3);
    }

    private void checkMeshPosition() {
        if (this.hasInfiniteDuration()) {
            return;
        }
        double d = this.MessageDelegator.fcs().TotalTime - this.StartTime.TotalTime;
        float f = (float)(d / (this.getDuration() * (double)this.PercentTimeMovement));
        if (this.MeshMoveDone && f > 1.0f) {
            return;
        }
        float f2 = f;
        if (this.NonLinearMovement) {
            f2 *= f2;
        }
        if (f2 >= 1.0f) {
            this.MeshMoveDone = true;
            f2 = 1.0f;
        }
        SFVector3.lerpOut(this.StartPosition, this.EndPosition, f2, this.CurrentPosition);
        if (this.EffectRelation != null) {
            this.EffectRelation.abu(this.CurrentPosition);
        } else {
            this.MeshAtom.setPosition(this.CurrentPosition);
        }
    }

    public float getEndOffset() {
        return this.EndOffset;
    }

    public void setEndOffset(float f) {
        this.EndOffset = f;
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

    public float getMeshEndScale() {
        return this.MeshEndScale;
    }

    public void setMeshEndScale(float f) {
        this.MeshEndScale = f;
    }

    public SFColorRGBA getMeshStartColor() {
        return this.MeshStartColor;
    }

    public void setMeshStartColor(SFColorRGBA sFColorRGBA) {
        this.MeshStartColor = sFColorRGBA;
    }

    public float getMeshStartScale() {
        return this.MeshStartScale;
    }

    public void setMeshStartScale(float f) {
        this.MeshStartScale = f;
    }

    public String getMeshXML() {
        return this.MeshXML;
    }

    public void setMeshXML(String string) {
        this.MeshXML = string;
    }

    public boolean isNonLinearMovement() {
        return this.NonLinearMovement;
    }

    public void setNonLinearMovement(boolean bl) {
        this.NonLinearMovement = bl;
    }

    public boolean isNonLinearScale() {
        return this.NonLinearScale;
    }

    public void setNonLinearScale(boolean bl) {
        this.NonLinearScale = bl;
    }

    public SFVector3 getOffsetDirection() {
        return this.OffsetDirection;
    }

    public void setOffsetDirection(SFVector3 sFVector3) {
        this.OffsetDirection = sFVector3;
    }

    public float getPercentTimeMovement() {
        return this.PercentTimeMovement;
    }

    public void setPercentTimeMovement(float f) {
        this.PercentTimeMovement = f;
    }

    public float getScaleOutTimePercent() {
        return this.ScaleOutTimePercent;
    }

    public void setScaleOutTimePercent(float f) {
        this.ScaleOutTimePercent = f;
    }

    public float getStartOffset() {
        return this.StartOffset;
    }

    public void setStartOffset(float f) {
        this.StartOffset = f;
    }

    public boolean isNonLinearColorFade() {
        return this.NonLinearColorFade;
    }

    public void setNonLinearColorFade(boolean bl) {
        this.NonLinearColorFade = bl;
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

