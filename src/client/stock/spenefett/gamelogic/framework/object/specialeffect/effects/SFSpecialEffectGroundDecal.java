// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.specialeffect.effects;

import spenefett.gamelogic.framework.object.specialeffect.atoms.SFSpecialEffectAtom;
import spenefett.gamelogic.framework.object.specialeffect.atoms.SFSpecialEffectSplatterLightAtom;
import spenefett.gamelogic.framework.object.specialeffect.effects.SFSpecialEffect;
import spenefett.gui.darkfall.SFGuiDarkfall$TelegraphColor;
import spenefett.gui.darkfall.SFGuiDarkfall$TelegraphFillColor;
import spenefett.gui.darkfall.SFGuiManagerDarkfall;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFVector3;

public class SFSpecialEffectGroundDecal
extends SFSpecialEffect {
    private static final float UNIT_MESH_DIAMETER = 2.0f;
    private static final SFGuiDarkfall$TelegraphColor[] PushedPreset = new SFGuiDarkfall$TelegraphColor[3];
    private static final float[] PushedAlpha = new float[]{-1.0f, -1.0f, -1.0f};
    private static final int OUTLINE_SLOT = 1;
    private static final int FILL_SLOT = 2;
    private SFSpecialEffectSplatterLightAtom SplatterLight = null;
    private String kyl = "telegraph_disc.x";
    private int bkxz = 1;
    private SFColorRGBA DecalColor = null;
    private float RadiusScale = 1.0f;
    private float akfe = 0.35f;
    private float MinHeight = 3.0f;
    private boolean GrowToFull = false;
    private float GrowStartFraction = 0.05f;
    private float AppliedRadius = 0.0f;
    private float AppliedHeight = 0.0f;
    private static final float GROW_STEP = 0.02f;
    private float SentFraction = -1.0f;

    SFSpecialEffectGroundDecal() {
        this.EffectClassType = 104;
    }

    @Override
    protected int getMainEffectObjectType() {
        return 2;
    }

    @Override
    protected void initializeSpecialEffect() {
        super.initializeSpecialEffect();
        this.createDecal();
        if (this.isRelationEffect() && this.SplatterLight != null) {
            this.setupPositionalRelation(this.getTargetObjectGUID(), this.SplatterLight.getGUID(), this.getMainEffectObjectType());
        }
    }

    @Override
    protected void cleanUpSpecialEffect() {
        super.cleanUpSpecialEffect();
        this.removeDecal();
    }

    @Override
    protected void doTickSpecialEffect() {
        super.doTickSpecialEffect();
        this.pushColor();
        this.updateDecal();
    }

    private static SFGuiDarkfall$TelegraphColor playerTelegraphColor(int n) {
        if (SFGuiManagerDarkfall.aoff == null || SFGuiManagerDarkfall.aoff.mkz() == null) {
            return SFGuiDarkfall$TelegraphColor.RED;
        }
        hoi hoi2 = SFGuiManagerDarkfall.aoff.mkz().anvb;
        SFGuiDarkfall$TelegraphColor sFGuiDarkfall$TelegraphColor = (SFGuiDarkfall$TelegraphColor)hoi2.xsl().sss();
        if (sFGuiDarkfall$TelegraphColor == null) {
            sFGuiDarkfall$TelegraphColor = SFGuiDarkfall$TelegraphColor.RED;
        }
        if (n == 2 && hoi2.xsm() != null && hoi2.xsm().sss() != null) {
            return ((SFGuiDarkfall$TelegraphFillColor)hoi2.xsm().sss()).resolve(sFGuiDarkfall$TelegraphColor);
        }
        return sFGuiDarkfall$TelegraphColor;
    }

    private static float playerTelegraphOpacity(int n, float f) {
        if (SFGuiManagerDarkfall.aoff == null || SFGuiManagerDarkfall.aoff.mkz() == null) {
            return f;
        }
        hoi hoi2 = SFGuiManagerDarkfall.aoff.mkz().anvb;
        if (n == 1) {
            return (float)hoi2.xsn().ssl();
        }
        if (n == 2) {
            return (float)hoi2.xso().ssl();
        }
        return f;
    }

    private void pushColor() {
        if (this.DecalColor == null) {
            return;
        }
        if (this.bkxz < 0 || this.bkxz >= PushedAlpha.length) {
            return;
        }
        SFGuiDarkfall$TelegraphColor sFGuiDarkfall$TelegraphColor = SFSpecialEffectGroundDecal.playerTelegraphColor(this.bkxz);
        float f = SFSpecialEffectGroundDecal.playerTelegraphOpacity(this.bkxz, this.DecalColor.a);
        if (sFGuiDarkfall$TelegraphColor == PushedPreset[this.bkxz] && f == PushedAlpha[this.bkxz]) {
            return;
        }
        SFColorRGBA sFColorRGBA = sFGuiDarkfall$TelegraphColor.applyTo(this.DecalColor, f);
        miq miq2 = (miq)this.MessageDelegator.aae(1541);
        miq2.bjk(false);
        miq2.avf(false);
        miq2.bhx(this.getGUID());
        miq2.blu(this.getGUID());
        miq2.dqf(miq.bkxx);
        miq2.acm(sFColorRGBA);
        miq2.setColorNumber(this.bkxz);
        this.MessageDelegator.aaa(miq2);
        SFSpecialEffectGroundDecal.PushedPreset[this.bkxz] = sFGuiDarkfall$TelegraphColor;
        SFSpecialEffectGroundDecal.PushedAlpha[this.bkxz] = f;
    }

    private void createDecal() {
        if (this.bkxz < 0 || this.bkxz >= PushedAlpha.length) {
            this.bkxz = 1;
        }
        this.pushColor();
        float f = this.getPowerRadius();
        this.AppliedRadius = f > 0.0f ? f * this.RadiusScale : this.RadiusScale;
        this.AppliedHeight = this.AppliedRadius * this.akfe;
        if (this.AppliedHeight < this.MinHeight) {
            this.AppliedHeight = this.MinHeight;
        }
        this.SplatterLight = (SFSpecialEffectSplatterLightAtom)AtomFactory.createSpecialEffectAtom(22);
        this.SplatterLight.setGUID(this.getMainAtomGuid());
        this.SplatterLight.setActive(true);
        this.SplatterLight.setOn(true);
        this.SplatterLight.setColorNumber(this.bkxz);
        this.SplatterLight.setMeshName(this.kyl);
        this.SplatterLight.setStaticGeometryOnly(true);
        this.SplatterLight.setRotation(new nir());
        this.SplatterLight.setPosition(this.getTargetPosition() != null ? new SFVector3(this.getTargetPosition()) : new SFVector3());
        float f2 = (float)Math.sqrt(this.AppliedRadius * this.AppliedRadius + this.AppliedHeight * this.AppliedHeight);
        this.SplatterLight.setRadius(f2);
        this.SplatterLight.setMaxRadius(f2);
        this.SplatterLight.setScale(this.computeScale(this.GrowToFull ? this.GrowStartFraction : 1.0f));
        this.MessageDelegator.aaa(this.SplatterLight);
    }

    private SFVector3 computeScale(float f) {
        float f2 = this.AppliedRadius * f * 2.0f;
        return new SFVector3(f2, this.AppliedHeight * 2.0f, f2);
    }

    private void updateDecal() {
        if (!this.GrowToFull || this.SplatterLight == null) {
            return;
        }
        if (this.hasInfiniteDuration()) {
            return;
        }
        double d = this.getDuration();
        if (d <= 0.0) {
            return;
        }
        float f = (float)((this.CurrentTime.TotalTime - this.StartTime.TotalTime) / d);
        f = nhd.aax(f, 0.0f, 1.0f);
        float f2 = this.GrowStartFraction + (1.0f - this.GrowStartFraction) * f;
        if (this.SentFraction >= 0.0f && f < 1.0f && Math.abs(f2 - this.SentFraction) < 0.02f) {
            return;
        }
        this.SentFraction = f2;
        this.SplatterLight.setScale(this.computeScale(f2));
    }

    private void removeDecal() {
        if (this.SplatterLight != null) {
            SFSpecialEffectAtom.getSpecialEffectAtomGarbageCollector().setAtomScheduledForRemoval(this.SplatterLight);
            this.SplatterLight = null;
        }
    }

    @Override
    public void setDefaultValues() {
        super.setDefaultValues();
        this.kyl = "telegraph_disc.x";
        this.bkxz = 1;
        this.DecalColor = null;
        this.RadiusScale = 1.0f;
        this.akfe = 0.35f;
        this.MinHeight = 3.0f;
        this.GrowToFull = false;
        this.GrowStartFraction = 0.05f;
    }

    @Override
    protected void copyValues(SFSpecialEffect sFSpecialEffect) {
        super.copyValues(sFSpecialEffect);
        SFSpecialEffectGroundDecal sFSpecialEffectGroundDecal = (SFSpecialEffectGroundDecal)sFSpecialEffect;
        sFSpecialEffectGroundDecal.kyl = this.kyl;
        sFSpecialEffectGroundDecal.bkxz = this.bkxz;
        sFSpecialEffectGroundDecal.DecalColor = this.DecalColor != null ? new SFColorRGBA(this.DecalColor) : null;
        sFSpecialEffectGroundDecal.RadiusScale = this.RadiusScale;
        sFSpecialEffectGroundDecal.akfe = this.akfe;
        sFSpecialEffectGroundDecal.MinHeight = this.MinHeight;
        sFSpecialEffectGroundDecal.GrowToFull = this.GrowToFull;
        sFSpecialEffectGroundDecal.GrowStartFraction = this.GrowStartFraction;
        sFSpecialEffectGroundDecal.SentFraction = -1.0f;
    }

    @Override
    public SFSpecialEffectAtom getAtom(int n) {
        return this.SplatterLight;
    }

    @Override
    public int getAtomCount() {
        return 1;
    }

    public String getMeshName() {
        return this.kyl;
    }

    public void setMeshName(String string) {
        this.kyl = string;
    }

    public int getColorNumber() {
        return this.bkxz;
    }

    public void setColorNumber(int n) {
        this.bkxz = n;
    }

    public SFColorRGBA getDecalColor() {
        return this.DecalColor;
    }

    public void setDecalColor(SFColorRGBA sFColorRGBA) {
        this.DecalColor = sFColorRGBA;
    }

    public float getRadiusScale() {
        return this.RadiusScale;
    }

    public void setRadiusScale(float f) {
        this.RadiusScale = f;
    }

    public float getHeightScale() {
        return this.akfe;
    }

    public void setHeightScale(float f) {
        this.akfe = f;
    }

    public float getMinHeight() {
        return this.MinHeight;
    }

    public void setMinHeight(float f) {
        this.MinHeight = f;
    }

    public boolean isGrowToFull() {
        return this.GrowToFull;
    }

    public void setGrowToFull(boolean bl) {
        this.GrowToFull = bl;
    }

    public float getGrowStartFraction() {
        return this.GrowStartFraction;
    }

    public void setGrowStartFraction(float f) {
        this.GrowStartFraction = f;
    }
}

