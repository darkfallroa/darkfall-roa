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

public class SFSpecialEffectMeshStacker
extends SFSpecialEffect {
    private SFSpecialEffectMeshAtom[] MeshAtoms = null;
    private dpp[] EffectRelations = null;
    private String MeshImpactEffectName = null;
    private String FinalEffectName = null;
    private String MeshXML = null;
    private float FadeOutTimePercent = 0.9f;
    private float MeshAnimateTime = 0.0f;
    private SFColorRGBA MeshStartColor = null;
    private SFColorRGBA MeshEndColor = null;
    private float MeshStartScale = 1.0f;
    private float MeshEndScale = 1.0f;
    private boolean NonLinearAnimation = true;
    private boolean StartAnimationWithEndColor = true;
    private SFVector3 MeshStartRotation = null;
    private SFVector3 MeshEndRotation = null;
    private SFVector3 MeshStartPosition = null;
    private SFVector3 MeshEndPosition = null;
    private SFVector3 MeshOffsetRotation = null;
    private SFVector3 MeshOffsetPosition = null;
    private int NumberOfMeshes = 0;
    private int ActiveMeshNumber = 0;
    private boolean MeshActivated = false;
    private double CurrentMeshStartTime = 0.0;
    private nir CurrentMeshStartRotation = null;
    private nir CurrentMeshEndRotation = null;
    private SFVector3 CurrentMeshStartPosition = null;
    private SFVector3 CurrentMeshEndPosition = null;

    SFSpecialEffectMeshStacker() {
        this.EffectClassType = 59;
    }

    @Override
    protected void doTickSpecialEffect() {
        super.doTickSpecialEffect();
        this.checkRelations();
        this.checkPositions();
        this.checkMeshFadeOut();
    }

    @Override
    protected void cleanUpSpecialEffect() {
        super.cleanUpSpecialEffect();
        this.removeMeshes();
    }

    @Override
    protected int getMainEffectObjectType() {
        return 1;
    }

    @Override
    protected void initializeSpecialEffect() {
        super.initializeSpecialEffect();
        this.createMeshes();
    }

    @Override
    protected void copyValues(SFSpecialEffect sFSpecialEffect) {
        super.copyValues(sFSpecialEffect);
        SFSpecialEffectMeshStacker sFSpecialEffectMeshStacker = (SFSpecialEffectMeshStacker)sFSpecialEffect;
        sFSpecialEffectMeshStacker.MeshImpactEffectName = this.MeshImpactEffectName;
        sFSpecialEffectMeshStacker.FinalEffectName = this.FinalEffectName;
        sFSpecialEffectMeshStacker.MeshXML = this.MeshXML;
        sFSpecialEffectMeshStacker.FadeOutTimePercent = this.FadeOutTimePercent;
        sFSpecialEffectMeshStacker.MeshAnimateTime = this.MeshAnimateTime;
        sFSpecialEffectMeshStacker.MeshStartColor = this.MeshStartColor;
        sFSpecialEffectMeshStacker.MeshEndColor = this.MeshEndColor;
        sFSpecialEffectMeshStacker.MeshStartScale = this.MeshStartScale;
        sFSpecialEffectMeshStacker.MeshEndScale = this.MeshEndScale;
        sFSpecialEffectMeshStacker.NonLinearAnimation = this.NonLinearAnimation;
        sFSpecialEffectMeshStacker.MeshStartRotation = this.MeshStartRotation;
        sFSpecialEffectMeshStacker.MeshEndRotation = this.MeshEndRotation;
        sFSpecialEffectMeshStacker.MeshStartPosition = this.MeshStartPosition;
        sFSpecialEffectMeshStacker.MeshEndPosition = this.MeshEndPosition;
        sFSpecialEffectMeshStacker.MeshOffsetRotation = this.MeshOffsetRotation;
        sFSpecialEffectMeshStacker.MeshOffsetPosition = this.MeshOffsetPosition;
        sFSpecialEffectMeshStacker.NumberOfMeshes = this.NumberOfMeshes;
        sFSpecialEffectMeshStacker.StartAnimationWithEndColor = this.StartAnimationWithEndColor;
    }

    @Override
    public void setDefaultValues() {
        this.MeshImpactEffectName = "";
        this.FinalEffectName = "";
        this.MeshXML = "";
        this.FadeOutTimePercent = 0.9f;
        this.MeshAnimateTime = 0.5f;
        this.MeshStartColor = SFColorRGBA.BRIGHT_WHITE;
        this.MeshEndColor = SFColorRGBA.BRIGHT_WHITE_TRANSPARENT;
        this.MeshStartScale = 1.0f;
        this.MeshEndScale = 1.0f;
        this.NonLinearAnimation = true;
        this.MeshStartRotation = new SFVector3();
        this.MeshEndRotation = new SFVector3();
        this.MeshStartPosition = new SFVector3(0.0f, -2.0f, 0.0f);
        this.MeshEndPosition = new SFVector3();
        this.MeshOffsetRotation = new SFVector3();
        this.MeshOffsetPosition = new SFVector3(0.0f, 0.5f, 0.0f);
        this.NumberOfMeshes = 2;
        this.StartAnimationWithEndColor = true;
    }

    private void createMeshes() {
        this.MeshAtoms = new SFSpecialEffectMeshAtom[this.NumberOfMeshes];
        for (int i = 0; i < this.NumberOfMeshes; ++i) {
            this.MeshAtoms[i] = this.createMesh(i);
        }
    }

    private SFSpecialEffectMeshAtom createMesh(int n) {
        SFSpecialEffectMeshAtom sFSpecialEffectMeshAtom = null;
        sFSpecialEffectMeshAtom = (SFSpecialEffectMeshAtom)AtomFactory.createSpecialEffectAtom(11);
        if (n == 0) {
            sFSpecialEffectMeshAtom.setGUID(this.getMainAtomGuid());
        } else {
            sFSpecialEffectMeshAtom.setGUID(this.getNewEffectGuid());
        }
        sFSpecialEffectMeshAtom.setActive(true);
        sFSpecialEffectMeshAtom.setDefaultValues();
        sFSpecialEffectMeshAtom.setMeshXML(this.MeshXML);
        SFVector3 sFVector3 = new SFVector3(this.getTargetPosition());
        sFVector3.add(this.MeshStartPosition);
        sFVector3.add(SFVector3.multiply(this.MeshOffsetPosition, n));
        sFSpecialEffectMeshAtom.setPosition(sFVector3);
        sFSpecialEffectMeshAtom.setRotation(new nir(this.MeshStartRotation));
        if (this.StartAnimationWithEndColor) {
            sFSpecialEffectMeshAtom.setDiffuseColor(this.MeshEndColor);
        } else {
            sFSpecialEffectMeshAtom.setDiffuseColor(this.MeshStartColor);
        }
        if (this.MeshStartScale != 1.0f) {
            sFSpecialEffectMeshAtom.setScale(this.MeshStartScale);
        }
        this.MessageDelegator.aaa(sFSpecialEffectMeshAtom);
        return sFSpecialEffectMeshAtom;
    }

    private void checkRelations() {
        if (!this.isRelationEffect()) {
            return;
        }
        if (this.EffectRelations != null) {
            return;
        }
        if (this.MeshAtoms.length == 0) {
            return;
        }
        if (!this.MeshAtoms[0].isResourceAssembledOK()) {
            return;
        }
        this.EffectRelations = new dpp[this.NumberOfMeshes];
        for (int i = 0; i < this.NumberOfMeshes; ++i) {
            this.EffectRelations[i] = this.createRelation(i, this.MeshAtoms[i]);
        }
    }

    private dpp createRelation(int n, SFSpecialEffectMeshAtom sFSpecialEffectMeshAtom) {
        dpp dpp2 = this.setupPositionalRelation(this.getTargetObjectGUID(), sFSpecialEffectMeshAtom.getGUID(), this.getMainEffectObjectType());
        SFVector3 sFVector3 = new SFVector3(this.MeshStartPosition);
        sFVector3.add(SFVector3.multiply(this.MeshOffsetPosition, n));
        dpp2.abu(sFVector3);
        dpp2.aac(new nir(this.MeshStartRotation));
        return dpp2;
    }

    private void checkPositions() {
        SFVector3 sFVector3;
        if (this.MeshAtoms.length == 0) {
            return;
        }
        if (this.ActiveMeshNumber < 0) {
            return;
        }
        SFSpecialEffectMeshAtom sFSpecialEffectMeshAtom = this.MeshAtoms[this.ActiveMeshNumber];
        assert (sFSpecialEffectMeshAtom != null);
        if (!sFSpecialEffectMeshAtom.isResourceAssembledOK()) {
            return;
        }
        if (!this.MeshActivated) {
            sFSpecialEffectMeshAtom.setDiffuseColor(this.MeshStartColor);
            this.MeshActivated = true;
            this.CurrentMeshStartTime = this.MessageDelegator.fcs().TotalTime;
            this.CurrentMeshStartRotation = new nir(this.MeshStartRotation);
            sFVector3 = new SFVector3(this.MeshEndRotation);
            sFVector3.add(SFVector3.multiply(this.MeshOffsetRotation, this.ActiveMeshNumber));
            this.CurrentMeshEndRotation = new nir(sFVector3);
            this.CurrentMeshStartPosition = new SFVector3(this.MeshStartPosition);
            this.CurrentMeshStartPosition.add(SFVector3.multiply(this.MeshOffsetPosition, this.ActiveMeshNumber));
            this.CurrentMeshEndPosition = new SFVector3(this.MeshEndPosition);
            this.CurrentMeshEndPosition.add(SFVector3.multiply(this.MeshOffsetPosition, this.ActiveMeshNumber));
        }
        if (this.CurrentMeshStartTime + (double)this.MeshAnimateTime <= this.MessageDelegator.fcs().TotalTime) {
            if (this.MeshStartScale != this.MeshEndScale) {
                sFSpecialEffectMeshAtom.setScale(this.MeshEndScale);
            }
            this.updateMeshPositionRotation(this.ActiveMeshNumber, this.CurrentMeshEndPosition, this.CurrentMeshEndRotation);
            sFVector3 = new SFVector3(this.CurrentMeshEndPosition);
            sFVector3.add(this.getTargetPosition());
            this.MeshActivated = false;
            if (this.isRelationEffect()) {
                this.startGenericRelationEffect(this.MeshImpactEffectName, sFVector3, this.getTargetObjectGUID());
            } else {
                this.startGenericMainEffect(this.MeshImpactEffectName, sFVector3);
            }
            ++this.ActiveMeshNumber;
            if (this.ActiveMeshNumber >= this.NumberOfMeshes) {
                if (this.isRelationEffect()) {
                    this.startGenericRelationEffect(this.FinalEffectName, sFVector3, this.getTargetObjectGUID());
                } else {
                    this.startGenericMainEffect(this.FinalEffectName, sFVector3);
                }
                this.ActiveMeshNumber = -1;
            }
        } else {
            float f = (float)(this.MessageDelegator.fcs().TotalTime - this.CurrentMeshStartTime) / this.MeshAnimateTime;
            if (this.NonLinearAnimation) {
                f *= f;
            }
            if (f > 1.0f) {
                f = 1.0f;
            } else if (f < 0.0f) {
                f = 0.0f;
            }
            SFVector3 sFVector32 = SFVector3.lerp(this.CurrentMeshStartPosition, this.CurrentMeshEndPosition, f);
            nir nir2 = nir.aab(this.CurrentMeshStartRotation, this.CurrentMeshEndRotation, f);
            this.updateMeshPositionRotation(this.ActiveMeshNumber, sFVector32, nir2);
            if (this.MeshStartScale != this.MeshEndScale) {
                sFSpecialEffectMeshAtom.setScale(nfu.lerp(this.MeshStartScale, this.MeshEndScale, f));
            }
        }
    }

    private void updateMeshPositionRotation(int n, SFVector3 sFVector3, nir nir2) {
        SFSpecialEffectMeshAtom sFSpecialEffectMeshAtom = this.MeshAtoms[n];
        if (this.isRelationEffect()) {
            dpp dpp2 = this.EffectRelations[n];
            dpp2.abu(sFVector3);
            dpp2.aac(nir2);
        } else {
            SFVector3 sFVector32 = new SFVector3(sFVector3);
            sFVector32.add(this.getTargetPosition());
            sFSpecialEffectMeshAtom.setPosition(sFVector32);
            sFSpecialEffectMeshAtom.setRotation(nir2);
        }
    }

    private void checkMeshFadeOut() {
        if (this.hasInfiniteDuration()) {
            return;
        }
        if (this.MeshAtoms == null) {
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
            for (int i = 0; i < this.MeshAtoms.length; ++i) {
                SFSpecialEffectMeshAtom sFSpecialEffectMeshAtom = this.MeshAtoms[i];
                sFSpecialEffectMeshAtom.setDiffuseColor(sFColorRGBA);
            }
        }
    }

    private void removeMeshes() {
        if (this.MeshAtoms == null) {
            return;
        }
        for (int i = 0; i < this.MeshAtoms.length; ++i) {
            SFSpecialEffectMeshAtom sFSpecialEffectMeshAtom = this.MeshAtoms[i];
            if (sFSpecialEffectMeshAtom == null) continue;
            sFSpecialEffectMeshAtom.getSpecialEffectAtomGarbageCollector().setAtomScheduledForRemoval(sFSpecialEffectMeshAtom);
        }
        this.MeshAtoms = null;
    }

    public float getFadeOutTimePercent() {
        return this.FadeOutTimePercent;
    }

    public void setFadeOutTimePercent(float f) {
        this.FadeOutTimePercent = f;
    }

    public String getFinalEffectName() {
        return this.FinalEffectName;
    }

    public void setFinalEffectName(String string) {
        this.FinalEffectName = string;
    }

    public float getMeshAnimateTime() {
        return this.MeshAnimateTime;
    }

    public void setMeshAnimateTime(float f) {
        this.MeshAnimateTime = f;
    }

    public SFColorRGBA getMeshEndColor() {
        return this.MeshEndColor;
    }

    public void setMeshEndColor(SFColorRGBA sFColorRGBA) {
        this.MeshEndColor = sFColorRGBA;
    }

    public SFVector3 getMeshEndPosition() {
        return this.MeshEndPosition;
    }

    public void setMeshEndPosition(SFVector3 sFVector3) {
        this.MeshEndPosition = sFVector3;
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

    public void setMeshEndScale(float f) {
        this.MeshEndScale = f;
    }

    public String getMeshImpactEffectName() {
        return this.MeshImpactEffectName;
    }

    public void setMeshImpactEffectName(String string) {
        this.MeshImpactEffectName = string;
    }

    public SFVector3 getMeshOffsetPosition() {
        return this.MeshOffsetPosition;
    }

    public void setMeshOffsetPosition(SFVector3 sFVector3) {
        this.MeshOffsetPosition = sFVector3;
    }

    public SFVector3 getMeshOffsetRotation() {
        return this.MeshOffsetRotation;
    }

    public void setMeshOffsetRotation(SFVector3 sFVector3) {
        this.MeshOffsetRotation = sFVector3;
    }

    public SFColorRGBA getMeshStartColor() {
        return this.MeshStartColor;
    }

    public void setMeshStartColor(SFColorRGBA sFColorRGBA) {
        this.MeshStartColor = sFColorRGBA;
    }

    public SFVector3 getMeshStartPosition() {
        return this.MeshStartPosition;
    }

    public void setMeshStartPosition(SFVector3 sFVector3) {
        this.MeshStartPosition = sFVector3;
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

    public void setMeshStartScale(float f) {
        this.MeshStartScale = f;
    }

    public String getMeshXML() {
        return this.MeshXML;
    }

    public void setMeshXML(String string) {
        this.MeshXML = string;
    }

    public boolean isNonLinearAnimation() {
        return this.NonLinearAnimation;
    }

    public void setNonLinearAnimation(boolean bl) {
        this.NonLinearAnimation = bl;
    }

    public int getNumberOfMeshes() {
        return this.NumberOfMeshes;
    }

    public void setNumberOfMeshes(int n) {
        this.NumberOfMeshes = n;
    }

    public boolean isStartAnimationWithEndColor() {
        return this.StartAnimationWithEndColor;
    }

    public void setStartAnimationWithEndColor(boolean bl) {
        this.StartAnimationWithEndColor = bl;
    }

    @Override
    public SFSpecialEffectAtom getAtom(int n) {
        if (this.MeshAtoms == null) {
            return null;
        }
        return this.MeshAtoms[n];
    }

    @Override
    public int getAtomCount() {
        if (this.MeshAtoms == null) {
            return 0;
        }
        return this.MeshAtoms.length;
    }
}

