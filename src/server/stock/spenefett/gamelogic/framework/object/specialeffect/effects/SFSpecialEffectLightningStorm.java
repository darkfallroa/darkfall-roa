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
        this.LightningBeamEffectList = kvs.cgD();
        jei jei2 = new jei(1.5707964f, 0.0f, 0.0f);
        for (int i2 = 0; i2 < this.RealNumberOfLightnings; ++i2) {
            SFSpecialEffectLightningBeam sFSpecialEffectLightningBeam = this.vP();
            float f2 = izc.bLP();
            SFVector3 sFVector3 = new SFVector3(this.getTargetPosition());
            sFVector3.x += f2 * this.Radius;
            f2 = izc.bLP();
            sFVector3.z += f2 * this.Radius;
            sFVector3.y += this.GroundHeight;
            sFSpecialEffectLightningBeam.setTargetPosition(sFVector3);
            sFSpecialEffectLightningBeam.setSourcePosition(sFVector3);
            sFSpecialEffectLightningBeam.setSourceRotation(jei2);
            double d2 = (double)this.MaxLightningLifeTime * Math.random();
            if (d2 < (double)(this.MaxLightningLifeTime / 10.0f)) {
                d2 = this.MaxLightningLifeTime / 10.0f;
            }
            if (!this.hasInfiniteDuration() && d2 > this.getDuration()) {
                d2 = this.getDuration();
            }
            sFSpecialEffectLightningBeam.setDuration(d2);
            sFSpecialEffectLightningBeam.setStartTime(this.getStartTime());
            sFSpecialEffectLightningBeam.CurrentTime = this.getStartTime();
            sFSpecialEffectLightningBeam.initializeSpecialEffect();
            this.LightningBeamEffectList.add(sFSpecialEffectLightningBeam);
        }
    }

    SFSpecialEffectLightningBeam vP() {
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
        float f2 = this.GroundHeight + (float)Math.random() * this.GroundHeight * 0.2f;
        sFSpecialEffectLightningBeam.setLength(f2);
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
        float f2;
        Object object;
        int n2 = 0;
        Iterator iterator = this.LightningBeamEffectList.iterator();
        while (iterator.hasNext()) {
            object = (SFSpecialEffectLightningBeam)iterator.next();
            if (((SFSpecialEffect)object).getStartTime().TotalTime + ((SFSpecialEffect)object).getDuration() < this.CurrentTime.TotalTime) {
                ((SFSpecialEffectLightningBeam)object).cleanUpSpecialEffect();
                iterator.remove();
                if (!this.hasInfiniteDuration()) {
                    double d2 = this.CurrentTime.TotalTime - this.StartTime.TotalTime;
                    f2 = (float)(d2 / this.getDuration());
                    if (f2 >= this.PercentStartRetract) {
                        if (!(Math.random() > 0.7)) continue;
                        ++n2;
                        continue;
                    }
                    ++n2;
                    continue;
                }
                ++n2;
                continue;
            }
            ((SFSpecialEffect)object).doTick(this.CurrentTime);
        }
        object = new jei(1.5707964f, 0.0f, 0.0f);
        for (int i2 = 0; i2 < n2; ++i2) {
            double d3;
            SFSpecialEffectLightningBeam sFSpecialEffectLightningBeam = this.vP();
            f2 = izc.bLP();
            SFVector3 sFVector3 = new SFVector3(this.getTargetPosition());
            sFVector3.x += f2 * this.Radius;
            f2 = izc.bLP();
            sFVector3.z += f2 * this.Radius;
            sFVector3.y += this.GroundHeight;
            sFSpecialEffectLightningBeam.setTargetPosition(sFVector3);
            sFSpecialEffectLightningBeam.setSourcePosition(sFVector3);
            sFSpecialEffectLightningBeam.setSourceRotation((jei)object);
            double d4 = (double)this.MaxLightningLifeTime * Math.random();
            if (d4 < (double)(this.MaxLightningLifeTime / 10.0f)) {
                d4 = this.MaxLightningLifeTime / 10.0f;
            }
            if (!this.hasInfiniteDuration() && d4 + this.CurrentTime.TotalTime > (d3 = this.StartTime.TotalTime + this.getDuration())) {
                d4 = d3 - this.CurrentTime.TotalTime;
            }
            sFSpecialEffectLightningBeam.setDuration(d4);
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

    public void setAnimateEndPoint(boolean bl2) {
        this.AnimateEndPoint = bl2;
    }

    public boolean isAnimateSubBranchEndPoint() {
        return this.AnimateSubBranchEndPoint;
    }

    public void setAnimateSubBranchEndPoint(boolean bl2) {
        this.AnimateSubBranchEndPoint = bl2;
    }

    public float getGroundHeight() {
        return this.GroundHeight;
    }

    public void setGroundHeight(float f2) {
        this.GroundHeight = f2;
    }

    public boolean isHasTexture() {
        return this.HasTexture;
    }

    public void setHasTexture(boolean bl2) {
        this.HasTexture = bl2;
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

    public void setMaxLightningLifeTime(float f2) {
        this.MaxLightningLifeTime = f2;
    }

    public float getMaxMainBranchWidth() {
        return this.MaxMainBranchWidth;
    }

    public void setMaxMainBranchWidth(float f2) {
        this.MaxMainBranchWidth = f2;
    }

    public float getMaxNeighBourRadiusPercentageDeviation() {
        return this.MaxNeighBourRadiusPercentageDeviation;
    }

    public void setMaxNeighBourRadiusPercentageDeviation(float f2) {
        this.MaxNeighBourRadiusPercentageDeviation = f2;
    }

    public int getMaxNumBranchPoints() {
        return this.MaxNumBranchPoints;
    }

    public void setMaxNumBranchPoints(int n2) {
        this.MaxNumBranchPoints = n2;
    }

    public int getMaxNumSubBranches() {
        return this.MaxNumSubBranches;
    }

    public void setMaxNumSubBranches(int n2) {
        this.MaxNumSubBranches = n2;
    }

    public float getMaxRadius() {
        return this.MaxRadius;
    }

    public void setMaxRadius(float f2) {
        this.MaxRadius = f2;
    }

    public float getMaxRadiusPercentageDeviation() {
        return this.MaxRadiusPercentageDeviation;
    }

    public void setMaxRadiusPercentageDeviation(float f2) {
        this.MaxRadiusPercentageDeviation = f2;
    }

    public float getMaxSubbranchAngle() {
        return this.MaxSubbranchAngle;
    }

    public void setMaxSubbranchAngle(float f2) {
        this.MaxSubbranchAngle = f2;
    }

    public float getMaxSubBranchWidth() {
        return this.MaxSubBranchWidth;
    }

    public void setMaxSubBranchWidth(float f2) {
        this.MaxSubBranchWidth = f2;
    }

    public int getNumberOfLightnings() {
        return this.NumberOfLightnings;
    }

    public void setNumberOfLightnings(int n2) {
        this.NumberOfLightnings = n2;
    }

    public float getRadius() {
        return this.Radius;
    }

    public void setRadius(float f2) {
        this.Radius = f2;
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

    public void setXAxisDeviation(boolean bl2) {
        this.XAxisDeviation = bl2;
    }

    public boolean isYAxisDeviation() {
        return this.YAxisDeviation;
    }

    public void setYAxisDeviation(boolean bl2) {
        this.YAxisDeviation = bl2;
    }
}

