// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.specialeffect.effects;

import java.util.Iterator;
import java.util.LinkedList;
import spenefett.gamelogic.framework.object.specialeffect.effects.SFSpecialEffect;
import spenefett.gamelogic.framework.object.specialeffect.effects.SFSpecialEffectLightningBeam;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFVector3;

public class SFSpecialEffectLightningStorm
extends SFSpecialEffect {
    private int NumberOfLightnings = 10;
    private int MaxNumSubBranches = 5;
    private float Radius = 20.0f;
    private float GroundHeight = 100.0f;
    private float MaxLightningLifeTime = 1.0f;
    private int MaxNumBranchPoints = 10;
    private float MaxRadius = 1.0f;
    private float MaxRadiusPercentageDeviation = 0.1f;
    private float MaxNeighBourRadiusPercentageDeviation = 0.1f;
    private boolean YAxisDeviation = true;
    private boolean XAxisDeviation = true;
    private boolean AnimateEndPoint = true;
    private boolean AnimateSubBranchEndPoint = true;
    private float MaxSubbranchAngle = 0.7853982f;
    private float MaxMainBranchWidth = 0.1f;
    private float MaxSubBranchWidth = 0.1f;
    private boolean HasTexture = true;
    private String TextureName = null;
    private SFColorRGBA LightningColor = null;
    private int RealNumberOfLightnings;
    private int RealMaxNumberOfSubBranches;
    private float RealMaxMainBranchWidth;
    private float RealMaxSubBranchWidth;
    private float PercentStartRetract = 0.8f;
    private LinkedList LightningBeamEffectList = null;

    SFSpecialEffectLightningStorm() {
        this.EffectClassType = 18;
    }

    @Override
    protected void cleanUpSpecialEffect() {
        super.cleanUpSpecialEffect();
        this.cleanupLightningBeams();
    }

    @Override
    protected void doTickSpecialEffect() {
        super.doTickSpecialEffect();
        this.checkLightningBeams();
    }

    @Override
    protected int getMainEffectObjectType() {
        return 1;
    }

    @Override
    protected void initializeSpecialEffect() {
        super.initializeSpecialEffect();
        if (this.isRelationEffect()) {
            // empty if block
        }
        this.RealNumberOfLightnings = this.NumberOfLightnings;
        this.RealMaxNumberOfSubBranches = this.MaxNumSubBranches;
        this.RealMaxMainBranchWidth = this.MaxMainBranchWidth;
        this.RealMaxSubBranchWidth = this.MaxSubBranchWidth;
        this.initializeLightningBeams();
    }

    @Override
    protected void copyValues(SFSpecialEffect sFSpecialEffect) {
        super.copyValues(sFSpecialEffect);
        SFSpecialEffectLightningStorm sFSpecialEffectLightningStorm = (SFSpecialEffectLightningStorm)sFSpecialEffect;
        sFSpecialEffectLightningStorm.NumberOfLightnings = this.NumberOfLightnings;
        sFSpecialEffectLightningStorm.MaxNumSubBranches = this.MaxNumSubBranches;
        sFSpecialEffectLightningStorm.Radius = this.Radius;
        sFSpecialEffectLightningStorm.GroundHeight = this.GroundHeight;
        sFSpecialEffectLightningStorm.MaxLightningLifeTime = this.MaxLightningLifeTime;
        sFSpecialEffectLightningStorm.MaxNumBranchPoints = this.MaxNumBranchPoints;
        sFSpecialEffectLightningStorm.MaxRadius = this.MaxRadius;
        sFSpecialEffectLightningStorm.MaxRadiusPercentageDeviation = this.MaxRadiusPercentageDeviation;
        sFSpecialEffectLightningStorm.MaxNeighBourRadiusPercentageDeviation = this.MaxNeighBourRadiusPercentageDeviation;
        sFSpecialEffectLightningStorm.YAxisDeviation = this.YAxisDeviation;
        sFSpecialEffectLightningStorm.XAxisDeviation = this.XAxisDeviation;
        sFSpecialEffectLightningStorm.AnimateEndPoint = this.AnimateEndPoint;
        sFSpecialEffectLightningStorm.AnimateSubBranchEndPoint = this.AnimateSubBranchEndPoint;
        sFSpecialEffectLightningStorm.MaxSubbranchAngle = this.MaxSubbranchAngle;
        sFSpecialEffectLightningStorm.MaxMainBranchWidth = this.MaxMainBranchWidth;
        sFSpecialEffectLightningStorm.MaxSubBranchWidth = this.MaxSubBranchWidth;
        sFSpecialEffectLightningStorm.HasTexture = this.HasTexture;
        sFSpecialEffectLightningStorm.TextureName = this.TextureName;
        sFSpecialEffectLightningStorm.LightningColor = this.LightningColor;
    }

    @Override
    public void setDefaultValues() {
        super.setDefaultValues();
        this.NumberOfLightnings = 10;
        this.MaxNumSubBranches = 5;
        this.Radius = 20.0f;
        this.GroundHeight = 100.0f;
        this.MaxLightningLifeTime = 1.0f;
        this.MaxNumBranchPoints = 10;
        this.MaxRadius = 1.0f;
        this.MaxRadiusPercentageDeviation = 0.1f;
        this.MaxNeighBourRadiusPercentageDeviation = 0.1f;
        this.YAxisDeviation = true;
        this.XAxisDeviation = true;
        this.AnimateEndPoint = true;
        this.AnimateSubBranchEndPoint = true;
        this.MaxSubbranchAngle = 0.7853982f;
        this.MaxMainBranchWidth = 0.1f;
        this.MaxSubBranchWidth = 0.1f;
        this.HasTexture = true;
        this.TextureName = null;
        this.LightningColor = SFColorRGBA.BRIGHT_WHITE;
    }

    private void initializeLightningBeams() {
        this.LightningBeamEffectList = ner.rzo();
        nir nir2 = new nir(1.5707964f, 0.0f, 0.0f);
        for (int i = 0; i < this.RealNumberOfLightnings; ++i) {
            SFSpecialEffectLightningBeam sFSpecialEffectLightningBeam = this.jdy();
            float f = nhd.sgo();
            SFVector3 sFVector3 = new SFVector3(this.getTargetPosition());
            sFVector3.x += f * this.Radius;
            f = nhd.sgo();
            sFVector3.z += f * this.Radius;
            sFVector3.y += this.GroundHeight;
            sFSpecialEffectLightningBeam.setTargetPosition(sFVector3);
            sFSpecialEffectLightningBeam.setSourcePosition(sFVector3);
            sFSpecialEffectLightningBeam.setSourceRotation(nir2);
            double d = (double)this.MaxLightningLifeTime * Math.random();
            if (d < (double)(this.MaxLightningLifeTime / 10.0f)) {
                d = this.MaxLightningLifeTime / 10.0f;
            }
            if (!this.hasInfiniteDuration() && d > this.getDuration()) {
                d = this.getDuration();
            }
            sFSpecialEffectLightningBeam.setDuration(d);
            sFSpecialEffectLightningBeam.setStartTime(this.getStartTime());
            sFSpecialEffectLightningBeam.CurrentTime = this.getStartTime();
            sFSpecialEffectLightningBeam.initializeSpecialEffect();
            this.LightningBeamEffectList.add(sFSpecialEffectLightningBeam);
        }
    }

    SFSpecialEffectLightningBeam jdy() {
        SFSpecialEffectLightningBeam sFSpecialEffectLightningBeam = new SFSpecialEffectLightningBeam();
        sFSpecialEffectLightningBeam.setPower(1.0f);
        sFSpecialEffectLightningBeam.setActive(true);
        sFSpecialEffectLightningBeam.setAffectCamera(false);
        sFSpecialEffectLightningBeam.setConstantSize(false);
        sFSpecialEffectLightningBeam.setContainerManager(null);
        sFSpecialEffectLightningBeam.setInheritDuration(false);
        sFSpecialEffectLightningBeam.setRelationEffect(false);
        sFSpecialEffectLightningBeam.setMainEffect(false);
        sFSpecialEffectLightningBeam.setMessageDelegator(this.getMessageDelegator());
        sFSpecialEffectLightningBeam.setServerObject(false);
        sFSpecialEffectLightningBeam.setHasTexture(this.HasTexture);
        sFSpecialEffectLightningBeam.setTextureName(this.TextureName);
        sFSpecialEffectLightningBeam.setIntroPercent(0.0f);
        sFSpecialEffectLightningBeam.setOuttroPercent(0.5f);
        sFSpecialEffectLightningBeam.setConstantSize(false);
        float f = this.GroundHeight + (float)Math.random() * this.GroundHeight * 0.2f;
        sFSpecialEffectLightningBeam.setLength(f);
        sFSpecialEffectLightningBeam.setLineColor(this.LightningColor);
        sFSpecialEffectLightningBeam.setMainBranchWidth(this.RealMaxMainBranchWidth);
        sFSpecialEffectLightningBeam.setSubBranchWidth(this.RealMaxSubBranchWidth);
        sFSpecialEffectLightningBeam.setMaxNeighBourRadiusPercentageDeviation(this.MaxNeighBourRadiusPercentageDeviation);
        sFSpecialEffectLightningBeam.setMaxRadiusPercentageDeviation(this.MaxRadiusPercentageDeviation);
        sFSpecialEffectLightningBeam.setMaxRadius(this.MaxRadius);
        sFSpecialEffectLightningBeam.setMaxSubBranchAngle(this.MaxSubbranchAngle);
        sFSpecialEffectLightningBeam.setNumPoints(this.MaxNumBranchPoints);
        sFSpecialEffectLightningBeam.setXAxisDeviation(this.XAxisDeviation);
        sFSpecialEffectLightningBeam.setYAxisDeviation(this.YAxisDeviation);
        sFSpecialEffectLightningBeam.setAnimateEndPoint(this.AnimateEndPoint);
        sFSpecialEffectLightningBeam.setAnimateSubbranchEndPoint(this.AnimateSubBranchEndPoint);
        sFSpecialEffectLightningBeam.setTransformPoints(true);
        return sFSpecialEffectLightningBeam;
    }

    private void checkLightningBeams() {
        float f;
        Object object;
        int n = 0;
        Iterator iterator = this.LightningBeamEffectList.iterator();
        while (iterator.hasNext()) {
            object = (SFSpecialEffectLightningBeam)iterator.next();
            if (((SFSpecialEffect)object).getStartTime().TotalTime + ((SFSpecialEffect)object).getDuration() < this.CurrentTime.TotalTime) {
                ((SFSpecialEffectLightningBeam)object).cleanUpSpecialEffect();
                iterator.remove();
                if (!this.hasInfiniteDuration()) {
                    double d = this.CurrentTime.TotalTime - this.StartTime.TotalTime;
                    f = (float)(d / this.getDuration());
                    if (f >= this.PercentStartRetract) {
                        if (!(Math.random() > 0.7)) continue;
                        ++n;
                        continue;
                    }
                    ++n;
                    continue;
                }
                ++n;
                continue;
            }
            ((SFSpecialEffect)object).doTick(this.CurrentTime);
        }
        object = new nir(1.5707964f, 0.0f, 0.0f);
        for (int i = 0; i < n; ++i) {
            double d;
            SFSpecialEffectLightningBeam sFSpecialEffectLightningBeam = this.jdy();
            f = nhd.sgo();
            SFVector3 sFVector3 = new SFVector3(this.getTargetPosition());
            sFVector3.x += f * this.Radius;
            f = nhd.sgo();
            sFVector3.z += f * this.Radius;
            sFVector3.y += this.GroundHeight;
            sFSpecialEffectLightningBeam.setTargetPosition(sFVector3);
            sFSpecialEffectLightningBeam.setSourcePosition(sFVector3);
            sFSpecialEffectLightningBeam.setSourceRotation((nir)object);
            double d2 = (double)this.MaxLightningLifeTime * Math.random();
            if (d2 < (double)(this.MaxLightningLifeTime / 10.0f)) {
                d2 = this.MaxLightningLifeTime / 10.0f;
            }
            if (!this.hasInfiniteDuration() && d2 + this.CurrentTime.TotalTime > (d = this.StartTime.TotalTime + this.getDuration())) {
                d2 = d - this.CurrentTime.TotalTime;
            }
            sFSpecialEffectLightningBeam.setDuration(d2);
            sFSpecialEffectLightningBeam.setStartTime(this.CurrentTime);
            sFSpecialEffectLightningBeam.CurrentTime = this.CurrentTime;
            sFSpecialEffectLightningBeam.initializeSpecialEffect();
            this.LightningBeamEffectList.add(sFSpecialEffectLightningBeam);
        }
    }

    private void cleanupLightningBeams() {
        for (SFSpecialEffectLightningBeam sFSpecialEffectLightningBeam : this.LightningBeamEffectList) {
            sFSpecialEffectLightningBeam.cleanUpSpecialEffect();
        }
    }

    public boolean isAnimateEndPoint() {
        return this.AnimateEndPoint;
    }

    public void setAnimateEndPoint(boolean bl) {
        this.AnimateEndPoint = bl;
    }

    public boolean isAnimateSubBranchEndPoint() {
        return this.AnimateSubBranchEndPoint;
    }

    public void setAnimateSubBranchEndPoint(boolean bl) {
        this.AnimateSubBranchEndPoint = bl;
    }

    public float getGroundHeight() {
        return this.GroundHeight;
    }

    public void setGroundHeight(float f) {
        this.GroundHeight = f;
    }

    public boolean isHasTexture() {
        return this.HasTexture;
    }

    public void setHasTexture(boolean bl) {
        this.HasTexture = bl;
    }

    public SFColorRGBA getLightningColor() {
        return this.LightningColor;
    }

    public void setLightningColor(SFColorRGBA sFColorRGBA) {
        this.LightningColor = sFColorRGBA;
    }

    public float getMaxLightningLifeTime() {
        return this.MaxLightningLifeTime;
    }

    public void setMaxLightningLifeTime(float f) {
        this.MaxLightningLifeTime = f;
    }

    public float getMaxMainBranchWidth() {
        return this.MaxMainBranchWidth;
    }

    public void setMaxMainBranchWidth(float f) {
        this.MaxMainBranchWidth = f;
    }

    public float getMaxNeighBourRadiusPercentageDeviation() {
        return this.MaxNeighBourRadiusPercentageDeviation;
    }

    public void setMaxNeighBourRadiusPercentageDeviation(float f) {
        this.MaxNeighBourRadiusPercentageDeviation = f;
    }

    public int getMaxNumBranchPoints() {
        return this.MaxNumBranchPoints;
    }

    public void setMaxNumBranchPoints(int n) {
        this.MaxNumBranchPoints = n;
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

    public float getMaxSubbranchAngle() {
        return this.MaxSubbranchAngle;
    }

    public void setMaxSubbranchAngle(float f) {
        this.MaxSubbranchAngle = f;
    }

    public float getMaxSubBranchWidth() {
        return this.MaxSubBranchWidth;
    }

    public void setMaxSubBranchWidth(float f) {
        this.MaxSubBranchWidth = f;
    }

    public int getNumberOfLightnings() {
        return this.NumberOfLightnings;
    }

    public void setNumberOfLightnings(int n) {
        this.NumberOfLightnings = n;
    }

    public float getRadius() {
        return this.Radius;
    }

    public void setRadius(float f) {
        this.Radius = f;
    }

    public String getTextureName() {
        return this.TextureName;
    }

    public void setTextureName(String string) {
        this.TextureName = string;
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
}

