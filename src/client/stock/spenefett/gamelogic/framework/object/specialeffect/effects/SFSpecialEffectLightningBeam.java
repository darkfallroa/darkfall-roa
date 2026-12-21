// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.specialeffect.effects;

import java.util.List;
import spenefett.gamelogic.framework.object.specialeffect.atoms.SFSpecialEffectAtom;
import spenefett.gamelogic.framework.object.specialeffect.atoms.SFSpecialEffectLineMeshAtom;
import spenefett.gamelogic.framework.object.specialeffect.effects.SFSpecialEffect;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFVector3;

public class SFSpecialEffectLightningBeam
extends SFSpecialEffect {
    private SFSpecialEffectLineMeshAtom LineMesh = null;
    private List SubBranchLineMeshList = null;
    private SFVector3 Position = null;
    private nir Rotation = null;
    private float IntroPercent = 0.1f;
    private float OuttroPercent = 0.1f;
    private float Length = 10.0f;
    private float MaxRadius = 1.0f;
    private float MaxRadiusPercentageDeviation = 0.1f;
    private float MaxNeighBourRadiusPercentageDeviation = 0.15f;
    private boolean YAxisDeviation = true;
    private boolean XAxisDeviation = false;
    private int NumPoints = 2;
    private float MainBranchWidth = 1.0f;
    private float SubBranchWidth = 1.0f;
    private int MaxNumSubBranches = 4;
    private float MaxSubBranchAngle = 0.19634955f;
    private boolean ConstantSize = false;
    private SFColorRGBA LineColor = null;
    private boolean TransformPoints = true;
    private String TextureName = null;
    private boolean HasTexture = false;
    private boolean AnimateEndPoint = false;
    private boolean AnimateSubbranchEndPoint = true;
    private double EndStartTime;
    private double StartEndTime;
    private int NumSubBranches = 0;
    nsp ykx = null;

    SFSpecialEffectLightningBeam() {
        this.EffectClassType = 7;
    }

    @Override
    protected void cleanUpSpecialEffect() {
        super.cleanUpSpecialEffect();
        this.removeObjects();
    }

    @Override
    protected void doTickSpecialEffect() {
        super.doTickSpecialEffect();
        this.updateObjects();
    }

    @Override
    protected int getMainEffectObjectType() {
        return 1;
    }

    @Override
    protected void initializeSpecialEffect() {
        super.initializeSpecialEffect();
        this.Position = this.getTargetPosition() != null ? this.getTargetPosition() : new SFVector3();
        this.Rotation = this.getSourceRotation() != null ? this.getSourceRotation() : new nir();
        this.createObjects();
        if (this.isRelationEffect()) {
            this.setDeltaPos(this.getSourcePosition());
            this.setupPositionalRelation(this.getTargetObjectGUID(), this.LineMesh.getGUID(), this.getMainEffectObjectType());
            if (this.SubBranchLineMeshList != null && !this.SubBranchLineMeshList.isEmpty()) {
                for (SFSpecialEffectLineMeshAtom sFSpecialEffectLineMeshAtom : this.SubBranchLineMeshList) {
                    this.setupPositionalRelation(this.getTargetObjectGUID(), sFSpecialEffectLineMeshAtom.getGUID(), this.getMainEffectObjectType());
                }
            }
        }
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
        if (this.SubBranchLineMeshList != null) {
            for (int i = 0; i < this.SubBranchLineMeshList.size(); ++i) {
                SFSpecialEffectLineMeshAtom sFSpecialEffectLineMeshAtom = (SFSpecialEffectLineMeshAtom)this.SubBranchLineMeshList.get(i);
                SFSpecialEffectAtom.getSpecialEffectAtomGarbageCollector().setAtomScheduledForRemoval(sFSpecialEffectLineMeshAtom);
            }
            this.SubBranchLineMeshList = null;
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
        float f = 1.0f;
        if (this.hasInfiniteDuration()) {
            this.LineMesh.setLineWidth(this.MainBranchWidth);
        } else {
            f = this.calculateTimeVal(this.EndStartTime, this.StartEndTime);
            float f2 = this.MainBranchWidth * f;
            this.LineMesh.setLineWidth(f2);
        }
        this.LineMesh.setPoints(this.ykx.svu());
        this.LineMesh.setPosition(this.Position);
        this.LineMesh.setRotation(this.Rotation);
        this.LineMesh.setTransformPoints(this.TransformPoints);
        this.MessageDelegator.aaa(this.LineMesh);
        if (this.NumSubBranches > 0) {
            this.SubBranchLineMeshList = ner.rzj();
            for (int i = 0; i < this.NumSubBranches; ++i) {
                SFSpecialEffectLineMeshAtom sFSpecialEffectLineMeshAtom = (SFSpecialEffectLineMeshAtom)AtomFactory.createSpecialEffectAtom(9);
                sFSpecialEffectLineMeshAtom.setGUID(this.getNewEffectGuid());
                sFSpecialEffectLineMeshAtom.setConstantSize(this.ConstantSize);
                sFSpecialEffectLineMeshAtom.setGlobalColor(this.LineColor);
                sFSpecialEffectLineMeshAtom.setHasTexture(this.HasTexture);
                sFSpecialEffectLineMeshAtom.setTextureName(this.TextureName);
                if (this.hasInfiniteDuration()) {
                    sFSpecialEffectLineMeshAtom.setLineWidth(this.SubBranchWidth);
                } else {
                    sFSpecialEffectLineMeshAtom.setLineWidth(this.SubBranchWidth * f);
                }
                sFSpecialEffectLineMeshAtom.setPoints(this.ykx.eat(i));
                sFSpecialEffectLineMeshAtom.setPosition(this.Position);
                sFSpecialEffectLineMeshAtom.setRotation(this.Rotation);
                sFSpecialEffectLineMeshAtom.setTransformPoints(this.TransformPoints);
                this.MessageDelegator.aaa(sFSpecialEffectLineMeshAtom);
                this.SubBranchLineMeshList.add(sFSpecialEffectLineMeshAtom);
            }
        }
    }

    protected void createPoints() {
        if (this.NumPoints < 2) {
            this.NumPoints = 2;
        }
        this.NumSubBranches = this.MaxNumSubBranches > 0 ? (int)((double)this.MaxNumSubBranches * Math.random()) : 0;
        this.ykx = new nsp();
        this.ykx.setLength(this.Length);
        this.ykx.setMaxRadius(this.MaxRadius);
        this.ykx.setMaxNumBranchPoints(this.NumPoints);
        this.ykx.setMaxRadiusPercentageDeviation(this.MaxRadiusPercentageDeviation);
        this.ykx.setMaxNeighBourRadiusPercentageDeviation(this.MaxNeighBourRadiusPercentageDeviation);
        this.ykx.setYAxisDeviation(this.YAxisDeviation);
        this.ykx.setXAxisDeviation(this.XAxisDeviation);
        this.ykx.eau(this.NumSubBranches);
        this.ykx.setAnimateEndPoint(this.AnimateEndPoint);
        this.ykx.setAnimateSubBranchEndPoint(this.AnimateSubbranchEndPoint);
        this.ykx.azp(0.0f);
        this.ykx.azo(0.0f);
        this.ykx.setMaxSubBranchAngle(this.MaxSubBranchAngle);
        this.ykx.svr();
    }

    protected void updatePoints() {
        this.ykx.updatePoints();
        this.LineMesh.setPoints(this.ykx.svu());
        float f = 1.0f;
        if (!this.hasInfiniteDuration()) {
            f = this.calculateTimeVal(this.EndStartTime, this.StartEndTime);
            float f2 = this.MainBranchWidth * f;
            this.LineMesh.setLineWidth(f2);
        }
        if (this.SubBranchLineMeshList != null) {
            for (int i = 0; i < this.SubBranchLineMeshList.size(); ++i) {
                SFSpecialEffectLineMeshAtom sFSpecialEffectLineMeshAtom = (SFSpecialEffectLineMeshAtom)this.SubBranchLineMeshList.get(i);
                sFSpecialEffectLineMeshAtom.setPoints(this.ykx.eat(i));
                if (this.hasInfiniteDuration()) continue;
                float f3 = this.SubBranchWidth * f;
                sFSpecialEffectLineMeshAtom.setLineWidth(f3);
            }
        }
    }

    @Override
    protected void copyValues(SFSpecialEffect sFSpecialEffect) {
        super.copyValues(sFSpecialEffect);
        SFSpecialEffectLightningBeam sFSpecialEffectLightningBeam = (SFSpecialEffectLightningBeam)sFSpecialEffect;
        sFSpecialEffectLightningBeam.IntroPercent = this.IntroPercent;
        sFSpecialEffectLightningBeam.OuttroPercent = this.OuttroPercent;
        sFSpecialEffectLightningBeam.Length = this.Length;
        sFSpecialEffectLightningBeam.MaxRadius = this.MaxRadius;
        sFSpecialEffectLightningBeam.MaxRadiusPercentageDeviation = this.MaxRadiusPercentageDeviation;
        sFSpecialEffectLightningBeam.MaxNeighBourRadiusPercentageDeviation = this.MaxNeighBourRadiusPercentageDeviation;
        sFSpecialEffectLightningBeam.YAxisDeviation = this.YAxisDeviation;
        sFSpecialEffectLightningBeam.XAxisDeviation = this.XAxisDeviation;
        sFSpecialEffectLightningBeam.NumPoints = this.NumPoints;
        sFSpecialEffectLightningBeam.MainBranchWidth = this.MainBranchWidth;
        sFSpecialEffectLightningBeam.SubBranchWidth = this.SubBranchWidth;
        sFSpecialEffectLightningBeam.MaxNumSubBranches = this.MaxNumSubBranches;
        sFSpecialEffectLightningBeam.ConstantSize = this.ConstantSize;
        sFSpecialEffectLightningBeam.LineColor = this.LineColor;
        sFSpecialEffectLightningBeam.TransformPoints = this.TransformPoints;
        sFSpecialEffectLightningBeam.TextureName = this.TextureName;
        sFSpecialEffectLightningBeam.HasTexture = this.HasTexture;
        sFSpecialEffectLightningBeam.MaxSubBranchAngle = this.MaxSubBranchAngle;
        sFSpecialEffectLightningBeam.AnimateEndPoint = this.AnimateEndPoint;
        sFSpecialEffectLightningBeam.AnimateSubbranchEndPoint = this.AnimateSubbranchEndPoint;
    }

    @Override
    public void setDefaultValues() {
        super.setDefaultValues();
        this.IntroPercent = 0.1f;
        this.OuttroPercent = 0.1f;
        this.Length = 10.0f;
        this.MaxRadius = 1.0f;
        this.MaxRadiusPercentageDeviation = 0.1f;
        this.MaxNeighBourRadiusPercentageDeviation = 0.15f;
        this.YAxisDeviation = true;
        this.XAxisDeviation = false;
        this.NumPoints = 2;
        this.MainBranchWidth = 1.0f;
        this.SubBranchWidth = 1.0f;
        this.MaxNumSubBranches = 4;
        this.ConstantSize = false;
        this.LineColor = SFColorRGBA.BRIGHT_WHITE;
        this.TransformPoints = true;
        this.TextureName = "sfx_lightning_32x32_01.dds";
        this.HasTexture = true;
        this.MaxSubBranchAngle = 0.19634955f;
        this.AnimateSubbranchEndPoint = true;
        this.AnimateEndPoint = false;
    }

    public boolean isConstantSize() {
        return this.ConstantSize;
    }

    public void setConstantSize(boolean bl) {
        this.ConstantSize = bl;
    }

    public boolean isHasTexture() {
        return this.HasTexture;
    }

    public void setHasTexture(boolean bl) {
        this.HasTexture = bl;
    }

    public float getIntroPercent() {
        return this.IntroPercent;
    }

    public void setIntroPercent(float f) {
        this.IntroPercent = f;
    }

    public float getLength() {
        return this.Length;
    }

    public void setLength(float f) {
        this.Length = f;
    }

    public SFColorRGBA getLineColor() {
        return this.LineColor;
    }

    public void setLineColor(SFColorRGBA sFColorRGBA) {
        this.LineColor = sFColorRGBA;
    }

    public float getMainBranchWidth() {
        return this.MainBranchWidth;
    }

    public void setMainBranchWidth(float f) {
        this.MainBranchWidth = f;
    }

    public float getMaxNeighBourRadiusPercentageDeviation() {
        return this.MaxNeighBourRadiusPercentageDeviation;
    }

    public void setMaxNeighBourRadiusPercentageDeviation(float f) {
        this.MaxNeighBourRadiusPercentageDeviation = f;
    }

    public int getMaxNumSubBranches() {
        return this.MaxNumSubBranches;
    }

    public void setMaxNumSubBranches(int n) {
        this.MaxNumSubBranches = n;
    }

    public float getMaxRadius() {
        return this.MaxRadius;
    }

    public void setMaxRadius(float f) {
        this.MaxRadius = f;
    }

    public float getMaxRadiusPercentageDeviation() {
        return this.MaxRadiusPercentageDeviation;
    }

    public void setMaxRadiusPercentageDeviation(float f) {
        this.MaxRadiusPercentageDeviation = f;
    }

    public int getNumPoints() {
        return this.NumPoints;
    }

    public void setNumPoints(int n) {
        this.NumPoints = n;
    }

    public float getOuttroPercent() {
        return this.OuttroPercent;
    }

    public void setOuttroPercent(float f) {
        this.OuttroPercent = f;
    }

    public float getSubBranchWidth() {
        return this.SubBranchWidth;
    }

    public void setSubBranchWidth(float f) {
        this.SubBranchWidth = f;
    }

    public String getTextureName() {
        return this.TextureName;
    }

    public void setTextureName(String string) {
        this.TextureName = string;
    }

    public boolean isTransformPoints() {
        return this.TransformPoints;
    }

    public void setTransformPoints(boolean bl) {
        this.TransformPoints = bl;
    }

    public boolean isXAxisDeviation() {
        return this.XAxisDeviation;
    }

    public void setXAxisDeviation(boolean bl) {
        this.XAxisDeviation = bl;
    }

    public boolean isYAxisDeviation() {
        return this.YAxisDeviation;
    }

    public void setYAxisDeviation(boolean bl) {
        this.YAxisDeviation = bl;
    }

    public float getMaxSubBranchAngle() {
        return this.MaxSubBranchAngle;
    }

    public void setMaxSubBranchAngle(float f) {
        this.MaxSubBranchAngle = f;
    }

    public boolean isAnimateEndPoint() {
        return this.AnimateEndPoint;
    }

    public void setAnimateEndPoint(boolean bl) {
        this.AnimateEndPoint = bl;
    }

    public boolean isAnimateSubbranchEndPoint() {
        return this.AnimateSubbranchEndPoint;
    }

    public void setAnimateSubbranchEndPoint(boolean bl) {
        this.AnimateSubbranchEndPoint = bl;
    }
}

