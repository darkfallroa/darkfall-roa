// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.specialeffect.effects;

import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.gamelogic.framework.object.specialeffect.atoms.SFSpecialEffectRenderEffect2DAtom;
import spenefett.gamelogic.framework.object.specialeffect.effects.SFSpecialEffect;
import spenefett.response.SFResponseBase;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFVector2;
import spenefett.util.SFVector3;

public class SFSpecialEffect2DFlash
extends SFSpecialEffect {
    private SFSpecialEffectRenderEffect2DAtom SpriteAtom = null;
    private SFColorRGBA StartColor = null;
    private SFColorRGBA EndColor = null;
    private float FadeInTimePercent = 0.0f;
    private float FadeOutTimePercent = 1.0f;
    private String TextureName = null;
    private int SpriteSize = 256;
    private float PercentScreenSize = 1.0f;
    private boolean CameraDependent = true;
    private float DotCameraDependent = 1.0f;
    private int SpecialEffect2DLayer = 0;
    private float PercentOfMaxDistanceToAffectMaxium = 0.2f;
    private float MinAffectTransparancy = 0.1f;
    private boolean CheckPhysicalVisibility = false;

    SFSpecialEffect2DFlash() {
        this.EffectClassType = 53;
    }

    @Override
    protected void cleanUpSpecialEffect() {
        super.cleanUpSpecialEffect();
        this.removeSprite();
    }

    @Override
    protected void doTickSpecialEffect() {
        super.doTickSpecialEffect();
        this.checkSpriteColor();
    }

    @Override
    protected void initializeSpecialEffect() {
        super.initializeSpecialEffect();
        if (SFDarkfallConfig.dep.isGM()) {
            return;
        }
        this.createSprite();
    }

    @Override
    protected int getMainEffectObjectType() {
        return 6;
    }

    @Override
    protected void copyValues(SFSpecialEffect sFSpecialEffect) {
        super.copyValues(sFSpecialEffect);
        SFSpecialEffect2DFlash sFSpecialEffect2DFlash = (SFSpecialEffect2DFlash)sFSpecialEffect;
        sFSpecialEffect2DFlash.StartColor = this.StartColor;
        sFSpecialEffect2DFlash.EndColor = this.EndColor;
        sFSpecialEffect2DFlash.FadeInTimePercent = this.FadeInTimePercent;
        sFSpecialEffect2DFlash.FadeOutTimePercent = this.FadeOutTimePercent;
        sFSpecialEffect2DFlash.TextureName = this.TextureName;
        sFSpecialEffect2DFlash.SpriteSize = this.SpriteSize;
        sFSpecialEffect2DFlash.PercentScreenSize = this.PercentScreenSize;
        sFSpecialEffect2DFlash.CameraDependent = this.CameraDependent;
        sFSpecialEffect2DFlash.DotCameraDependent = this.DotCameraDependent;
        sFSpecialEffect2DFlash.SpecialEffect2DLayer = this.SpecialEffect2DLayer;
        sFSpecialEffect2DFlash.PercentOfMaxDistanceToAffectMaxium = this.PercentOfMaxDistanceToAffectMaxium;
        sFSpecialEffect2DFlash.MinAffectTransparancy = this.MinAffectTransparancy;
        sFSpecialEffect2DFlash.CheckPhysicalVisibility = this.CheckPhysicalVisibility;
    }

    @Override
    public void setDefaultValues() {
        super.setDefaultValues();
        this.StartColor = SFColorRGBA.BRIGHT_WHITE;
        this.EndColor = SFColorRGBA.BRIGHT_WHITE_TRANSPARENT;
        this.FadeInTimePercent = 0.1f;
        this.FadeOutTimePercent = 0.1f;
        this.TextureName = "";
        this.SpriteSize = 256;
        this.PercentScreenSize = 1.0f;
        this.CameraDependent = false;
        this.DotCameraDependent = 0.5f;
        this.SpecialEffect2DLayer = 0;
        this.PercentOfMaxDistanceToAffectMaxium = 0.2f;
        this.MinAffectTransparancy = 0.1f;
        this.CheckPhysicalVisibility = false;
    }

    private void checkPhysicalVisibility() {
        SFVector3 sFVector3 = this.getCameraPosition();
        SFVector3 sFVector32 = new SFVector3(this.getTargetPosition());
        sFVector32.subtract(sFVector3);
        SFVector3 sFVector33 = new SFVector3(sFVector32);
        sFVector33.normalize();
        SFVector3 sFVector34 = new SFVector3(sFVector33);
        sFVector34.multiply(0.1f);
        sFVector32.subtract(sFVector34);
        float f = sFVector32.length();
        mhp mhp2 = (mhp)this.MessageDelegator.aae(2818);
        mhp2.ajnu = false;
        mhp2.acom = false;
        mhp2.dpn(2);
        mhp2.dpo(2);
        mhp2.afs(sFVector3);
        mhp2.agl(sFVector33);
        mhp2.setLength(f);
        mhp2.bmg(false);
        mhp2.afs = this.getGUID();
        mhp2.dpl(0);
        this.MessageDelegator.aaa(mhp2);
    }

    @Override
    public void receiveResponse(SFResponseBase sFResponseBase) {
        switch (sFResponseBase.roa()) {
            case 4866: {
                this.handleLineContainmentResponse((mrn)sFResponseBase);
                break;
            }
            default: {
                super.receiveResponse(sFResponseBase);
            }
        }
    }

    private void handleLineContainmentResponse(mrn mrn2) {
        if (mrn2.ResourceTypes == null) {
            this.createActualSprite();
            return;
        }
        if (mrn2.ResourceTypes.length == 0) {
            this.createActualSprite();
            return;
        }
        boolean bl = false;
        for (int i = 0; i < mrn2.ResourceTypes.length; ++i) {
            if (SFGamelogicInfo.sby().aak(mrn2.ResourceTypes[i], SFResourceConstants.ucg, true)) continue;
            bl = true;
            break;
        }
        if (!bl) {
            this.createActualSprite();
        }
    }

    private void createSprite() {
        if (this.CameraDependent) {
            if (!this.isTargetPositionFacingCamera(this.DotCameraDependent)) {
                return;
            }
            if (!this.isTargetPositionWithinCameraDistance()) {
                return;
            }
        }
        if (this.CheckPhysicalVisibility) {
            this.checkPhysicalVisibility();
        } else {
            this.createActualSprite();
        }
    }

    private void createActualSprite() {
        float f = this.getTargetPositionDistanceFromCamera();
        float f2 = f / this.getMaxAffectCameraDistance();
        f2 = nhd.aax(f2, 0.0f, 1.0f);
        if (f < this.getMaxAffectCameraDistance() * this.PercentOfMaxDistanceToAffectMaxium) {
            f2 = 0.0f;
        }
        if ((f2 = 1.0f - f2) < this.MinAffectTransparancy) {
            f2 = this.MinAffectTransparancy;
        }
        this.StartColor = new SFColorRGBA(this.StartColor.r, this.StartColor.g, this.StartColor.b, this.StartColor.a * f2);
        int n = (int)((float)SFDarkfallConfig.sab() * this.PercentScreenSize);
        int n2 = (int)((float)SFDarkfallConfig.sac() * this.PercentScreenSize);
        SFVector2 sFVector2 = new SFVector2();
        sFVector2.x = (float)n / (float)this.SpriteSize;
        sFVector2.y = (float)n2 / (float)this.SpriteSize;
        SFVector2 sFVector22 = new SFVector2();
        sFVector22.x = (int)((float)SFDarkfallConfig.sab() / 2.0f * (1.0f - this.PercentScreenSize));
        sFVector22.y = (int)((float)SFDarkfallConfig.sac() / 2.0f * (1.0f - this.PercentScreenSize));
        this.SpriteAtom = (SFSpecialEffectRenderEffect2DAtom)AtomFactory.createSpecialEffectAtom(15);
        this.SpriteAtom.setTextureName(this.TextureName);
        this.SpriteAtom.setVisible(true);
        this.SpriteAtom.setGUID(this.getNewEffectGuid());
        this.SpriteAtom.setTranslation(sFVector22);
        this.SpriteAtom.setScaling(sFVector2);
        this.SpriteAtom.setUseClipping(false);
        this.SpriteAtom.setUseRotation(false);
        this.SpriteAtom.setUseScaling(true);
        if (this.SpecialEffect2DLayer == 0) {
            this.SpriteAtom.setZ(0.01f);
        } else {
            this.SpriteAtom.setZ(0.02f);
        }
        if (this.FadeInTimePercent <= 0.0f || this.hasInfiniteDuration()) {
            this.SpriteAtom.setColor(this.StartColor);
        } else {
            this.SpriteAtom.setColor(this.EndColor);
        }
        this.MessageDelegator.aaa(this.SpriteAtom);
    }

    private void removeSprite() {
        if (this.SpriteAtom == null) {
            return;
        }
        this.MessageDelegator.aoi(this.SpriteAtom.getGUID());
    }

    private void checkSpriteColor() {
        if (this.SpriteAtom == null) {
            return;
        }
        if (this.hasInfiniteDuration()) {
            return;
        }
        if (this.FadeInTimePercent == 0.0f && this.FadeOutTimePercent == 1.0f) {
            return;
        }
        double d = this.MessageDelegator.fcs().TotalTime - this.StartTime.TotalTime;
        float f = (float)(d / this.getDuration());
        if (this.FadeInTimePercent > 0.0f && f < this.FadeInTimePercent) {
            float f2 = f / this.FadeInTimePercent;
            f2 = nhd.aax(f2, 0.0f, 1.0f);
            SFColorRGBA sFColorRGBA = SFColorRGBA.newLerp(this.EndColor, this.StartColor, f2);
            this.SpriteAtom.setColor(sFColorRGBA);
        } else if (this.FadeOutTimePercent < 1.0f && f > this.FadeOutTimePercent) {
            float f3 = (f - this.FadeOutTimePercent) / (1.0f - this.FadeOutTimePercent);
            if (f3 > 1.0f) {
                f3 = 1.0f;
            }
            SFColorRGBA sFColorRGBA = SFColorRGBA.newLerp(this.StartColor, this.EndColor, f3);
            this.SpriteAtom.setColor(sFColorRGBA);
        }
    }

    public boolean isCameraDependent() {
        return this.CameraDependent;
    }

    public void setCameraDependent(boolean bl) {
        this.CameraDependent = bl;
    }

    public float getDotCameraDependent() {
        return this.DotCameraDependent;
    }

    public void setDotCameraDependent(float f) {
        this.DotCameraDependent = f;
    }

    public SFColorRGBA getEndColor() {
        return this.EndColor;
    }

    public void setEndColor(SFColorRGBA sFColorRGBA) {
        this.EndColor = sFColorRGBA;
    }

    public float getFadeInTimePercent() {
        return this.FadeInTimePercent;
    }

    public void setFadeInTimePercent(float f) {
        this.FadeInTimePercent = f;
    }

    public float getFadeOutTimePercent() {
        return this.FadeOutTimePercent;
    }

    public void setFadeOutTimePercent(float f) {
        this.FadeOutTimePercent = f;
    }

    public float getPercentScreenSize() {
        return this.PercentScreenSize;
    }

    public void setPercentScreenSize(float f) {
        this.PercentScreenSize = f;
    }

    public int getSpecialEffect2DLayer() {
        return this.SpecialEffect2DLayer;
    }

    public void setSpecialEffect2DLayer(int n) {
        this.SpecialEffect2DLayer = n;
    }

    public int getSpriteSize() {
        return this.SpriteSize;
    }

    public void setSpriteSize(int n) {
        this.SpriteSize = n;
    }

    public SFColorRGBA getStartColor() {
        return this.StartColor;
    }

    public void setStartColor(SFColorRGBA sFColorRGBA) {
        this.StartColor = sFColorRGBA;
    }

    public String getTextureName() {
        return this.TextureName;
    }

    public void setTextureName(String string) {
        this.TextureName = string;
    }

    public float getPercentOfMaxDistanceToAffectMaxium() {
        return this.PercentOfMaxDistanceToAffectMaxium;
    }

    public void setPercentOfMaxDistanceToAffectMaxium(float f) {
        this.PercentOfMaxDistanceToAffectMaxium = f;
    }

    public float getMinAffectTransparancy() {
        return this.MinAffectTransparancy;
    }

    public void setMinAffectTransparancy(float f) {
        this.MinAffectTransparancy = f;
    }

    public boolean isCheckPhysicalVisibility() {
        return this.CheckPhysicalVisibility;
    }

    public void setCheckPhysicalVisibility(boolean bl) {
        this.CheckPhysicalVisibility = bl;
    }
}

