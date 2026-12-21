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

public class SFSpecialEffectMeshBezierStacker
extends SFSpecialEffect {
    private String MeshImpactEffectName = null;
    private String FinalEffectName = null;
    private String MeshRelationEffectName = null;
    private String MeshStartEffectName = null;
    private float FadeOutTimePercent = 0.9f;
    private String MeshXML1 = null;
    private String MeshXML2 = null;
    private String MeshXML3 = null;
    private String MeshXML4 = null;
    private String MeshXML5 = null;
    private boolean UseRandomMeshXML = false;
    private SFColorRGBA MeshColor1 = null;
    private SFColorRGBA MeshColor2 = null;
    private SFColorRGBA MeshColor3 = null;
    private boolean NonLinearAnimation = true;
    private boolean StartAnimationWithTransparentColor = true;
    private boolean UseRandomRotationOfStartPosition = false;
    private float MaxMeshAnimateTime = 0.5f;
    private float MinMeshAnimateTime = 0.5f;
    private float MaxWaitTime = 0.5f;
    private float MinWaitTime = 0.5f;
    private SFVector3 MinStartPosition = null;
    private SFVector3 MaxStartPosition = null;
    private SFVector3 MinMidPosition = null;
    private SFVector3 MaxMidPosition = null;
    private SFVector3 MinEndPosition = null;
    private SFVector3 MaxEndPosition = null;
    private SFVector3 MinStartRotation = null;
    private SFVector3 MaxStartRotation = null;
    private SFVector3 MinMidRotation = null;
    private SFVector3 MaxMidRotation = null;
    private SFVector3 MinEndRotation = null;
    private SFVector3 MaxEndRotation = null;
    private float MinStartScale = 1.0f;
    private float MaxStartScale = 1.0f;
    private float MinMidScale = 1.0f;
    private float MaxMidScale = 1.0f;
    private float MinEndScale = 1.0f;
    private float MaxEndScale = 1.0f;
    private boolean LerpFinalScale = false;
    private boolean LerpFinalRotation = false;
    private boolean LerpFinalPosition = false;
    private float LerpFinalFrequency = 1.0f;
    private boolean UseRandomPositionValuesForEachMeshIndividually = true;
    private boolean UseOffsetPositionOnStartPosition = false;
    private boolean UseOffsetPositionOnMidPosition = false;
    private boolean UseOffsetPositionOnEndPosition = false;
    private boolean UseOffsetRotationOnStartRotation = false;
    private boolean UseOffsetRotationOnMidRotation = false;
    private boolean UseOffsetRotationOnEndRotation = false;
    private SFVector3 MeshOffsetRotation = null;
    private SFVector3 MeshOffsetPosition = null;
    private float MeshStartScaleExtra = 0.0f;
    private float MeshMidScaleExtra = 0.0f;
    private float MeshEndScaleExtra = 0.1f;
    private int NumberOfMeshes = 0;
    private SFSpecialEffectMeshAtom[] MeshAtoms = null;
    private kli[] EffectRelations = null;
    private double[] CurrentMeshStartTime = null;
    private double[] CurrentMeshAnimateTime = null;
    private jei[] CurrentMeshStartRotation = null;
    private jei[] CurrentMeshMidRotation = null;
    private jei[] CurrentMeshEndRotation = null;
    private SFVector3[] CurrentMeshStartPosition = null;
    private SFVector3[] CurrentMeshMidPosition = null;
    private SFVector3[] CurrentMeshEndPosition = null;
    private float[] CurrentMeshStartScale = null;
    private float[] CurrentMeshMidScale = null;
    private float[] CurrentMeshEndScale = null;
    private String[] CurrentMeshXML = null;
    private boolean[] CurrentMeshActivated = null;
    private boolean[] CurrentMeshFinalized = null;
    private double[] CurrentMeshFinalTimeSeed = null;
    private boolean AllMeshesDone = false;

    SFSpecialEffectMeshBezierStacker() {
        this.EffectClassType = 78;
    }

    private String getMeshXML(int n2) {
        switch (n2) {
            case 0: {
                return this.MeshXML1;
            }
            case 1: {
                return this.MeshXML2;
            }
            case 2: {
                return this.MeshXML3;
            }
            case 3: {
                return this.MeshXML4;
            }
            case 4: {
                return this.MeshXML5;
            }
        }
        return this.MeshXML1;
    }

    private void checkInitialConditions() {
        int n2;
        if (this.NumberOfMeshes <= 0) {
            return;
        }
        this.CurrentMeshStartTime = new double[this.NumberOfMeshes];
        this.CurrentMeshAnimateTime = new double[this.NumberOfMeshes];
        this.CurrentMeshStartRotation = new jei[this.NumberOfMeshes];
        this.CurrentMeshMidRotation = new jei[this.NumberOfMeshes];
        this.CurrentMeshEndRotation = new jei[this.NumberOfMeshes];
        this.CurrentMeshStartPosition = new SFVector3[this.NumberOfMeshes];
        this.CurrentMeshMidPosition = new SFVector3[this.NumberOfMeshes];
        this.CurrentMeshEndPosition = new SFVector3[this.NumberOfMeshes];
        this.CurrentMeshStartScale = new float[this.NumberOfMeshes];
        this.CurrentMeshMidScale = new float[this.NumberOfMeshes];
        this.CurrentMeshEndScale = new float[this.NumberOfMeshes];
        this.CurrentMeshXML = new String[this.NumberOfMeshes];
        this.CurrentMeshActivated = new boolean[this.NumberOfMeshes];
        this.CurrentMeshFinalized = new boolean[this.NumberOfMeshes];
        this.CurrentMeshFinalTimeSeed = new double[this.NumberOfMeshes];
        int n3 = 1;
        if (this.MeshXML2 != null && !this.MeshXML2.equalsIgnoreCase("")) {
            ++n3;
            if (this.MeshXML3 != null && !this.MeshXML3.equalsIgnoreCase("")) {
                ++n3;
                if (this.MeshXML4 != null && !this.MeshXML4.equalsIgnoreCase("")) {
                    ++n3;
                    if (this.MeshXML5 != null && !this.MeshXML5.equalsIgnoreCase("")) {
                        ++n3;
                    }
                }
            }
        }
        this.AllMeshesDone = false;
        for (n2 = 0; n2 < this.NumberOfMeshes; ++n2) {
            Object object;
            this.CurrentMeshActivated[n2] = false;
            this.CurrentMeshFinalized[n2] = false;
            this.CurrentMeshStartTime[n2] = n2 == 0 ? this.StartTime.TotalTime : this.StartTime.TotalTime + (double)(izc.A(this.MinWaitTime, this.MaxWaitTime) * (float)n2);
            this.CurrentMeshAnimateTime[n2] = izc.A(this.MinMeshAnimateTime, this.MaxMeshAnimateTime);
            SFVector3 sFVector3 = new SFVector3(this.MeshOffsetRotation);
            sFVector3.multiply(n2);
            jei jei2 = new jei(sFVector3);
            this.CurrentMeshStartRotation[n2] = new jei(SFVector3.getRandomVectorFromMinMax(this.MinStartRotation, this.MaxStartRotation));
            if (this.UseOffsetRotationOnStartRotation) {
                this.CurrentMeshStartRotation[n2].P(jei2);
            }
            this.CurrentMeshMidRotation[n2] = new jei(SFVector3.getRandomVectorFromMinMax(this.MinMidRotation, this.MaxMidRotation));
            if (this.UseOffsetRotationOnMidRotation) {
                this.CurrentMeshMidRotation[n2].P(jei2);
            }
            this.CurrentMeshEndRotation[n2] = new jei(SFVector3.getRandomVectorFromMinMax(this.MinEndRotation, this.MaxEndRotation));
            if (this.UseOffsetRotationOnEndRotation) {
                this.CurrentMeshEndRotation[n2].P(jei2);
            }
            this.CurrentMeshStartScale[n2] = izc.A(this.MinStartScale, this.MaxStartScale) + this.MeshStartScaleExtra * (float)n2;
            this.CurrentMeshMidScale[n2] = izc.A(this.MinMidScale, this.MaxMidScale) + this.MeshMidScaleExtra * (float)n2;
            this.CurrentMeshEndScale[n2] = izc.A(this.MinEndScale, this.MaxEndScale) + this.MeshEndScaleExtra * (float)n2;
            this.CurrentMeshXML[n2] = !this.UseRandomMeshXML ? ((object = this.getMeshXML(n2)) != null && !((String)object).equalsIgnoreCase("") ? object : this.MeshXML1) : this.getMeshXML(izc.bJ(0, n3));
            sFVector3 = new SFVector3(this.MeshOffsetPosition);
            sFVector3.multiply(n2);
            this.CurrentMeshStartPosition[n2] = SFVector3.getRandomVectorFromMinMax(this.MinStartPosition, this.MaxStartPosition);
            if (this.UseOffsetPositionOnStartPosition) {
                this.CurrentMeshStartPosition[n2].add(sFVector3);
            }
            if (this.UseRandomRotationOfStartPosition) {
                object = new jei(0.0f, (float)(Math.PI * 2 * Math.random()), 0.0f);
                this.CurrentMeshStartPosition[n2] = ((jei)object).cx(this.CurrentMeshStartPosition[n2]);
            }
            this.CurrentMeshMidPosition[n2] = SFVector3.getRandomVectorFromMinMax(this.MinMidPosition, this.MaxMidPosition);
            if (this.UseOffsetPositionOnMidPosition) {
                this.CurrentMeshMidPosition[n2].add(sFVector3);
            }
            this.CurrentMeshEndPosition[n2] = SFVector3.getRandomVectorFromMinMax(this.MinEndPosition, this.MaxEndPosition);
            if (!this.UseOffsetPositionOnEndPosition) continue;
            this.CurrentMeshEndPosition[n2].add(sFVector3);
        }
        if (!this.UseRandomPositionValuesForEachMeshIndividually) {
            for (n2 = 1; n2 < this.NumberOfMeshes; ++n2) {
                this.CurrentMeshStartPosition[n2] = this.CurrentMeshStartPosition[0];
                this.CurrentMeshMidPosition[n2] = this.CurrentMeshMidPosition[0];
            }
        }
    }

    @Override
    protected void doTickSpecialEffect() {
        super.doTickSpecialEffect();
        this.checkRelations();
        this.checkPositions();
        this.checkFinals();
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
        this.checkInitialConditions();
        this.createMeshes();
    }

    @Override
    protected void copyValues(SFSpecialEffect sFSpecialEffect) {
        super.copyValues(sFSpecialEffect);
        SFSpecialEffectMeshBezierStacker sFSpecialEffectMeshBezierStacker = (SFSpecialEffectMeshBezierStacker)sFSpecialEffect;
        sFSpecialEffectMeshBezierStacker.MeshImpactEffectName = this.MeshImpactEffectName;
        sFSpecialEffectMeshBezierStacker.FinalEffectName = this.FinalEffectName;
        sFSpecialEffectMeshBezierStacker.MeshRelationEffectName = this.MeshRelationEffectName;
        sFSpecialEffectMeshBezierStacker.MeshStartEffectName = this.MeshStartEffectName;
        sFSpecialEffectMeshBezierStacker.FadeOutTimePercent = this.FadeOutTimePercent;
        sFSpecialEffectMeshBezierStacker.MeshXML1 = this.MeshXML1;
        sFSpecialEffectMeshBezierStacker.MeshXML2 = this.MeshXML2;
        sFSpecialEffectMeshBezierStacker.MeshXML3 = this.MeshXML3;
        sFSpecialEffectMeshBezierStacker.MeshXML4 = this.MeshXML4;
        sFSpecialEffectMeshBezierStacker.MeshXML5 = this.MeshXML5;
        sFSpecialEffectMeshBezierStacker.UseRandomMeshXML = false;
        sFSpecialEffectMeshBezierStacker.MeshColor1 = this.MeshColor1;
        sFSpecialEffectMeshBezierStacker.MeshColor2 = this.MeshColor2;
        sFSpecialEffectMeshBezierStacker.MeshColor3 = this.MeshColor3;
        sFSpecialEffectMeshBezierStacker.NonLinearAnimation = this.NonLinearAnimation;
        sFSpecialEffectMeshBezierStacker.StartAnimationWithTransparentColor = this.StartAnimationWithTransparentColor;
        sFSpecialEffectMeshBezierStacker.UseRandomRotationOfStartPosition = this.UseRandomRotationOfStartPosition;
        sFSpecialEffectMeshBezierStacker.MaxMeshAnimateTime = this.MaxMeshAnimateTime;
        sFSpecialEffectMeshBezierStacker.MinMeshAnimateTime = this.MinMeshAnimateTime;
        sFSpecialEffectMeshBezierStacker.MaxWaitTime = this.MaxWaitTime;
        sFSpecialEffectMeshBezierStacker.MinWaitTime = this.MinWaitTime;
        sFSpecialEffectMeshBezierStacker.MinStartPosition = this.MinStartPosition;
        sFSpecialEffectMeshBezierStacker.MaxStartPosition = this.MaxStartPosition;
        sFSpecialEffectMeshBezierStacker.MinMidPosition = this.MinMidPosition;
        sFSpecialEffectMeshBezierStacker.MaxMidPosition = this.MaxMidPosition;
        sFSpecialEffectMeshBezierStacker.MinEndPosition = this.MinEndPosition;
        sFSpecialEffectMeshBezierStacker.MaxEndPosition = this.MaxEndPosition;
        sFSpecialEffectMeshBezierStacker.MinStartRotation = this.MinStartRotation;
        sFSpecialEffectMeshBezierStacker.MaxStartRotation = this.MaxStartRotation;
        sFSpecialEffectMeshBezierStacker.MinMidRotation = this.MinMidRotation;
        sFSpecialEffectMeshBezierStacker.MaxMidRotation = this.MaxMidRotation;
        sFSpecialEffectMeshBezierStacker.MinEndRotation = this.MinEndRotation;
        sFSpecialEffectMeshBezierStacker.MaxEndRotation = this.MaxEndRotation;
        sFSpecialEffectMeshBezierStacker.MinStartScale = this.MinStartScale;
        sFSpecialEffectMeshBezierStacker.MaxStartScale = this.MaxStartScale;
        sFSpecialEffectMeshBezierStacker.MinMidScale = this.MinMidScale;
        sFSpecialEffectMeshBezierStacker.MaxMidScale = this.MaxMidScale;
        sFSpecialEffectMeshBezierStacker.MinEndScale = this.MinEndScale;
        sFSpecialEffectMeshBezierStacker.MaxEndScale = this.MaxEndScale;
        sFSpecialEffectMeshBezierStacker.UseRandomPositionValuesForEachMeshIndividually = this.UseRandomPositionValuesForEachMeshIndividually;
        sFSpecialEffectMeshBezierStacker.UseOffsetPositionOnStartPosition = this.UseOffsetPositionOnStartPosition;
        sFSpecialEffectMeshBezierStacker.UseOffsetPositionOnMidPosition = this.UseOffsetPositionOnMidPosition;
        sFSpecialEffectMeshBezierStacker.UseOffsetPositionOnEndPosition = this.UseOffsetPositionOnEndPosition;
        sFSpecialEffectMeshBezierStacker.UseOffsetRotationOnStartRotation = this.UseOffsetRotationOnStartRotation;
        sFSpecialEffectMeshBezierStacker.UseOffsetRotationOnMidRotation = this.UseOffsetRotationOnMidRotation;
        sFSpecialEffectMeshBezierStacker.UseOffsetRotationOnEndRotation = this.UseOffsetRotationOnEndRotation;
        sFSpecialEffectMeshBezierStacker.MeshOffsetRotation = this.MeshOffsetRotation;
        sFSpecialEffectMeshBezierStacker.MeshOffsetPosition = this.MeshOffsetPosition;
        sFSpecialEffectMeshBezierStacker.MeshStartScaleExtra = this.MeshStartScaleExtra;
        sFSpecialEffectMeshBezierStacker.MeshMidScaleExtra = this.MeshMidScaleExtra;
        sFSpecialEffectMeshBezierStacker.MeshEndScaleExtra = this.MeshEndScaleExtra;
        sFSpecialEffectMeshBezierStacker.NumberOfMeshes = this.NumberOfMeshes;
        sFSpecialEffectMeshBezierStacker.LerpFinalScale = this.LerpFinalScale;
        sFSpecialEffectMeshBezierStacker.LerpFinalRotation = this.LerpFinalRotation;
        sFSpecialEffectMeshBezierStacker.LerpFinalPosition = this.LerpFinalPosition;
        sFSpecialEffectMeshBezierStacker.LerpFinalFrequency = this.LerpFinalFrequency;
    }

    @Override
    public void setDefaultValues() {
        this.MeshImpactEffectName = null;
        this.FinalEffectName = null;
        this.MeshRelationEffectName = null;
        this.MeshStartEffectName = null;
        this.FadeOutTimePercent = 0.9f;
        this.MeshXML1 = null;
        this.MeshXML2 = null;
        this.MeshXML3 = null;
        this.MeshXML4 = null;
        this.MeshXML5 = null;
        this.UseRandomMeshXML = false;
        this.MeshColor1 = SFColorRGBA.BRIGHT_WHITE;
        this.MeshColor2 = SFColorRGBA.BRIGHT_WHITE;
        this.MeshColor3 = SFColorRGBA.BRIGHT_WHITE;
        this.NonLinearAnimation = true;
        this.StartAnimationWithTransparentColor = true;
        this.UseRandomRotationOfStartPosition = false;
        this.MaxMeshAnimateTime = 0.5f;
        this.MinMeshAnimateTime = 0.5f;
        this.MaxWaitTime = 0.5f;
        this.MinWaitTime = 0.5f;
        this.MinStartPosition = new SFVector3();
        this.MaxStartPosition = new SFVector3();
        this.MinMidPosition = new SFVector3();
        this.MaxMidPosition = new SFVector3();
        this.MinEndPosition = new SFVector3();
        this.MaxEndPosition = new SFVector3();
        this.MinStartRotation = new SFVector3();
        this.MaxStartRotation = new SFVector3();
        this.MinMidRotation = new SFVector3();
        this.MaxMidRotation = new SFVector3();
        this.MinEndRotation = new SFVector3();
        this.MaxEndRotation = new SFVector3();
        this.MinStartScale = 1.0f;
        this.MaxStartScale = 1.0f;
        this.MinMidScale = 1.0f;
        this.MaxMidScale = 1.0f;
        this.MinEndScale = 1.0f;
        this.MaxEndScale = 1.0f;
        this.UseRandomPositionValuesForEachMeshIndividually = true;
        this.UseOffsetPositionOnStartPosition = false;
        this.UseOffsetPositionOnMidPosition = false;
        this.UseOffsetPositionOnEndPosition = true;
        this.UseOffsetRotationOnStartRotation = false;
        this.UseOffsetRotationOnMidRotation = false;
        this.UseOffsetRotationOnEndRotation = true;
        this.MeshOffsetRotation = new SFVector3();
        this.MeshOffsetPosition = new SFVector3();
        this.MeshStartScaleExtra = 0.0f;
        this.MeshMidScaleExtra = 0.0f;
        this.MeshEndScaleExtra = 0.1f;
        this.NumberOfMeshes = 1;
        this.LerpFinalScale = false;
        this.LerpFinalRotation = false;
        this.LerpFinalPosition = false;
        this.LerpFinalFrequency = 1.0f;
    }

    private void createMeshes() {
        this.MeshAtoms = new SFSpecialEffectMeshAtom[this.NumberOfMeshes];
        for (int i2 = 0; i2 < this.NumberOfMeshes; ++i2) {
            this.MeshAtoms[i2] = this.createMesh(i2);
        }
    }

    private SFSpecialEffectMeshAtom createMesh(int n2) {
        SFSpecialEffectMeshAtom sFSpecialEffectMeshAtom = null;
        sFSpecialEffectMeshAtom = (SFSpecialEffectMeshAtom)AtomFactory.createSpecialEffectAtom(11);
        if (n2 == 0) {
            sFSpecialEffectMeshAtom.setGUID(this.getMainAtomGuid());
        } else {
            sFSpecialEffectMeshAtom.setGUID(this.getNewEffectGuid());
        }
        sFSpecialEffectMeshAtom.setActive(true);
        sFSpecialEffectMeshAtom.setDefaultValues();
        sFSpecialEffectMeshAtom.setMeshXML(this.CurrentMeshXML[n2]);
        SFVector3 sFVector3 = new SFVector3(this.getTargetPosition());
        sFVector3.add(this.CurrentMeshStartPosition[n2]);
        sFSpecialEffectMeshAtom.setPosition(sFVector3);
        sFSpecialEffectMeshAtom.setRotation(this.CurrentMeshStartRotation[n2]);
        if (this.StartAnimationWithTransparentColor) {
            SFColorRGBA sFColorRGBA = new SFColorRGBA(this.MeshColor1.r, this.MeshColor1.g, this.MeshColor1.b, 0.0f);
            sFSpecialEffectMeshAtom.setDiffuseColor(sFColorRGBA);
        } else {
            sFSpecialEffectMeshAtom.setDiffuseColor(this.MeshColor1);
        }
        if (this.CurrentMeshStartScale[n2] != 1.0f) {
            sFSpecialEffectMeshAtom.setScale(this.CurrentMeshStartScale[n2]);
        }
        this.MessageDelegator.a(sFSpecialEffectMeshAtom);
        return sFSpecialEffectMeshAtom;
    }

    private void checkRelations() {
        int n2;
        if (!this.isRelationEffect()) {
            return;
        }
        if (this.EffectRelations != null) {
            return;
        }
        if (this.MeshAtoms.length == 0) {
            return;
        }
        boolean bl2 = true;
        for (n2 = 0; n2 < this.NumberOfMeshes; ++n2) {
            if (this.MeshAtoms[n2].isResourceAssembledOK()) continue;
            bl2 = false;
            break;
        }
        if (!bl2) {
            return;
        }
        this.EffectRelations = new kli[this.NumberOfMeshes];
        for (n2 = 0; n2 < this.NumberOfMeshes; ++n2) {
            this.EffectRelations[n2] = this.createRelation(n2, this.MeshAtoms[n2]);
        }
    }

    private kli createRelation(int n2, SFSpecialEffectMeshAtom sFSpecialEffectMeshAtom) {
        kli kli2 = this.setupPositionalRelation(this.getTargetObjectGUID(), sFSpecialEffectMeshAtom.getGUID(), this.getMainEffectObjectType());
        kli2.setDeltaPos(this.CurrentMeshStartPosition[n2]);
        kli2.setDeltaRot(this.CurrentMeshStartRotation[n2]);
        return kli2;
    }

    private void checkFinals() {
        if (!this.LerpFinalPosition && !this.LerpFinalRotation & !this.LerpFinalScale) {
            return;
        }
        for (int i2 = 0; i2 < this.NumberOfMeshes; ++i2) {
            if (!this.CurrentMeshFinalized[i2]) continue;
            float f2 = (float)(this.MessageDelegator.yx().TotalTime - this.StartTime.TotalTime + this.CurrentMeshFinalTimeSeed[i2]) * this.LerpFinalFrequency;
            float f3 = gas.q(0, f2);
            if (this.LerpFinalScale) {
                float f4 = koz.lerp(this.MinEndScale, this.CurrentMeshEndScale[i2], f3);
                this.MeshAtoms[i2].setScale(f4);
            }
            if (this.LerpFinalRotation) {
                jei jei2 = jei.b(new jei(this.MinEndRotation), this.CurrentMeshEndRotation[i2], f3);
                this.updateMeshPositionRotation(i2, null, jei2);
            }
            if (!this.LerpFinalPosition) continue;
            SFVector3 sFVector3 = SFVector3.lerp(this.MinEndPosition, this.CurrentMeshEndPosition[i2], f3);
            this.updateMeshPositionRotation(i2, sFVector3, null);
        }
    }

    private void checkPositions() {
        if (this.AllMeshesDone) {
            return;
        }
        if (this.MeshAtoms.length == 0) {
            return;
        }
        for (int i2 = 0; i2 < this.NumberOfMeshes; ++i2) {
            float f2;
            if (!this.MeshAtoms[i2].isResourceAssembledOK() || this.CurrentMeshStartTime[i2] > this.MessageDelegator.yx().TotalTime) continue;
            if (!this.CurrentMeshActivated[i2]) {
                this.CurrentMeshActivated[i2] = true;
                this.MeshAtoms[i2].setDiffuseColor(this.MeshColor1);
                SFVector3 sFVector3 = new SFVector3(this.CurrentMeshStartPosition[i2]);
                sFVector3.add(this.getTargetPosition());
                if (this.isRelationEffect()) {
                    this.startGenericRelationEffect(this.MeshStartEffectName, sFVector3, this.getTargetObjectGUID());
                } else {
                    this.startGenericMainEffect(this.MeshStartEffectName, sFVector3);
                }
            }
            if (this.CurrentMeshFinalized[i2]) continue;
            float f3 = (float)((this.MessageDelegator.yx().TotalTime - this.CurrentMeshStartTime[i2]) / this.CurrentMeshAnimateTime[i2]);
            f3 = izc.r(f3, 0.0f, 1.0f);
            if (this.NonLinearAnimation) {
                f3 *= f3;
            }
            float f4 = hoo.c(this.CurrentMeshStartScale[i2], this.CurrentMeshMidScale[i2], this.CurrentMeshEndScale[i2], f3);
            SFColorRGBA sFColorRGBA = hoo.a(this.MeshColor1, this.MeshColor2, this.MeshColor3, f3);
            jei jei2 = hoo.a(this.CurrentMeshStartRotation[i2], this.CurrentMeshMidRotation[i2], this.CurrentMeshEndRotation[i2], f3);
            SFVector3 sFVector3 = hoo.b(this.CurrentMeshStartPosition[i2], this.CurrentMeshMidPosition[i2], this.CurrentMeshEndPosition[i2], f3);
            this.MeshAtoms[i2].setScale(f4);
            this.MeshAtoms[i2].setDiffuseColor(sFColorRGBA);
            this.updateMeshPositionRotation(i2, sFVector3, jei2);
            if (!(f3 >= 1.0f)) continue;
            double d2 = this.MessageDelegator.yx().TotalTime - this.CurrentMeshStartTime[i2];
            float f5 = f2 = 1.5707964f / this.LerpFinalFrequency - (float)(d2 / Math.PI);
            this.CurrentMeshFinalTimeSeed[i2] = f5;
            this.CurrentMeshFinalized[i2] = true;
            SFVector3 sFVector32 = new SFVector3(sFVector3);
            sFVector32.add(this.getTargetPosition());
            if (this.isRelationEffect()) {
                this.startGenericRelationEffect(this.MeshImpactEffectName, sFVector32, this.getTargetObjectGUID());
            } else {
                this.startGenericMainEffect(this.MeshImpactEffectName, sFVector32);
            }
            boolean bl2 = true;
            for (int i3 = 0; i3 < this.NumberOfMeshes; ++i3) {
                if (this.CurrentMeshFinalized[i3]) continue;
                bl2 = false;
                break;
            }
            if (!bl2) continue;
            this.AllMeshesDone = true;
            if (this.isRelationEffect()) {
                this.startGenericRelationEffect(this.FinalEffectName, sFVector32, this.getTargetObjectGUID());
                continue;
            }
            this.startGenericMainEffect(this.FinalEffectName, sFVector32);
        }
    }

    private void updateMeshPositionRotation(int n2, SFVector3 sFVector3, jei jei2) {
        SFSpecialEffectMeshAtom sFSpecialEffectMeshAtom = this.MeshAtoms[n2];
        if (this.isRelationEffect()) {
            kli kli2 = this.EffectRelations[n2];
            if (sFVector3 != null) {
                kli2.setDeltaPos(sFVector3);
            }
            if (jei2 != null) {
                kli2.setDeltaRot(jei2);
            }
        } else {
            if (sFVector3 != null) {
                SFVector3 sFVector32 = new SFVector3(sFVector3);
                sFVector32.add(this.getTargetPosition());
                sFSpecialEffectMeshAtom.setPosition(sFVector32);
            }
            if (jei2 != null) {
                sFSpecialEffectMeshAtom.setRotation(jei2);
            }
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
            double d2 = this.MessageDelegator.yx().TotalTime - this.StartTime.TotalTime;
            float f2 = (float)(d2 / this.getDuration());
            if (f2 < this.FadeOutTimePercent) {
                return;
            }
            float f3 = (f2 - this.FadeOutTimePercent) / (1.0f - this.FadeOutTimePercent);
            f3 = izc.r(f3, 0.0f, 1.0f);
            SFColorRGBA sFColorRGBA = new SFColorRGBA(this.MeshColor3.r, this.MeshColor3.g, this.MeshColor3.b, 0.0f);
            SFColorRGBA sFColorRGBA2 = SFColorRGBA.newLerp(this.MeshColor3, sFColorRGBA, f3);
            for (int i2 = 0; i2 < this.MeshAtoms.length; ++i2) {
                SFSpecialEffectMeshAtom sFSpecialEffectMeshAtom = this.MeshAtoms[i2];
                sFSpecialEffectMeshAtom.setDiffuseColor(sFColorRGBA2);
            }
        }
    }

    private void removeMeshes() {
        if (this.MeshAtoms == null) {
            return;
        }
        for (int i2 = 0; i2 < this.MeshAtoms.length; ++i2) {
            SFSpecialEffectMeshAtom sFSpecialEffectMeshAtom = this.MeshAtoms[i2];
            if (sFSpecialEffectMeshAtom == null) continue;
            sFSpecialEffectMeshAtom.getSpecialEffectAtomGarbageCollector().setAtomScheduledForRemoval(sFSpecialEffectMeshAtom);
        }
        this.MeshAtoms = null;
    }

    public String getMeshImpactEffectName() {
        return this.MeshImpactEffectName;
    }

    public void setMeshImpactEffectName(String string) {
        this.MeshImpactEffectName = string;
    }

    public String getFinalEffectName() {
        return this.FinalEffectName;
    }

    public void setFinalEffectName(String string) {
        this.FinalEffectName = string;
    }

    public String getMeshRelationEffectName() {
        return this.MeshRelationEffectName;
    }

    public void setMeshRelationEffectName(String string) {
        this.MeshRelationEffectName = string;
    }

    public String getMeshStartEffectName() {
        return this.MeshStartEffectName;
    }

    public void setMeshStartEffectName(String string) {
        this.MeshStartEffectName = string;
    }

    public float getFadeOutTimePercent() {
        return this.FadeOutTimePercent;
    }

    public void setFadeOutTimePercent(float f2) {
        this.FadeOutTimePercent = f2;
    }

    public String getMeshXML1() {
        return this.MeshXML1;
    }

    public void setMeshXML1(String string) {
        this.MeshXML1 = string;
    }

    public String getMeshXML2() {
        return this.MeshXML2;
    }

    public void setMeshXML2(String string) {
        this.MeshXML2 = string;
    }

    public String getMeshXML3() {
        return this.MeshXML3;
    }

    public void setMeshXML3(String string) {
        this.MeshXML3 = string;
    }

    public String getMeshXML4() {
        return this.MeshXML4;
    }

    public void setMeshXML4(String string) {
        this.MeshXML4 = string;
    }

    public String getMeshXML5() {
        return this.MeshXML5;
    }

    public void setMeshXML5(String string) {
        this.MeshXML5 = string;
    }

    public boolean isUseRandomMeshXML() {
        return this.UseRandomMeshXML;
    }

    public void setUseRandomMeshXML(boolean bl2) {
        this.UseRandomMeshXML = bl2;
    }

    public SFColorRGBA getMeshColor1() {
        return this.MeshColor1;
    }

    public void setMeshColor1(SFColorRGBA sFColorRGBA) {
        this.MeshColor1 = sFColorRGBA;
    }

    public SFColorRGBA getMeshColor2() {
        return this.MeshColor2;
    }

    public void setMeshColor2(SFColorRGBA sFColorRGBA) {
        this.MeshColor2 = sFColorRGBA;
    }

    public SFColorRGBA getMeshColor3() {
        return this.MeshColor3;
    }

    public void setMeshColor3(SFColorRGBA sFColorRGBA) {
        this.MeshColor3 = sFColorRGBA;
    }

    public boolean isNonLinearAnimation() {
        return this.NonLinearAnimation;
    }

    public void setNonLinearAnimation(boolean bl2) {
        this.NonLinearAnimation = bl2;
    }

    public boolean isStartAnimationWithTransparentColor() {
        return this.StartAnimationWithTransparentColor;
    }

    public void setStartAnimationWithTransparentColor(boolean bl2) {
        this.StartAnimationWithTransparentColor = bl2;
    }

    public boolean isUseRandomRotationOfStartPosition() {
        return this.UseRandomRotationOfStartPosition;
    }

    public void setUseRandomRotationOfStartPosition(boolean bl2) {
        this.UseRandomRotationOfStartPosition = bl2;
    }

    public float getMaxMeshAnimateTime() {
        return this.MaxMeshAnimateTime;
    }

    public void setMaxMeshAnimateTime(float f2) {
        this.MaxMeshAnimateTime = f2;
    }

    public float getMinMeshAnimateTime() {
        return this.MinMeshAnimateTime;
    }

    public void setMinMeshAnimateTime(float f2) {
        this.MinMeshAnimateTime = f2;
    }

    public float getMaxWaitTime() {
        return this.MaxWaitTime;
    }

    public void setMaxWaitTime(float f2) {
        this.MaxWaitTime = f2;
    }

    public float getMinWaitTime() {
        return this.MinWaitTime;
    }

    public void setMinWaitTime(float f2) {
        this.MinWaitTime = f2;
    }

    public SFVector3 getMinStartPosition() {
        return this.MinStartPosition;
    }

    public void setMinStartPosition(SFVector3 sFVector3) {
        this.MinStartPosition = sFVector3;
    }

    public SFVector3 getMaxStartPosition() {
        return this.MaxStartPosition;
    }

    public void setMaxStartPosition(SFVector3 sFVector3) {
        this.MaxStartPosition = sFVector3;
    }

    public SFVector3 getMinMidPosition() {
        return this.MinMidPosition;
    }

    public void setMinMidPosition(SFVector3 sFVector3) {
        this.MinMidPosition = sFVector3;
    }

    public SFVector3 getMaxMidPosition() {
        return this.MaxMidPosition;
    }

    public void setMaxMidPosition(SFVector3 sFVector3) {
        this.MaxMidPosition = sFVector3;
    }

    public SFVector3 getMinEndPosition() {
        return this.MinEndPosition;
    }

    public void setMinEndPosition(SFVector3 sFVector3) {
        this.MinEndPosition = sFVector3;
    }

    public SFVector3 getMaxEndPosition() {
        return this.MaxEndPosition;
    }

    public void setMaxEndPosition(SFVector3 sFVector3) {
        this.MaxEndPosition = sFVector3;
    }

    public SFVector3 getMinStartRotation() {
        return this.MinStartRotation;
    }

    public void setMinStartRotation(SFVector3 sFVector3) {
        this.MinStartRotation = sFVector3;
    }

    public SFVector3 getMaxStartRotation() {
        return this.MaxStartRotation;
    }

    public void setMaxStartRotation(SFVector3 sFVector3) {
        this.MaxStartRotation = sFVector3;
    }

    public SFVector3 getMinMidRotation() {
        return this.MinMidRotation;
    }

    public void setMinMidRotation(SFVector3 sFVector3) {
        this.MinMidRotation = sFVector3;
    }

    public SFVector3 getMaxMidRotation() {
        return this.MaxMidRotation;
    }

    public void setMaxMidRotation(SFVector3 sFVector3) {
        this.MaxMidRotation = sFVector3;
    }

    public SFVector3 getMinEndRotation() {
        return this.MinEndRotation;
    }

    public void setMinEndRotation(SFVector3 sFVector3) {
        this.MinEndRotation = sFVector3;
    }

    public SFVector3 getMaxEndRotation() {
        return this.MaxEndRotation;
    }

    public void setMaxEndRotation(SFVector3 sFVector3) {
        this.MaxEndRotation = sFVector3;
    }

    public float getMinStartScale() {
        return this.MinStartScale;
    }

    public void setMinStartScale(float f2) {
        this.MinStartScale = f2;
    }

    public float getMaxStartScale() {
        return this.MaxStartScale;
    }

    public void setMaxStartScale(float f2) {
        this.MaxStartScale = f2;
    }

    public float getMinMidScale() {
        return this.MinMidScale;
    }

    public void setMinMidScale(float f2) {
        this.MinMidScale = f2;
    }

    public float getMaxMidScale() {
        return this.MaxMidScale;
    }

    public void setMaxMidScale(float f2) {
        this.MaxMidScale = f2;
    }

    public float getMinEndScale() {
        return this.MinEndScale;
    }

    public void setMinEndScale(float f2) {
        this.MinEndScale = f2;
    }

    public float getMaxEndScale() {
        return this.MaxEndScale;
    }

    public void setMaxEndScale(float f2) {
        this.MaxEndScale = f2;
    }

    public boolean isUseRandomPositionValuesForEachMeshIndividually() {
        return this.UseRandomPositionValuesForEachMeshIndividually;
    }

    public void setUseRandomPositionValuesForEachMeshIndividually(boolean bl2) {
        this.UseRandomPositionValuesForEachMeshIndividually = bl2;
    }

    public boolean isUseOffsetPositionOnStartPosition() {
        return this.UseOffsetPositionOnStartPosition;
    }

    public void setUseOffsetPositionOnStartPosition(boolean bl2) {
        this.UseOffsetPositionOnStartPosition = bl2;
    }

    public boolean isUseOffsetPositionOnMidPosition() {
        return this.UseOffsetPositionOnMidPosition;
    }

    public void setUseOffsetPositionOnMidPosition(boolean bl2) {
        this.UseOffsetPositionOnMidPosition = bl2;
    }

    public boolean isUseOffsetPositionOnEndPosition() {
        return this.UseOffsetPositionOnEndPosition;
    }

    public void setUseOffsetPositionOnEndPosition(boolean bl2) {
        this.UseOffsetPositionOnEndPosition = bl2;
    }

    public boolean isUseOffsetRotationOnStartRotation() {
        return this.UseOffsetRotationOnStartRotation;
    }

    public void setUseOffsetRotationOnStartRotation(boolean bl2) {
        this.UseOffsetRotationOnStartRotation = bl2;
    }

    public boolean isUseOffsetRotationOnMidRotation() {
        return this.UseOffsetRotationOnMidRotation;
    }

    public void setUseOffsetRotationOnMidRotation(boolean bl2) {
        this.UseOffsetRotationOnMidRotation = bl2;
    }

    public boolean isUseOffsetRotationOnEndRotation() {
        return this.UseOffsetRotationOnEndRotation;
    }

    public void setUseOffsetRotationOnEndRotation(boolean bl2) {
        this.UseOffsetRotationOnEndRotation = bl2;
    }

    public SFVector3 getMeshOffsetRotation() {
        return this.MeshOffsetRotation;
    }

    public void setMeshOffsetRotation(SFVector3 sFVector3) {
        this.MeshOffsetRotation = sFVector3;
    }

    public SFVector3 getMeshOffsetPosition() {
        return this.MeshOffsetPosition;
    }

    public void setMeshOffsetPosition(SFVector3 sFVector3) {
        this.MeshOffsetPosition = sFVector3;
    }

    public float getMeshStartScaleExtra() {
        return this.MeshStartScaleExtra;
    }

    public void setMeshStartScaleExtra(float f2) {
        this.MeshStartScaleExtra = f2;
    }

    public float getMeshMidScaleExtra() {
        return this.MeshMidScaleExtra;
    }

    public void setMeshMidScaleExtra(float f2) {
        this.MeshMidScaleExtra = f2;
    }

    public float getMeshEndScaleExtra() {
        return this.MeshEndScaleExtra;
    }

    public void setMeshEndScaleExtra(float f2) {
        this.MeshEndScaleExtra = f2;
    }

    public int getNumberOfMeshes() {
        return this.NumberOfMeshes;
    }

    public void setNumberOfMeshes(int n2) {
        this.NumberOfMeshes = n2;
    }

    public boolean isLerpFinalScale() {
        return this.LerpFinalScale;
    }

    public void setLerpFinalScale(boolean bl2) {
        this.LerpFinalScale = bl2;
    }

    public boolean isLerpFinalRotation() {
        return this.LerpFinalRotation;
    }

    public void setLerpFinalRotation(boolean bl2) {
        this.LerpFinalRotation = bl2;
    }

    public boolean isLerpFinalPosition() {
        return this.LerpFinalPosition;
    }

    public void setLerpFinalPosition(boolean bl2) {
        this.LerpFinalPosition = bl2;
    }

    public float getLerpFinalFrequency() {
        return this.LerpFinalFrequency;
    }

    public void setLerpFinalFrequency(float f2) {
        this.LerpFinalFrequency = f2;
    }

    @Override
    public SFSpecialEffectAtom getAtom(int n2) {
        if (this.MeshAtoms == null) {
            return null;
        }
        return this.MeshAtoms[n2];
    }

    @Override
    public int getAtomCount() {
        if (this.MeshAtoms == null) {
            return 0;
        }
        return this.MeshAtoms.length;
    }
}

