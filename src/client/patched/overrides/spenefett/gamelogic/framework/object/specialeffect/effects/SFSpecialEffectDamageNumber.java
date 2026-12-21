// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.specialeffect.effects;

import java.text.DecimalFormat;
import spenefett.gamelogic.framework.object.SFObject;
import spenefett.gamelogic.framework.object.specialeffect.atoms.SFSpecialEffect2DTextAtom;
import spenefett.gamelogic.framework.object.specialeffect.effects.SFSpecialEffect;
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.darkfall.SFGuiManagerDarkfall;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFVector2;
import spenefett.util.SFVector3;

public class SFSpecialEffectDamageNumber
extends SFSpecialEffect {
    private SFSpecialEffect2DTextAtom TextAtom = null;
    private boolean Healing = false;
    private int pgs = 22;
    private float RandomOffsetX;
    private float RandomOffsetY;
    private static final float FLOAT_DISTANCE = 70.0f;
    private static final SFColorRGBA DAMAGE_COLOR = new SFColorRGBA(1.0f, 0.12f, 0.06f, 1.0f);
    private static final SFColorRGBA HEALING_COLOR = new SFColorRGBA(0.2f, 1.0f, 0.25f, 1.0f);
    private static final rtv DAMAGE_PALETTE = new rtv(DAMAGE_COLOR);
    private static final rtv HEALING_PALETTE = new rtv(HEALING_COLOR);
    private float DistanceScale = 1.0f;
    private boolean ProjectionLogged = false;

    SFSpecialEffectDamageNumber() {
        this.EffectClassType = 100;
    }

    protected void initializeSpecialEffect() {
        super.initializeSpecialEffect();
        this.createText();
    }

    protected void doTickSpecialEffect() {
        super.doTickSpecialEffect();
        this.updateTextPosition();
    }

    protected void cleanUpSpecialEffect() {
        super.cleanUpSpecialEffect();
        if (this.TextAtom != null) {
            this.MessageDelegator.aoi(this.TextAtom.getGUID());
            this.TextAtom = null;
        }
    }

    public int getFontSize() {
        return this.pgs;
    }

    public void setFontSize(int n) {
        this.pgs = n;
    }

    protected int getMainEffectObjectType() {
        return 6;
    }

    protected void copyValues(SFSpecialEffect sFSpecialEffect) {
        super.copyValues(sFSpecialEffect);
        SFSpecialEffectDamageNumber sFSpecialEffectDamageNumber = (SFSpecialEffectDamageNumber)sFSpecialEffect;
        sFSpecialEffectDamageNumber.pgs = this.pgs;
    }

    public void setDefaultValues() {
        super.setDefaultValues();
        this.pgs = 22;
        this.setMainEffect(true);
        this.setRelationEffect(false);
    }

    private void createText() {
        if (SFGuiManagerDarkfall.aoff != null && SFGuiManagerDarkfall.aoff.mkz() != null && !SFGuiManagerDarkfall.aoff.mkz().anvb.uve().sse()) {
            return;
        }
        if (this.SourcePosition == null) {
            return;
        }
        this.TextAtom = (SFSpecialEffect2DTextAtom)AtomFactory.createSpecialEffectAtom(27);
        float f = this.getTargetPositionDistanceFromCamera();
        this.DistanceScale = nhd.aax((float)(10.0f / Math.max(f, 0.1f)), (float)0.25f, (float)1.0f);
        int n = Math.round((float)this.pgs * this.DistanceScale);
        this.TextAtom.setFontSize(n);
        this.TextAtom.setGUID(this.getNewEffectGuid());
        this.TextAtom.setFontWeight(900);
        this.TextAtom.setFontPitch(0);
        this.TextAtom.setTheFont("Arial");
        this.TextAtom.setItalic(false);
        this.Healing = this.SourcePosition.x < 0.0f;
        float f2 = Math.abs(this.SourcePosition.x);
        DecimalFormat decimalFormat = new DecimalFormat("0.#");
        this.TextAtom.setText((String)(this.Healing ? "+" + decimalFormat.format(f2) : decimalFormat.format(f2)));
        this.TextAtom.setColor(this.color(1.0f));
        this.TextAtom.setZPos(0.01f);
        this.TextAtom.setDisplayMethod(4);
        this.TextAtom.setRectStop(new SFVector2((float)SFDarkfallConfig.bpja, (float)SFDarkfallConfig.bpjb));
        this.TextAtom.setUsePostClippingRectangle(false);
        this.RandomOffsetX = this.getRandomFloatValue(-30.0f, 30.0f) * this.DistanceScale;
        this.RandomOffsetY = this.getRandomFloatValue(-30.0f, 20.0f) * this.DistanceScale;
        this.updateTextPosition();
        this.MessageDelegator.aaa((SFObject)this.TextAtom);
    }

    private float getLifeProgress() {
        if (this.CurrentTime == null || this.StartTime == null || this.getDuration() <= 0.0) {
            return 0.0f;
        }
        float f = (float)((this.CurrentTime.TotalTime - this.StartTime.TotalTime) / this.getDuration());
        return nhd.aax((float)f, (float)0.0f, (float)1.0f);
    }

    private void updateTextPosition() {
        if (this.TextAtom == null || this.TargetPosition == null) {
            return;
        }
        float f = this.getLifeProgress();
        float f2 = 1.0f - (1.0f - f) * (1.0f - f);
        SFVector3 sFVector3 = new SFVector3(this.TargetPosition);
        sFVector3.y += 1.0f;
        SFVector3 sFVector32 = nsk.aaa((SFVector3)sFVector3, (float[])SpecialEffectCameraManager.jcs().jhz(), (float[])SpecialEffectCameraManager.jcs().jia());
        if (sFVector32.z < 0.0f || sFVector32.z > 1.0f) {
            this.TextAtom.setColor(this.color(0.0f));
            return;
        }
        this.TextAtom.setPosition(new SFVector2(sFVector32.x - 10.0f + this.RandomOffsetX, sFVector32.y + this.RandomOffsetY - 70.0f * this.DistanceScale * f2));
        float f3 = 1.0f;
        if (f > 0.6f) {
            f3 = 1.0f - (f - 0.6f) / 0.4f;
        }
        this.TextAtom.setColor(this.color(f3));
    }

    private SFColorRGBA color(float f) {
        SFGuiDarkfall.CombatColor combatColor = null;
        if (SFGuiManagerDarkfall.aoff != null && SFGuiManagerDarkfall.aoff.mkz() != null) {
            hoi hoi2 = SFGuiManagerDarkfall.aoff.mkz().anvb;
            combatColor = (SFGuiDarkfall.CombatColor)(this.Healing ? hoi2.xsq() : hoi2.xsp()).sss();
        }
        return (this.Healing ? HEALING_PALETTE : DAMAGE_PALETTE).aaa(combatColor, f);
    }
}

