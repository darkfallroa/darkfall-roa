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
    private kli EffectRelation = null;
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
        this.TickCreation = this.MessageDelegator.yx().TickCount;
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
        this.MeshAtom.setRotation(new jei());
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
        if (this.FadeOutTimePercent >= 1.0f) {
            return;
        }
        double d2 = this.MessageDelegator.yx().TotalTime - this.StartTime.TotalTime;
        float f2 = (float)(d2 / this.getDuration());
        if (f2 < this.FadeOutTimePercent) {
            return;
        }
        float f3 = (f2 - this.FadeOutTimePercent) / (1.0f - this.FadeOutTimePercent);
        if (this.NonLinearColorFade) {
            f3 *= f3;
        }
        f3 = izc.r(f3, 0.0f, 1.0f);
        SFColorRGBA sFColorRGBA = SFColorRGBA.newLerp(this.MeshStartColor, this.MeshEndColor, f3);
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
        double d2 = this.MessageDelegator.yx().TotalTime - this.StartTime.TotalTime;
        float f2 = (float)(d2 / this.getDuration());
        if (f2 < this.ScaleOutTimePercent) {
            return;
        }
        float f3 = (f2 - this.ScaleOutTimePercent) / (1.0f - this.ScaleOutTimePercent);
        if (this.NonLinearScale) {
            f3 *= f3;
        }
        if (f3 > 1.0f) {
            f3 = 1.0f;
        }
        float f4 = this.MeshStartScale * (1.0f - f3) + this.MeshEndScale * f3;
        this.MeshAtom.setScale(f4);
    }

    private void checkMeshPosition() {
        if (this.hasInfiniteDuration()) {
            return;
        }
        double d2 = this.MessageDelegator.yx().TotalTime - this.StartTime.TotalTime;
        float f2 = (float)(d2 / (this.getDuration() * (double)this.PercentTimeMovement));
        if (this.MeshMoveDone && f2 > 1.0f) {
            return;
        }
        float f3 = f2;
        if (this.NonLinearMovement) {
            f3 *= f3;
        }
        if (f3 >= 1.0f) {
            this.MeshMoveDone = true;
            f3 = 1.0f;
        }
        SFVector3.lerpOut(this.StartPosition, this.EndPosition, f3, this.CurrentPosition);
        if (this.EffectRelation != null) {
            this.EffectRelation.setDeltaPos(this.CurrentPosition);
        } else {
            this.MeshAtom.setPosition(this.CurrentPosition);
        }
    }

    public float getEndOffset() {
        return this.EndOffset;
    }

    public void setEndOffset(float f2) {
        this.EndOffset = f2;
    }

    public float getFadeOutTimePercent() {
        return this.FadeOutTimePercent;
    }

    public void setFadeOutTimePercent(float f2) {
        this.FadeOutTimePercent = f2;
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

    public void setMeshEndScale(float f2) {
        this.MeshEndScale = f2;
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

    public void setMeshStartScale(float f2) {
        this.MeshStartScale = f2;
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

    public void setNonLinearMovement(boolean bl2) {
        this.NonLinearMovement = bl2;
    }

    public boolean isNonLinearScale() {
        return this.NonLinearScale;
    }

    public void setNonLinearScale(boolean bl2) {
        this.NonLinearScale = bl2;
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

    public void setPercentTimeMovement(float f2) {
        this.PercentTimeMovement = f2;
    }

    public float getScaleOutTimePercent() {
        return this.ScaleOutTimePercent;
    }

    public void setScaleOutTimePercent(float f2) {
        this.ScaleOutTimePercent = f2;
    }

    public float getStartOffset() {
        return this.StartOffset;
    }

    public void setStartOffset(float f2) {
        this.StartOffset = f2;
    }

    public boolean isNonLinearColorFade() {
        return this.NonLinearColorFade;
    }

    public void setNonLinearColorFade(boolean bl2) {
        this.NonLinearColorFade = bl2;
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

