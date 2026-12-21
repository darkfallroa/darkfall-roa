// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.specialeffect.effects;

import spenefett.gamelogic.framework.object.specialeffect.atoms.SFSpecialEffectRenderEffect2DAtom;
import spenefett.gamelogic.framework.object.specialeffect.effects.SFSpecialEffect;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFVector2;

public class SFSpecialEffect2DZoomer
extends SFSpecialEffect {
    private SFSpecialEffectRenderEffect2DAtom SpriteAtom = null;
    private SFColorRGBA StartColor = null;
    private SFColorRGBA EndColor = null;
    private String TextureName = null;
    private int SpriteSizeX = 512;
    private int SpriteSizeY = 256;
    private float PercentScreenSizeStart = 0.1f;
    private float PercentScreenSizeEnd = 1.0f;
    private int SpecialEffect2DLayer = 2;
    private float IntroTimePercent = 0.1f;
    private float FadeOutTimePercent = 0.9f;
    private boolean ShakeOnIntro = false;
    private boolean ShakeAfterIntro = false;
    private int MaxShakeXPixels = 10;
    private int MaxShakeYPixels = 10;

    SFSpecialEffect2DZoomer() {
        this.EffectClassType = 87;
    }

    @Override
    protected void cleanUpSpecialEffect() {
        super.cleanUpSpecialEffect();
        this.removeSprite();
    }

    @Override
    protected void doTickSpecialEffect() {
        super.doTickSpecialEffect();
        this.checkSprite();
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
        SFSpecialEffect2DZoomer sFSpecialEffect2DZoomer = (SFSpecialEffect2DZoomer)sFSpecialEffect;
        sFSpecialEffect2DZoomer.StartColor = this.StartColor;
        sFSpecialEffect2DZoomer.EndColor = this.EndColor;
        sFSpecialEffect2DZoomer.TextureName = this.TextureName;
        sFSpecialEffect2DZoomer.SpriteSizeX = this.SpriteSizeX;
        sFSpecialEffect2DZoomer.SpriteSizeY = this.SpriteSizeY;
        sFSpecialEffect2DZoomer.PercentScreenSizeStart = this.PercentScreenSizeStart;
        sFSpecialEffect2DZoomer.PercentScreenSizeEnd = this.PercentScreenSizeEnd;
        sFSpecialEffect2DZoomer.SpecialEffect2DLayer = this.SpecialEffect2DLayer;
        sFSpecialEffect2DZoomer.IntroTimePercent = this.IntroTimePercent;
        sFSpecialEffect2DZoomer.FadeOutTimePercent = this.FadeOutTimePercent;
        sFSpecialEffect2DZoomer.ShakeOnIntro = this.ShakeOnIntro;
        sFSpecialEffect2DZoomer.ShakeAfterIntro = this.ShakeAfterIntro;
        sFSpecialEffect2DZoomer.MaxShakeXPixels = this.MaxShakeXPixels;
        sFSpecialEffect2DZoomer.MaxShakeYPixels = this.MaxShakeYPixels;
    }

    @Override
    public void setDefaultValues() {
        super.setDefaultValues();
        this.StartColor = SFColorRGBA.BRIGHT_WHITE_TRANSPARENT;
        this.EndColor = SFColorRGBA.BRIGHT_WHITE;
        this.TextureName = null;
        this.SpriteSizeX = 512;
        this.SpriteSizeY = 256;
        this.PercentScreenSizeStart = 0.1f;
        this.PercentScreenSizeEnd = 1.0f;
        this.SpecialEffect2DLayer = 2;
        this.IntroTimePercent = 0.1f;
        this.FadeOutTimePercent = 0.9f;
        this.ShakeOnIntro = false;
        this.ShakeAfterIntro = false;
        this.MaxShakeXPixels = 10;
        this.MaxShakeYPixels = 10;
    }

    private SFVector2 getScalingFromPercent(float f2) {
        float f3 = (float)hip.idk / (float)this.SpriteSizeX;
        float f4 = (float)hip.idl / (float)this.SpriteSizeY;
        return new SFVector2(f3 *= f2, f4 *= f2);
    }

    private SFVector2 getTranslationFromScale(SFVector2 sFVector2) {
        float f2 = (float)hip.idk / 2.0f;
        float f3 = (float)hip.idl / 2.0f;
        return new SFVector2(f2 -= sFVector2.x * (float)(this.SpriteSizeX / 2), f3 -= sFVector2.y * (float)(this.SpriteSizeY / 2));
    }

    private SFVector2 getStartScaling() {
        if (this.IntroTimePercent <= 0.0f) {
            return this.getScalingFromPercent(this.PercentScreenSizeEnd);
        }
        return this.getScalingFromPercent(this.PercentScreenSizeStart);
    }

    private SFColorRGBA getStartingColor() {
        if (this.IntroTimePercent <= 0.0f) {
            return this.EndColor;
        }
        return this.StartColor;
    }

    private void createSprite() {
        SFVector2 sFVector2 = this.getStartScaling();
        SFVector2 sFVector22 = this.getTranslationFromScale(sFVector2);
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
        } else if (this.SpecialEffect2DLayer == 1) {
            this.SpriteAtom.setZ(0.02f);
        } else if (this.SpecialEffect2DLayer == 2) {
            this.SpriteAtom.setZ(1.01f);
        }
        this.SpriteAtom.setColor(this.getStartingColor());
        this.MessageDelegator.a(this.SpriteAtom);
    }

    private void removeSprite() {
        if (this.SpriteAtom == null) {
            return;
        }
        this.MessageDelegator.bv(this.SpriteAtom.getGUID());
        this.SpriteAtom = null;
    }

    private void shakeTranslation(SFVector2 sFVector2) {
        sFVector2.x += izc.A(-this.MaxShakeXPixels / 2, this.MaxShakeXPixels / 2);
        sFVector2.y += izc.A(-this.MaxShakeYPixels / 2, this.MaxShakeYPixels / 2);
    }

    private void checkSprite() {
        if (this.SpriteAtom == null) {
            return;
        }
        if (this.hasInfiniteDuration()) {
            return;
        }
        double d2 = this.MessageDelegator.yx().TotalTime - this.StartTime.TotalTime;
        float f2 = (float)(d2 / this.getDuration());
        if (this.IntroTimePercent > 0.0f && this.IntroTimePercent >= f2) {
            float f3 = f2 / this.IntroTimePercent;
            f3 = izc.r(f3, 0.0f, 1.0f);
            float f4 = koz.lerp(this.PercentScreenSizeStart, this.PercentScreenSizeEnd, f3);
            SFColorRGBA sFColorRGBA = SFColorRGBA.newLerp(this.StartColor, this.EndColor, f3);
            SFVector2 sFVector2 = this.getScalingFromPercent(f4);
            SFVector2 sFVector22 = this.getTranslationFromScale(sFVector2);
            if (this.ShakeOnIntro) {
                this.shakeTranslation(sFVector22);
            }
            this.SpriteAtom.setScaling(sFVector2);
            this.SpriteAtom.setTranslation(sFVector22);
            this.SpriteAtom.setColor(sFColorRGBA);
        } else if (f2 < this.FadeOutTimePercent) {
            if (this.ShakeAfterIntro) {
                SFVector2 sFVector2 = this.getScalingFromPercent(this.PercentScreenSizeEnd);
                SFVector2 sFVector23 = this.getTranslationFromScale(sFVector2);
                this.shakeTranslation(sFVector23);
                this.SpriteAtom.setScaling(sFVector2);
                this.SpriteAtom.setTranslation(sFVector23);
                this.SpriteAtom.setColor(this.EndColor);
            }
        } else {
            if (this.ShakeAfterIntro) {
                SFVector2 sFVector2 = this.getScalingFromPercent(this.PercentScreenSizeEnd);
                SFVector2 sFVector24 = this.getTranslationFromScale(sFVector2);
                this.shakeTranslation(sFVector24);
                this.SpriteAtom.setScaling(sFVector2);
                this.SpriteAtom.setTranslation(sFVector24);
            }
            float f5 = f2 - this.FadeOutTimePercent;
            float f6 = 1.0f - this.FadeOutTimePercent;
            float f7 = 1.0f - f2;
            float f8 = f7 / f6;
            f8 = 1.0f - izc.r(f8, 0.0f, 1.0f);
            SFColorRGBA sFColorRGBA = new SFColorRGBA(this.EndColor.r, this.EndColor.g, this.EndColor.b, 0.0f);
            SFColorRGBA sFColorRGBA2 = SFColorRGBA.newLerp(this.EndColor, sFColorRGBA, f8);
            this.SpriteAtom.setColor(sFColorRGBA2);
        }
    }

    public SFColorRGBA getEndColor() {
        return this.EndColor;
    }

    public void setEndColor(SFColorRGBA sFColorRGBA) {
        this.EndColor = sFColorRGBA;
    }

    public String getTextureName() {
        return this.TextureName;
    }

    public void setTextureName(String string) {
        this.TextureName = string;
    }

    public float getPercentScreenSizeStart() {
        return this.PercentScreenSizeStart;
    }

    public void setPercentScreenSizeStart(float f2) {
        this.PercentScreenSizeStart = f2;
    }

    public float getPercentScreenSizeEnd() {
        return this.PercentScreenSizeEnd;
    }

    public void setPercentScreenSizeEnd(float f2) {
        this.PercentScreenSizeEnd = f2;
    }

    public int getSpecialEffect2DLayer() {
        return this.SpecialEffect2DLayer;
    }

    public void setSpecialEffect2DLayer(int n2) {
        this.SpecialEffect2DLayer = n2;
    }

    public float getIntroTimePercent() {
        return this.IntroTimePercent;
    }

    public void setIntroTimePercent(float f2) {
        this.IntroTimePercent = f2;
    }

    public float getFadeOutTimePercent() {
        return this.FadeOutTimePercent;
    }

    public void setFadeOutTimePercent(float f2) {
        this.FadeOutTimePercent = f2;
    }

    public boolean isShakeOnIntro() {
        return this.ShakeOnIntro;
    }

    public void setShakeOnIntro(boolean bl2) {
        this.ShakeOnIntro = bl2;
    }

    public boolean isShakeAfterIntro() {
        return this.ShakeAfterIntro;
    }

    public void setShakeAfterIntro(boolean bl2) {
        this.ShakeAfterIntro = bl2;
    }

    public int getMaxShakeXPixels() {
        return this.MaxShakeXPixels;
    }

    public void setMaxShakeXPixels(int n2) {
        this.MaxShakeXPixels = n2;
    }

    public int getMaxShakeYPixels() {
        return this.MaxShakeYPixels;
    }

    public void setMaxShakeYPixels(int n2) {
        this.MaxShakeYPixels = n2;
    }

    public void setStartColor(SFColorRGBA sFColorRGBA) {
        this.StartColor = sFColorRGBA;
    }

    public SFColorRGBA getStartColor() {
        return this.StartColor;
    }

    public int getSpriteSizeX() {
        return this.SpriteSizeX;
    }

    public void setSpriteSizeX(int n2) {
        this.SpriteSizeX = n2;
    }

    public int getSpriteSizeY() {
        return this.SpriteSizeY;
    }

    public void setSpriteSizeY(int n2) {
        this.SpriteSizeY = n2;
    }
}

