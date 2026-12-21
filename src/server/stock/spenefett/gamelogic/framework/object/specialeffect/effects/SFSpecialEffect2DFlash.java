// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.specialeffect.effects;

import spenefett.gamelogic.framework.object.specialeffect.atoms.SFSpecialEffectRenderEffect2DAtom;
import spenefett.gamelogic.framework.object.specialeffect.effects.SFSpecialEffect;
import spenefett.response.SFResponseBase;
import spenefett.util.SFColorRGBA;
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
        float f2 = sFVector32.length();
        dho dho2 = (dho)this.MessageDelegator.ef(2818);
        dho2.awP = false;
        dho2.jse = false;
        dho2.nR(2);
        dho2.nS(2);
        dho2.r(sFVector3);
        dho2.Y(sFVector33);
        dho2.setLength(f2);
        dho2.fm(false);
        dho2.ada = this.getGUID();
        dho2.vp(0);
        this.MessageDelegator.a(dho2);
    }

    @Override
    public void receiveResponse(SFResponseBase sFResponseBase) {
        switch (sFResponseBase.azW()) {
            case 4866: {
                this.handleLineContainmentResponse((bpi)sFResponseBase);
                break;
            }
            default: {
                super.receiveResponse(sFResponseBase);
            }
        }
    }

    private void handleLineContainmentResponse(bpi bpi2) {
        if (bpi2.ResourceTypes == null) {
            this.createActualSprite();
            return;
        }
        if (bpi2.ResourceTypes.length == 0) {
            this.createActualSprite();
            return;
        }
        boolean bl2 = false;
        for (int i2 = 0; i2 < bpi2.ResourceTypes.length; ++i2) {
            if (hsj.bvJ().b(bpi2.ResourceTypes[i2], lft.kXW, true)) continue;
            bl2 = true;
            break;
        }
        if (!bl2) {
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
        float f2 = this.getTargetPositionDistanceFromCamera();
        float f3 = f2 / this.getMaxAffectCameraDistance();
        f3 = izc.r(f3, 0.0f, 1.0f);
        if (f2 < this.getMaxAffectCameraDistance() * this.PercentOfMaxDistanceToAffectMaxium) {
            f3 = 0.0f;
        }
        if ((f3 = 1.0f - f3) < this.MinAffectTransparancy) {
            f3 = this.MinAffectTransparancy;
        }
        this.StartColor = new SFColorRGBA(this.StartColor.r, this.StartColor.g, this.StartColor.b, this.StartColor.a * f3);
        int n2 = (int)((float)hip.idk * this.PercentScreenSize);
        int n3 = (int)((float)hip.idl * this.PercentScreenSize);
        SFVector2 sFVector2 = new SFVector2();
        sFVector2.x = (float)n2 / (float)this.SpriteSize;
        sFVector2.y = (float)n3 / (float)this.SpriteSize;
        SFVector2 sFVector22 = new SFVector2();
        sFVector22.x = (int)((float)hip.idk / 2.0f * (1.0f - this.PercentScreenSize));
        sFVector22.y = (int)((float)hip.idk / 2.0f * (1.0f - this.PercentScreenSize));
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
        this.MessageDelegator.a(this.SpriteAtom);
    }

    private void removeSprite() {
        if (this.SpriteAtom == null) {
            return;
        }
        this.MessageDelegator.bv(this.SpriteAtom.getGUID());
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
        double d2 = this.MessageDelegator.yx().TotalTime - this.StartTime.TotalTime;
        float f2 = (float)(d2 / this.getDuration());
        if (this.FadeInTimePercent > 0.0f && f2 < this.FadeInTimePercent) {
            float f3 = f2 / this.FadeInTimePercent;
            f3 = izc.r(f3, 0.0f, 1.0f);
            SFColorRGBA sFColorRGBA = SFColorRGBA.newLerp(this.EndColor, this.StartColor, f3);
            this.SpriteAtom.setColor(sFColorRGBA);
        } else if (this.FadeOutTimePercent < 1.0f && f2 > this.FadeOutTimePercent) {
            float f4 = (f2 - this.FadeOutTimePercent) / (1.0f - this.FadeOutTimePercent);
            if (f4 > 1.0f) {
                f4 = 1.0f;
            }
            SFColorRGBA sFColorRGBA = SFColorRGBA.newLerp(this.StartColor, this.EndColor, f4);
            this.SpriteAtom.setColor(sFColorRGBA);
        }
    }

    public boolean isCameraDependent() {
        return this.CameraDependent;
    }

    public void setCameraDependent(boolean bl2) {
        this.CameraDependent = bl2;
    }

    public float getDotCameraDependent() {
        return this.DotCameraDependent;
    }

    public void setDotCameraDependent(float f2) {
        this.DotCameraDependent = f2;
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

    public void setFadeInTimePercent(float f2) {
        this.FadeInTimePercent = f2;
    }

    public float getFadeOutTimePercent() {
        return this.FadeOutTimePercent;
    }

    public void setFadeOutTimePercent(float f2) {
        this.FadeOutTimePercent = f2;
    }

    public float getPercentScreenSize() {
        return this.PercentScreenSize;
    }

    public void setPercentScreenSize(float f2) {
        this.PercentScreenSize = f2;
    }

    public int getSpecialEffect2DLayer() {
        return this.SpecialEffect2DLayer;
    }

    public void setSpecialEffect2DLayer(int n2) {
        this.SpecialEffect2DLayer = n2;
    }

    public int getSpriteSize() {
        return this.SpriteSize;
    }

    public void setSpriteSize(int n2) {
        this.SpriteSize = n2;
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

    public void setPercentOfMaxDistanceToAffectMaxium(float f2) {
        this.PercentOfMaxDistanceToAffectMaxium = f2;
    }

    public float getMinAffectTransparancy() {
        return this.MinAffectTransparancy;
    }

    public void setMinAffectTransparancy(float f2) {
        this.MinAffectTransparancy = f2;
    }

    public boolean isCheckPhysicalVisibility() {
        return this.CheckPhysicalVisibility;
    }

    public void setCheckPhysicalVisibility(boolean bl2) {
        this.CheckPhysicalVisibility = bl2;
    }
}

