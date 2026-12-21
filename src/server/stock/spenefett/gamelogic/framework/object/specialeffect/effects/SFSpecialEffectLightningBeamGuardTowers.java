// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.specialeffect.effects;

import spenefett.gamelogic.framework.object.specialeffect.atoms.SFSpecialEffectAtom;
import spenefett.gamelogic.framework.object.specialeffect.atoms.SFSpecialEffectLineMeshAtom;
import spenefett.gamelogic.framework.object.specialeffect.effects.SFSpecialEffect;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFVector3;

public class SFSpecialEffectLightningBeamGuardTowers
extends SFSpecialEffect {
    private SFSpecialEffectLineMeshAtom LineMesh = null;
    private float IntroPercent = 0.1f;
    private float OuttroPercent = 0.1f;
    private float MaxRadius = 1.0f;
    private boolean YAxisDeviation = true;
    private boolean XAxisDeviation = true;
    private boolean ZAxisDeviation = true;
    private int NumPoints = 2;
    private float MainBranchWidth = 1.0f;
    private boolean ConstantSize = false;
    private SFColorRGBA LineColor = null;
    private boolean TransformPoints = true;
    private String TextureName = null;
    private boolean HasTexture = false;
    private boolean AnimateEndPoint = false;
    private bds TargetObjectSensor = null;
    private double EndStartTime;
    private double StartEndTime;
    private bf Lightning = null;

    SFSpecialEffectLightningBeamGuardTowers() {
        this.EffectClassType = 86;
    }

    @Override
    protected void cleanUpSpecialEffect() {
        super.cleanUpSpecialEffect();
        this.removeObjects();
    }

    @Override
    protected void doTickSpecialEffect() {
        super.doTickSpecialEffect();
        if (this.LineMesh == null) {
            assert (this.TargetObjectSensor != null);
            if (this.TargetObjectSensor.getPosition().isAbsoluteZero()) {
                return;
            }
            this.createObjects();
        } else {
            this.updateObjects();
        }
    }

    @Override
    protected int getMainEffectObjectType() {
        return 1;
    }

    @Override
    protected void initializeSpecialEffect() {
        super.initializeSpecialEffect();
        assert (this.getSourcePosition() != null);
        this.TargetObjectSensor = this.setupPositionalSensorOnTargetObject();
    }

    protected void createObjects() {
        if (!this.hasInfiniteDuration()) {
            this.EndStartTime = this.getDuration() * (double)this.IntroPercent;
            this.StartEndTime = this.getDuration() * (double)(1.0f - this.OuttroPercent);
        }
        this.createPoints();
        this.createLineMesh();
    }

    protected void removeObjects() {
        if (this.LineMesh != null) {
            SFSpecialEffectAtom.getSpecialEffectAtomGarbageCollector().setAtomScheduledForRemoval(this.LineMesh);
            this.LineMesh = null;
        }
    }

    protected void updateObjects() {
        this.updatePoints();
    }

    protected void createLineMesh() {
        this.LineMesh = (SFSpecialEffectLineMeshAtom)AtomFactory.createSpecialEffectAtom(9);
        this.LineMesh.setGUID(this.getMainAtomGuid());
        this.LineMesh.setConstantSize(this.ConstantSize);
        this.LineMesh.setGlobalColor(this.LineColor);
        this.LineMesh.setHasTexture(this.HasTexture);
        this.LineMesh.setTextureName(this.TextureName);
        float f2 = 1.0f;
        if (this.hasInfiniteDuration()) {
            this.LineMesh.setLineWidth(this.MainBranchWidth);
        } else {
            f2 = this.calculateTimeVal(this.EndStartTime, this.StartEndTime);
            float f3 = this.MainBranchWidth * f2;
            this.LineMesh.setLineWidth(f3);
        }
        this.LineMesh.setPoints(this.Lightning.ap());
        this.LineMesh.setPosition(this.getSourcePosition());
        this.LineMesh.setRotation(new jei());
        this.LineMesh.setTransformPoints(this.TransformPoints);
        this.MessageDelegator.a(this.LineMesh);
    }

    protected void createPoints() {
        if (this.NumPoints < 2) {
            this.NumPoints = 2;
        }
        this.Lightning = new bf();
        this.Lightning.setMaxRadius(this.MaxRadius);
        this.Lightning.setMaxNumBranchPoints(this.NumPoints);
        this.Lightning.setYAxisDeviation(this.YAxisDeviation);
        this.Lightning.setXAxisDeviation(this.XAxisDeviation);
        this.Lightning.setZAxisDeviation(this.ZAxisDeviation);
        this.Lightning.setAnimateEndPoint(this.AnimateEndPoint);
        SFVector3 sFVector3 = new SFVector3(this.TargetObjectSensor.getPosition());
        sFVector3.subtract(this.getSourcePosition());
        sFVector3.y += 1.0f;
        this.Lightning.a(sFVector3);
        this.Lightning.al();
    }

    protected void updatePoints() {
        SFVector3 sFVector3 = new SFVector3(this.TargetObjectSensor.getPosition());
        sFVector3.subtract(this.getSourcePosition());
        sFVector3.y += 1.0f;
        this.Lightning.a(sFVector3);
        this.Lightning.updatePoints();
        this.LineMesh.setPoints(this.Lightning.ap());
        float f2 = 1.0f;
        if (!this.hasInfiniteDuration()) {
            f2 = this.calculateTimeVal(this.EndStartTime, this.StartEndTime);
            float f3 = this.MainBranchWidth * f2;
            this.LineMesh.setLineWidth(f3);
        }
    }

    @Override
    protected void copyValues(SFSpecialEffect sFSpecialEffect) {
        super.copyValues(sFSpecialEffect);
        SFSpecialEffectLightningBeamGuardTowers sFSpecialEffectLightningBeamGuardTowers = (SFSpecialEffectLightningBeamGuardTowers)sFSpecialEffect;
        sFSpecialEffectLightningBeamGuardTowers.IntroPercent = this.IntroPercent;
        sFSpecialEffectLightningBeamGuardTowers.OuttroPercent = this.OuttroPercent;
        sFSpecialEffectLightningBeamGuardTowers.MaxRadius = this.MaxRadius;
        sFSpecialEffectLightningBeamGuardTowers.YAxisDeviation = this.YAxisDeviation;
        sFSpecialEffectLightningBeamGuardTowers.XAxisDeviation = this.XAxisDeviation;
        sFSpecialEffectLightningBeamGuardTowers.ZAxisDeviation = this.ZAxisDeviation;
        sFSpecialEffectLightningBeamGuardTowers.NumPoints = this.NumPoints;
        sFSpecialEffectLightningBeamGuardTowers.MainBranchWidth = this.MainBranchWidth;
        sFSpecialEffectLightningBeamGuardTowers.ConstantSize = this.ConstantSize;
        sFSpecialEffectLightningBeamGuardTowers.LineColor = this.LineColor;
        sFSpecialEffectLightningBeamGuardTowers.TransformPoints = this.TransformPoints;
        sFSpecialEffectLightningBeamGuardTowers.TextureName = this.TextureName;
        sFSpecialEffectLightningBeamGuardTowers.HasTexture = this.HasTexture;
        sFSpecialEffectLightningBeamGuardTowers.AnimateEndPoint = this.AnimateEndPoint;
    }

    @Override
    public void setDefaultValues() {
        super.setDefaultValues();
        this.IntroPercent = 0.1f;
        this.OuttroPercent = 0.1f;
        this.MaxRadius = 1.0f;
        this.YAxisDeviation = true;
        this.XAxisDeviation = true;
        this.ZAxisDeviation = true;
        this.NumPoints = 2;
        this.MainBranchWidth = 1.0f;
        this.ConstantSize = false;
        this.LineColor = SFColorRGBA.BRIGHT_WHITE;
        this.TransformPoints = true;
        this.TextureName = "sfx_lightning_32x32_01.dds";
        this.HasTexture = true;
        this.AnimateEndPoint = false;
    }

    public float getIntroPercent() {
        return this.IntroPercent;
    }

    public void setIntroPercent(float f2) {
        this.IntroPercent = f2;
    }

    public float getOuttroPercent() {
        return this.OuttroPercent;
    }

    public void setOuttroPercent(float f2) {
        this.OuttroPercent = f2;
    }

    public float getMaxRadius() {
        return this.MaxRadius;
    }

    public void setMaxRadius(float f2) {
        this.MaxRadius = f2;
    }

    public boolean isYAxisDeviation() {
        return this.YAxisDeviation;
    }

    public void setYAxisDeviation(boolean bl2) {
        this.YAxisDeviation = bl2;
    }

    public boolean isXAxisDeviation() {
        return this.XAxisDeviation;
    }

    public void setXAxisDeviation(boolean bl2) {
        this.XAxisDeviation = bl2;
    }

    public boolean isZAxisDeviation() {
        return this.ZAxisDeviation;
    }

    public void setZAxisDeviation(boolean bl2) {
        this.ZAxisDeviation = bl2;
    }

    public int getNumPoints() {
        return this.NumPoints;
    }

    public void setNumPoints(int n2) {
        this.NumPoints = n2;
    }

    public float getMainBranchWidth() {
        return this.MainBranchWidth;
    }

    public void setMainBranchWidth(float f2) {
        this.MainBranchWidth = f2;
    }

    public boolean isConstantSize() {
        return this.ConstantSize;
    }

    public void setConstantSize(boolean bl2) {
        this.ConstantSize = bl2;
    }

    public SFColorRGBA getLineColor() {
        return this.LineColor;
    }

    public void setLineColor(SFColorRGBA sFColorRGBA) {
        this.LineColor = sFColorRGBA;
    }

    public boolean isTransformPoints() {
        return this.TransformPoints;
    }

    public void setTransformPoints(boolean bl2) {
        this.TransformPoints = bl2;
    }

    public String getTextureName() {
        return this.TextureName;
    }

    public void setTextureName(String string) {
        this.TextureName = string;
    }

    public boolean isHasTexture() {
        return this.HasTexture;
    }

    public void setHasTexture(boolean bl2) {
        this.HasTexture = bl2;
    }

    public boolean isAnimateEndPoint() {
        return this.AnimateEndPoint;
    }

    public void setAnimateEndPoint(boolean bl2) {
        this.AnimateEndPoint = bl2;
    }
}

