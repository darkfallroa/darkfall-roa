// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.specialeffect.effects;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import spenefett.gamelogic.framework.object.specialeffect.atoms.SFSpecialEffect2DTextAtom;
import spenefett.gamelogic.framework.object.specialeffect.atoms.SFSpecialEffectRenderEffect2DAtom;
import spenefett.gamelogic.framework.object.specialeffect.effects.SFSpecialEffect;
import spenefett.gamelogic.framework.objectspace.SFClientStateInfo;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFGUID;
import spenefett.util.SFPoint;
import spenefett.util.SFRectangle;
import spenefett.util.SFSize;
import spenefett.util.SFVector2;
import spenefett.util.SFVector3;
import spenefett.util.jni.SFJNIUtils;

public class SFSpecialEffect2DWorldPosition
extends SFSpecialEffect {
    private SFSpecialEffectRenderEffect2DAtom spriteAtom = null;
    private SFColorRGBA StartColor = null;
    private SFColorRGBA EndColor = null;
    private String TextureName = "gui/mapindicator/hud_mm_marker_party_waypoint.dds";
    private int SpriteSizeX = 20;
    private int SpriteSizeY = 84;
    private float PercentScreenSizeStart = 0.1f;
    private float PercentScreenSizeEnd = 1.0f;
    private int SpecialEffect2DLayer = 2;
    private float IntroTimePercent = 0.1f;
    private float FadeOutTimePercent = 0.9f;
    private boolean ShakeOnIntro = false;
    private boolean ShakeAfterIntro = false;
    private int MaxShakeXPixels = 10;
    private int MaxShakeYPixels = 10;
    private SFVector3 worldPosition = SFVector3.ZERO;
    private SFSpecialEffect2DTextAtom labelAtom = null;
    private SFSpecialEffect2DTextAtom labelShadowAtom = null;
    private String labelText = null;
    private float labelWidth = 0.0f;
    private int labelColorCode = 0;
    private static final int LABEL_FONT_SIZE = 13;
    private static final int LABEL_FONT_WEIGHT = 700;
    private static final float LABEL_HEIGHT = 18.0f;
    private static final float LABEL_BOX_HEIGHT = 28.0f;
    private static final float LABEL_HALF_WIDTH = 260.0f;
    private static final float ARROW_CENTRE_X = 10.0f;
    private static final float LABEL_GAP_ABOVE = 2.0f;
    private static final SFColorRGBA LABEL_SHADOW = new SFColorRGBA(0, 0, 0, 255);
    private static final Map LabelRects = new ConcurrentHashMap();
    private static final float ON_SCREEN_VISIBILITY = 0.45f;
    private static final float HOVERED_VISIBILITY = 0.85f;
    private static final float FADE_NEAR = 10.0f;
    private static final float FADE_FAR = 20.0f;
    private float visibility = 1.0f;
    private int appliedLabelAlpha = -1;
    private boolean hovered = false;
    private float hoverDistanceSq = Float.MAX_VALUE;
    private static final Map LiveArrows = new ConcurrentHashMap();

    SFSpecialEffect2DWorldPosition() {
        this.EffectClassType = 88;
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
        SFSpecialEffect2DWorldPosition sFSpecialEffect2DWorldPosition = (SFSpecialEffect2DWorldPosition)sFSpecialEffect;
        sFSpecialEffect2DWorldPosition.StartColor = this.StartColor;
        sFSpecialEffect2DWorldPosition.EndColor = this.EndColor;
        sFSpecialEffect2DWorldPosition.TextureName = this.TextureName;
        sFSpecialEffect2DWorldPosition.SpriteSizeX = this.SpriteSizeX;
        sFSpecialEffect2DWorldPosition.SpriteSizeY = this.SpriteSizeY;
        sFSpecialEffect2DWorldPosition.PercentScreenSizeStart = this.PercentScreenSizeStart;
        sFSpecialEffect2DWorldPosition.PercentScreenSizeEnd = this.PercentScreenSizeEnd;
        sFSpecialEffect2DWorldPosition.SpecialEffect2DLayer = this.SpecialEffect2DLayer;
        sFSpecialEffect2DWorldPosition.IntroTimePercent = this.IntroTimePercent;
        sFSpecialEffect2DWorldPosition.FadeOutTimePercent = this.FadeOutTimePercent;
        sFSpecialEffect2DWorldPosition.ShakeOnIntro = this.ShakeOnIntro;
        sFSpecialEffect2DWorldPosition.ShakeAfterIntro = this.ShakeAfterIntro;
        sFSpecialEffect2DWorldPosition.MaxShakeXPixels = this.MaxShakeXPixels;
        sFSpecialEffect2DWorldPosition.MaxShakeYPixels = this.MaxShakeYPixels;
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

    private SFVector2 getScalingFromPercent(float f) {
        float f2 = (float)SFDarkfallConfig.bpja / (float)this.SpriteSizeX;
        float f3 = (float)SFDarkfallConfig.bpjb / (float)this.SpriteSizeY;
        return new SFVector2(f2 *= f, f3 *= f);
    }

    private SFVector2 getTranslationFromScale(SFVector2 sFVector2) {
        float f = (float)SFDarkfallConfig.bpja / 2.0f;
        float f2 = (float)SFDarkfallConfig.bpjb / 2.0f;
        return new SFVector2(f -= sFVector2.x * (float)(this.SpriteSizeX / 2), f2 -= sFVector2.y * (float)(this.SpriteSizeY / 2));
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
        SFVector3 sFVector3 = nsk.aaa(this.TargetPosition, SpecialEffectCameraManager.jcs().jhz(), SpecialEffectCameraManager.jcs().jia());
        SFVector2 sFVector2 = new SFVector2(sFVector3.x - 10.0f, sFVector3.y - 84.0f);
        this.spriteAtom = (SFSpecialEffectRenderEffect2DAtom)AtomFactory.createSpecialEffectAtom(15);
        this.spriteAtom.setTextureName(this.TextureName);
        this.spriteAtom.setVisible(true);
        this.spriteAtom.setGUID(this.getNewEffectGuid());
        this.spriteAtom.setTranslation(sFVector2);
        this.spriteAtom.setScaling(new SFVector2(1.0f, 1.0f));
        this.spriteAtom.setUseClipping(false);
        this.spriteAtom.setUseRotation(false);
        this.spriteAtom.setUseScaling(false);
        this.spriteAtom.setZ(0.01f);
        this.spriteAtom.setColor(this.getArrowColor(false));
        this.MessageDelegator.aaa(this.spriteAtom);
        this.labelShadowAtom = this.createLabelAtom(LABEL_SHADOW);
        this.labelAtom = this.createLabelAtom(smv.ase(this.getRegisteredColorCode(), 255));
        this.labelColorCode = this.getRegisteredColorCode();
        LiveArrows.put(this.getGUID(), this);
    }

    private SFSpecialEffect2DTextAtom createLabelAtom(SFColorRGBA sFColorRGBA) {
        try {
            SFSpecialEffect2DTextAtom sFSpecialEffect2DTextAtom = (SFSpecialEffect2DTextAtom)AtomFactory.createSpecialEffectAtom(27);
            if (sFSpecialEffect2DTextAtom == null) {
                return null;
            }
            sFSpecialEffect2DTextAtom.setGUID(this.MessageDelegator.kbu());
            sFSpecialEffect2DTextAtom.setFontSize(13);
            sFSpecialEffect2DTextAtom.setFontWeight(700);
            sFSpecialEffect2DTextAtom.setFontPitch(0);
            sFSpecialEffect2DTextAtom.setTheFont("Arial");
            sFSpecialEffect2DTextAtom.setItalic(false);
            sFSpecialEffect2DTextAtom.setText("");
            sFSpecialEffect2DTextAtom.setColor(sFColorRGBA);
            sFSpecialEffect2DTextAtom.setDisplayMethod(32);
            sFSpecialEffect2DTextAtom.setZPos(0.01f + (sFColorRGBA == LABEL_SHADOW ? 0.001f : 0.002f));
            sFSpecialEffect2DTextAtom.setPosition(new SFVector2(-10000.0f, -10000.0f));
            sFSpecialEffect2DTextAtom.setRectStop(new SFVector2(-9480.0f, -9972.0f));
            sFSpecialEffect2DTextAtom.setUsePostClippingRectangle(false);
            this.MessageDelegator.aaa(sFSpecialEffect2DTextAtom);
            return sFSpecialEffect2DTextAtom;
        }
        catch (Throwable throwable) {
            return null;
        }
    }

    private void removeSprite() {
        LiveArrows.remove(this.getGUID());
        LabelRects.remove(this.getGUID());
        if (this.labelAtom != null) {
            this.MessageDelegator.aoi(this.labelAtom.getGUID());
            this.labelAtom = null;
        }
        if (this.labelShadowAtom != null) {
            this.MessageDelegator.aoi(this.labelShadowAtom.getGUID());
            this.labelShadowAtom = null;
        }
        if (this.spriteAtom == null) {
            return;
        }
        this.MessageDelegator.aoi(this.spriteAtom.getGUID());
        this.spriteAtom = null;
    }

    private void shakeTranslation(SFVector2 sFVector2) {
        sFVector2.x += nhd.abv(-this.MaxShakeXPixels / 2, this.MaxShakeXPixels / 2);
        sFVector2.y += nhd.abv(-this.MaxShakeYPixels / 2, this.MaxShakeYPixels / 2);
    }

    private SFColorRGBA getArrowColor(boolean bl) {
        return smv.ase(this.getRegisteredColorCode(), Math.round((float)(bl ? 255 : 191) * this.visibility));
    }

    private float visibilityFor(boolean bl, boolean bl2) {
        float f = bl ? (bl2 ? 0.85f : 0.45f) : 1.0f;
        try {
            float f2;
            if (!SFDarkfallConfig.bpli && (f2 = SFClientStateInfo.kaj().kar().distanceLength(this.TargetPosition)) < 20.0f) {
                f *= Math.max(0.0f, (f2 - 10.0f) / 10.0f);
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        return f;
    }

    private int getRegisteredColorCode() {
        return ron.bwt(this.getGUID());
    }

    private void checkSprite() {
        boolean bl;
        if (this.spriteAtom == null) {
            return;
        }
        SFVector3 sFVector3 = nsk.aaa(this.TargetPosition, SpecialEffectCameraManager.jcs().jhz(), SpecialEffectCameraManager.jcs().jia());
        SFVector2 sFVector2 = new SFVector2(sFVector3.x - 10.0f, sFVector3.y - 84.0f);
        float f = SFDarkfallConfig.bpjc;
        boolean bl2 = bl = sFVector3.z <= 1.0f && sFVector2.x >= 0.0f && sFVector2.y >= 0.0f && sFVector2.x <= (float)(SFDarkfallConfig.bpja - 20) / f && sFVector2.y <= (float)(SFDarkfallConfig.bpjb - 84) / f;
        if (sFVector2.x > (float)(SFDarkfallConfig.bpja - 20) / f) {
            sFVector2.x = (float)(SFDarkfallConfig.bpja - 20) / f;
        }
        if (sFVector2.x < 0.0f) {
            sFVector2.x = 0.0f;
        }
        if (sFVector2.y < 0.0f) {
            sFVector2.y = 0.0f;
        }
        if (sFVector2.y > (float)(SFDarkfallConfig.bpjb - 84) / f) {
            sFVector2.y = (float)(SFDarkfallConfig.bpjb - 84) / f;
        }
        if (sFVector3.z > 1.0f) {
            sFVector2.x = (float)SFDarkfallConfig.bpja / f - sFVector2.x;
            sFVector2.y = (float)SFDarkfallConfig.bpjb / f - sFVector2.y;
            boolean bl3 = false;
            if (sFVector2.x > (float)(SFDarkfallConfig.bpja - 20) / f) {
                sFVector2.x = (float)(SFDarkfallConfig.bpja - 20) / f;
                bl3 = true;
            }
            if (sFVector2.x < 0.0f) {
                sFVector2.x = 0.0f;
                bl3 = true;
            }
            if (!bl3) {
                if (sFVector2.y > 0.0f) {
                    sFVector2.y = 0.0f;
                }
                if (sFVector2.y < (float)(SFDarkfallConfig.bpjb - 84) / f) {
                    sFVector2.y = (float)(SFDarkfallConfig.bpjb - 84) / f;
                }
            } else {
                if (sFVector2.y < 0.0f) {
                    sFVector2.y = 0.0f;
                }
                if (sFVector2.y > (float)(SFDarkfallConfig.bpjb - 84) / f) {
                    sFVector2.y = (float)(SFDarkfallConfig.bpjb - 84) / f;
                }
            }
        }
        SFVector2 sFVector22 = new SFVector2();
        sFVector22.copyFrom(sFVector2);
        this.spriteAtom.setTranslation(sFVector22);
        SFPoint sFPoint = new SFPoint(Math.round((float)SFDarkfallConfig.bpja / f / 2.0f), Math.round((float)SFDarkfallConfig.bpjb / f / 2.0f));
        SFRectangle sFRectangle = new SFRectangle((int)sFVector22.x, (int)sFVector22.y + 20, 20, 20);
        this.hovered = sFRectangle.contains(sFPoint);
        if (this.hovered) {
            float f2 = sFVector22.x + 10.0f - (float)sFPoint.X;
            float f3 = sFVector22.y + 30.0f - (float)sFPoint.Y;
            this.hoverDistanceSq = f2 * f2 + f3 * f3;
        } else {
            this.hoverDistanceSq = Float.MAX_VALUE;
        }
        this.visibility = this.visibilityFor(bl, this.hovered);
        this.spriteAtom.setColor(this.getArrowColor(this.hovered));
        this.updateLabel(sFVector22, f);
    }

    private void updateLabel(SFVector2 sFVector2, float f) {
        String string;
        if (this.labelAtom == null) {
            return;
        }
        roo roo2 = ron.bws(this.getGUID());
        String string2 = string = roo2 == null || roo2.cpgm == null ? "" : roo2.cpgm;
        if (!string.equals(this.labelText)) {
            this.labelText = string;
            this.labelWidth = SFSpecialEffect2DWorldPosition.measureLabel(string);
            this.labelAtom.setText(string);
            if (this.labelShadowAtom != null) {
                this.labelShadowAtom.setText(string);
            }
        }
        int n = this.getRegisteredColorCode();
        int n2 = Math.round(255.0f * this.visibility);
        if (n != this.labelColorCode || n2 != this.appliedLabelAlpha) {
            this.labelColorCode = n;
            this.appliedLabelAlpha = n2;
            this.labelAtom.setColor(smv.ase(n, n2));
            if (this.labelShadowAtom != null) {
                this.labelShadowAtom.setColor(new SFColorRGBA(0, 0, 0, Math.round((float)n2 * 0.8f)));
            }
        }
        if (string.isEmpty() || n2 <= 0) {
            LabelRects.remove(this.getGUID());
            this.hideLabel();
            return;
        }
        float f2 = (float)SFDarkfallConfig.bpja / f;
        float f3 = sFVector2.x + 10.0f;
        f3 = Math.max(this.labelWidth / 2.0f, Math.min(f2 - this.labelWidth / 2.0f, f3));
        float f4 = f3 - this.labelWidth / 2.0f;
        float f5 = Math.max(0.0f, sFVector2.y - 2.0f);
        float f6 = SFSpecialEffect2DWorldPosition.labelSortKey(n);
        for (int i = 0; i < 6; ++i) {
            boolean bl = false;
            for (Map.Entry entry : LabelRects.entrySet()) {
                boolean bl2;
                float[] fArray;
                if (((SFGUID)entry.getKey()).equals(this.getGUID()) || (fArray = (float[])entry.getValue())[4] > f6 || fArray[4] == f6 && ((SFGUID)entry.getKey()).hashCode() >= this.getGUID().hashCode()) continue;
                boolean bl3 = f4 < fArray[0] + fArray[2] && f4 + this.labelWidth > fArray[0];
                boolean bl4 = bl2 = f5 < fArray[1] + fArray[3] && f5 + 18.0f > fArray[1];
                if (!bl3 || !bl2) continue;
                f5 = fArray[1] - 18.0f;
                bl = true;
            }
            if (!bl) break;
        }
        LabelRects.put(this.getGUID(), new float[]{f4, f5, this.labelWidth, 18.0f, f6});
        this.labelAtom.setPosition(new SFVector2(f3 - 260.0f, f5));
        this.labelAtom.setRectStop(new SFVector2(f3 + 260.0f, f5 + 28.0f));
        if (this.labelShadowAtom != null) {
            this.labelShadowAtom.setPosition(new SFVector2(f3 - 260.0f + 1.0f, f5 + 1.0f));
            this.labelShadowAtom.setRectStop(new SFVector2(f3 + 260.0f + 1.0f, f5 + 1.0f + 28.0f));
        }
    }

    private void hideLabel() {
        this.labelAtom.setPosition(new SFVector2(-10000.0f, -10000.0f));
        if (this.labelShadowAtom != null) {
            this.labelShadowAtom.setPosition(new SFVector2(-10000.0f, -10000.0f));
        }
    }

    private static float labelSortKey(int n) {
        if (n == 6) {
            return 0.0f;
        }
        if (smv.fso(n)) {
            return n;
        }
        return 100.0f + (float)n;
    }

    private static float measureLabel(String string) {
        if (string.isEmpty()) {
            return 0.0f;
        }
        try {
            SFSize sFSize = SFJNIUtils.bvkt.getSinglelineTextSize("Arial", 13, 700, false, string);
            if (sFSize != null && sFSize.W > 0) {
                return sFSize.W;
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        return (float)string.length() * 8.0f;
    }

    public boolean isHovered() {
        return this.hovered;
    }

    public static SFGUID getHoveredArrowGUID() {
        SFGUID sFGUID = null;
        float f = Float.MAX_VALUE;
        for (SFSpecialEffect2DWorldPosition sFSpecialEffect2DWorldPosition : LiveArrows.values()) {
            if (!sFSpecialEffect2DWorldPosition.isHovered() || !(sFSpecialEffect2DWorldPosition.getHoverDistanceSq() < f)) continue;
            f = sFSpecialEffect2DWorldPosition.getHoverDistanceSq();
            sFGUID = sFSpecialEffect2DWorldPosition.getGUID();
        }
        return sFGUID;
    }

    public float getHoverDistanceSq() {
        return this.hoverDistanceSq;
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

    public SFVector3 getWorldPosition() {
        return this.worldPosition;
    }

    public void setWorldPosition(SFVector3 sFVector3) {
        this.worldPosition = sFVector3;
    }

    public float getPercentScreenSizeStart() {
        return this.PercentScreenSizeStart;
    }

    public void setPercentScreenSizeStart(float f) {
        this.PercentScreenSizeStart = f;
    }

    public float getPercentScreenSizeEnd() {
        return this.PercentScreenSizeEnd;
    }

    public void setPercentScreenSizeEnd(float f) {
        this.PercentScreenSizeEnd = f;
    }

    public int getSpecialEffect2DLayer() {
        return this.SpecialEffect2DLayer;
    }

    public void setSpecialEffect2DLayer(int n) {
        this.SpecialEffect2DLayer = n;
    }

    public float getIntroTimePercent() {
        return this.IntroTimePercent;
    }

    public void setIntroTimePercent(float f) {
        this.IntroTimePercent = f;
    }

    public float getFadeOutTimePercent() {
        return this.FadeOutTimePercent;
    }

    public void setFadeOutTimePercent(float f) {
        this.FadeOutTimePercent = f;
    }

    public boolean isShakeOnIntro() {
        return this.ShakeOnIntro;
    }

    public void setShakeOnIntro(boolean bl) {
        this.ShakeOnIntro = bl;
    }

    public boolean isShakeAfterIntro() {
        return this.ShakeAfterIntro;
    }

    public void setShakeAfterIntro(boolean bl) {
        this.ShakeAfterIntro = bl;
    }

    public int getMaxShakeXPixels() {
        return this.MaxShakeXPixels;
    }

    public void setMaxShakeXPixels(int n) {
        this.MaxShakeXPixels = n;
    }

    public int getMaxShakeYPixels() {
        return this.MaxShakeYPixels;
    }

    public void setMaxShakeYPixels(int n) {
        this.MaxShakeYPixels = n;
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

    public void setSpriteSizeX(int n) {
        this.SpriteSizeX = n;
    }

    public int getSpriteSizeY() {
        return this.SpriteSizeY;
    }

    public void setSpriteSizeY(int n) {
        this.SpriteSizeY = n;
    }
}

